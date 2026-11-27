import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.lang.reflect.Method;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.*;

public class DeobfPass2 {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path INPUT_JAR = ROOT.resolve("work/client-pass1-deobf.jar");
    static final Path LIBS_JAR = ROOT.resolve("libs/libraries-1.0.jar");
    static final Path BOOT_JAR = ROOT.resolve("libs/Rise-1.8.9.jar");
    static final Path OUTPUT_JAR = ROOT.resolve("work/client-pass2-clean.jar");

    static final Map<String, TypeMeta> HIERARCHY = new HashMap<>();

    static class TypeMeta {
        final String superName;
        final String[] interfaces;
        final boolean isInterface;
        TypeMeta(String superName, String[] interfaces, boolean isInterface) {
            this.superName = superName;
            this.interfaces = interfaces == null ? new String[0] : interfaces;
            this.isInterface = isInterface;
        }
    }

    static void indexJar(Path jar) throws IOException {
        if (!Files.isRegularFile(jar)) return;
        try (ZipFile zf = new ZipFile(jar.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                try (InputStream is = zf.getInputStream(e)) {
                    ClassReader cr = new ClassReader(is.readAllBytes());
                    HIERARCHY.putIfAbsent(cr.getClassName(),
                        new TypeMeta(cr.getSuperName(), cr.getInterfaces(), (cr.getAccess() & Opcodes.ACC_INTERFACE) != 0));
                } catch (Throwable ignored) {}
            }
        }
    }

