import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import javax.tools.*;
import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
import java.util.zip.*;

/**
 * Unified bytecode-guided automated source repair for RiseSrc-Clean.
 * Uses ASM on work/client-pass3-remapped.jar and verifies every edit via in-memory javac before saving.
 */
public class AutoFixClean {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path SRC = ROOT.resolve("src/main/java");
    static final Path LIBS = ROOT.resolve("libs");
    static final Path COMPILE_ENV = LIBS.resolve("compile-env");
    static final Path PASS3_JAR = ROOT.resolve("work/client-pass3-remapped.jar");

    static final Set<String> JNI_PINNED_INTERNAL = Set.of(
        "hackclient/rise/Category",
        "hackclient/rise/a",
        "hackclient/rise/bq",
        "hackclient/rise/cu",
        "hackclient/rise/do",
        "hackclient/rise/rk",
        "hackclient/rise/zo"
    );

    static final String CP = String.join(";",
        COMPILE_ENV.resolve("stub-classes").toString(),
        LIBS.resolve("libraries-1.0.jar").toString(),
        COMPILE_ENV.resolve("support-compile.jar").toString(),
        LIBS.resolve("Rise-1.8.9.jar").toString()
    );

    static {
        Locale.setDefault(Locale.US);
    }

    static final JavaCompiler COMPILER = ToolProvider.getSystemJavaCompiler();
    static final List<String> OPTS = List.of("--release", "21", "-encoding", "UTF-8", "-proc:none", "-nowarn", "-Xmaxerrs", "80", "-cp", CP);

