import javax.tools.*;
import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.*;
import java.util.zip.*;

/**
 * Pure-Java 21+ build, single-class patch, and isolated launch tool for RiseSrc-Clean.
 *
 * Subcommands:
 *   setup                         Generate compile-only support-compile.jar and stubs
 *   refresh-exclude               Minimize exclude.txt and verify clean full compilation
 *   build [--rise-only]           Compile sources, restore NestHost/NestMembers, build dist/Rise-1.8.9-built.jar
 *   patch <file1.java> [...]      Compile only specified .java files and overlay into dist/Rise-1.8.9-built.jar
 *   run [--timeout <sec>]         Launch dist/Rise-1.8.9-built.jar in isolated D:\Download\RiseTestGame
 */
public class RiseCleanBuild {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path SRC = ROOT.resolve("src/main/java");
    static final Path LIBS = ROOT.resolve("libs");
    static final Path COMPILE_ENV = LIBS.resolve("compile-env");
    static final Path STUB_SRC = COMPILE_ENV.resolve("stub-src");
    static final Path STUB_CLS = COMPILE_ENV.resolve("stub-classes");
    static final Path SUPPORT_COMPILE = COMPILE_ENV.resolve("support-compile.jar");
    static final Path ORIG_CLIENT = ROOT.resolve("work/client-pass3-remapped.jar");
    static final Path SUPPORT_JAR = ROOT.resolve("work/support-pass3.jar");
    static final Path LIBS_JAR = LIBS.resolve("libraries-1.0.jar");
    static final Path RISE_BOOT_JAR = LIBS.resolve("Rise-1.8.9.jar");
    static final Path OUT = ROOT.resolve("out");
    static final Path PATCH_OUT = ROOT.resolve("patch_out");
    static final Path DIST = ROOT.resolve("dist");
    static final Path BUILT_JAR = DIST.resolve("Rise-1.8.9-built.jar");
    static final Path EXCLUDE_TXT = ROOT.resolve("exclude.txt");
    static final Path EXCLUDE_RUNTIME_TXT = ROOT.resolve("exclude-runtime.txt");

    static final Path JDK_DIR = findJdk();
    static final Path JAVAC_EXE = JDK_DIR.resolve("bin/javac.exe");
    static final Path RUNTIME_DIR = Paths.get("D:/Download/RiseData/.runtime/7d2a534a2415d477fadd/runtime");
    static final Path RUNTIME_JAVA = RUNTIME_DIR.resolve("java/bin/java.exe");
    static final Path TEST_GAME_DIR = Paths.get("D:/Download/RiseTestGame");
    static final Path ASSETS_DIR = Paths.get("D:/Download/RiseData/game/assets");

    static Path findJdk() {
        List<String> cands = new ArrayList<>();
        String env = System.getenv("JAVA_HOME");
        if (env != null && !env.isBlank()) cands.add(env);
        cands.add(System.getProperty("java.home"));
        cands.add("C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22");
        cands.add("C:\\Program Files\\BellSoft\\LibericaJDK-21");
        cands.add("C:\\Program Files\\Eclipse Adoptium\\jdk-21");
        for (String c : cands) {
            if (c == null || c.isBlank()) continue;
            Path p = Paths.get(c);
            if (Files.isRegularFile(p.resolve("bin/javac.exe"))) return p;
        }
        throw new IllegalStateException("JDK 21+ with javac.exe not found");
    }

    static String compileClasspath() {
        return String.join(";",
            STUB_CLS.toString(),
            LIBS_JAR.toString(),
            SUPPORT_COMPILE.toString(),
            RISE_BOOT_JAR.toString()
        );
    }

    static void ensureSetup() throws Exception {
        if (!Files.isRegularFile(SUPPORT_COMPILE)
            || !Files.isRegularFile(STUB_CLS.resolve("lombok/Generated.class"))
            || !Files.isRegularFile(STUB_CLS.resolve("hackclient/rise/Category.class"))) {
            cmdSetup();
        }
    }

    // ==================== SETUP ====================