    static TypeMeta resolveMeta(String internalName) {
        TypeMeta tm = HIERARCHY.get(internalName);
        if (tm != null) return tm;
        try (InputStream is = DeobfPass2.class.getResourceAsStream("/" + internalName + ".class")) {
            if (is != null) {
                ClassReader cr = new ClassReader(is.readAllBytes());
                tm = new TypeMeta(cr.getSuperName(), cr.getInterfaces(), (cr.getAccess() & Opcodes.ACC_INTERFACE) != 0);
                HIERARCHY.put(internalName, tm);
                return tm;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static boolean isAssignableFrom(String target, String sub) {
        if (target.equals(sub) || "java/lang/Object".equals(target)) return true;
        Set<String> visited = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.add(sub);
        while (!q.isEmpty()) {
            String cur = q.poll();
            if (!visited.add(cur)) continue;
            if (target.equals(cur)) return true;
            TypeMeta tm = resolveMeta(cur);
            if (tm == null) continue;
            if (tm.superName != null) q.add(tm.superName);
            Collections.addAll(q, tm.interfaces);
        }
        return false;
    }

    static class HierarchyClassWriter extends ClassWriter {
        HierarchyClassWriter(int flags) { super(flags); }
        @Override protected String getCommonSuperClass(String type1, String type2) {
            if (type1.equals(type2)) return type1;
            TypeMeta m1 = resolveMeta(type1), m2 = resolveMeta(type2);
            if (m1 == null || m2 == null) return "java/lang/Object";
            if (isAssignableFrom(type1, type2)) return type1;
            if (isAssignableFrom(type2, type1)) return type2;
            if (m1.isInterface || m2.isInterface) return "java/lang/Object";
            String cur = type1;
            Set<String> seen = new HashSet<>();
            while (cur != null && seen.add(cur)) {
                if (isAssignableFrom(cur, type2)) return cur;
                TypeMeta cm = resolveMeta(cur);
                cur = cm == null ? null : cm.superName;
            }
            return "java/lang/Object";
        }
    }

    static class Stats {
        int modifiedClasses;
        int synthFieldsCleared;
        int synthMethodsCleared;
        int bridgeCleared;
        int trivialGotosRemoved;
        int deadStoresRemoved;
        int poolReadsFolded;
        int constExprFolded;
        int stringsDecrypted;
        int classesDecrypted;
        int clinitStringsInlined;
        int deadDecryptorsPruned;
        int frameErrors;
    }

    public static void main(String[] args) throws Exception {
        long t0 = System.currentTimeMillis();
        System.out.println("[Pass2] Indexing class hierarchy...");
        indexJar(INPUT_JAR);
        indexJar(LIBS_JAR);
        indexJar(BOOT_JAR);

        // Pre-scan all external field writes & method calls across the whole jar so we know which static fields/methods are externally referenced
        Set<String> externalFieldRefs = new HashSet<>();
        Set<String> externalMethodRefs = new HashSet<>();
        try (ZipFile zf = new ZipFile(INPUT_JAR.toFile())) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);
                for (MethodNode mn : cn.methods) {
                    for (AbstractInsnNode insn : mn.instructions) {
                        if (insn instanceof FieldInsnNode fi && !fi.owner.equals(cn.name)) {
                            externalFieldRefs.add(fi.owner + "." + fi.name + ":" + fi.desc);
                        }
                        if (insn instanceof MethodInsnNode mi && !mi.owner.equals(cn.name)) {
                            externalMethodRefs.add(mi.owner + "." + mi.name + mi.desc);
                        }
                    }
                }
            }
        }

        Stats stats = new Stats();
        Path tmpOut = OUTPUT_JAR.resolveSibling(OUTPUT_JAR.getFileName() + ".tmp");
        try (ZipFile zf = new ZipFile(INPUT_JAR.toFile());
             ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(tmpOut)))) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                byte[] origBytes = zf.getInputStream(e).readAllBytes();
                byte[] outBytes = origBytes;

                if (e.getName().endsWith(".class") && !e.getName().equals("module-info.class")) {
                    ClassNode cn = new ClassNode(Opcodes.ASM9);
                    new ClassReader(origBytes).accept(cn, 0);

                    boolean isRisePkg = cn.name.startsWith("hackclient/rise/")
                        || cn.name.startsWith("com/alan/")
                        || cn.name.startsWith("de/florianmichael/")
                        || cn.name.startsWith("rise/local/");

                    if (isRisePkg) {
                        boolean mod = processClass(cn, externalFieldRefs, externalMethodRefs, stats);
                        if (mod) {
                            try {
                                HierarchyClassWriter cw = new HierarchyClassWriter(ClassWriter.COMPUTE_FRAMES);
                                cn.accept(cw);
                                outBytes = cw.toByteArray();
                                stats.modifiedClasses++;
                            } catch (Throwable ex) {
                                stats.frameErrors++;
                                System.err.println("[Pass2] WARN: COMPUTE_FRAMES failed on " + cn.name + ": " + ex);
                                outBytes = origBytes;
                            }
                        }
                    }
                }

                ZipEntry ne = new ZipEntry(e.getName());
                if (e.getMethod() == ZipEntry.STORED) {
                    ne.setMethod(ZipEntry.STORED);
                    ne.setSize(outBytes.length);
                    ne.setCompressedSize(outBytes.length);
                    CRC32 crc = new CRC32();
                    crc.update(outBytes);
                    ne.setCrc(crc.getValue());
                }
                zos.putNextEntry(ne);
                zos.write(outBytes);
                zos.closeEntry();
            }
        }
        Files.move(tmpOut, OUTPUT_JAR, StandardCopyOption.REPLACE_EXISTING);
        long ms = System.currentTimeMillis() - t0;
        System.out.printf(
            "[Pass2] Done in %dms -> %s%n  modified=%d, frameErrors=%d%n" +
            "  synthFieldsCleared=%d, synthMethodsCleared=%d, bridgeCleared=%d%n" +
            "  trivialGotosRemoved=%d, deadStoresRemoved=%d, poolReadsFolded=%d, constExprFolded=%d%n" +
            "  classesDecrypted=%d, stringsDecrypted=%d, clinitStringsInlined=%d, deadDecryptorsPruned=%d%n",
            ms, OUTPUT_JAR, stats.modifiedClasses, stats.frameErrors,
            stats.synthFieldsCleared, stats.synthMethodsCleared, stats.bridgeCleared,
            stats.trivialGotosRemoved, stats.deadStoresRemoved, stats.poolReadsFolded, stats.constExprFolded,
            stats.classesDecrypted, stats.stringsDecrypted, stats.clinitStringsInlined, stats.deadDecryptorsPruned
        );
    }

    static boolean processClass(ClassNode cn, Set<String> extFields, Set<String> extMethods, Stats stats) {
        boolean modified = false;

        // Pass 2B: Strip bogus obfuscator ACC_SYNTHETIC / ACC_BRIDGE / ACC_STRICT
        if (stripBogusFlags(cn, extMethods, stats)) modified = true;

        boolean isHc = cn.name.startsWith("hackclient/rise/");
        boolean isNativeObf = isHc && cn.methods.stream().anyMatch(m -> (m.access & Opcodes.ACC_NATIVE) != 0);
        if (!isHc || isNativeObf) {
            return modified;
        }

        // Pass 2A: Cleanup trivial GOTOs/unused labels + remaining int[] pools + constants
        Map<String, int[]> recoveredPools = recoverPools(cn);
        for (MethodNode mn : cn.methods) {
            if (mn.instructions.size() == 0) continue;
            if (cleanCfgAndFold(cn.name, mn, recoveredPools, stats)) modified = true;
        }

        // Pass 2D: Isolated sandbox string decryption
        if (hasStringDecryptor(cn)) {
            if (decryptClassStrings(cn, extFields, extMethods, stats)) {
                modified = true;
                // Re-clean CFG, constants, and dead stores now that string callsites became LDC
                for (MethodNode mn : cn.methods) {
                    if (mn.instructions.size() == 0) continue;
                    cleanCfgAndFold(cn.name, mn, recoveredPools, stats);
                    eliminateDeadStores(mn, stats);
                }
            }
        }

        // Pass 2C: Dead local store elimination on all hackclient methods
        for (MethodNode mn : cn.methods) {
            if (mn.instructions.size() == 0) continue;
            if (eliminateDeadStores(mn, stats)) modified = true;
        }

        if (modified) {
            for (MethodNode mn : cn.methods) {
                Iterator<AbstractInsnNode> it = mn.instructions.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof FrameNode) it.remove();
                }
                cleanLocalVars(mn);
            }
            pruneUnusedPoolsAndDecryptors(cn, recoveredPools, extFields, extMethods, stats);
        }
        return modified;
    }

    // ==================== Pass 2B: Synthetic & Bridge Flag Cleanup ====================

    static boolean isGenuineBridge(ClassNode cn, MethodNode mn) {
        if ((mn.access & Opcodes.ACC_BRIDGE) == 0 || (mn.access & Opcodes.ACC_SYNTHETIC) == 0) return false;
        if ((mn.access & (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE | Opcodes.ACC_ABSTRACT | Opcodes.ACC_NATIVE)) != 0) return false;
        if (mn.tryCatchBlocks != null && !mn.tryCatchBlocks.isEmpty()) return false;

        int realCount = 0;
        int invokeCount = 0;
        MethodInsnNode targetInvoke = null;
        AbstractInsnNode lastReal = null;
        int expectedArgs = Type.getArgumentTypes(mn.desc).length;

        for (AbstractInsnNode insn : mn.instructions) {
            if (insn instanceof LabelNode || insn instanceof LineNumberNode || insn instanceof FrameNode) continue;
            realCount++;
            if (realCount > 24) return false;
            lastReal = insn;

            int op = insn.getOpcode();
            if (insn instanceof JumpInsnNode
                || insn instanceof LookupSwitchInsnNode
                || insn instanceof TableSwitchInsnNode
                || insn instanceof InvokeDynamicInsnNode) {
                return false;
            }
            if (insn instanceof TypeInsnNode && op == Opcodes.NEW) return false;
            if (insn instanceof FieldInsnNode && (op == Opcodes.PUTFIELD || op == Opcodes.PUTSTATIC)) return false;

            if (insn instanceof MethodInsnNode mi) {
                invokeCount++;
                if (invokeCount > 1) return false;
                if (op != Opcodes.INVOKEVIRTUAL && op != Opcodes.INVOKESPECIAL && op != Opcodes.INVOKEINTERFACE) return false;
                if (!mi.name.equals(mn.name)) return false;
                if (Type.getArgumentTypes(mi.desc).length != expectedArgs) return false;
                targetInvoke = mi;
            }
        }
        if (realCount == 0 || invokeCount != 1 || targetInvoke == null || lastReal == null) return false;
        int lastOp = lastReal.getOpcode();
        return lastOp >= Opcodes.IRETURN && lastOp <= Opcodes.RETURN;
    }

    static boolean stripBogusFlags(ClassNode cn, Set<String> extMethods, Stats stats) {
        boolean mod = false;
        for (FieldNode fn : cn.fields) {
            if ((fn.access & Opcodes.ACC_SYNTHETIC) != 0) {
                boolean keep = "$VALUES".equals(fn.name)
                    || "$assertionsDisabled".equals(fn.name)
                    || fn.name.startsWith("this$")
                    || fn.name.startsWith("val$")
                    || fn.name.startsWith("$SwitchMap$");
                if (!keep) {
                    fn.access &= ~Opcodes.ACC_SYNTHETIC;
                    stats.synthFieldsCleared++;
                    mod = true;
                }
            }
        }

        // Pre-scan all instructions in cn for genuine LambdaMetafactory targets and direct self-calls
        Set<String> lambdaTargets = new HashSet<>();
        Set<String> directSelfCalls = new HashSet<>();
        for (MethodNode mn : cn.methods) {
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof InvokeDynamicInsnNode indy
                    && indy.bsm != null
                    && "java/lang/invoke/LambdaMetafactory".equals(indy.bsm.getOwner())
                    && indy.bsmArgs != null) {
                    for (Object arg : indy.bsmArgs) {
                        if (arg instanceof Handle h && cn.name.equals(h.getOwner())) {
                            lambdaTargets.add(h.getName() + h.getDesc());
                        }
                    }
                } else if (insn instanceof MethodInsnNode mi && cn.name.equals(mi.owner)) {
                    directSelfCalls.add(mi.name + mi.desc);
                }
            }
        }

        for (MethodNode mn : cn.methods) {
            if ((mn.access & Opcodes.ACC_STRICT) != 0) {
                mn.access &= ~Opcodes.ACC_STRICT;
                mod = true;
            }
            boolean genuineBridge = isGenuineBridge(cn, mn);
            String mKey = mn.name + mn.desc;
            boolean genuineLambda = (mn.access & Opcodes.ACC_PRIVATE) != 0
                && (mn.access & Opcodes.ACC_SYNTHETIC) != 0
                && lambdaTargets.contains(mKey)
                && !directSelfCalls.contains(mKey)
                && !extMethods.contains(cn.name + "." + mKey);
            boolean keepSynth = genuineBridge
                || genuineLambda
                || mn.name.startsWith("lambda$")
                || mn.name.startsWith("access$")
                || "$values".equals(mn.name)
                || "$deserializeLambda$".equals(mn.name);

            if ((mn.access & Opcodes.ACC_SYNTHETIC) != 0 && !keepSynth) {
                mn.access &= ~Opcodes.ACC_SYNTHETIC;
                stats.synthMethodsCleared++;
                mod = true;
            }
            if ((mn.access & Opcodes.ACC_BRIDGE) != 0 && !genuineBridge) {
                mn.access &= ~Opcodes.ACC_BRIDGE;
                stats.bridgeCleared++;
                mod = true;
            }
        }
        return mod;
    }

    // ==================== Pass 2A: Trivial GOTO & Label Cleanup + Folding ====================

    static boolean cleanCfgAndFold(String owner, MethodNode mn, Map<String, int[]> pools, Stats stats) {
        boolean mod = false;
        for (int iter = 0; iter < 6; iter++) {
            boolean c = false;
            while (inlineLinearGotoBlocks(mn, stats)) c = true;
            if (removeTrivialGotosAndUnusedLabels(mn, stats)) c = true;
            if (foldConstants(owner, mn, pools, stats)) c = true;
            if (removeTrivialGotosAndUnusedLabels(mn, stats)) c = true;
            if (!c) break;
            mod = true;
        }
        return mod;
    }

    static boolean inlineLinearGotoBlocks(MethodNode mn, Stats stats) {
        if (mn.tryCatchBlocks != null && !mn.tryCatchBlocks.isEmpty()) return false;
        AbstractInsnNode[] arr = mn.instructions.toArray();
        int n = arr.length;
        if (n == 0) return false;
        // Count incoming jumps per LabelNode and check whether label is reachable by fallthrough
        Map<LabelNode, Integer> jumpRefs = new IdentityHashMap<>();
        Map<LabelNode, Integer> lblIdx = new IdentityHashMap<>();
        for (int i = 0; i < n; i++) {
            if (arr[i] instanceof LabelNode l) lblIdx.put(l, i);
            else if (arr[i] instanceof JumpInsnNode ji) jumpRefs.merge(ji.label, 1, Integer::sum);
            else if (arr[i] instanceof LookupSwitchInsnNode ls) {
                jumpRefs.merge(ls.dflt, 1, Integer::sum);
                for (LabelNode l : ls.labels) jumpRefs.merge(l, 1, Integer::sum);
            } else if (arr[i] instanceof TableSwitchInsnNode ts) {
                jumpRefs.merge(ts.dflt, 1, Integer::sum);
                for (LabelNode l : ts.labels) jumpRefs.merge(l, 1, Integer::sum);
            }
        }
        if (mn.localVariables != null && !mn.localVariables.isEmpty()) return false;

        for (int i = 0; i < n; i++) {
            if (!(arr[i].getOpcode() == Opcodes.GOTO && arr[i] instanceof JumpInsnNode ji)) continue;
            LabelNode target = ji.label;
            if (jumpRefs.getOrDefault(target, 0) != 1) continue;
            Integer li = lblIdx.get(target);
            if (li == null || li == 0) continue;
            // Check no fallthrough into target (previous executable instruction must terminate control flow)
            AbstractInsnNode prev = prevExecBefore(target);
            if (prev == null) continue;
            int prevOp = prev.getOpcode();
            if (!(prevOp == Opcodes.GOTO || prevOp == Opcodes.ATHROW || prevOp == Opcodes.RETURN
                || prevOp == Opcodes.IRETURN || prevOp == Opcodes.LRETURN || prevOp == Opcodes.FRETURN
                || prevOp == Opcodes.DRETURN || prevOp == Opcodes.ARETURN
                || prevOp == Opcodes.LOOKUPSWITCH || prevOp == Opcodes.TABLESWITCH)) continue;

            // Collect block from target until first unconditional terminator (GOTO / *RETURN / ATHROW), provided no internal labels with refs
            List<AbstractInsnNode> block = new ArrayList<>();
            int k = li + 1;
            boolean ok = false;
            while (k < n) {
                AbstractInsnNode node = arr[k];
                if (node == ji) { ok = false; break; } // self-loop safety
                if (node instanceof LabelNode) { ok = false; break; } // keep only single basic block
                block.add(node);
                int op = node.getOpcode();
                if (op == Opcodes.GOTO || op == Opcodes.ATHROW || op == Opcodes.RETURN
                    || op == Opcodes.IRETURN || op == Opcodes.LRETURN || op == Opcodes.FRETURN
                    || op == Opcodes.DRETURN || op == Opcodes.ARETURN) {
                    ok = true; break;
                }
                if (node instanceof JumpInsnNode || node instanceof LookupSwitchInsnNode || node instanceof TableSwitchInsnNode) {
                    ok = false; break;
                }
                k++;
            }
            if (ok && !block.isEmpty()) {
                for (AbstractInsnNode bn : block) {
                    mn.instructions.remove(bn);
                    mn.instructions.insertBefore(ji, bn);
                }
                mn.instructions.remove(target);
                mn.instructions.remove(ji);
                stats.trivialGotosRemoved++;
                return true;
            }
        }
        return false;
    }

    static boolean removeTrivialGotosAndUnusedLabels(MethodNode mn, Stats stats) {
        boolean mod = false;
        // Remove GOTO L when L is the very next label/instruction (ignoring LineNumber/Frame/NOP/other Labels)
        AbstractInsnNode cur = mn.instructions.getFirst();
        while (cur != null) {
            AbstractInsnNode next = cur.getNext();
            if (cur.getOpcode() == Opcodes.GOTO && cur instanceof JumpInsnNode ji) {
                AbstractInsnNode p = cur.getNext();
                while (p != null && (p instanceof LineNumberNode || p instanceof FrameNode || p.getOpcode() == Opcodes.NOP || (p instanceof LabelNode && p != ji.label))) {
                    p = p.getNext();
                }
                if (p == ji.label) {
                    mn.instructions.remove(cur);
                    stats.trivialGotosRemoved++;
                    mod = true;
                }
            }
            cur = next;
        }
        // Remove unreferenced LabelNodes (allows constant folder to span consecutive ops)
        Set<LabelNode> used = new HashSet<>();
        for (AbstractInsnNode insn : mn.instructions) {
            if (insn instanceof JumpInsnNode ji) used.add(ji.label);
            else if (insn instanceof LookupSwitchInsnNode ls) { used.add(ls.dflt); used.addAll(ls.labels); }
            else if (insn instanceof TableSwitchInsnNode ts) { used.add(ts.dflt); used.addAll(ts.labels); }
        }
        if (mn.tryCatchBlocks != null) {
            for (TryCatchBlockNode tcb : mn.tryCatchBlocks) {
                used.add(tcb.start); used.add(tcb.end); used.add(tcb.handler);
            }
        }
        if (mn.localVariables != null) {
            for (LocalVariableNode lv : mn.localVariables) {
                used.add(lv.start); used.add(lv.end);
            }
        }
        cur = mn.instructions.getFirst();
        while (cur != null) {
            AbstractInsnNode next = cur.getNext();
            if (cur instanceof LabelNode l && !used.contains(l)) {
                mn.instructions.remove(l);
                mod = true;
            }
            cur = next;
        }
        return mod;
    }

    // ==================== Pass 2C: Dead Local Store Elimination ====================

    static boolean eliminateDeadStores(MethodNode mn, Stats stats) {
        int paramSlots = ((mn.access & Opcodes.ACC_STATIC) != 0) ? 0 : 1;
        for (Type t : Type.getArgumentTypes(mn.desc)) paramSlots += t.getSize();

        boolean anyChanged = false;
        for (int round = 0; round < 5; round++) {
            Set<Integer> readVars = new HashSet<>();
            for (AbstractInsnNode insn : mn.instructions) {
                int op = insn.getOpcode();
                if (insn instanceof VarInsnNode vi && (op == Opcodes.ILOAD || op == Opcodes.LLOAD
                    || op == Opcodes.FLOAD || op == Opcodes.DLOAD || op == Opcodes.ALOAD || op == Opcodes.RET)) {
                    readVars.add(vi.var);
                } else if (insn instanceof IincInsnNode ii) {
                    readVars.add(ii.var);
                }
            }
            boolean mod = false;
            AbstractInsnNode cur = mn.instructions.getFirst();
            while (cur != null) {
                AbstractInsnNode next = cur.getNext();
                int op = cur.getOpcode();
                if (cur instanceof VarInsnNode vi && vi.var >= paramSlots
                    && (op == Opcodes.ISTORE || op == Opcodes.LSTORE || op == Opcodes.FSTORE || op == Opcodes.DSTORE || op == Opcodes.ASTORE)
                    && !readVars.contains(vi.var)) {
                    AbstractInsnNode prev = prevExecBefore(cur);
                    if (prev != null && noLabelsBetween(prev, cur) && isPureSinglePush(prev)) {
                        mn.instructions.remove(prev);
                        mn.instructions.remove(cur);
                    } else {
                        int popOp = (op == Opcodes.LSTORE || op == Opcodes.DSTORE) ? Opcodes.POP2 : Opcodes.POP;
                        mn.instructions.set(cur, new InsnNode(popOp));
                    }
                    stats.deadStoresRemoved++;
                    mod = true;
                    anyChanged = true;
                } else if (cur instanceof IincInsnNode ii && ii.var >= paramSlots && !readVars.contains(ii.var)) {
                    mn.instructions.remove(cur);
                    stats.deadStoresRemoved++;
                    mod = true;
                    anyChanged = true;
                }
                cur = next;
            }
            if (!mod) break;
        }
        return anyChanged;
    }

    static boolean isPureSinglePush(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        return (op >= Opcodes.ACONST_NULL && op <= Opcodes.LDC) || op == Opcodes.GETSTATIC;
    }

    // ==================== Pass 2D: Isolated Sandbox String Decryption ====================

    static final AtomicInteger SANDBOX_ID = new AtomicInteger(1);

    static boolean hasStringDecryptor(ClassNode cn) {
        for (MethodNode mn : cn.methods) {
            if ("o0Oo000O0oO".equals(mn.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(mn.desc)
                && (mn.access & Opcodes.ACC_STATIC) != 0 && mn.instructions.size() > 0) {
                return true;
            }
        }
        return false;
    }

    static boolean isJdkType(String internal) {
        return internal.startsWith("java/") || internal.startsWith("javax/") || internal.startsWith("[");
    }

    static class SandboxLoader extends ClassLoader {
        final Map<String, byte[]> defs = new HashMap<>();
        SandboxLoader() { super(DeobfPass2.class.getClassLoader()); }
        Class<?> loadBytes(String dotName, byte[] b) {
            return defineClass(dotName, b, 0, b.length);
        }
        @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
            byte[] b = defs.get(name);
            if (b != null) return defineClass(name, b, 0, b.length);
            // Generate a tiny empty stub for non-JDK classes (e.g. aar, net/minecraft/client/network/r)
            String internal = name.replace('.', '/');
            ClassWriter cw = new ClassWriter(0);
            cw.visit(Opcodes.V21, Opcodes.ACC_PUBLIC, internal, null, "java/lang/Object", null);
            MethodVisitor mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
            mv.visitCode();
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
            mv.visitInsn(Opcodes.RETURN);
            mv.visitMaxs(1, 1);
            mv.visitEnd();
            // Also provide (String, String)V constructor for aar stub if needed
            mv = cw.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", null, null);
            mv.visitCode();
            mv.visitVarInsn(Opcodes.ALOAD, 0);
            mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
            mv.visitInsn(Opcodes.RETURN);
            mv.visitMaxs(1, 3);
            mv.visitEnd();
            cw.visitEnd();
            byte[] sb = cw.toByteArray();
            return defineClass(name, sb, 0, sb.length);
        }
    }

    static boolean isSafeClinitForSandbox(ClassNode cn, MethodNode clinit) {
        for (AbstractInsnNode insn : clinit.instructions) {
            if (insn instanceof MethodInsnNode mi) {
                if ("java/lang/System".equals(mi.owner) && "exit".equals(mi.name)) return false;
                if ("java/lang/Runtime".equals(mi.owner)) return false;
            }
        }
        return true;
    }

    static boolean decryptClassStrings(ClassNode cn, Set<String> extFields, Set<String> extMethods, Stats stats) {
        // 1. Identify pure helper methods + static fields needed for string decoding
        String sbInternal = "sandbox/StrBox" + SANDBOX_ID.getAndIncrement();
        String sbDot = sbInternal.replace('/', '.');

        ClassNode box = new ClassNode(Opcodes.ASM9);
        box.visit(Opcodes.V21, Opcodes.ACC_PUBLIC, sbInternal, null, "java/lang/Object", null);

        Set<String> copiedFields = new HashSet<>();
        for (FieldNode fn : cn.fields) {
            if ((fn.access & Opcodes.ACC_STATIC) == 0) continue;
            // Only keep JDK-compatible static fields (convert self-type to Object)
            String desc = fn.desc.replace("L" + cn.name + ";", "Ljava/lang/Object;");
            if (!desc.startsWith("[") && desc.startsWith("L") && !isJdkType(desc.substring(1, desc.length() - 1))) {
                desc = "Ljava/lang/Object;";
            }
            box.fields.add(new FieldNode(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, fn.name, desc, null, fn.value));
            copiedFields.add(fn.name);
        }

        // Copy <clinit> (if safe), 0OOOoo00o0()V, and o0Oo000O0oO(int, String)
        Set<String> allowedMethods = new HashSet<>();
        for (MethodNode mn : cn.methods) {
            if ("<clinit>".equals(mn.name) || "0OOOoo00o0".equals(mn.name)
                || ("o0Oo000O0oO".equals(mn.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(mn.desc))) {
                allowedMethods.add(mn.name + mn.desc);
            }
        }

        for (MethodNode mn : cn.methods) {
            if (!allowedMethods.contains(mn.name + mn.desc)) continue;
            if ("<clinit>".equals(mn.name) && !isSafeClinitForSandbox(cn, mn)) return false;

            MethodNode copy = new MethodNode(Opcodes.ASM9, Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                mn.name, mn.desc, null, null);
            Map<LabelNode, LabelNode> lblMap = new IdentityHashMap<>();
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof LabelNode l) lblMap.put(l, new LabelNode());
            }
            if (mn.tryCatchBlocks != null) {
                for (TryCatchBlockNode tcb : mn.tryCatchBlocks) {
                    copy.tryCatchBlocks.add(new TryCatchBlockNode(
                        lblMap.get(tcb.start), lblMap.get(tcb.end), lblMap.get(tcb.handler), tcb.type));
                }
            }

            // Copy instructions, rewriting cn.name -> sbInternal, and sanitizing `new cn(...)` / `cn.E()` / enum writes in <clinit>
            AbstractInsnNode[] insns = mn.instructions.toArray();
            for (int i = 0; i < insns.length; i++) {
                AbstractInsnNode insn = insns[i];
                if (insn instanceof FrameNode || insn instanceof LineNumberNode) continue;

                // Rewrite `NEW cn; DUP; ... INVOKESPECIAL cn.<init>(...)` if <clinit> initializes enum constant `a = new a(...)`
                if ("<clinit>".equals(mn.name) && insn instanceof TypeInsnNode ti && ti.getOpcode() == Opcodes.NEW && ti.desc.equals(cn.name)) {
                    // Replace self-instantiation inside enum <clinit> with Object()
                    copy.instructions.add(new TypeInsnNode(Opcodes.NEW, "java/lang/Object"));
                    continue;
                }
                if ("<clinit>".equals(mn.name) && insn instanceof MethodInsnNode mi && mi.owner.equals(cn.name)) {
                    if ("<init>".equals(mi.name)) {
                        // pop args before invoking Object.<init>()
                        Type[] aTypes = Type.getArgumentTypes(mi.desc);
                        for (int k = aTypes.length - 1; k >= 0; k--) {
                            copy.instructions.add(new InsnNode(aTypes[k].getSize() == 2 ? Opcodes.POP2 : Opcodes.POP));
                        }
                        copy.instructions.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false));
                        continue;
                    }
                    if (!allowedMethods.contains(mi.name + mi.desc)) {
                        // e.g. a.E()[La; -> push null
                        Type[] aTypes = Type.getArgumentTypes(mi.desc);
                        for (int k = aTypes.length - 1; k >= 0; k--) {
                            copy.instructions.add(new InsnNode(aTypes[k].getSize() == 2 ? Opcodes.POP2 : Opcodes.POP));
                        }
                        if (mi.getOpcode() != Opcodes.INVOKESTATIC) copy.instructions.add(new InsnNode(Opcodes.POP));
                        Type ret = Type.getReturnType(mi.desc);
                        if (ret.getSort() != Type.VOID) copy.instructions.add(new InsnNode(Opcodes.ACONST_NULL));
                        continue;
                    }
                }
                if (insn instanceof FieldInsnNode fi && fi.owner.equals(cn.name)) {
                    String fDesc = fi.desc.replace("L" + cn.name + ";", "Ljava/lang/Object;");
                    if (!fDesc.startsWith("[") && fDesc.startsWith("L") && !isJdkType(fDesc.substring(1, fDesc.length() - 1))) {
                        fDesc = "Ljava/lang/Object;";
                    }
                    if (!copiedFields.contains(fi.name)) return false;
                    copy.instructions.add(new FieldInsnNode(fi.getOpcode(), sbInternal, fi.name, fDesc));
                    continue;
                }
                if (insn instanceof MethodInsnNode mi && mi.owner.equals(cn.name)) {
                    copy.instructions.add(new MethodInsnNode(mi.getOpcode(), sbInternal, mi.name, mi.desc, false));
                    continue;
                }
                copy.instructions.add(insn.clone(lblMap));
            }
            box.methods.add(copy);
        }

        byte[] boxBytes;
        try {
            ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);
            box.accept(cw);
            boxBytes = cw.toByteArray();
        } catch (Throwable ex) {
            System.err.println("[Pass2] WARN: sandbox compile failed for " + cn.name + ": " + ex);
            return false;
        }

        Class<?> loaded;
        Method decMethod;
        Map<String, Object[]> objPools = new HashMap<>();
        Map<String, String[]> strPools = new HashMap<>();
        Map<String, String> staticStrValues = new HashMap<>();
        try {
            SandboxLoader loader = new SandboxLoader();
            loaded = loader.loadBytes(sbDot, boxBytes);
            decMethod = loaded.getMethod("o0Oo000O0oO", int.class, String.class);
            for (var f : loaded.getFields()) {
                Object v = f.get(null);
                if (v instanceof String s) staticStrValues.put(f.getName(), s);
                else if (v instanceof String[] sa) strPools.put(f.getName(), sa);
                else if (v instanceof Object[] oa) objPools.put(f.getName(), oa);
            }
        } catch (Throwable ex) {
            System.err.println("[Pass2] WARN: sandbox load/init failed for " + cn.name + ": " + ex);
            return false;
        }

        // Count writes to static String fields outside <clinit> (and external refs)
        Set<String> nonConstStrFields = new HashSet<>();
        for (FieldNode fn : cn.fields) {
            if (extFields.contains(cn.name + "." + fn.name + ":" + fn.desc)) nonConstStrFields.add(fn.name);
        }
        for (MethodNode mn : cn.methods) {
            if ("<clinit>".equals(mn.name)) continue;
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof FieldInsnNode fi && fi.getOpcode() == Opcodes.PUTSTATIC && fi.owner.equals(cn.name)) {
                    nonConstStrFields.add(fi.name);
                }
            }
        }

        boolean changed = false;
        for (MethodNode mn : cn.methods) {
            if (mn.instructions.size() == 0) continue;
            // Do not strip calls inside o0Oo000O0oO or <clinit> itself until callsites outside are done? No, replacing in methods is fine!
            if ("o0Oo000O0oO".equals(mn.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(mn.desc)) continue;

            // Replace: <constInt>; <Ldc String>; INVOKESTATIC cn.o0Oo000O0oO(ILjava/lang/String;)Ljava/lang/String;
            AbstractInsnNode[] arr = mn.instructions.toArray();
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKESTATIC
                    && mi.owner.equals(cn.name) && "o0Oo000O0oO".equals(mi.name)
                    && "(ILjava/lang/String;)Ljava/lang/String;".equals(mi.desc)) {
                    AbstractInsnNode pStr = prevExecBefore(arr[i]);
                    AbstractInsnNode pInt = pStr == null ? null : prevExecBefore(pStr);
                    Integer keyInt = pInt == null ? null : getConstInt(pInt);
                    String cipher = (pStr instanceof LdcInsnNode l && l.cst instanceof String s) ? s : null;
                    if (keyInt != null && cipher != null && noLabelsBetween(pInt, arr[i])) {
                        try {
                            String plain = (String) decMethod.invoke(null, keyInt, cipher);
                            if (plain != null) {
                                replaceSpan(mn.instructions, pInt, arr[i], new LdcInsnNode(plain));
                                stats.stringsDecrypted++;
                                changed = true;
                            }
                        } catch (Throwable ignored) {}
                    }
                }
            }

            // Do not inline pool reads inside <clinit> BEFORE pool is initialized! Skip <clinit> pool inlining, only inline in non-<clinit> methods!
            if ("<clinit>".equals(mn.name)) continue;

            // Replace: GETSTATIC cn.poolArr:[Ljava/lang/Object; <constInt>; AALOAD; CHECKCAST java/lang/String -> LDC plain
            //      or: GETSTATIC cn.poolArr:[Ljava/lang/String; <constInt>; AALOAD -> LDC plain
            arr = mn.instructions.toArray();
            for (int i = 0; i + 2 < arr.length; i++) {
                if (!(arr[i] instanceof FieldInsnNode fi && fi.getOpcode() == Opcodes.GETSTATIC && fi.owner.equals(cn.name))) continue;
                AbstractInsnNode n1 = nextExec(arr[i]);
                AbstractInsnNode n2 = n1 == null ? null : nextExec(n1);
                if (n1 == null || n2 == null || n2.getOpcode() != Opcodes.AALOAD || !noLabelsBetween(arr[i], n2)) continue;
                Integer idx = getConstInt(n1);
                if (idx == null || idx < 0) continue;

                if ("[Ljava/lang/Object;".equals(fi.desc)) {
                    Object[] oa = objPools.get(fi.name);
                    AbstractInsnNode n3 = nextExec(n2);
                    if (oa != null && idx < oa.length && oa[idx] instanceof String plain
                        && n3 instanceof TypeInsnNode ti && ti.getOpcode() == Opcodes.CHECKCAST
                        && "java/lang/String".equals(ti.desc) && noLabelsBetween(n2, n3)) {
                        replaceSpan(mn.instructions, arr[i], n3, new LdcInsnNode(plain));
                        stats.stringsDecrypted++;
                        changed = true;
                    }
                } else if ("[Ljava/lang/String;".equals(fi.desc)) {
                    String[] sa = strPools.get(fi.name);
                    if (sa != null && idx < sa.length && sa[idx] != null) {
                        replaceSpan(mn.instructions, arr[i], n2, new LdcInsnNode(sa[idx]));
                        stats.stringsDecrypted++;
                        changed = true;
                    }
                }
            }

            // Replace GETSTATIC cn.<constStrField>:Ljava/lang/String; ONLY for obfuscated-named static String fields initialized solely in <clinit>
            arr = mn.instructions.toArray();
            for (AbstractInsnNode insn : arr) {
                if (insn instanceof FieldInsnNode fi && fi.getOpcode() == Opcodes.GETSTATIC
                    && fi.owner.equals(cn.name) && "Ljava/lang/String;".equals(fi.desc)
                    && !nonConstStrFields.contains(fi.name) && isObfStringFieldName(fi.name)) {
                    String plain = staticStrValues.get(fi.name);
                    if (plain != null) {
                        mn.instructions.set(insn, new LdcInsnNode(plain));
                        stats.clinitStringsInlined++;
                        changed = true;
                    }
                }
            }
        }
        if (changed) stats.classesDecrypted++;
        return changed;
    }

    static boolean isObfStringFieldName(String name) {
        if (name.length() >= 8) {
            for (int i = 0; i < name.length(); i++) {
                char c = name.charAt(i);
                if (c != '0' && c != 'o' && c != 'O') return false;
            }
            return true;
        }
        return false;
    }

    static void pruneUnusedPoolsAndDecryptors(ClassNode cn, Map<String, int[]> intPools,
            Set<String> extFields, Set<String> extMethods, Stats stats) {
        // Check ALL methods except o0Oo000O0oO itself so <clinit> callsites keep decryptor alive if still needed
        Set<String> usedFields = new HashSet<>();
        Set<String> usedMethods = new HashSet<>();
        for (MethodNode mn : cn.methods) {
            if ("0OOOoo00o0".equals(mn.name) && "()V".equals(mn.desc)) continue;
            if ("o0Oo000O0oO".equals(mn.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(mn.desc)) continue;
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof FieldInsnNode fi && fi.owner.equals(cn.name)) usedFields.add(fi.name);
                if (insn instanceof MethodInsnNode mi && mi.owner.equals(cn.name)) usedMethods.add(mi.name + mi.desc);
            }
        }

        boolean decryptorUnused = !usedMethods.contains("o0Oo000O0oO(ILjava/lang/String;)Ljava/lang/String;")
            && !extMethods.contains(cn.name + ".o0Oo000O0oO(ILjava/lang/String;)Ljava/lang/String;");

        if (decryptorUnused && hasStringDecryptor(cn)) {
            cn.methods.removeIf(m -> "o0Oo000O0oO".equals(m.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(m.desc));
            stats.deadDecryptorsPruned++;
        }

        // Prune dead int[] pools not read by any method (including <clinit>) and not referenced externally
        for (String f : new HashSet<>(intPools.keySet())) {
            if (usedFields.contains(f) || extFields.contains(cn.name + "." + f + ":[I")) continue;
            cn.fields.removeIf(fn -> fn.name.equals(f));
            for (MethodNode m : cn.methods) {
                Iterator<AbstractInsnNode> it = m.instructions.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof MethodInsnNode mi && mi.owner.equals(cn.name) && "0OOOoo00o0".equals(mi.name) && "()V".equals(mi.desc)) {
                        it.remove();
                    }
                }
            }
            cn.methods.removeIf(m -> "0OOOoo00o0".equals(m.name) && "()V".equals(m.desc));
        }
    }

    // ==================== Shared Pass1 Helpers (Folding & Int Pools) ====================

    static Integer getConstInt(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        return switch (op) {
            case Opcodes.ICONST_M1 -> -1;
            case Opcodes.ICONST_0 -> 0;
            case Opcodes.ICONST_1 -> 1;
            case Opcodes.ICONST_2 -> 2;
            case Opcodes.ICONST_3 -> 3;
            case Opcodes.ICONST_4 -> 4;
            case Opcodes.ICONST_5 -> 5;
            case Opcodes.BIPUSH, Opcodes.SIPUSH -> ((IntInsnNode) insn).operand;
            case Opcodes.LDC -> (((LdcInsnNode) insn).cst instanceof Integer iv) ? iv : null;
            default -> null;
        };
    }

    static Long getConstLong(AbstractInsnNode insn) {
        int op = insn.getOpcode();
        if (op == Opcodes.LCONST_0) return 0L;
        if (op == Opcodes.LCONST_1) return 1L;
        if (op == Opcodes.LDC && ((LdcInsnNode) insn).cst instanceof Long lv) return lv;
        return null;
    }

    static AbstractInsnNode makeIntInsn(int v) {
        return switch (v) {
            case -1 -> new InsnNode(Opcodes.ICONST_M1);
            case 0 -> new InsnNode(Opcodes.ICONST_0);
            case 1 -> new InsnNode(Opcodes.ICONST_1);
            case 2 -> new InsnNode(Opcodes.ICONST_2);
            case 3 -> new InsnNode(Opcodes.ICONST_3);
            case 4 -> new InsnNode(Opcodes.ICONST_4);
            case 5 -> new InsnNode(Opcodes.ICONST_5);
            default -> {
                if (v >= Byte.MIN_VALUE && v <= Byte.MAX_VALUE) yield new IntInsnNode(Opcodes.BIPUSH, v);
                if (v >= Short.MIN_VALUE && v <= Short.MAX_VALUE) yield new IntInsnNode(Opcodes.SIPUSH, v);
                yield new LdcInsnNode(v);
            }
        };
    }

    static AbstractInsnNode makeLongInsn(long v) {
        if (v == 0L) return new InsnNode(Opcodes.LCONST_0);
        if (v == 1L) return new InsnNode(Opcodes.LCONST_1);
        return new LdcInsnNode(v);
    }

    static AbstractInsnNode makeConstInsn(Object val) {
        if (val instanceof Integer iv) return makeIntInsn(iv);
        if (val instanceof Long lv) return makeLongInsn(lv);
        if (val instanceof Float fv) {
            if (Float.floatToRawIntBits(fv) == 0) return new InsnNode(Opcodes.FCONST_0);
            if (fv == 1.0f) return new InsnNode(Opcodes.FCONST_1);
            if (fv == 2.0f) return new InsnNode(Opcodes.FCONST_2);
            return new LdcInsnNode(fv);
        }
        if (val instanceof Double dv) {
            if (Double.doubleToRawLongBits(dv) == 0L) return new InsnNode(Opcodes.DCONST_0);
            if (dv == 1.0d) return new InsnNode(Opcodes.DCONST_1);
            return new LdcInsnNode(dv);
        }
        throw new IllegalArgumentException("Unexpected const: " + val);
    }

    static class CItem {
        final Object val;
        final AbstractInsnNode start;
        final AbstractInsnNode end;
        CItem(Object val, AbstractInsnNode s, AbstractInsnNode e) {
            this.val = val; this.start = s; this.end = e;
        }
    }

    static boolean replaceSpan(InsnList list, AbstractInsnNode start, AbstractInsnNode end, AbstractInsnNode replacement) {
        for (AbstractInsnNode p = start.getNext(); p != null && p != end; p = p.getNext()) {
            if (p instanceof LabelNode) return false;
        }
        if (end instanceof LabelNode) return false;
        list.insertBefore(start, replacement);
        AbstractInsnNode p = start;
        while (p != null) {
            AbstractInsnNode nx = p.getNext();
            list.remove(p);
            if (p == end) break;
            p = nx;
        }
        return true;
    }

    static boolean noLabelsBetween(AbstractInsnNode a, AbstractInsnNode b) {
        AbstractInsnNode p = a.getNext();
        while (p != null && p != b) {
            if (p instanceof LabelNode) return false;
            p = p.getNext();
        }
        return p == b;
    }

    static AbstractInsnNode nextExec(AbstractInsnNode n) {
        AbstractInsnNode p = n.getNext();
        while (p != null && (p instanceof LabelNode || p instanceof LineNumberNode || p instanceof FrameNode || p.getOpcode() == Opcodes.NOP)) {
            p = p.getNext();
        }
        return p;
    }

    static AbstractInsnNode prevExecBefore(AbstractInsnNode n) {
        AbstractInsnNode p = n.getPrevious();
        while (p != null && (p instanceof LineNumberNode || p instanceof FrameNode || p.getOpcode() == Opcodes.NOP)) {
            p = p.getPrevious();
        }
        return p;
    }

    static boolean adjacentInsn(AbstractInsnNode a, AbstractInsnNode b) {
        AbstractInsnNode p = a.getNext();
        while (p != null && p != b) {
            if (p instanceof LabelNode || p.getOpcode() >= 0) return false;
            p = p.getNext();
        }
        return p == b;
    }

    static boolean foldConstants(String owner, MethodNode mn, Map<String, int[]> pools, Stats stats) {
        final CItem NON_CONST = new CItem(null, null, null);
        boolean anyChanged = false;
        boolean roundChanged = true;
        while (roundChanged) {
            roundChanged = false;
            Deque<CItem> stack = new ArrayDeque<>();
            AbstractInsnNode cur = mn.instructions.getFirst();
            while (cur != null) {
                AbstractInsnNode next = cur.getNext();
                if (cur instanceof LabelNode) { stack.clear(); cur = next; continue; }
                if (cur instanceof LineNumberNode || cur instanceof FrameNode || cur.getOpcode() == Opcodes.NOP) { cur = next; continue; }

                int op = cur.getOpcode();
                Integer ci = getConstInt(cur);
                if (ci != null) { stack.push(new CItem(ci, cur, cur)); cur = next; continue; }
                Long cl = getConstLong(cur);
                if (cl != null) { stack.push(new CItem(cl, cur, cur)); cur = next; continue; }

                if (op == Opcodes.DUP && !stack.isEmpty() && stack.peek() != NON_CONST && !(stack.peek().val instanceof Long)) {
                    CItem top = stack.peek();
                    AbstractInsnNode cloneInsn = makeConstInsn(top.val);
                    mn.instructions.set(cur, cloneInsn);
                    stack.push(new CItem(top.val, cloneInsn, cloneInsn));
                    roundChanged = true; anyChanged = true; cur = next; continue;
                }

                if (op == Opcodes.SWAP && stack.size() >= 2) {
                    CItem b = stack.pop(), a = stack.pop();
                    if (a != NON_CONST && b != NON_CONST && !(a.val instanceof Long) && !(b.val instanceof Long)
                        && adjacentInsn(a.end, b.start) && noLabelsBetween(a.start, cur)) {
                        AbstractInsnNode pB = makeConstInsn(b.val), pA = makeConstInsn(a.val);
                        mn.instructions.insertBefore(a.start, pB);
                        mn.instructions.insertBefore(a.start, pA);
                        AbstractInsnNode p = a.start;
                        while (p != null) { AbstractInsnNode nx = p.getNext(); mn.instructions.remove(p); if (p == cur) break; p = nx; }
                        stack.push(new CItem(b.val, pB, pB));
                        stack.push(new CItem(a.val, pA, pA));
                        roundChanged = true; anyChanged = true; cur = next; continue;
                    } else { stack.push(a); stack.push(b); }
                }

                if (op == Opcodes.IALOAD && !stack.isEmpty() && stack.peek() != NON_CONST) {
                    CItem idxItem = stack.peek();
                    AbstractInsnNode gs = prevExecBefore(idxItem.start);
                    if (gs instanceof FieldInsnNode fi && fi.getOpcode() == Opcodes.GETSTATIC
                        && fi.owner.equals(owner) && "[I".equals(fi.desc)
                        && noLabelsBetween(gs, cur) && adjacentInsn(gs, idxItem.start) && adjacentInsn(idxItem.end, cur)) {
                        int[] pool = pools.get(fi.name);
                        if (pool != null && idxItem.val instanceof Integer idxVal && idxVal >= 0 && idxVal < pool.length) {
                            AbstractInsnNode rep = makeIntInsn(pool[idxVal]);
                            if (replaceSpan(mn.instructions, gs, cur, rep)) {
                                stack.pop();
                                if (!stack.isEmpty()) stack.pop();
                                stack.push(new CItem(pool[idxVal], rep, rep));
                                stats.poolReadsFolded++;
                                roundChanged = true; anyChanged = true; cur = next; continue;
                            }
                        }
                    }
                }

                if (!stack.isEmpty() && stack.peek() != NON_CONST) {
                    Object res = evalUnary(cur, stack.peek().val);
                    if (res != null) {
                        CItem a = stack.pop();
                        AbstractInsnNode rep = makeConstInsn(res);
                        if (replaceSpan(mn.instructions, a.start, cur, rep)) {
                            if (res instanceof Integer || res instanceof Long) stack.push(new CItem(res, rep, rep));
                            else stack.clear();
                            stats.constExprFolded++;
                            roundChanged = true; anyChanged = true; cur = next; continue;
                        } else stack.push(a);
                    }
                }

                if (stack.size() >= 2) {
                    CItem b = stack.pop(), a = stack.pop();
                    if (a != NON_CONST && b != NON_CONST && adjacentInsn(a.end, b.start) && adjacentInsn(b.end, cur)) {
                        Object res = evalBinary(op, a.val, b.val);
                        if (res != null) {
                            AbstractInsnNode rep = makeConstInsn(res);
                            if (replaceSpan(mn.instructions, a.start, cur, rep)) {
                                stack.push(new CItem(res, rep, rep));
                                stats.constExprFolded++;
                                roundChanged = true; anyChanged = true; cur = next; continue;
                            }
                        }
                    }
                    stack.push(a); stack.push(b);
                }

                if (op == Opcodes.GETSTATIC) stack.push(NON_CONST);
                else stack.clear();
                cur = next;
            }
        }
        return anyChanged;
    }

    static Object evalUnary(AbstractInsnNode insn, Object a) {
        int op = insn.getOpcode();
        if (a instanceof Integer x) {
            if (op == Opcodes.INEG) return -x;
            if (op == Opcodes.I2L) return (long) x;
            if (op == Opcodes.I2B) return (int) (byte) (int) x;
            if (op == Opcodes.I2C) return (int) (char) (int) x;
            if (op == Opcodes.I2S) return (int) (short) (int) x;
            if (insn instanceof MethodInsnNode mi && "java/lang/Float".equals(mi.owner)
                && "intBitsToFloat".equals(mi.name) && "(I)F".equals(mi.desc)) return Float.intBitsToFloat(x);
        }
        if (a instanceof Long x) {
            if (op == Opcodes.LNEG) return -x;
            if (op == Opcodes.L2I) return (int) (long) x;
            if (insn instanceof MethodInsnNode mi && "java/lang/Double".equals(mi.owner)
                && "longBitsToDouble".equals(mi.name) && "(J)D".equals(mi.desc)) return Double.longBitsToDouble(x);
        }
        return null;
    }

    static Object evalBinary(int op, Object a, Object b) {
        if (a instanceof Integer x && b instanceof Integer y) {
            return switch (op) {
                case Opcodes.IADD -> x + y;
                case Opcodes.ISUB -> x - y;
                case Opcodes.IMUL -> x * y;
                case Opcodes.IDIV -> y == 0 ? null : x / y;
                case Opcodes.IREM -> y == 0 ? null : x % y;
                case Opcodes.ISHL -> x << y;
                case Opcodes.ISHR -> x >> y;
                case Opcodes.IUSHR -> x >>> y;
                case Opcodes.IAND -> x & y;
                case Opcodes.IOR -> x | y;
                case Opcodes.IXOR -> x ^ y;
                default -> null;
            };
        }
        if (a instanceof Long x && b instanceof Integer y) {
            return switch (op) {
                case Opcodes.LSHL -> x << y;
                case Opcodes.LSHR -> x >> y;
                case Opcodes.LUSHR -> x >>> y;
                default -> null;
            };
        }
        if (a instanceof Long x && b instanceof Long y) {
            return switch (op) {
                case Opcodes.LADD -> x + y;
                case Opcodes.LSUB -> x - y;
                case Opcodes.LMUL -> x * y;
                case Opcodes.LAND -> x & y;
                case Opcodes.LOR -> x | y;
                case Opcodes.LXOR -> x ^ y;
                default -> null;
            };
        }
        return null;
    }

    static Map<String, int[]> recoverPools(ClassNode cn) {
        Map<String, int[]> pools = new HashMap<>();
        Set<String> intArrFields = new HashSet<>();
        for (FieldNode fn : cn.fields) {
            if ((fn.access & Opcodes.ACC_STATIC) != 0 && "[I".equals(fn.desc)) intArrFields.add(fn.name);
        }
        if (intArrFields.isEmpty()) return pools;
        for (MethodNode mn : cn.methods) {
            if ((mn.access & Opcodes.ACC_STATIC) == 0 || !"()V".equals(mn.desc) || "<clinit>".equals(mn.name)) continue;
            if (!isPureIntPoolInit(cn.name, intArrFields, mn)) continue;
            Map<String, int[]> out = simulateIntPoolInit(mn);
            if (out != null) pools.putAll(out);
        }
        return pools;
    }

    static boolean isPureIntPoolInit(String owner, Set<String> intArrFields, MethodNode mn) {
        boolean hasPut = false;
        for (AbstractInsnNode insn : mn.instructions) {
            int op = insn.getOpcode();
            if (op < 0) continue;
            if (insn instanceof MethodInsnNode || insn instanceof InvokeDynamicInsnNode || insn instanceof TypeInsnNode) return false;
            if (insn instanceof FieldInsnNode fi) {
                if (!fi.owner.equals(owner) || !intArrFields.contains(fi.name)) return false;
                if (op == Opcodes.PUTSTATIC) hasPut = true;
                else if (op != Opcodes.GETSTATIC) return false;
            }
            if (op == Opcodes.NEWARRAY && ((IntInsnNode) insn).operand != Opcodes.T_INT) return false;
            if (op == Opcodes.ATHROW || op == Opcodes.AALOAD || op == Opcodes.AASTORE) return false;
        }
        return hasPut;
    }

    static Map<String, int[]> simulateIntPoolInit(MethodNode mn) {
        AbstractInsnNode[] arr = mn.instructions.toArray();
        Map<LabelNode, Integer> lblIdx = new HashMap<>();
        for (int i = 0; i < arr.length; i++) if (arr[i] instanceof LabelNode l) lblIdx.put(l, i);
        Map<String, int[]> statics = new HashMap<>();
        Object[] locals = new Object[Math.max(32, mn.maxLocals + 8)];
        Deque<Object> st = new ArrayDeque<>();
        int pc = 0, steps = 0;
        while (pc >= 0 && pc < arr.length) {
            if (++steps > 500_000) return null;
            AbstractInsnNode insn = arr[pc];
            int op = insn.getOpcode();
            if (op < 0 || op == Opcodes.NOP) { pc++; continue; }
            switch (op) {
                case Opcodes.ACONST_NULL -> st.push(null);
                case Opcodes.ICONST_M1 -> st.push(-1);
                case Opcodes.ICONST_0 -> st.push(0);
                case Opcodes.ICONST_1 -> st.push(1);
                case Opcodes.ICONST_2 -> st.push(2);
                case Opcodes.ICONST_3 -> st.push(3);
                case Opcodes.ICONST_4 -> st.push(4);
                case Opcodes.ICONST_5 -> st.push(5);
                case Opcodes.BIPUSH, Opcodes.SIPUSH -> st.push(((IntInsnNode) insn).operand);
                case Opcodes.LDC -> {
                    Object c = ((LdcInsnNode) insn).cst;
                    if (!(c instanceof Integer)) return null;
                    st.push(c);
                }
                case Opcodes.ILOAD, Opcodes.ALOAD -> st.push(locals[((VarInsnNode) insn).var]);
                case Opcodes.ISTORE, Opcodes.ASTORE -> locals[((VarInsnNode) insn).var] = st.pop();
                case Opcodes.IINC -> { IincInsnNode ii = (IincInsnNode) insn; locals[ii.var] = ((Integer) locals[ii.var]) + ii.incr; }
                case Opcodes.NEWARRAY -> st.push(new int[(Integer) st.pop()]);
                case Opcodes.ARRAYLENGTH -> st.push(((int[]) st.pop()).length);
                case Opcodes.IASTORE -> { int v = (Integer) st.pop(); int i = (Integer) st.pop(); ((int[]) st.pop())[i] = v; }
                case Opcodes.IALOAD -> { int i = (Integer) st.pop(); st.push(((int[]) st.pop())[i]); }
                case Opcodes.DUP -> st.push(st.peek());
                case Opcodes.POP -> st.pop();
                case Opcodes.SWAP -> { Object b = st.pop(); Object a = st.pop(); st.push(b); st.push(a); }
                case Opcodes.IADD -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() + b); }
                case Opcodes.ISUB -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() - b); }
                case Opcodes.IMUL -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() * b); }
                case Opcodes.IDIV -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() / b); }
                case Opcodes.IREM -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() % b); }
                case Opcodes.INEG -> st.push(-(Integer) st.pop());
                case Opcodes.ISHL -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() << b); }
                case Opcodes.ISHR -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() >> b); }
                case Opcodes.IUSHR -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() >>> b); }
                case Opcodes.IAND -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() & b); }
                case Opcodes.IOR -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() | b); }
                case Opcodes.IXOR -> { int b = (Integer) st.pop(); st.push((Integer) st.pop() ^ b); }
                case Opcodes.GETSTATIC -> st.push(statics.get(((FieldInsnNode) insn).name));
                case Opcodes.PUTSTATIC -> statics.put(((FieldInsnNode) insn).name, (int[]) st.pop());
                case Opcodes.GOTO -> { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; }
                case Opcodes.IFEQ -> { int v = (Integer) st.pop(); if (v == 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IFNE -> { int v = (Integer) st.pop(); if (v != 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IFLT -> { int v = (Integer) st.pop(); if (v < 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IFGE -> { int v = (Integer) st.pop(); if (v >= 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IFGT -> { int v = (Integer) st.pop(); if (v > 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IFLE -> { int v = (Integer) st.pop(); if (v <= 0) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPEQ -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a == b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPNE -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a != b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPLT -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a < b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPGE -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a >= b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPGT -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a > b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.IF_ICMPLE -> { int b = (Integer) st.pop(); int a = (Integer) st.pop(); if (a <= b) { pc = lblIdx.get(((JumpInsnNode) insn).label); continue; } }
                case Opcodes.LOOKUPSWITCH -> {
                    int key = (Integer) st.pop();
                    LookupSwitchInsnNode ls = (LookupSwitchInsnNode) insn;
                    LabelNode tgt = ls.dflt;
                    for (int k = 0; k < ls.keys.size(); k++) if (ls.keys.get(k) == key) { tgt = ls.labels.get(k); break; }
                    pc = lblIdx.get(tgt); continue;
                }
                case Opcodes.TABLESWITCH -> {
                    int key = (Integer) st.pop();
                    TableSwitchInsnNode ts = (TableSwitchInsnNode) insn;
                    LabelNode tgt = (key >= ts.min && key <= ts.max) ? ts.labels.get(key - ts.min) : ts.dflt;
                    pc = lblIdx.get(tgt); continue;
                }
                case Opcodes.RETURN -> { return statics; }
                default -> { return null; }
            }
            pc++;
        }
        return statics;
    }

    static void cleanLocalVars(MethodNode mn) {
        if (mn.localVariables == null || mn.localVariables.isEmpty()) return;
        Map<AbstractInsnNode, Integer> pos = new IdentityHashMap<>();
        int idx = 0;
        for (AbstractInsnNode x = mn.instructions.getFirst(); x != null; x = x.getNext()) pos.put(x, idx++);
        mn.localVariables.removeIf(lv -> {
            Integer s = pos.get(lv.start), e = pos.get(lv.end);
            return s == null || e == null || s > e;
        });
    }
}