    static class MemSource extends SimpleJavaFileObject {
        final String code;
        MemSource(Path path, String code) { super(path.toUri(), Kind.SOURCE); this.code = code; }
        @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return code; }
    }

    static class MemOut extends SimpleJavaFileObject {
        MemOut(String name, Kind kind) { super(URI.create("mem:///" + name.replace('.', '/') + kind.extension), kind); }
        @Override public OutputStream openOutputStream() { return OutputStream.nullOutputStream(); }
    }

    static class DiscardFM extends ForwardingJavaFileManager<StandardJavaFileManager> {
        DiscardFM(StandardJavaFileManager fm) { super(fm); }
        @Override public JavaFileObject getJavaFileForOutput(Location l, String c, JavaFileObject.Kind k, FileObject s) {
            return new MemOut(c, k);
        }
    }

    static final ThreadLocal<StandardJavaFileManager> TL_SFM =
        ThreadLocal.withInitial(() -> COMPILER.getStandardFileManager(null, Locale.US, StandardCharsets.UTF_8));
    static final ThreadLocal<DiscardFM> TL_FM =
        ThreadLocal.withInitial(() -> new DiscardFM(TL_SFM.get()));

    static List<Diagnostic<? extends JavaFileObject>> compileMem(Path path, String code) {
        DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
        COMPILER.getTask(Writer.nullWriter(), TL_FM.get(), dc, OPTS, null, List.of(new MemSource(path, code))).call();
        List<Diagnostic<? extends JavaFileObject>> errs = new ArrayList<>();
        for (var d : dc.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) errs.add(d);
        }
        return errs;
    }

    static String relOf(Path p) {
        return ROOT.relativize(p).toString().replace('\\', '/');
    }

    static String internalOf(Path p) {
        String s = SRC.relativize(p).toString().replace('\\', '/');
        return s.substring(0, s.length() - 5);
    }

    static boolean isSkippedJni(Path p) {
        String in = internalOf(p);
        if (in.startsWith("rip/vantage/") || in.startsWith("nl/")) return true;
        int dol = in.indexOf('$');
        String outer = dol >= 0 ? in.substring(0, dol) : in;
        return JNI_PINNED_INTERNAL.contains(in) || JNI_PINNED_INTERNAL.contains(outer);
    }

    static List<Path> collectAllJava() throws IOException {
        List<Path> list = new ArrayList<>();
        try (var st = Files.walk(SRC)) {
            st.filter(p -> p.toString().endsWith(".java")).sorted().forEach(list::add);
        }
        return list;
    }

    static List<Path> collectRiseCoreJava() throws IOException {
        List<Path> list = new ArrayList<>();
        for (String sub : List.of("hackclient/rise", "com/alan", "de/florianmichael")) {
            Path dir = SRC.resolve(sub);
            if (!Files.isDirectory(dir)) continue;
            try (var st = Files.walk(dir)) {
                st.filter(p -> p.toString().endsWith(".java") && !isSkippedJni(p)).sorted().forEach(list::add);
            }
        }
        return list;
    }

    static String internalToJavaType(String internal) {
        if (!internal.contains("$")) return internal.replace('/', '.');
        if (Files.isRegularFile(SRC.resolve(internal + ".java"))) {
            return internal.replace('/', '.');
        }
        return internal.replace('/', '.').replace('$', '.');
    }

    static String descToJavaType(String desc, int[] pos) {
        char c = desc.charAt(pos[0]++);
        return switch (c) {
            case 'V' -> "void";
            case 'Z' -> "boolean";
            case 'B' -> "byte";
            case 'C' -> "char";
            case 'S' -> "short";
            case 'I' -> "int";
            case 'J' -> "long";
            case 'F' -> "float";
            case 'D' -> "double";
            case '[' -> descToJavaType(desc, pos) + "[]";
            case 'L' -> {
                int semi = desc.indexOf(';', pos[0]);
                String internal = desc.substring(pos[0], semi);
                pos[0] = semi + 1;
                yield internalToJavaType(internal);
            }
            default -> throw new IllegalArgumentException("Bad desc: " + desc);
        };
    }

    static List<String> splitTopLevel(String s, char sep) {
        List<String> out = new ArrayList<>();
        int angle = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '<') angle++;
            else if (c == '>') angle--;
            else if (c == sep && angle == 0) {
                out.add(s.substring(start, i).trim());
                start = i + 1;
            }
        }
        String tail = s.substring(start).trim();
        if (!tail.isEmpty()) out.add(tail);
        return out;
    }

    static List<String> parseParamTypes(String methodDesc) {
        List<String> params = new ArrayList<>();
        int[] pos = new int[]{1};
        while (methodDesc.charAt(pos[0]) != ')') {
            params.add(descToJavaType(methodDesc, pos));
        }
        return params;
    }

    static String parseReturnType(String methodDesc) {
        int close = methodDesc.indexOf(')');
        int[] pos = new int[]{close + 1};
        return descToJavaType(methodDesc, pos);
    }

    // ==================== 1. FIX BYTE LOOPS ====================

    static void cmdFixByteLoops() throws Exception {
        List<Path> files = collectAllJava();
        Pattern loopHdr = Pattern.compile("(\\bfor\\s*\\(\\s*)byte(\\s+[A-Za-z0-9_$]+\\s*=\\s*-?\\d+\\s*;\\s*[A-Za-z0-9_$]+\\s*(?:<|<=|>|>=)\\s*(-?\\d+)\\s*;)");
        int changed = 0;
        for (Path p : files) {
            if (isSkippedJni(p)) continue;
            String orig = Files.readString(p, StandardCharsets.UTF_8);
            if (!orig.contains("for (byte ")) continue;

            // Check both literal overflow (>127 / <-128) and javac-verified byte loop errors
            var before = compileMem(p, orig);
            boolean hasByteErr = before.stream().anyMatch(d -> {
                String m = d.getMessage(Locale.US);
                return m.contains("lossy conversion from int to byte")
                    || m.contains("boolean cannot be converted to byte");
            });

            Matcher m = loopHdr.matcher(orig);
            StringBuilder sb = new StringBuilder();
            int last = 0;
            boolean candidateDiff = false;
            while (m.find()) {
                int bound = 0;
                try { bound = Integer.parseInt(m.group(3)); } catch (NumberFormatException ignored) {}
                if (bound >= 127 || bound <= -128 || hasByteErr) {
                    sb.append(orig, last, m.start()).append(m.group(1)).append("int").append(m.group(2));
                    last = m.end();
                    candidateDiff = true;
                }
            }
            if (!candidateDiff) continue;
            sb.append(orig, last, orig.length());
            String cand = sb.toString();

            // Also test broad `for (byte ` -> `for (int ` if hasByteErr didn't match simple literal bound
            if (cand.equals(orig) && hasByteErr) {
                cand = orig.replace("for (byte ", "for (int ");
            }
            if (cand.equals(orig)) continue;
            var after = compileMem(p, cand);
            if (after.size() <= before.size() && (before.isEmpty() || after.size() < before.size() || !orig.equals(cand))) {
                if (before.isEmpty() || after.size() < before.size()) {
                    Files.writeString(p, cand, StandardCharsets.UTF_8);
                    changed++;
                }
            }
        }
        // Fallback: any file whose compile error line starts with `for (byte `
        for (Path p : files) {
            if (isSkippedJni(p)) continue;
            String orig = Files.readString(p, StandardCharsets.UTF_8);
            if (!orig.contains("for (byte ")) continue;
            var before = compileMem(p, orig);
            if (before.isEmpty()) continue;
            String[] lines = orig.split("\\r?\\n", -1);
            boolean mod = false;
            for (var d : before) {
                int ln = (int) d.getLineNumber() - 1;
                if (ln >= 0 && ln < lines.length && lines[ln].contains("for (byte ")) {
                    lines[ln] = lines[ln].replace("for (byte ", "for (int ");
                    mod = true;
                }
            }
            if (!mod) continue;
            String cand = String.join("\n", lines);
            if (compileMem(p, cand).size() < before.size()) {
                Files.writeString(p, cand, StandardCharsets.UTF_8);
                changed++;
            }
        }
        System.out.println("[fix-byte-loops] filesChanged=" + changed);
    }

    // ==================== 2. FIX RESUGAR & MISC ====================

    static final Pattern NEW_LINE = Pattern.compile("^(\\s*)(?:([\\w$.\\[\\]<>]+)\\s+)?([\\w$]+)\\s*=\\s*new\\s+([\\w$.<>]+)\\s*;\\s*$");
    static final Pattern INIT_START = Pattern.compile("^(\\s*)([\\w$]+)\\./\\*\\s*\\$VF: Unable to resugar constructor \\*/<init>\\(");
    static final Pattern RECORD_HDR = Pattern.compile("(?m)^((?:public\\s+|private\\s+|protected\\s+|static\\s+|final\\s+)*record\\s+[A-Za-z0-9_$]+)\\s*\\(\\s*\\)\\s*\\{");
    static final Pattern RECORD_FIELD = Pattern.compile("^\\s*private\\s+final\\s+([^;]+?)\\s+([A-Za-z0-9_$]+);\\s*$");

    static void cmdFixResugarAndMisc() throws Exception {
        List<Path> files = collectAllJava();
        int changed = 0, resugared = 0, zeroFixed = 0, recFixed = 0, concatFixed = 0;

        for (Path p : files) {
            if (isSkippedJni(p)) continue;
            String orig = Files.readString(p, StandardCharsets.UTF_8);
            String cur = orig;

            if (cur.contains("_OOOoo00o0") && cur.contains("0OOOoo00o0();")) {
                String next = cur.replace("0OOOoo00o0();", "_OOOoo00o0();");
                if (!next.equals(cur)) { zeroFixed++; cur = next; }
            }

            if (cur.contains("Unable to resugar constructor")) {
                int[] cnt = {0};
                cur = fixResugar(cur, cnt, p.getFileName().toString());
                resugared += cnt[0];
            }

            if (cur.contains(" record ") && cur.contains("() {")) {
                String cand = fixRecordBodyFields(cur);
                if (!cand.equals(cur)) {
                    if (compileMem(p, cand).size() < compileMem(p, cur).size()) {
                        cur = cand;
                        recFixed++;
                    }
                }
            }

            if (cur.contains("makeConcatWithConstants")) {
                String cand = cur.replaceAll(
                    "([A-Za-z0-9_$.()\\[\\]]+)\\.makeConcatWithConstants<[^>]+>\\(([^)]*)\\)",
                    "(\"\" + $2)"
                );
                if (!cand.equals(cur) && compileMem(p, cand).size() < compileMem(p, cur).size()) {
                    cur = cand;
                    concatFixed++;
                }
            }

            if (!cur.equals(orig)) {
                Files.writeString(p, cur, StandardCharsets.UTF_8);
                changed++;
            }
        }
        System.out.printf("[fix-resugar-and-misc] changed=%d, resugared=%d, zeroCalls=%d, records=%d, concat=%d%n",
            changed, resugared, zeroFixed, recFixed, concatFixed);
    }

    static String fixRecordBodyFields(String text) {
        Matcher rm = RECORD_HDR.matcher(text);
        if (!rm.find()) return text;
        int bracePos = rm.end() - 1;
        String tail = text.substring(bracePos + 1);
        String[] lines = tail.split("\\r?\\n", -1);
        List<String> components = new ArrayList<>();
        int consumeIdx = 0;
        for (int i = 0; i < lines.length; i++) {
            String ln = lines[i];
            if (ln.trim().isEmpty()) { consumeIdx = i + 1; continue; }
            Matcher fm = RECORD_FIELD.matcher(ln);
            if (fm.matches()) {
                components.add(fm.group(1).trim() + " " + fm.group(2).trim());
                consumeIdx = i + 1;
            } else {
                break;
            }
        }
        if (components.isEmpty()) return text;
        StringBuilder rest = new StringBuilder();
        for (int i = consumeIdx; i < lines.length; i++) {
            if (i > consumeIdx) rest.append('\n');
            rest.append(lines[i]);
        }
        return text.substring(0, rm.start()) + rm.group(1) + "(" + String.join(", ", components) + ") {\n" + rest;
    }

    static String fixResugar(String text, int[] count, String fn) {
        List<String> lines = new ArrayList<>(Arrays.asList(text.split("\\r?\\n", -1)));
        boolean progress = true;
        while (progress) {
            progress = false;
            for (int m = 0; m < lines.size(); m++) {
                Matcher im = INIT_START.matcher(lines.get(m));
                if (!im.find()) continue;
                String varName = im.group(2);
                int openParenCol = lines.get(m).indexOf("<init>(") + 7;
                int depth = 1, endLine = m, endCol = -1;
                boolean inStr = false, inChr = false, esc = false;
                outer:
                for (int li = m; li < lines.size(); li++) {
                    String s = lines.get(li);
                    int startC = (li == m) ? openParenCol : 0;
                    for (int ci = startC; ci < s.length(); ci++) {
                        char c = s.charAt(ci);
                        if (esc) { esc = false; continue; }
                        if (c == '\\' && (inStr || inChr)) { esc = true; continue; }
                        if (c == '"' && !inChr) { inStr = !inStr; continue; }
                        if (c == '\'' && !inStr) { inChr = !inChr; continue; }
                        if (inStr || inChr) continue;
                        if (c == '(') depth++;
                        else if (c == ')') {
                            depth--;
                            if (depth == 0) { endLine = li; endCol = ci; break outer; }
                        }
                    }
                }
                if (endCol < 0) continue;

                StringBuilder argSb = new StringBuilder();
                if (endLine == m) {
                    argSb.append(lines.get(m), openParenCol, endCol);
                } else {
                    argSb.append(lines.get(m).substring(openParenCol));
                    for (int li = m + 1; li < endLine; li++) argSb.append("\n").append(lines.get(li));
                    argSb.append("\n").append(lines.get(endLine), 0, endCol);
                }
                String tailAfterCall = lines.get(endLine).substring(endCol + 1);

                int matchLine = -1;
                String newIndent = null, declType = null, allocType = null;
                int braceBal = 0;
                for (int k = m - 1; k >= 0; k--) {
                    String s = lines.get(k);
                    if (braceBal == 0) {
                        Matcher nm = NEW_LINE.matcher(s);
                        if (nm.matches() && nm.group(3).equals(varName)) {
                            matchLine = k;
                            newIndent = nm.group(1);
                            declType = nm.group(2);
                            allocType = nm.group(4);
                            break;
                        }
                    }
                    for (int ci = s.length() - 1; ci >= 0; ci--) {
                        char c = s.charAt(ci);
                        if (c == '}') braceBal++;
                        else if (c == '{') { braceBal--; if (braceBal < 0) break; }
                    }
                    if (braceBal < 0) break;
                }
                if (matchLine < 0) continue;

                List<String> between = new ArrayList<>(lines.subList(matchLine + 1, m));
                String combinedNew = newIndent + (declType != null ? declType + " " : "") + varName + " = new " + allocType + "(" + argSb + ")" + tailAfterCall;
                List<String> rep = new ArrayList<>(between);
                rep.addAll(Arrays.asList(combinedNew.split("\\n", -1)));

                lines.subList(matchLine, endLine + 1).clear();
                lines.addAll(matchLine, rep);
                count[0]++;
                progress = true;
                break;
            }
        }
        return String.join("\n", lines);
    }

    // ==================== 3. FIX NEST ACCESS (BYTECODE-EXACT + DIAGNOSTIC) ====================

    static boolean sameNest(String a, String b, Map<String, String> classToHost) {
        String ha = classToHost.getOrDefault(a, a);
        String hb = classToHost.getOrDefault(b, b);
        return ha.equals(hb) && (classToHost.containsKey(a) || classToHost.containsKey(b));
    }

    static void cmdFixNestAccess() throws Exception {
        Map<String, String> classToHost = new HashMap<>();
        List<ClassNode> nodes = new ArrayList<>();
        try (ZipFile zf = new ZipFile(PASS3_JAR.toFile())) {
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);
                nodes.add(cn);
                if (cn.nestHostClass != null) {
                    classToHost.put(cn.name, cn.nestHostClass);
                    classToHost.putIfAbsent(cn.nestHostClass, cn.nestHostClass);
                }
                if (cn.nestMembers != null && !cn.nestMembers.isEmpty()) {
                    classToHost.putIfAbsent(cn.name, cn.name);
                    for (String m : cn.nestMembers) classToHost.put(m, cn.name);
                }
            }
        }

        // ownerInternal -> set of memberNames ("foo" for field, "foo(" for method, "SimpleName(" for ctor)
        Map<String, Set<String>> ownerToMembers = new TreeMap<>();
        for (ClassNode cn : nodes) {
            for (MethodNode mn : cn.methods) {
                for (AbstractInsnNode insn : mn.instructions) {
                    if (insn instanceof FieldInsnNode fi && !fi.owner.equals(cn.name) && sameNest(cn.name, fi.owner, classToHost)) {
                        ownerToMembers.computeIfAbsent(fi.owner, k -> new LinkedHashSet<>()).add(fi.name);
                    } else if (insn instanceof MethodInsnNode mi && !mi.owner.equals(cn.name) && sameNest(cn.name, mi.owner, classToHost)) {
                        if ("<init>".equals(mi.name)) {
                            String simple = mi.owner.substring(mi.owner.lastIndexOf('/') + 1);
                            ownerToMembers.computeIfAbsent(mi.owner, k -> new LinkedHashSet<>()).add(simple + "(");
                        } else {
                            ownerToMembers.computeIfAbsent(mi.owner, k -> new LinkedHashSet<>()).add(mi.name + "(");
                        }
                    } else if (insn instanceof InvokeDynamicInsnNode indy && indy.bsmArgs != null) {
                        for (Object arg : indy.bsmArgs) {
                            if (arg instanceof Handle h && !h.getOwner().equals(cn.name) && sameNest(cn.name, h.getOwner(), classToHost)) {
                                String mem = "<init>".equals(h.getName())
                                    ? h.getOwner().substring(h.getOwner().lastIndexOf('/') + 1) + "("
                                    : h.getName() + "(";
                                ownerToMembers.computeIfAbsent(h.getOwner(), k -> new LinkedHashSet<>()).add(mem);
                            }
                        }
                    }
                }
            }
        }

        int relaxedByBytecode = relaxMembers(ownerToMembers, true);

        // Second pass: scan Rise core files via compileMem for any remaining `X has private access in Y`
        Pattern privPat = Pattern.compile("^(.+?) has private access in ([A-Za-z0-9_.$]+)$");
        List<Path> riseFiles = collectRiseCoreJava();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<List<String[]>>> futs = new ArrayList<>();
        for (Path p : riseFiles) {
            futs.add(pool.submit(() -> {
                String code = Files.readString(p, StandardCharsets.UTF_8);
                var errs = compileMem(p, code);
                List<String[]> hits = new ArrayList<>();
                for (var d : errs) {
                    for (String line : d.getMessage(Locale.US).split("\\R")) {
                        Matcher mat = privPat.matcher(line.trim());
                        if (mat.find()) {
                            hits.add(new String[]{ mat.group(2).replace('.', '/'), mat.group(1) });
                        }
                    }
                }
                return hits;
            }));
        }
        Map<String, Set<String>> diagMap = new TreeMap<>();
        for (var f : futs) {
            for (String[] h : f.get()) {
                String ownerInternal = h[0];
                if (!Files.isRegularFile(SRC.resolve(ownerInternal + ".java"))) {
                    // Try replacing inner '.' back if needed; usually single package dir
                    int lastSlash = ownerInternal.lastIndexOf('/');
                    if (lastSlash < 0) ownerInternal = "hackclient/rise/" + ownerInternal;
                }
                diagMap.computeIfAbsent(ownerInternal, k -> new LinkedHashSet<>()).add(h[1]);
            }
        }
        pool.shutdown();
        int relaxedByDiag = relaxMembers(diagMap, true);
        System.out.printf("[fix-nest-access] relaxedOwners bytecode=%d, diagExtra=%d%n", relaxedByBytecode, relaxedByDiag);
    }

    static int relaxMembers(Map<String, Set<String>> ownerToMembers, boolean isInternalKeys) throws IOException {
        int relaxed = 0;
        for (var entry : ownerToMembers.entrySet()) {
            String ownerInternal = entry.getKey();
            Path ownerPath = SRC.resolve(ownerInternal + ".java");
            if (!Files.isRegularFile(ownerPath) || isSkippedJni(ownerPath)) continue;

            String orig = Files.readString(ownerPath, StandardCharsets.UTF_8);
            int beforeErrs = compileMem(ownerPath, orig).size();
            String cur = orig;
            String simpleOwner = ownerInternal.substring(ownerInternal.lastIndexOf('/') + 1);

            for (String mem : entry.getValue()) {
                int paren = mem.indexOf('(');
                String memName = paren >= 0 ? mem.substring(0, paren) : mem;
                if (memName.equals(simpleOwner)) {
                    cur = cur.replaceAll("(?m)^(\\s*)private\\s+(" + Pattern.quote(simpleOwner) + "\\s*\\()", "$1$2");
                } else if (paren >= 0) {
                    cur = cur.replaceAll("(?m)^(\\s*)private\\s+((?:static\\s+|final\\s+|synchronized\\s+)*(?:<[^>]+>\\s+)?[\\w.$\\[\\]<>?,\\s]+\\s+" + Pattern.quote(memName) + "\\s*\\()", "$1$2");
                } else {
                    cur = cur.replaceAll("(?m)^(\\s*)private\\s+((?:static\\s+|final\\s+|volatile\\s+|transient\\s+)*[\\w.$\\[\\]<>?,\\s]+\\s+" + Pattern.quote(memName) + "\\s*(?:=|;|,))", "$1$2");
                }
            }
            if (!cur.equals(orig)) {
                int afterErrs = compileMem(ownerPath, cur).size();
                if (afterErrs <= beforeErrs) {
                    Files.writeString(ownerPath, cur, StandardCharsets.UTF_8);
                    relaxed++;
                }
            }
        }
        return relaxed;
    }

    // ==================== 4. FIX BRIDGES ====================

    static class BridgeTarget {
        String bridgeName, bridgeDesc;
        String targetOwner, targetName, targetDesc;
        List<String> exceptions = new ArrayList<>();
    }

    static List<BridgeTarget> readBridgeMethods(ZipFile zf, String internal) throws IOException {
        ZipEntry ze = zf.getEntry(internal + ".class");
        if (ze == null) return List.of();
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(zf.getInputStream(ze).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);

        Map<String, List<String>> methodExceptions = new HashMap<>();
        for (MethodNode mn : cn.methods) {
            List<String> exs = new ArrayList<>();
            if (mn.exceptions != null) {
                for (String ex : mn.exceptions) exs.add(internalToJavaType(ex));
            }
            methodExceptions.put(mn.name + mn.desc, exs);
        }

        List<BridgeTarget> bridges = new ArrayList<>();
        for (MethodNode mn : cn.methods) {
            if ((mn.access & (Opcodes.ACC_BRIDGE | Opcodes.ACC_SYNTHETIC)) == 0) continue;
            if (mn.instructions.size() == 0) continue;
            BridgeTarget selfMatch = null, fallback = null;
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof MethodInsnNode mi && !"java/lang/Object".equals(mi.owner)) {
                    BridgeTarget cand = new BridgeTarget();
                    cand.bridgeName = mn.name;
                    cand.bridgeDesc = mn.desc;
                    cand.targetOwner = mi.owner;
                    cand.targetName = mi.name;
                    cand.targetDesc = mi.desc;
                    int op = mi.getOpcode();
                    if (internal.equals(mi.owner) && (op == Opcodes.INVOKEVIRTUAL || op == Opcodes.INVOKESPECIAL)) {
                        selfMatch = cand;
                    } else {
                        fallback = cand;
                    }
                }
            }
            BridgeTarget bt = selfMatch != null ? selfMatch : fallback;
            if (bt != null) {
                List<String> exs = new LinkedList<>(methodExceptions.getOrDefault(mn.name + mn.desc, List.of()));
                for (String e : methodExceptions.getOrDefault(bt.targetName + bt.targetDesc, List.of())) {
                    if (!exs.contains(e)) exs.add(e);
                }
                bt.exceptions.addAll(exs);
                bridges.add(bt);
            }
        }
        return bridges;
    }

    static void cmdFixBridges() throws Exception {
        List<Path> targetsList = collectRiseCoreJava();
        Pattern pat = Pattern.compile("does not override abstract method ([A-Za-z0-9_$]+)\\(([^)]*)\\) in ");
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<Map.Entry<Path, List<String>>>> futs = new ArrayList<>();
        for (Path p : targetsList) {
            futs.add(pool.submit(() -> {
                String code = Files.readString(p, StandardCharsets.UTF_8);
                var errs = compileMem(p, code);
                List<String> missing = new ArrayList<>();
                for (var d : errs) {
                    Matcher mat = pat.matcher(d.getMessage(Locale.US));
                    if (mat.find()) missing.add(mat.group(1) + "|" + mat.group(2));
                }
                return missing.isEmpty() ? null : Map.entry(p, missing);
            }));
        }
        List<Map.Entry<Path, List<String>>> targets = new ArrayList<>();
        for (var f : futs) {
            var e = f.get();
            if (e != null) targets.add(e);
        }
        pool.shutdown();

        int modified = 0, zeroErr = 0;
        try (ZipFile zf = new ZipFile(PASS3_JAR.toFile())) {
            for (var entry : targets) {
                Path p = entry.getKey();
                String internal = internalOf(p);
                List<BridgeTarget> bridges = readBridgeMethods(zf, internal);
                if (bridges.isEmpty()) continue;

                String orig = Files.readString(p, StandardCharsets.UTF_8);
                int beforeErrs = compileMem(p, orig).size();
                int lastBrace = orig.lastIndexOf('}');
                if (lastBrace < 0) continue;

                Set<String> emittedSigs = new HashSet<>();
                StringBuilder gen = new StringBuilder();
                for (String req : entry.getValue()) {
                    String[] parts = req.split("\\|", -1);
                    String reqName = parts[0];
                    List<String> reqParams = parts[1].isBlank() ? List.of() : splitTopLevel(parts[1], ',');

                    BridgeTarget match = null;
                    for (BridgeTarget bt : bridges) {
                        if (!bt.bridgeName.equals(reqName)) continue;
                        if (parseParamTypes(bt.bridgeDesc).size() == reqParams.size()) {
                            match = bt;
                            break;
                        }
                    }
                    if (match == null) continue;
                    String sigKey = reqName + "(" + String.join(",", reqParams) + ")";
                    if (!emittedSigs.add(sigKey)) continue;

                    List<String> targetParams = parseParamTypes(match.targetDesc);
                    String retType = parseReturnType(match.targetDesc);

                    gen.append("\n   @Override\n   public ").append(retType).append(" ").append(reqName).append("(");
                    for (int k = 0; k < reqParams.size(); k++) {
                        if (k > 0) gen.append(", ");
                        gen.append(reqParams.get(k)).append(" _p").append(k);
                    }
                    gen.append(")");
                    if (!match.exceptions.isEmpty()) gen.append(" throws ").append(String.join(", ", match.exceptions));
                    gen.append(" {\n      ");
                    if (!"void".equals(retType)) gen.append("return ");
                    gen.append("this.").append(match.targetName).append("(");
                    for (int k = 0; k < targetParams.size() && k < reqParams.size(); k++) {
                        if (k > 0) gen.append(", ");
                        String tp = targetParams.get(k), rp = reqParams.get(k);
                        if (!tp.equals(rp) && !"java.lang.Object".equals(tp)) gen.append("(").append(tp).append(")");
                        gen.append("_p").append(k);
                    }
                    gen.append(");\n   }\n");
                }
                if (gen.isEmpty()) continue;

                String cand = orig.substring(0, lastBrace) + gen + orig.substring(lastBrace);
                int afterErrs = compileMem(p, cand).size();
                if (afterErrs < beforeErrs) {
                    Files.writeString(p, cand, StandardCharsets.UTF_8);
                    modified++;
                    if (afterErrs == 0) zeroErr++;
                }
            }
        }
        System.out.printf("[fix-bridges] targets=%d, modified=%d, zeroErrorNow=%d%n", targets.size(), modified, zeroErr);
    }

    // ==================== 5. FIX FIELDS ====================

    static void cmdFixFields() throws Exception {
        List<Path> targetsList = collectRiseCoreJava();
        Pattern pat = Pattern.compile("cannot find symbol\\s+symbol:\\s+variable\\s+([A-Za-z0-9_$]+)(?:\\s+location:)?");
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<Map.Entry<Path, Set<String>>>> futs = new ArrayList<>();
        for (Path p : targetsList) {
            futs.add(pool.submit(() -> {
                String code = Files.readString(p, StandardCharsets.UTF_8);
                var errs = compileMem(p, code);
                Set<String> vars = new LinkedHashSet<>();
                String simple = p.getFileName().toString();
                simple = simple.substring(0, simple.length() - 5);
                for (var d : errs) {
                    String m = d.getMessage(Locale.US);
                    if (m.contains("cannot find symbol") && (!m.contains("location:") || m.contains("." + simple) || m.endsWith("class " + simple))) {
                        Matcher mat = pat.matcher(m);
                        if (mat.find()) vars.add(mat.group(1));
                    }
                }
                return vars.isEmpty() ? null : Map.entry(p, vars);
            }));
        }
        List<Map.Entry<Path, Set<String>>> targets = new ArrayList<>();
        for (var f : futs) {
            var e = f.get();
            if (e != null) targets.add(e);
        }
        pool.shutdown();

        int modified = 0, zeroErr = 0;
        Pattern classOpen = Pattern.compile("(?m)^(?:public |protected |private |abstract |final |static )*\\b(?:class|enum)\\s+[^\\{]+\\{");
        try (ZipFile zf = new ZipFile(PASS3_JAR.toFile())) {
            for (var entry : targets) {
                Path p = entry.getKey();
                ZipEntry ze = zf.getEntry(internalOf(p) + ".class");
                if (ze == null) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(ze).readAllBytes()).accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG);
                Map<String, FieldNode> fieldMap = new LinkedHashMap<>();
                for (FieldNode fn : cn.fields) fieldMap.put(fn.name, fn);

                String orig = Files.readString(p, StandardCharsets.UTF_8);
                int beforeErrs = compileMem(p, orig).size();
                Matcher cm = classOpen.matcher(orig);
                if (!cm.find()) continue;
                int insertPos = cm.end();

                StringBuilder decls = new StringBuilder();
                for (String v : entry.getValue()) {
                    FieldNode fn = fieldMap.get(v);
                    if (fn == null) continue;
                    String jtype = descToJavaType(fn.desc, new int[]{0});
                    boolean isStatic = (fn.access & Opcodes.ACC_STATIC) != 0;
                    decls.append("\n   ").append(isStatic ? "static " : "").append(jtype).append(" ").append(fn.name).append(";");
                }
                if (decls.isEmpty()) continue;

                String cand = orig.substring(0, insertPos) + decls + orig.substring(insertPos);
                int afterErrs = compileMem(p, cand).size();
                if (afterErrs < beforeErrs) {
                    Files.writeString(p, cand, StandardCharsets.UTF_8);
                    modified++;
                    if (afterErrs == 0) zeroErr++;
                }
            }
        }
        System.out.printf("[fix-fields] targets=%d, modified=%d, zeroErrorNow=%d%n", targets.size(), modified, zeroErr);
    }

    // ==================== 6. FIX SWITCHES ====================

    static List<Integer> computeLineStarts(String s) {
        List<Integer> res = new ArrayList<>();
        res.add(0);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '\n') res.add(i + 1);
        }
        return res;
    }

    static int skipString(String s, int quoteIdx) {
        char q = s.charAt(quoteIdx);
        for (int i = quoteIdx + 1; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\') { i++; continue; }
            if (c == q) return i;
        }
        return s.length() - 1;
    }

    static int findMatchingBrace(String s, int openIdx) {
        int depth = 0;
        for (int i = openIdx; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\'') { i = skipString(s, i); continue; }
            if (c == '/' && i + 1 < s.length() && s.charAt(i + 1) == '/') {
                int nl = s.indexOf('\n', i);
                i = nl < 0 ? s.length() - 1 : nl;
                continue;
            }
            if (c == '/' && i + 1 < s.length() && s.charAt(i + 1) == '*') {
                int end = s.indexOf("*/", i + 2);
                i = end < 0 ? s.length() - 1 : end + 1;
                continue;
            }
            if (c == '{') depth++;
            else if (c == '}') {
                depth--;
                if (depth == 0) return i;
            }
        }
        return -1;
    }

    static String fixPatternSwitches(String src, List<Long> lines) {
        List<Integer> lineStarts = computeLineStarts(src);
        List<Long> sorted = new ArrayList<>(new TreeSet<>(lines));
        Collections.reverse(sorted);
        String cur = src;
        for (long ln : sorted) {
            if (ln <= 0 || ln > lineStarts.size()) continue;
            int pos = lineStarts.get((int) ln - 1);
            int openBrace = cur.indexOf('{', pos);
            if (openBrace < 0) continue;
            int closeBrace = findMatchingBrace(cur, openBrace);
            if (closeBrace < 0) continue;
            int lineStartOfClose = cur.lastIndexOf('\n', closeBrace);
            String indent = lineStartOfClose >= 0 ? cur.substring(lineStartOfClose + 1, closeBrace) : "";
            String insert = "\n" + indent + "   default:\n" + indent + "      break;\n" + indent;
            cur = cur.substring(0, closeBrace) + insert + cur.substring(closeBrace);
        }
        return cur;
    }

    static void cmdFixSwitches() throws Exception {
        List<Path> files = collectAllJava();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<Path>> futs = new ArrayList<>();
        for (Path p : files) {
            if (isSkippedJni(p)) continue;
            futs.add(pool.submit(() -> {
                String orig = Files.readString(p, StandardCharsets.UTF_8);
                if (!orig.contains("switch")) return null;
                var errs = compileMem(p, orig);
                List<Long> switchLines = new ArrayList<>();
                for (var d : errs) {
                    if (d.getMessage(Locale.US).contains("the switch statement does not cover all possible input values")) {
                        switchLines.add(d.getLineNumber());
                    }
                }
                if (switchLines.isEmpty()) return null;
                String cand = fixPatternSwitches(orig, switchLines);
                if (!cand.equals(orig) && compileMem(p, cand).size() < errs.size()) {
                    Files.writeString(p, cand, StandardCharsets.UTF_8);
                    return p;
                }
                return null;
            }));
        }
        int fixed = 0;
        for (var f : futs) if (f.get() != null) fixed++;
        pool.shutdown();
        System.out.println("[fix-switches] filesChanged=" + fixed);
    }

    // ==================== 7. FIX RAW GENERICS ====================

    static final Pattern RAW_TYPED_RHS = Pattern.compile(
        "(?m)^(\\s*)(ArrayList|List|LinkedList|Set|HashSet|LinkedHashSet|Map|HashMap|LinkedHashMap|ConcurrentHashMap|Collection|Iterable|Iterator|Stream|Optional|Queue|Deque|ConcurrentLinkedQueue)\\s+([A-Za-z0-9_$]+)\\s*=\\s*(?!(?:new\\s+(?:ArrayList|LinkedList|HashSet|LinkedHashSet|HashMap|LinkedHashMap|ConcurrentHashMap|ConcurrentLinkedQueue)\\s*\\(|null\\b))([^;\\r\\n]+);(\\s*)$"
    );
    static final Pattern RAW_NEW_COL = Pattern.compile(
        "(?m)^(\\s*)(ArrayList|List|LinkedList|Set|HashSet|LinkedHashSet|Collection|Queue|Deque|ConcurrentLinkedQueue)\\s+([A-Za-z0-9_$]+)\\s*=\\s*new\\s+(ArrayList|LinkedList|HashSet|LinkedHashSet|ConcurrentLinkedQueue)\\s*\\(([^)]*)\\)\\s*;(\\s*)$"
    );
    static final Pattern OBJ_TO_TARGET_PAT = Pattern.compile(
        "java\\.lang\\.Object cannot be converted to ([A-Za-z0-9_$.<>\\[\\]]+)"
    );
    static final Pattern FOR_EACH_LINE = Pattern.compile(
        "^(\\s*for\\s*\\(\\s*([A-Za-z0-9_$.<>?\\[\\]]+)\\s+[A-Za-z0-9_$]+\\s*:\\s*)(.+?)(\\s*\\)\\s*\\{?\\s*)$"
    );

    static List<Path> filterFailingRiseFiles(List<Path> files, java.util.function.Predicate<List<Diagnostic<? extends JavaFileObject>>> pred) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<Path>> futs = new ArrayList<>();
        for (Path p : files) {
            futs.add(pool.submit(() -> {
                String code = Files.readString(p, StandardCharsets.UTF_8);
                var errs = compileMem(p, code);
                return (!errs.isEmpty() && pred.test(errs)) ? p : null;
            }));
        }
        List<Path> out = new ArrayList<>();
        for (var f : futs) {
            Path r = f.get();
            if (r != null) out.add(r);
        }
        pool.shutdown();
        return out;
    }

    static List<String> inferElementTypes(String cur, String varName, int declPos, List<Diagnostic<? extends JavaFileObject>> errs) {
        LinkedHashSet<String> cands = new LinkedHashSet<>();
        // 1. Scan varName.add(new Type( or varName.add((Type)
        Matcher am = Pattern.compile("\\b" + Pattern.quote(varName) + "\\.add\\((?:new\\s+([A-Za-z0-9_$.]+)\\s*[<(]|\\(\\s*([A-Za-z0-9_$.]+)\\s*\\))").matcher(cur);
        while (am.find()) {
            String t = am.group(1) != null ? am.group(1) : am.group(2);
            if (t != null && !t.isEmpty()) cands.add(t);
        }
        // 2. Scan nearby `for (Type x : varName)`
        Matcher fm = Pattern.compile("\\bfor\\s*\\(\\s*([A-Za-z0-9_$.<>?]+)\\s+[A-Za-z0-9_$]+\\s*:\\s*(?:this\\.)?" + Pattern.quote(varName) + "\\s*\\)").matcher(cur);
        while (fm.find()) {
            cands.add(fm.group(1));
        }
        // 3. Look backwards up to 1200 chars for enclosing method return type List<T> / ArrayList<T> / Set<T>
        String head = cur.substring(Math.max(0, declPos - 1500), declPos);
        Matcher rm = Pattern.compile("(?:List|ArrayList|Set|Collection|Iterable)<([^>\\r\\n]+)>\\s+[A-Za-z0-9_$]+\\s*\\(").matcher(head);
        String lastRet = null;
        while (rm.find()) lastRet = rm.group(1).trim();
        if (lastRet != null) cands.add(lastRet);
        // 4. Diagnostics mentioning Object cannot be converted to T
        for (var d : errs) {
            Matcher om = OBJ_TO_TARGET_PAT.matcher(d.getMessage(Locale.US));
            if (om.find()) cands.add(om.group(1));
        }
        // 5. Common Rise types as safe last resort
        cands.addAll(List.of("adi", "gj", "p", "EntityLivingBase", "Entity", "EntityPlayer", "String", "abn", "acs", "akm", "akn", "aki<String, String, String>", "Value<?>", "aks<?>", "Object"));
        return new ArrayList<>(cands);
    }

    static void cmdFixRawGenerics() throws Exception {
        List<Path> candidates = filterFailingRiseFiles(collectRiseCoreJava(), errs ->
            errs.stream().anyMatch(d -> {
                String m = d.getMessage(Locale.US);
                return m.contains("java.lang.Object") || m.contains("cannot infer type-variable");
            })
        );
        System.out.println("[fix-raw-generics] Scanning " + candidates.size() + " candidate Rise files...");
        int filesChanged = 0, zeroErr = 0;

        for (Path p : candidates) {
            String orig = Files.readString(p, StandardCharsets.UTF_8);
            String cur = orig;
            for (int round = 0; round < 3; round++) {
                boolean roundMod = false;
                List<Diagnostic<? extends JavaFileObject>> curErrs = compileMem(p, cur);
                if (curErrs.isEmpty()) break;

                // Rule A: typed RHS -> var
                Matcher mA = RAW_TYPED_RHS.matcher(cur);
                List<int[]> spansA = new ArrayList<>();
                while (mA.find()) {
                    spansA.add(new int[]{ mA.start(2), mA.end(2) });
                }
                if (!spansA.isEmpty()) {
                    // Fast batch attempt first
                    StringBuilder batch = new StringBuilder();
                    int prev = 0;
                    for (int[] sp : spansA) {
                        batch.append(cur, prev, sp[0]).append("var");
                        prev = sp[1];
                    }
                    batch.append(cur, prev, cur.length());
                    var batchErrs = compileMem(p, batch.toString());
                    if (batchErrs.size() < curErrs.size()) {
                        cur = batch.toString();
                        curErrs = batchErrs;
                        roundMod = true;
                    } else {
                        // Try individually from bottom to top
                        for (int idx = spansA.size() - 1; idx >= 0; idx--) {
                            int[] sp = spansA.get(idx);
                            String cand = cur.substring(0, sp[0]) + "var" + cur.substring(sp[1]);
                            var after = compileMem(p, cand);
                            if (after.size() < curErrs.size()) {
                                cur = cand;
                                curErrs = after;
                                roundMod = true;
                            }
                        }
                    }
                }
                if (curErrs.isEmpty()) break;

                // Rule B: raw new ColType() -> ColType<T> var = new Impl<>(...)
                boolean matchedB = true;
                while (matchedB && !curErrs.isEmpty()) {
                    matchedB = false;
                    Matcher mB = RAW_NEW_COL.matcher(cur);
                    while (mB.find()) {
                        String indent = mB.group(1), colType = mB.group(2), varName = mB.group(3);
                        String implType = mB.group(4), ctorArgs = mB.group(5), tail = mB.group(6);
                        // Skip if already parameterized later? No, regex doesn't match `<`
                        List<String> cands = inferElementTypes(cur, varName, mB.start(), curErrs);
                        String bestCand = null;
                        int bestErrs = curErrs.size();
                        for (String t : cands) {
                            String repl = indent + colType + "<" + t + "> " + varName + " = new " + implType + "<>(" + ctorArgs + ");" + tail;
                            String cand = cur.substring(0, mB.start()) + repl + cur.substring(mB.end());
                            var after = compileMem(p, cand);
                            if (after.size() < bestErrs) {
                                bestErrs = after.size();
                                bestCand = cand;
                                if (bestErrs == 0) break;
                            }
                        }
                        if (bestCand != null) {
                            cur = bestCand;
                            curErrs = compileMem(p, cur);
                            roundMod = true;
                            matchedB = true;
                            break;
                        }
                    }
                }
                if (curErrs.isEmpty()) break;

                // Rule C: for (T x : rawExpr) -> for (T x : (Iterable<T>)(Object)(rawExpr))
                String[] lines = cur.split("\\r?\\n", -1);
                boolean ruleCMod = false;
                for (var d : curErrs) {
                    Matcher om = OBJ_TO_TARGET_PAT.matcher(d.getMessage(Locale.US));
                    if (!om.find()) continue;
                    int ln = (int) d.getLineNumber() - 1;
                    if (ln < 0 || ln >= lines.length) continue;
                    Matcher fm = FOR_EACH_LINE.matcher(lines[ln]);
                    if (fm.matches() && !fm.group(3).contains("(Iterable<")) {
                        String oldLine = lines[ln];
                        lines[ln] = fm.group(1) + "(Iterable<" + fm.group(2) + ">)(Object)(" + fm.group(3) + ")" + fm.group(4);
                        String cand = String.join("\n", lines);
                        if (compileMem(p, cand).size() < curErrs.size()) {
                            cur = cand;
                            curErrs = compileMem(p, cur);
                            roundMod = true;
                            ruleCMod = true;
                            break;
                        } else {
                            lines[ln] = oldLine;
                        }
                    }
                }
                if (!roundMod && !ruleCMod) break;
            }
            if (!cur.equals(orig)) {
                Files.writeString(p, cur, StandardCharsets.UTF_8);
                filesChanged++;
                if (compileMem(p, cur).isEmpty()) zeroErr++;
            }
        }
        System.out.printf("[fix-raw-generics] Done: filesChanged=%d, zeroErrorNow=%d%n", filesChanged, zeroErr);
    }

    // ==================== 8. FIX SNEAKY THROWS ====================

    static final Pattern UNREPORTED_PAT = Pattern.compile("unreported exception ([A-Za-z0-9_$.]+); must be caught or declared to be thrown");
    static final Pattern NEVER_THROWN_PAT = Pattern.compile("exception ([A-Za-z0-9_$.]+) is never thrown in body of corresponding try statement");
    static final String SNEAKY_HELPER =
        "\n   @SuppressWarnings(\"unchecked\")\n" +
        "   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {\n" +
        "      throw (T)var0;\n" +
        "   }\n";

    static int findMatchingBraceSimple(String s, int openIdx) {
        return findMatchingBrace(s, openIdx);
    }

    static String prevWord(String s, int beforePos) {
        int i = beforePos - 1;
        while (i >= 0 && Character.isWhitespace(s.charAt(i))) i--;
        int end = i + 1;
        while (i >= 0 && (Character.isJavaIdentifierPart(s.charAt(i)) || s.charAt(i) == '.')) i--;
        return s.substring(i + 1, end);
    }

    static boolean isEnclosingExecutableBrace(String s, int openBraceIdx) {
        int j = openBraceIdx - 1;
        while (j >= 0 && Character.isWhitespace(s.charAt(j))) j--;
        if (j < 0) return false;
        // Lambda `-> {`
        if (j >= 1 && s.charAt(j) == '>' && s.charAt(j - 1) == '-') return true;
        // static {
        if ("static".equals(prevWord(s, j + 1))) return true;
        // Method / ctor `) [throws ...] {` (check not if/for/while/catch/switch/synchronized/new)
        if (s.charAt(j) == ')' || prevWord(s, j + 1).length() > 0) {
            // Walk back across `throws X, Y` or directly from `)`
            int paren = j;
            if (s.charAt(paren) != ')') {
                int k = paren;
                while (k >= 0 && s.charAt(k) != ')' && s.charAt(k) != '{' && s.charAt(k) != ';') k--;
                if (k < 0 || s.charAt(k) != ')') return false;
                String between = s.substring(k + 1, openBraceIdx);
                if (!between.contains("throws")) return false;
                paren = k;
            }
            // Find matching '(' backwards
            int depth = 1, k = paren - 1;
            while (k >= 0 && depth > 0) {
                char c = s.charAt(k--);
                if (c == ')') depth++;
                else if (c == '(') depth--;
            }
            if (depth != 0) return false;
            String kw = prevWord(s, k + 1);
            if (kw.isEmpty()) return false;
            if (Set.of("if", "for", "while", "catch", "switch", "synchronized").contains(kw)) return false;
            // Reject anonymous class `new Foo(...) {`
            int kwStart = k + 1;
            while (kwStart > 0 && Character.isWhitespace(s.charAt(kwStart - 1))) kwStart--;
            kwStart -= kw.length();
            if ("new".equals(prevWord(s, Math.max(0, kwStart)))) return false;
            return true;
        }
        return false;
    }

    static int findEnclosingExecutableBrace(String s, int targetOffset) {
        Deque<Integer> stack = new ArrayDeque<>();
        int len = s.length();
        for (int i = 0; i < targetOffset && i < len; i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\'') { i = skipString(s, i); continue; }
            if (c == '/' && i + 1 < len && s.charAt(i + 1) == '/') {
                int nl = s.indexOf('\n', i);
                i = nl < 0 ? len : nl;
                continue;
            }
            if (c == '/' && i + 1 < len && s.charAt(i + 1) == '*') {
                int end = s.indexOf("*/", i + 2);
                i = end < 0 ? len : end + 1;
                continue;
            }
            if (c == '{') stack.push(i);
            else if (c == '}' && !stack.isEmpty()) stack.pop();
        }
        for (int openIdx : stack) {
            if (isEnclosingExecutableBrace(s, openIdx)) return openIdx;
        }
        return -1;
    }

    static void cmdFixSneakyThrows() throws Exception {
        List<Path> candidates = filterFailingRiseFiles(collectRiseCoreJava(), errs ->
            errs.stream().anyMatch(d -> {
                String m = d.getMessage(Locale.US);
                return m.contains("unreported exception") || m.contains("is never thrown in body of corresponding try statement");
            })
        );
        System.out.println("[fix-sneaky-throws] Scanning " + candidates.size() + " candidate Rise files...");
        int filesChanged = 0, zeroErr = 0;

        for (Path p : candidates) {
            String orig = Files.readString(p, StandardCharsets.UTF_8);
            String cur = orig;

            for (int iter = 0; iter < 15; iter++) {
                var errs = compileMem(p, cur);
                if (errs.isEmpty()) break;
                boolean progressed = false;

                // Rule A: never thrown in try -> catch (Exception / Throwable)
                for (var d : errs) {
                    Matcher nm = NEVER_THROWN_PAT.matcher(d.getMessage(Locale.US));
                    if (!nm.find()) continue;
                    String exFqn = nm.group(1);
                    String exSimple = exFqn.contains(".") ? exFqn.substring(exFqn.lastIndexOf('.') + 1) : exFqn;
                    String[] lines = cur.split("\\r?\\n", -1);
                    int ln = (int) d.getLineNumber() - 1;
                    if (ln >= 0 && ln < lines.length) {
                        for (String rep : List.of("Exception", "Throwable")) {
                            String candLine = lines[ln].replaceAll(
                                "\\bcatch\\s*\\(\\s*(?:" + Pattern.quote(exFqn) + "|" + Pattern.quote(exSimple) + ")\\s+",
                                "catch (" + rep + " "
                            );
                            if (!candLine.equals(lines[ln])) {
                                String oldLine = lines[ln];
                                lines[ln] = candLine;
                                String cand = String.join("\n", lines);
                                if (compileMem(p, cand).size() < errs.size()) {
                                    cur = cand;
                                    progressed = true;
                                    break;
                                }
                                lines[ln] = oldLine;
                            }
                        }
                    }
                    if (progressed) break;
                }
                if (progressed) continue;

                // Rule B: unreported exception -> wrap enclosing executable block in try { ... } catch (Throwable _st) { throw _sneakyThrow(_st); }
                for (var d : errs) {
                    if (!UNREPORTED_PAT.matcher(d.getMessage(Locale.US)).find()) continue;
                    int ln = (int) d.getLineNumber();
                    List<Integer> lineStarts = computeLineStarts(cur);
                    if (ln <= 0 || ln > lineStarts.size()) continue;
                    int off = lineStarts.get(ln - 1);
                    int openBrace = findEnclosingExecutableBrace(cur, off);
                    if (openBrace < 0) continue;
                    int closeBrace = findMatchingBraceSimple(cur, openBrace);
                    if (closeBrace < 0) continue;

                    // Skip past super(...); or this(...); if present at start of constructor body
                    int bodyStart = openBrace + 1;
                    String inner = cur.substring(bodyStart, closeBrace);
                    Matcher sup = Pattern.compile("^\\s*(?:super|this)\\s*\\([^;]*\\)\\s*;").matcher(inner);
                    if (sup.find()) bodyStart += sup.end();

                    String wrapped = cur.substring(0, bodyStart)
                        + "\n      try {" + cur.substring(bodyStart, closeBrace)
                        + "\n      } catch (Throwable _st) {\n         throw _sneakyThrow(_st);\n      }\n   "
                        + cur.substring(closeBrace);
                    if (!wrapped.contains("_sneakyThrow(Throwable")) {
                        int lastBrace = wrapped.lastIndexOf('}');
                        if (lastBrace > 0) {
                            wrapped = wrapped.substring(0, lastBrace) + SNEAKY_HELPER + wrapped.substring(lastBrace);
                        }
                    }
                    if (compileMem(p, wrapped).size() < errs.size()) {
                        cur = wrapped;
                        progressed = true;
                        break;
                    }
                }
                if (!progressed) break;
            }

            if (!cur.equals(orig)) {
                Files.writeString(p, cur, StandardCharsets.UTF_8);
                filesChanged++;
                if (compileMem(p, cur).isEmpty()) zeroErr++;
            }
        }
        System.out.printf("[fix-sneaky-throws] Done: filesChanged=%d, zeroErrorNow=%d%n", filesChanged, zeroErr);
    }

    public static void main(String[] args) throws Exception {
        String cmd = args.length == 0 ? "all" : args[0];
        switch (cmd) {
            case "fix-byte-loops" -> cmdFixByteLoops();
            case "fix-resugar-and-misc" -> cmdFixResugarAndMisc();
            case "fix-nest-access" -> cmdFixNestAccess();
            case "fix-bridges" -> cmdFixBridges();
            case "fix-fields" -> cmdFixFields();
            case "fix-switches" -> cmdFixSwitches();
            case "fix-raw-generics" -> cmdFixRawGenerics();
            case "fix-sneaky-throws" -> cmdFixSneakyThrows();
            case "all" -> {
                cmdFixByteLoops();
                cmdFixResugarAndMisc();
                cmdFixNestAccess();
                cmdFixBridges();
                cmdFixFields();
                cmdFixSwitches();
                cmdFixRawGenerics();
                cmdFixSneakyThrows();
            }
            default -> {
                System.err.println("Unknown command: " + cmd);
                System.exit(1);
            }
        }
    }
}