    static void cmdSetup() throws Exception {
        System.out.println("[setup] Generating compile-only environment in " + COMPILE_ENV);
        Files.createDirectories(STUB_SRC.resolve("lombok"));
        Files.createDirectories(STUB_SRC.resolve("hackclient/rise"));
        Files.createDirectories(STUB_CLS);

        NestMap origNests = readOrigNests();
        Set<String> nestClasses = new HashSet<>(origNests.nestHost.keySet());
        nestClasses.addAll(origNests.nestMembers.keySet());

        int[] stats = new int[5];
        try (ZipFile zf = new ZipFile(SUPPORT_JAR.toFile());
             ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(SUPPORT_COMPILE)))) {
            zos.setLevel(0); // STORE for fast javac reading
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                ZipEntry ne = new ZipEntry(e.getName());
                zos.putNextEntry(ne);
                byte[] b = zf.getInputStream(e).readAllBytes();
                if (e.getName().endsWith(".class")) {
                    String internal = e.getName().substring(0, e.getName().length() - 6);
                    b = stripSynthAndBridge(b, stats, nestClasses.contains(internal));
                }
                zos.write(b);
                zos.closeEntry();
            }
        }
        System.out.printf("[setup] support-compile.jar created (stripped synthetic/bridge: classes=%d, fields=%d, methods=%d, bridges=%d, nestPriv=%d)%n",
            stats[0], stats[1], stats[2], stats[3], stats[4]);

        Path genJava = STUB_SRC.resolve("lombok/Generated.java");
        Files.writeString(genJava, """
            package lombok;
            import java.lang.annotation.*;
            @Retention(RetentionPolicy.CLASS)
            @Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
            public @interface Generated {}
            """, StandardCharsets.UTF_8);

        Path catJava = STUB_SRC.resolve("hackclient/rise/Category.java");
        Files.writeString(catJava, """
            package hackclient.rise;
            public enum Category {
                lf, lg, lh, li, lj, lk, ll, lm, ln, lo,
                SEARCH, COMBAT, MOVEMENT, PLAYER, RENDER, EXPLOIT, GHOST, SCRIPT, THEMES, LANGUAGE;
                public ach lt;
                public String ec() { return null; }
                public agm ed() { return null; }
                public ach ee() { return null; }
                public String getName() { return null; }
                public int ef() { return 0; }
            }
            """, StandardCharsets.UTF_8);

        deleteTree(STUB_CLS);
        Files.createDirectories(STUB_CLS);

        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        if (jc == null) throw new IllegalStateException("System JavaCompiler unavailable; run with JDK java.exe");
        String cp = LIBS_JAR + ";" + SUPPORT_COMPILE;
        try (StandardJavaFileManager fm = jc.getStandardFileManager(null, Locale.US, StandardCharsets.UTF_8)) {
            boolean ok = jc.getTask(null, fm, null,
                List.of("--release", "21", "-encoding", "UTF-8", "-proc:none", "-cp", cp, "-d", STUB_CLS.toString()),
                null, fm.getJavaFileObjects(genJava.toFile(), catJava.toFile())).call();
            if (!ok) throw new RuntimeException("Failed to compile stubs");
        }
        System.out.println("[setup] Compiled stubs into " + STUB_CLS);
    }

    static byte[] stripSynthAndBridge(byte[] data, int[] stats, boolean isNest) throws IOException {
        if (data.length < 10) return data;
        byte[] out = data.clone();
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        DataInputStream in = new DataInputStream(bais);
        if (in.readInt() != 0xCAFEBABE) return data;
        in.skipBytes(4);
        int cpCount = in.readUnsignedShort();
        for (int i = 1; i < cpCount; i++) {
            int tag = in.readUnsignedByte();
            switch (tag) {
                case 1 -> in.skipBytes(in.readUnsignedShort());
                case 3, 4, 9, 10, 11, 12, 17, 18 -> in.skipBytes(4);
                case 5, 6 -> { in.skipBytes(8); i++; }
                case 7, 8, 16, 19, 20 -> in.skipBytes(2);
                case 15 -> in.skipBytes(3);
                default -> { return data; }
            }
        }
        int clsPos = data.length - bais.available();
        int clsFl = in.readUnsignedShort();
        if ((clsFl & 0x1000) != 0) {
            stats[0]++;
            int nf = clsFl & ~0x1000;
            out[clsPos] = (byte)(nf >> 8);
            out[clsPos + 1] = (byte)(nf & 0xFF);
        }
        in.skipBytes(4); // this, super
        in.skipBytes(in.readUnsignedShort() * 2);
        int fields = in.readUnsignedShort();
        for (int i = 0; i < fields; i++) {
            int pos = data.length - bais.available();
            int fl = in.readUnsignedShort();
            int mask = isNest ? 0x1002 : 0x1000;
            if ((fl & mask) != 0) {
                if ((fl & 0x1000) != 0) stats[1]++;
                if (isNest && (fl & 0x0002) != 0) stats[4]++;
                int nf = fl & ~mask;
                out[pos] = (byte)(nf >> 8);
                out[pos + 1] = (byte)(nf & 0xFF);
            }
            in.skipBytes(4);
            int ac = in.readUnsignedShort();
            for (int j = 0; j < ac; j++) {
                in.skipBytes(2);
                in.skipBytes(in.readInt());
            }
        }
        int methods = in.readUnsignedShort();
        for (int i = 0; i < methods; i++) {
            int pos = data.length - bais.available();
            int fl = in.readUnsignedShort();
            int mask = isNest ? 0x1042 : 0x1040;
            if ((fl & mask) != 0) {
                if ((fl & 0x0040) != 0) stats[3]++;
                if ((fl & 0x1040) != 0) stats[2]++;
                if (isNest && (fl & 0x0002) != 0) stats[4]++;
                int nf = fl & ~mask;
                out[pos] = (byte)(nf >> 8);
                out[pos + 1] = (byte)(nf & 0xFF);
            }
            in.skipBytes(4);
            int ac = in.readUnsignedShort();
            for (int j = 0; j < ac; j++) {
                in.skipBytes(2);
                in.skipBytes(in.readInt());
            }
        }
        return out;
    }

    // ==================== REFRESH EXCLUDE ====================

    static class MemFO extends SimpleJavaFileObject {
        MemFO(String name, Kind kind) { super(URI.create("mem:///" + name.replace('.', '/') + kind.extension), kind); }
        @Override public OutputStream openOutputStream() { return OutputStream.nullOutputStream(); }
    }

    static class DiscardFM extends ForwardingJavaFileManager<StandardJavaFileManager> {
        DiscardFM(StandardJavaFileManager fm) { super(fm); }
        @Override public JavaFileObject getJavaFileForOutput(Location l, String c, JavaFileObject.Kind k, FileObject s) {
            return new MemFO(c, k);
        }
    }

    static void cmdRefreshExclude() throws Exception {
        ensureSetup();
        Set<String> runtimeExcl = new HashSet<>(readExcludeList(EXCLUDE_RUNTIME_TXT));
        List<Path> allSources = collectSources(false, runtimeExcl);
        System.out.println("[refresh-exclude] Testing all " + allSources.size() + " source files individually across 8 threads...");

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        String cp = compileClasspath();
        List<String> opts = List.of("--release", "21", "-encoding", "UTF-8", "-proc:none", "-nowarn", "-Xmaxerrs", "5", "-cp", cp);
        int threads = Math.min(8, Runtime.getRuntime().availableProcessors());
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        ThreadLocal<StandardJavaFileManager> tlSfm = ThreadLocal.withInitial(() -> compiler.getStandardFileManager(null, Locale.US, StandardCharsets.UTF_8));
        ThreadLocal<DiscardFM> tlFm = ThreadLocal.withInitial(() -> new DiscardFM(tlSfm.get()));

        List<Future<Map.Entry<String, Boolean>>> futs = new ArrayList<>();
        for (Path p : allSources) {
            String rel = ROOT.relativize(p).toString().replace("\\", "/");
            futs.add(pool.submit(() -> {
                if (!Files.isRegularFile(p)) return Map.entry(rel, false);
                Boolean ok = compiler.getTask(Writer.nullWriter(), tlFm.get(), d -> {}, opts, null,
                    tlSfm.get().getJavaFileObjects(p.toFile())).call();
                return Map.entry(rel, Boolean.TRUE.equals(ok));
            }));
        }
        Set<String> excluded = new TreeSet<>();
        excluded.add("src/main/java/hackclient/rise/Category.java");
        int passedStandalone = 0;
        for (var f : futs) {
            var e = f.get();
            if ("src/main/java/hackclient/rise/Category.java".equals(e.getKey())) continue;
            if (Boolean.TRUE.equals(e.getValue())) passedStandalone++;
            else excluded.add(e.getKey());
        }
        pool.shutdown();
        System.out.println("[refresh-exclude] Standalone passed=" + passedStandalone + ", standalone failed=" + excluded.size());

        // Also run iterative batch javac pass to catch any cascade/cross-source issues
        Pattern errPat = Pattern.compile("^(.*?\\.java):\\d+: error:");
        boolean converged = false;
        for (int it = 1; it <= 60; it++) {
            Set<String> combined = new HashSet<>(excluded);
            combined.addAll(runtimeExcl);
            List<Path> sources = collectSources(false, combined);
            Path argfile = ROOT.resolve("sources-build.txt");
            writeArgfile(argfile, sources);
            deleteTree(OUT);
            Files.createDirectories(OUT);

            ProcessBuilder pb = new ProcessBuilder(
                JAVAC_EXE.toString(), "-J-Xmx6g", "-J-Duser.language=en", "-J-Duser.country=US",
                "-encoding", "UTF-8", "-nowarn", "-proc:none", "--release", "21",
                "-Xmaxerrs", "100000", "-XDshould-stop.ifError=TRANSTYPES",
                "-d", OUT.toString(), "-cp", cp, "@" + argfile);
            pb.redirectErrorStream(true);
            Process proc = pb.start();
            String output = new String(proc.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            int rc = proc.waitFor();
            if (rc == 0) {
                System.out.println("[refresh-exclude] Full-tree javac OK at iteration " + it + " (sources=" + sources.size() + ", excluded=" + excluded.size() + ")");
                converged = true;
                break;
            }
            Set<String> newFails = new TreeSet<>();
            for (String line : output.split("\\R")) {
                Matcher m = errPat.matcher(line);
                if (m.find()) {
                    String raw = m.group(1).replace("\\", "/");
                    int idx = raw.indexOf("src/main/java/");
                    if (idx >= 0) {
                        String rel = raw.substring(idx);
                        if (!excluded.contains(rel)) newFails.add(rel);
                    }
                }
            }
            System.out.println("[refresh-exclude] Iteration " + it + " rc=" + rc + " new cascade files=" + newFails.size());
            if (newFails.isEmpty()) {
                System.err.println(output);
                throw new RuntimeException("Full-tree javac failed with no parseable file paths");
            }
            excluded.addAll(newFails);
        }
        if (!converged) {
            throw new RuntimeException("refresh-exclude did not converge within 60 iterations (excluded=" + excluded.size() + ")");
        }

        Files.writeString(EXCLUDE_TXT, String.join("\n", excluded) + "\n", StandardCharsets.UTF_8);
        System.out.println("[refresh-exclude] Wrote " + excluded.size() + " entries to " + EXCLUDE_TXT);
    }

    // ==================== BUILD & PATCH ====================

    static void cmdBuild(boolean riseOnly) throws Exception {
        ensureSetup();
        Set<String> excluded = new HashSet<>(readExcludeList(EXCLUDE_TXT));
        Set<String> runtimeExcl = new HashSet<>(readExcludeList(EXCLUDE_RUNTIME_TXT));
        excluded.addAll(runtimeExcl);

        List<Path> sources = collectSources(riseOnly, excluded);
        System.out.println("[build] mode=" + (riseOnly ? "rise-only" : "full") + ", sources=" + sources.size() + ", excluded=" + excluded.size());

        Path argfile = ROOT.resolve("sources-build.txt");
        writeArgfile(argfile, sources);

        deleteTree(OUT);
        Files.createDirectories(OUT);

        ProcessBuilder pb = new ProcessBuilder(
            JAVAC_EXE.toString(), "-J-Xmx6g", "-J-Duser.language=en", "-J-Duser.country=US",
            "-encoding", "UTF-8", "-nowarn", "-proc:none", "--release", "21",
            "-d", OUT.toString(), "-cp", compileClasspath(), "@" + argfile);
        pb.inheritIO();
        int rc = pb.start().waitFor();
        if (rc != 0) {
            throw new RuntimeException("javac failed with exit code " + rc);
        }
        System.out.println("[build] javac succeeded (exit code 0)");

        PostStats ps = postProcessClasses(OUT, excluded);
        applyModHooks(OUT);
        mergeIntoJar(ORIG_CLIENT, BUILT_JAR, OUT);
        System.out.printf("[build] Done -> %s (overlaid=%d classes, NestHost restored=%d, NestMembers restored=%d, skippedNestConflict=%d, skippedInnerCollision=%d, skippedMissingAbi=%d, skippedOverloadMismatch=%d, skippedAiTrade=%d)%n",
            BUILT_JAR, ps.finalCount, ps.nestHostRestored, ps.nestMembersRestored, ps.skippedNestConflict, ps.skippedInnerCollision, ps.skippedMissingAbi, ps.skippedOverloadMismatch, ps.skippedAiTrade);
    }

    static void cmdPatch(List<String> fileArgs) throws Exception {
        ensureSetup();
        if (fileArgs.isEmpty()) throw new IllegalArgumentException("patch requires at least one .java file path");
        List<Path> targets = new ArrayList<>();
        for (String a : fileArgs) {
            Path p = Paths.get(a);
            if (!p.isAbsolute()) p = ROOT.resolve(a);
            p = p.normalize();
            if (!Files.isRegularFile(p)) throw new FileNotFoundException("Not found: " + p);
            targets.add(p);
        }

        deleteTree(PATCH_OUT);
        Files.createDirectories(PATCH_OUT);

        List<String> cmd = new ArrayList<>();
        cmd.add(JAVAC_EXE.toString());
        cmd.addAll(List.of("-J-Duser.language=en", "-J-Duser.country=US", "--release", "21",
            "-encoding", "UTF-8", "-proc:none", "-nowarn", "-cp", compileClasspath(), "-d", PATCH_OUT.toString()));
        for (Path t : targets) cmd.add(t.toString());

        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.inheritIO();
        int rc = pb.start().waitFor();
        if (rc != 0) {
            throw new RuntimeException("patch javac failed with exit code " + rc);
        }
        System.out.println("[patch] javac succeeded (exit code 0) for " + targets.size() + " file(s)");

        Set<String> excluded = new HashSet<>(readExcludeList(EXCLUDE_TXT));
        excluded.addAll(readExcludeList(EXCLUDE_RUNTIME_TXT));
        for (Path t : targets) {
            excluded.remove(ROOT.relativize(t).toString().replace('\\', '/'));
        }
        PostStats ps = postProcessClasses(PATCH_OUT, excluded);
        Path base = Files.isRegularFile(BUILT_JAR) ? BUILT_JAR : ORIG_CLIENT;
        mergeIntoJar(base, BUILT_JAR, PATCH_OUT);
        System.out.printf("[patch] Overlaid %d class(es) into %s (NestHost=%d, NestMembers=%d, skippedConflict=%d, skippedInnerCollision=%d, skippedMissingAbi=%d, skippedOverloadMismatch=%d, skippedAiTrade=%d)%n",
            ps.finalCount, BUILT_JAR, ps.nestHostRestored, ps.nestMembersRestored, ps.skippedNestConflict, ps.skippedInnerCollision, ps.skippedMissingAbi, ps.skippedOverloadMismatch, ps.skippedAiTrade);
    }

    static void applyModHooks(Path classDir) throws Exception {
        Path patcher = ROOT.resolve("tools/ModHooksPatcher.java");
        if (!Files.isRegularFile(patcher)) {
            return;
        }
        Path javaExe = JDK_DIR.resolve("bin/java.exe");
        String asmCp = String.join(";",
            ROOT.resolve("tools/asm.jar").toString(),
            ROOT.resolve("tools/asm-commons.jar").toString(),
            LIBS_JAR.toString()
        );
        ProcessBuilder pb = new ProcessBuilder(
            javaExe.toString(), "-cp", asmCp, patcher.toString(),
            ORIG_CLIENT.toString(), classDir.toString()
        );
        pb.inheritIO();
        int rc = pb.start().waitFor();
        if (rc != 0) {
            throw new RuntimeException("ModHooksPatcher failed with exit code " + rc);
        }
    }

    // ==================== NESTMATE & AITRADE POST-PROCESSING ====================

    static class NestMap {
        final Map<String, String> nestHost = new HashMap<>();
        final Map<String, List<String>> nestMembers = new HashMap<>();
    }

    static class PostStats {
        int finalCount;
        int nestHostRestored;
        int nestMembersRestored;
        int skippedNestConflict;
        int skippedInnerCollision;
        int skippedMissingAbi;
        int skippedOverloadMismatch;
        int skippedAiTrade;
    }

    static NestMap readOrigNests() throws Exception {
        NestMap nm = new NestMap();
        try (ZipFile zf = new ZipFile(ORIG_CLIENT.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                String internal = e.getName().substring(0, e.getName().length() - 6);
                byte[] bytes = zf.getInputStream(e).readAllBytes();
                parseClassNests(internal, bytes, nm);
            }
        }
        return nm;
    }

    static void parseClassNests(String internal, byte[] data, NestMap nm) {
        try (DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data))) {
            if (dis.readInt() != 0xCAFEBABE) return;
            dis.skipBytes(4);
            int cpCount = dis.readUnsignedShort();
            String[] utf8 = new String[cpCount];
            int[] clsIdx = new int[cpCount];
            for (int i = 1; i < cpCount; i++) {
                int tag = dis.readUnsignedByte();
                switch (tag) {
                    case 1 -> utf8[i] = dis.readUTF();
                    case 3, 4, 9, 10, 11, 12, 17, 18 -> dis.readInt();
                    case 5, 6 -> { dis.readLong(); i++; }
                    case 7 -> clsIdx[i] = dis.readUnsignedShort();
                    case 8, 16, 19, 20 -> dis.readUnsignedShort();
                    case 15 -> dis.skipBytes(3);
                    default -> { return; }
                }
            }
            dis.skipBytes(6);
            dis.skipBytes(dis.readUnsignedShort() * 2);
            for (int sec = 0; sec < 2; sec++) {
                int cnt = dis.readUnsignedShort();
                for (int i = 0; i < cnt; i++) {
                    dis.skipBytes(6);
                    int ac = dis.readUnsignedShort();
                    for (int j = 0; j < ac; j++) {
                        dis.skipBytes(2);
                        dis.skipBytes(dis.readInt());
                    }
                }
            }
            int ac = dis.readUnsignedShort();
            for (int i = 0; i < ac; i++) {
                String aname = utf8[dis.readUnsignedShort()];
                int len = dis.readInt();
                if ("NestHost".equals(aname) && len == 2) {
                    int hostCp = dis.readUnsignedShort();
                    String host = utf8[clsIdx[hostCp]];
                    if (host != null) nm.nestHost.put(internal, host);
                } else if ("NestMembers".equals(aname)) {
                    int cnt = dis.readUnsignedShort();
                    List<String> mems = new ArrayList<>(cnt);
                    for (int k = 0; k < cnt; k++) {
                        int mCp = dis.readUnsignedShort();
                        String m = utf8[clsIdx[mCp]];
                        if (m != null) mems.add(m);
                    }
                    if (!mems.isEmpty()) nm.nestMembers.put(internal, mems);
                } else {
                    dis.skipBytes(len);
                }
            }
        } catch (Exception ignored) {}
    }

    static PostStats postProcessClasses(Path classDir, Set<String> excluded) throws Exception {
        PostStats ps = new PostStats();

        // Guard: never ship compile stubs
        Files.deleteIfExists(classDir.resolve("lombok/Generated.class"));
        Files.deleteIfExists(classDir.resolve("hackclient/rise/Category.class"));

        NestMap origNests = readOrigNests();

        List<Path> classFiles;
        try (var st = Files.walk(classDir)) {
            classFiles = st.filter(p -> p.toString().endsWith(".class")).sorted().toList();
        }

        Set<String> conflictHosts = new HashSet<>();
        Set<String> conflictPrefixes = new HashSet<>();
        try (ZipFile origZip = new ZipFile(ORIG_CLIENT.toFile())) {
            for (Path cf : classFiles) {
                String rel = classDir.relativize(cf).toString().replace('\\', '/');
                String internal = rel.substring(0, rel.length() - 6);
                int dollar = internal.lastIndexOf('$');
                if (dollar > 0 && excluded.contains("src/main/java/" + internal + ".java")) {
                    String outer = internal.substring(0, dollar);
                    if (conflictHosts.add(outer)) {
                        System.out.println("[post] WARN: SKIP_INNER_COLLISION on " + outer + " (generated " + internal + " would clobber excluded class)");
                        conflictPrefixes.add(outer + "$");
                        ps.skippedInnerCollision++;
                    }
                    Files.deleteIfExists(cf);
                    continue;
                }

                byte[] data = Files.readAllBytes(cf);

                if (referencesAiTrade(data)) {
                    System.out.println("[post] WARN: skipping " + internal + " (references net/minecraft/entity/aiTrade)");
                    Files.deleteIfExists(cf);
                    ps.skippedAiTrade++;
                    continue;
                }

                ZipEntry origEntry = origZip.getEntry(rel);
                if (origEntry != null) {
                    byte[] origData = origZip.getInputStream(origEntry).readAllBytes();
                    List<String> missingAbi = findMissingNonPrivateAbi(origData, data);
                    if (!missingAbi.isEmpty()) {
                        System.out.println("[post] WARN: SKIP_MISSING_ABI on " + internal + " (missing: " + String.join(", ", missingAbi) + ")");
                        Files.deleteIfExists(cf);
                        conflictHosts.add(internal);
                        conflictPrefixes.add(internal + "$");
                        ps.skippedMissingAbi++;
                        continue;
                    }
                    List<String> overloadDiffs = findOverloadMismatches(origData, data);
                    if (!overloadDiffs.isEmpty()) {
                        System.out.println("[post] WARN: SKIP_OVERLOAD_MISMATCH on " + internal + " (" + String.join("; ", overloadDiffs) + ")");
                        Files.deleteIfExists(cf);
                        conflictHosts.add(internal);
                        conflictPrefixes.add(internal + "$");
                        ps.skippedOverloadMismatch++;
                        continue;
                    }
                }

                String origHost = origNests.nestHost.get(internal);
                List<String> origMembers = origNests.nestMembers.get(internal);
                if (origHost == null && origMembers == null) continue;

                RewriteResult rr = rewriteNests(data, origHost, origMembers);
                if (rr.conflict) {
                    System.out.println("[post] WARN: SKIP_NEST_CONFLICT on " + internal + " (orig NestHost=" + origHost + ", compiled has NestMembers)");
                    Files.deleteIfExists(cf);
                    conflictHosts.add(internal);
                    conflictPrefixes.add(internal + "$");
                    ps.skippedNestConflict++;
                } else if (rr.bytes != null) {
                    Files.write(cf, rr.bytes);
                    if (origHost != null) ps.nestHostRestored++;
                    if (origMembers != null) ps.nestMembersRestored++;
                }
            }
        }

        // Remove any outer/inner classes belonging to skipped hosts or inner collisions
        if (!conflictHosts.isEmpty() || !conflictPrefixes.isEmpty()) {
            try (var st = Files.walk(classDir)) {
                for (Path cf : st.filter(p -> p.toString().endsWith(".class")).toList()) {
                    String rel = classDir.relativize(cf).toString().replace('\\', '/');
                    String internal = rel.substring(0, rel.length() - 6);
                    if (conflictHosts.contains(internal)) {
                        Files.deleteIfExists(cf);
                        continue;
                    }
                    for (String pref : conflictPrefixes) {
                        if (internal.startsWith(pref)) {
                            Files.deleteIfExists(cf);
                            break;
                        }
                    }
                }
            }
        }

        try (var st = Files.walk(classDir)) {
            ps.finalCount = (int) st.filter(p -> p.toString().endsWith(".class")).count();
        }
        return ps;
    }

    static class ClassAbi {
        final Set<String> fields = new LinkedHashSet<>();
        final Set<String> methods = new LinkedHashSet<>();
    }

    static ClassAbi readNonPrivateAbi(byte[] data) {
        ClassAbi abi = new ClassAbi();
        try (DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data))) {
            if (dis.readInt() != 0xCAFEBABE) return abi;
            dis.skipBytes(4);
            int cpCount = dis.readUnsignedShort();
            String[] utf8 = new String[cpCount];
            for (int i = 1; i < cpCount; i++) {
                int tag = dis.readUnsignedByte();
                switch (tag) {
                    case 1 -> utf8[i] = dis.readUTF();
                    case 3, 4, 9, 10, 11, 12, 17, 18 -> dis.readInt();
                    case 5, 6 -> { dis.readLong(); i++; }
                    case 7, 8, 16, 19, 20 -> dis.readUnsignedShort();
                    case 15 -> dis.skipBytes(3);
                    default -> { return abi; }
                }
            }
            dis.skipBytes(6);
            dis.skipBytes(dis.readUnsignedShort() * 2);
            int fields = dis.readUnsignedShort();
            for (int i = 0; i < fields; i++) {
                int fl = dis.readUnsignedShort();
                String name = utf8[dis.readUnsignedShort()];
                String desc = utf8[dis.readUnsignedShort()];
                int ac = dis.readUnsignedShort();
                for (int j = 0; j < ac; j++) { dis.skipBytes(2); dis.skipBytes(dis.readInt()); }
                if ((fl & 0x0002) == 0 && !"$VALUES".equals(name) && !name.startsWith("$SwitchMap$")) {
                    abi.fields.add(name + ":" + desc);
                }
            }
            int methods = dis.readUnsignedShort();
            for (int i = 0; i < methods; i++) {
                int fl = dis.readUnsignedShort();
                String name = utf8[dis.readUnsignedShort()];
                String desc = utf8[dis.readUnsignedShort()];
                int ac = dis.readUnsignedShort();
                for (int j = 0; j < ac; j++) { dis.skipBytes(2); dis.skipBytes(dis.readInt()); }
                if (((fl & 0x0002) == 0 || "<init>".equals(name))
                    && !name.startsWith("lambda$") && !name.startsWith("access$") && !"<clinit>".equals(name)) {
                    abi.methods.add(name + desc);
                }
            }
        } catch (Exception ignored) {}
        return abi;
    }

    static List<String> findMissingNonPrivateAbi(byte[] origData, byte[] builtData) {
        ClassAbi orig = readNonPrivateAbi(origData);
        ClassAbi built = readNonPrivateAbi(builtData);
        List<String> missing = new ArrayList<>();
        for (String f : orig.fields) {
            if (!built.fields.contains(f) && missing.size() < 5) missing.add("field " + f);
        }
        for (String m : orig.methods) {
            if (!built.methods.contains(m) && missing.size() < 5) missing.add("method " + m);
        }
        return missing;
    }

    static List<String> findOverloadMismatches(byte[] origData, byte[] builtData) {
        Map<String, Set<String>> origCalls = readExternalCalls(origData);
        Map<String, Set<String>> builtCalls = readExternalCalls(builtData);
        List<String> diffs = new ArrayList<>();
        for (var e : builtCalls.entrySet()) {
            Set<String> oDescs = origCalls.get(e.getKey());
            if (oDescs == null) continue;
            for (String bd : e.getValue()) {
                if (!oDescs.contains(bd) && diffs.size() < 4) {
                    diffs.add(e.getKey() + " built=" + bd + " orig=" + oDescs);
                }
            }
        }
        return diffs;
    }

    static Map<String, Set<String>> readExternalCalls(byte[] data) {
        Map<String, Set<String>> map = new HashMap<>();
        try (DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data))) {
            if (dis.readInt() != 0xCAFEBABE) return map;
            dis.skipBytes(4);
            int cpCount = dis.readUnsignedShort();
            String[] utf8 = new String[cpCount];
            int[] clsName = new int[cpCount], refCls = new int[cpCount], refNat = new int[cpCount], natN = new int[cpCount], natD = new int[cpCount], mhRef = new int[cpCount];
            for (int i = 1; i < cpCount; i++) {
                int tag = dis.readUnsignedByte();
                switch (tag) {
                    case 1 -> utf8[i] = dis.readUTF();
                    case 3, 4, 17, 18 -> dis.readInt();
                    case 5, 6 -> { dis.readLong(); i++; }
                    case 7 -> clsName[i] = dis.readUnsignedShort();
                    case 8, 16, 19, 20 -> dis.readUnsignedShort();
                    case 9, 10, 11 -> { refCls[i] = dis.readUnsignedShort(); refNat[i] = dis.readUnsignedShort(); }
                    case 12 -> { natN[i] = dis.readUnsignedShort(); natD[i] = dis.readUnsignedShort(); }
                    case 15 -> { dis.readUnsignedByte(); mhRef[i] = dis.readUnsignedShort(); }
                    default -> { return map; }
                }
            }
            for (int i = 1; i < cpCount; i++) {
                int cp = mhRef[i];
                if (cp > 0 && cp < refCls.length && refCls[cp] > 0) {
                    String own = utf8[clsName[refCls[cp]]];
                    String tn = utf8[natN[refNat[cp]]];
                    String td = utf8[natD[refNat[cp]]];
                    if (own != null && !own.startsWith("java/") && !own.startsWith("javax/")
                        && !own.startsWith("org/apache/logging/log4j/") && !"<init>".equals(tn) && !tn.startsWith("lambda$")) {
                        map.computeIfAbsent(own + "." + tn, k -> new LinkedHashSet<>()).add(td);
                    }
                }
            }
            dis.skipBytes(6);
            dis.skipBytes(dis.readUnsignedShort() * 2);
            int fields = dis.readUnsignedShort();
            for (int i = 0; i < fields; i++) { dis.skipBytes(6); int ac = dis.readUnsignedShort(); for (int j = 0; j < ac; j++) { dis.skipBytes(2); dis.skipBytes(dis.readInt()); } }
            int methods = dis.readUnsignedShort();
            for (int i = 0; i < methods; i++) {
                dis.skipBytes(6);
                int ac = dis.readUnsignedShort();
                for (int j = 0; j < ac; j++) {
                    String an = utf8[dis.readUnsignedShort()];
                    byte[] ab = dis.readNBytes(dis.readInt());
                    if ("Code".equals(an)) {
                        DataInputStream cdis = new DataInputStream(new ByteArrayInputStream(ab));
                        cdis.skipBytes(4);
                        byte[] bc = cdis.readNBytes(cdis.readInt());
                        int pc = 0;
                        while (pc < bc.length) {
                            int op = bc[pc] & 0xFF;
                            if (op == 0xB6 || op == 0xB7 || op == 0xB8 || op == 0xB9) {
                                int cp = ((bc[pc + 1] & 0xFF) << 8) | (bc[pc + 2] & 0xFF);
                                if (cp > 0 && cp < refCls.length && refCls[cp] > 0) {
                                    String own = utf8[clsName[refCls[cp]]];
                                    String tn = utf8[natN[refNat[cp]]];
                                    String td = utf8[natD[refNat[cp]]];
                                    if (own != null && !own.startsWith("java/") && !own.startsWith("javax/")
                                        && !own.startsWith("org/apache/logging/log4j/") && !"<init>".equals(tn) && !tn.startsWith("lambda$")) {
                                        map.computeIfAbsent(own + "." + tn, k -> new LinkedHashSet<>()).add(td);
                                    }
                                }
                            }
                            pc += insnLen(bc, pc);
                        }
                    }
                }
            }
        } catch (Exception ignored) {}
        return map;
    }

    static int insnLen(byte[] bc, int pc) {
        int op = bc[pc] & 0xFF;
        return switch (op) {
            case 0x10, 0x12, 0x15, 0x16, 0x17, 0x18, 0x19, 0x36, 0x37, 0x38, 0x39, 0x3A, 0xBC -> 2;
            case 0x11, 0x13, 0x14, 0x84, 0x99, 0x9A, 0x9B, 0x9C, 0x9D, 0x9E, 0x9F, 0xA0, 0xA1, 0xA2, 0xA3, 0xA4, 0xA5, 0xA6, 0xA7, 0xA8,
                 0xB2, 0xB3, 0xB4, 0xB5, 0xB6, 0xB7, 0xB8, 0xBB, 0xBD, 0xC0, 0xC1, 0xC6, 0xC7 -> 3;
            case 0xC5 -> 4;
            case 0xB9, 0xBA, 0xC8, 0xC9 -> 5;
            case 0xAA -> {
                int p = (4 - ((pc + 1) & 3)) & 3;
                int b = pc + 1 + p;
                yield 1 + p + 12 + (readIntBE(bc, b + 8) - readIntBE(bc, b + 4) + 1) * 4;
            }
            case 0xAB -> {
                int p = (4 - ((pc + 1) & 3)) & 3;
                int b = pc + 1 + p;
                yield 1 + p + 8 + readIntBE(bc, b + 4) * 8;
            }
            case 0xC4 -> (bc[pc + 1] & 0xFF) == 0x84 ? 6 : 4;
            default -> 1;
        };
    }

    static int readIntBE(byte[] b, int off) {
        return ((b[off] & 0xFF) << 24) | ((b[off + 1] & 0xFF) << 16) | ((b[off + 2] & 0xFF) << 8) | (b[off + 3] & 0xFF);
    }

    static boolean referencesAiTrade(byte[] data) {
        try (DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data))) {
            if (dis.readInt() != 0xCAFEBABE) return false;
            dis.skipBytes(4);
            int cpCount = dis.readUnsignedShort();
            for (int i = 1; i < cpCount; i++) {
                int tag = dis.readUnsignedByte();
                switch (tag) {
                    case 1 -> {
                        String s = dis.readUTF();
                        if (s.contains("net/minecraft/entity/aiTrade")) return true;
                    }
                    case 3, 4, 9, 10, 11, 12, 17, 18 -> dis.readInt();
                    case 5, 6 -> { dis.readLong(); i++; }
                    case 7, 8, 16, 19, 20 -> dis.readUnsignedShort();
                    case 15 -> dis.skipBytes(3);
                    default -> { return false; }
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

    static class RewriteResult {
        boolean conflict;
        byte[] bytes;
    }

    static class TrackedDIS extends DataInputStream {
        final ByteArrayInputStream bais;
        final int total;
        TrackedDIS(byte[] data) {
            this(new ByteArrayInputStream(data), data.length);
        }
        private TrackedDIS(ByteArrayInputStream b, int total) {
            super(b);
            this.bais = b;
            this.total = total;
        }
        int pos() { return total - bais.available(); }
    }

    static RewriteResult rewriteNests(byte[] data, String origHost, List<String> origMembers) throws IOException {
        RewriteResult res = new RewriteResult();
        TrackedDIS in = new TrackedDIS(data);
        if (in.readInt() != 0xCAFEBABE) return res;
        in.readUnsignedShort(); // minor
        in.readUnsignedShort(); // major
        int cpCount = in.readUnsignedShort();
        int cpStart = in.pos(); // should be 10

        String[] utf8 = new String[cpCount];
        int[] clsNameIdx = new int[cpCount];
        Map<String, Integer> utf8ToIdx = new HashMap<>();
        Map<String, Integer> clsToIdx = new HashMap<>();

        for (int i = 1; i < cpCount; i++) {
            int tag = in.readUnsignedByte();
            switch (tag) {
                case 1 -> {
                    String s = in.readUTF();
                    utf8[i] = s;
                    utf8ToIdx.putIfAbsent(s, i);
                }
                case 3, 4, 9, 10, 11, 12, 17, 18 -> in.readInt();
                case 5, 6 -> { in.readLong(); i++; }
                case 7 -> clsNameIdx[i] = in.readUnsignedShort();
                case 8, 16, 19, 20 -> in.readUnsignedShort();
                case 15 -> { in.readUnsignedByte(); in.readUnsignedShort(); }
                default -> throw new IOException("Unsupported CP tag: " + tag);
            }
        }
        for (int i = 1; i < cpCount; i++) {
            if (clsNameIdx[i] > 0 && utf8[clsNameIdx[i]] != null) {
                clsToIdx.putIfAbsent(utf8[clsNameIdx[i]], i);
            }
        }
        int cpEnd = in.pos();

        // access_flags(2), this_class(2), super_class(2), interfaces
        in.skipBytes(6);
        int ifaces = in.readUnsignedShort();
        in.skipBytes(ifaces * 2);
        for (int sec = 0; sec < 2; sec++) {
            int cnt = in.readUnsignedShort();
            for (int i = 0; i < cnt; i++) {
                in.skipBytes(6);
                int ac = in.readUnsignedShort();
                for (int j = 0; j < ac; j++) {
                    in.skipBytes(2);
                    in.skipBytes(in.readInt());
                }
            }
        }
        int bodyEnd = in.pos(); // right at class attributes_count

        int attrCount = in.readUnsignedShort();
        List<int[]> keptAttrs = new ArrayList<>(); // {nameIdx, dataOffset, dataLen}
        List<String> compiledMembers = new ArrayList<>();
        boolean compiledHasNestHost = false;
        boolean compiledHasNestMembers = false;

        for (int i = 0; i < attrCount; i++) {
            int nameIdx = in.readUnsignedShort();
            int len = in.readInt();
            int dataOff = in.pos();
            String aname = utf8[nameIdx];
            if ("NestHost".equals(aname)) {
                compiledHasNestHost = true;
                in.skipBytes(len);
            } else if ("NestMembers".equals(aname)) {
                compiledHasNestMembers = true;
                int mcnt = in.readUnsignedShort();
                for (int k = 0; k < mcnt; k++) {
                    int mCp = in.readUnsignedShort();
                    if (mCp > 0 && mCp < cpCount && clsNameIdx[mCp] > 0 && utf8[clsNameIdx[mCp]] != null) {
                        compiledMembers.add(utf8[clsNameIdx[mCp]]);
                    }
                }
            } else {
                keptAttrs.add(new int[]{nameIdx, dataOff, len});
                in.skipBytes(len);
            }
        }

        if (origHost != null && compiledHasNestMembers) {
            res.conflict = true;
            return res;
        }
        if (origHost == null && origMembers == null) {
            return res;
        }
        if (origHost != null && compiledHasNestHost && origMembers == null) {
            // Check if compiled NestHost already equals origHost? Just rewrite to be 100% certain.
        }

        // Build extra CP entries as needed
        int[] nextCp = new int[]{cpCount};
        ByteArrayOutputStream extraCp = new ByteArrayOutputStream();
        DataOutputStream extraCpDos = new DataOutputStream(extraCp);

        java.util.function.Function<String, Integer> ensureUtf8 = s -> {
            Integer existing = utf8ToIdx.get(s);
            if (existing != null) return existing;
            try {
                extraCpDos.writeByte(1);
                extraCpDos.writeUTF(s);
            } catch (IOException ex) { throw new UncheckedIOException(ex); }
            int idx = nextCp[0]++;
            utf8ToIdx.put(s, idx);
            return idx;
        };
        java.util.function.Function<String, Integer> ensureClass = internalName -> {
            Integer existing = clsToIdx.get(internalName);
            if (existing != null) return existing;
            int uIdx = ensureUtf8.apply(internalName);
            try {
                extraCpDos.writeByte(7);
                extraCpDos.writeShort(uIdx);
            } catch (IOException ex) { throw new UncheckedIOException(ex); }
            int idx = nextCp[0]++;
            clsToIdx.put(internalName, idx);
            return idx;
        };

        List<byte[]> extraAttrs = new ArrayList<>();
        if (origHost != null) {
            int attrName = ensureUtf8.apply("NestHost");
            int hostCls = ensureClass.apply(origHost);
            ByteArrayOutputStream ab = new ByteArrayOutputStream(8);
            DataOutputStream ados = new DataOutputStream(ab);
            ados.writeShort(attrName);
            ados.writeInt(2);
            ados.writeShort(hostCls);
            extraAttrs.add(ab.toByteArray());
        } else if (origMembers != null) {
            Set<String> merged = new LinkedHashSet<>(origMembers);
            merged.addAll(compiledMembers);
            int attrName = ensureUtf8.apply("NestMembers");
            List<Integer> memCls = new ArrayList<>(merged.size());
            for (String m : merged) memCls.add(ensureClass.apply(m));
            ByteArrayOutputStream ab = new ByteArrayOutputStream(8 + memCls.size() * 2);
            DataOutputStream ados = new DataOutputStream(ab);
            ados.writeShort(attrName);
            ados.writeInt(2 + memCls.size() * 2);
            ados.writeShort(memCls.size());
            for (int c : memCls) ados.writeShort(c);
            extraAttrs.add(ab.toByteArray());
        }

        extraCpDos.flush();
        ByteArrayOutputStream out = new ByteArrayOutputStream(data.length + extraCp.size() + 64);
        DataOutputStream dos = new DataOutputStream(out);
        dos.write(data, 0, 8); // magic + minor + major
        dos.writeShort(nextCp[0]);
        dos.write(data, cpStart, cpEnd - cpStart);
        dos.write(extraCp.toByteArray());
        // Write access_flags .. methods verbatim
        dos.write(data, cpEnd, bodyEnd - cpEnd);
        dos.writeShort(keptAttrs.size() + extraAttrs.size());
        for (int[] ka : keptAttrs) {
            dos.writeShort(ka[0]);
            dos.writeInt(ka[2]);
            dos.write(data, ka[1], ka[2]);
        }
        for (byte[] ea : extraAttrs) {
            dos.write(ea);
        }
        dos.flush();
        res.bytes = out.toByteArray();
        return res;
    }

    static void mergeIntoJar(Path baseJar, Path targetJar, Path overlayDir) throws Exception {
        Files.createDirectories(targetJar.getParent());
        Map<String, Path> overlays = new LinkedHashMap<>();
        try (var st = Files.walk(overlayDir)) {
            for (Path p : st.filter(Files::isRegularFile).sorted().toList()) {
                String entry = overlayDir.relativize(p).toString().replace('\\', '/');
                overlays.put(entry, p);
            }
        }
        Path tmpJar = targetJar.resolveSibling(targetJar.getFileName() + ".tmp");
        try (ZipFile zf = new ZipFile(baseJar.toFile());
             ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(tmpJar)))) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            Set<String> written = new HashSet<>();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                String name = e.getName();
                if (!written.add(name)) continue;
                ZipEntry ne = new ZipEntry(name);
                zos.putNextEntry(ne);
                Path ov = overlays.get(name);
                if (ov != null) {
                    Files.copy(ov, zos);
                } else {
                    zf.getInputStream(e).transferTo(zos);
                }
                zos.closeEntry();
            }
            for (var entry : overlays.entrySet()) {
                if (written.add(entry.getKey())) {
                    zos.putNextEntry(new ZipEntry(entry.getKey()));
                    Files.copy(entry.getValue(), zos);
                    zos.closeEntry();
                }
            }
        }
        Files.move(tmpJar, targetJar, StandardCopyOption.REPLACE_EXISTING);
    }

    // ==================== RUN ====================

    static int cmdRun(int timeoutSec) throws Exception {
        if (!Files.isRegularFile(BUILT_JAR)) {
            throw new IllegalStateException("Built JAR not found: " + BUILT_JAR + " (run 'build' first)");
        }
        Files.createDirectories(TEST_GAME_DIR);
        String cp = String.join(";",
            BUILT_JAR.toString(),
            RISE_BOOT_JAR.toString(),
            LIBS_JAR.toString()
        );
        List<String> cmd = List.of(
            RUNTIME_JAVA.toString(),
            "-Xmx2048M",
            "--enable-native-access=ALL-UNNAMED",
            "-Drise.offline.username=DevPlayer",
            "-Drise.rawMouse=true",
            "-Djava.library.path=" + RUNTIME_DIR.resolve("natives"),
            "-cp", cp,
            "RiseBootstrap",
            "--username", "DevPlayer",
            "--uuid", "00000000-0000-0000-0000-000000000001",
            "--gameDir", TEST_GAME_DIR.toString(),
            "--assetsDir", ASSETS_DIR.toString(),
            "--assetIndex", "1.8",
            "--width", "1100",
            "--height", "700"
        );
        System.out.println("[run] Launching RiseBootstrap with isolated --gameDir " + TEST_GAME_DIR);
        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.directory(TEST_GAME_DIR.toFile());
        pb.redirectErrorStream(true);
        Process proc = pb.start();

        boolean[] ready = new boolean[]{false};
        Thread reader = new Thread(() -> {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                    if (line.contains("[Launcher] Client ready.")) {
                        ready[0] = true;
                        if (timeoutSec > 0) {
                            proc.destroyForcibly();
                            break;
                        }
                    }
                }
            } catch (IOException ignored) {}
        });
        reader.setDaemon(true);
        reader.start();

        if (timeoutSec > 0) {
            boolean finished = proc.waitFor(timeoutSec, TimeUnit.SECONDS);
            if (!finished) {
                System.out.println("[run] Timeout (" + timeoutSec + "s) reached; terminating process.");
                proc.destroyForcibly();
                proc.waitFor(5, TimeUnit.SECONDS);
            }
            reader.join(2000);
            if (ready[0]) {
                System.out.println("[run] VERIFIED: [Launcher] Client ready. observed.");
                return 0;
            } else {
                System.err.println("[run] FAILED: [Launcher] Client ready. NOT observed.");
                return 1;
            }
        } else {
            return proc.waitFor();
        }
    }

    // ==================== HELPERS ====================

    static List<String> readExcludeList(Path file) throws IOException {
        if (!Files.isRegularFile(file)) return List.of();
        List<String> out = new ArrayList<>();
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            int hash = line.indexOf('#');
            if (hash >= 0) line = line.substring(0, hash);
            line = line.trim().replace('\\', '/');
            if (!line.isEmpty()) out.add(line);
        }
        return out;
    }

    static List<Path> collectSources(boolean riseOnly, Set<String> excluded) throws IOException {
        List<Path> sources = new ArrayList<>();
        try (var st = Files.walk(SRC)) {
            for (Path p : st.filter(x -> x.toString().endsWith(".java")).sorted().toList()) {
                String rel = ROOT.relativize(p).toString().replace('\\', '/');
                if ("src/main/java/hackclient/rise/Category.java".equals(rel)) continue;
                if (excluded.contains(rel)) continue;
                if (riseOnly) {
                    if (!(rel.startsWith("src/main/java/hackclient/")
                        || rel.startsWith("src/main/java/com/alan/")
                        || rel.startsWith("src/main/java/rise/")
                        || rel.startsWith("src/main/java/rip/")
                        || rel.startsWith("src/main/java/de/"))) {
                        continue;
                    }
                }
                sources.add(p);
            }
        }
        return sources;
    }

    static void writeArgfile(Path argfile, List<Path> sources) throws IOException {
        List<String> lines = new ArrayList<>(sources.size());
        for (Path s : sources) {
            lines.add("\"" + s.toString().replace('\\', '/') + "\"");
        }
        Files.write(argfile, lines, StandardCharsets.UTF_8);
    }

    static void deleteTree(Path dir) throws IOException {
        if (!Files.exists(dir)) return;
        try (var st = Files.walk(dir)) {
            for (Path p : st.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(p);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: RiseCleanBuild <setup|refresh-exclude|build [--rise-only]|patch <files...>|run [--timeout <sec>]>");
            System.exit(1);
        }
        String sub = args[0];
        switch (sub) {
            case "setup" -> cmdSetup();
            case "refresh-exclude" -> cmdRefreshExclude();
            case "build" -> {
                boolean riseOnly = Arrays.asList(args).contains("--rise-only");
                cmdBuild(riseOnly);
            }
            case "patch" -> cmdPatch(Arrays.asList(args).subList(1, args.length));
            case "run" -> {
                int timeout = 0;
                for (int i = 1; i < args.length - 1; i++) {
                    if ("--timeout".equals(args[i])) timeout = Integer.parseInt(args[i + 1]);
                }
                System.exit(cmdRun(timeout));
            }
            default -> {
                System.err.println("Unknown subcommand: " + sub);
                System.exit(1);
            }
        }
    }
}
