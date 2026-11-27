import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class DeobfPass1 {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path INPUT_JAR = ROOT.resolve("libs/original-client.jar");
    static final Path LIBS_JAR = ROOT.resolve("libs/libraries-1.0.jar");
    static final Path BOOT_JAR = ROOT.resolve("libs/Rise-1.8.9.jar");
    static final Path OUTPUT_JAR = ROOT.resolve("work/client-pass1-deobf.jar");

    // In-memory hierarchy table for safe ClassWriter.COMPUTE_FRAMES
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
                    byte[] b = is.readAllBytes();
                    ClassReader cr = new ClassReader(b);
                    HIERARCHY.putIfAbsent(cr.getClassName(),
                        new TypeMeta(cr.getSuperName(), cr.getInterfaces(), (cr.getAccess() & Opcodes.ACC_INTERFACE) != 0));
                } catch (Throwable ignored) {}
            }
        }
    }

    static TypeMeta resolveMeta(String internalName) {
        TypeMeta tm = HIERARCHY.get(internalName);
        if (tm != null) return tm;
        try (InputStream is = DeobfPass1.class.getResourceAsStream("/" + internalName + ".class")) {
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
        if (target.equals(sub)) return true;
        if ("java/lang/Object".equals(target)) return true;
        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();
        queue.add(sub);
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            if (!visited.add(cur)) continue;
            if (target.equals(cur)) return true;
            TypeMeta tm = resolveMeta(cur);
            if (tm == null) continue;
            if (tm.superName != null) queue.add(tm.superName);
            Collections.addAll(queue, tm.interfaces);
        }
        return false;
    }

    static class HierarchyClassWriter extends ClassWriter {
        HierarchyClassWriter(int flags) { super(flags); }

        @Override
        protected String getCommonSuperClass(String type1, String type2) {
            if (type1.equals(type2)) return type1;
            TypeMeta m1 = resolveMeta(type1);
            TypeMeta m2 = resolveMeta(type2);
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
        int totalClasses;
        int modifiedClasses;
        int varargsFixed;
        int opaqueRemoved;
        int constBranchRemoved;
        int deadInsnsRemoved;
        int poolsRecovered;
        int poolReadsFolded;
        int constExprFolded;
        int switchJumpsUnflattened;
        int poolFieldsPruned;
        int frameErrors;
    }

    public static void main(String[] args) throws Exception {
        long t0 = System.currentTimeMillis();
        System.out.println("[Pass1] Indexing class hierarchy...");
        indexJar(INPUT_JAR);
        indexJar(LIBS_JAR);
        indexJar(BOOT_JAR);
        System.out.println("[Pass1] Indexed " + HIERARCHY.size() + " types.");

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
                    stats.totalClasses++;
                    ClassNode cn = new ClassNode(Opcodes.ASM9);
                    new ClassReader(origBytes).accept(cn, 0);

                    boolean mod = processClass(cn, stats);
                    if (mod) {
                        try {
                            HierarchyClassWriter cw = new HierarchyClassWriter(ClassWriter.COMPUTE_FRAMES);
                            cn.accept(cw);
                            outBytes = cw.toByteArray();
                            stats.modifiedClasses++;
                        } catch (Throwable ex) {
                            stats.frameErrors++;
                            System.err.println("[Pass1] WARN: COMPUTE_FRAMES failed on " + cn.name + ": " + ex);
                            outBytes = origBytes;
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
            "[Pass1] Done in %dms -> %s%n  classes=%d, modified=%d, frameErrors=%d%n" +
            "  varargsFixed=%d, opaqueRemoved=%d, constBranchRemoved=%d, deadInsnsRemoved=%d%n" +
            "  poolsRecovered=%d, poolReadsFolded=%d, constExprFolded=%d, switchJumpsUnflattened=%d, poolFieldsPruned=%d%n",
            ms, OUTPUT_JAR, stats.totalClasses, stats.modifiedClasses, stats.frameErrors,
            stats.varargsFixed, stats.opaqueRemoved, stats.constBranchRemoved, stats.deadInsnsRemoved,
            stats.poolsRecovered, stats.poolReadsFolded, stats.constExprFolded, stats.switchJumpsUnflattened, stats.poolFieldsPruned
        );
    }

    static boolean processClass(ClassNode cn, Stats stats) {
        boolean modified = false;

        // Pass 1A: malformed ACC_VARARGS
        for (MethodNode mn : cn.methods) {
            if ((mn.access & Opcodes.ACC_VARARGS) != 0) {
                Type[] args = Type.getArgumentTypes(mn.desc);
                if (args.length == 0 || args[args.length - 1].getSort() != Type.ARRAY) {
                    mn.access &= ~Opcodes.ACC_VARARGS;
                    stats.varargsFixed++;
                    modified = true;
                }
            }
        }

        boolean isHc = cn.name.startsWith("hackclient/rise/");

        // Pass 1B + 1D first pass on all methods (also cleans pool initializers)
        Map<String, int[]> recoveredPools = new HashMap<>();
        boolean passChanged = true;
        for (int iter = 0; iter < 8 && passChanged; iter++) {
            passChanged = false;

            for (MethodNode mn : cn.methods) {
                if (mn.instructions.size() == 0) continue;
                boolean mChanged = false;
                if (removeOpaqueAndConstBranches(mn, stats)) mChanged = true;
                if (pruneDeadCode(mn, stats)) mChanged = true;
                if (unflattenSwitches(mn, stats)) mChanged = true;
                if (foldConstants(cn.name, mn, recoveredPools, stats)) mChanged = true;
                if (mChanged) {
                    pruneDeadCode(mn, stats);
                    modified = true;
                    passChanged = true;
                }
            }

            if (isHc) {
                int before = recoveredPools.size();
                recoverPools(cn, recoveredPools, stats);
                if (recoveredPools.size() > before) {
                    passChanged = true;
                    modified = true;
                }
            }
        }

        // Remove dead FrameNodes on modified classes since COMPUTE_FRAMES will rebuild frames
        if (modified) {
            for (MethodNode mn : cn.methods) {
                Iterator<AbstractInsnNode> it = mn.instructions.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof FrameNode) it.remove();
                }
                cleanLocalVars(mn);
            }
            if (!recoveredPools.isEmpty()) {
                pruneUnusedPools(cn, recoveredPools, stats);
            }
        }
        return modified;
    }

    // ==================== Pass 1B: Opaque Predicates & Dead Code ====================

    static boolean removeOpaqueAndConstBranches(MethodNode mn, Stats stats) {
        boolean changed = false;
        AbstractInsnNode cur = mn.instructions.getFirst();
        while (cur != null) {
            AbstractInsnNode next = cur.getNext();
            if (cur instanceof VarInsnNode v1 && v1.getOpcode() == Opcodes.ILOAD) {
                AbstractInsnNode n1 = nextExec(v1);
                AbstractInsnNode n2 = n1 == null ? null : nextExec(n1);
                if (n1 instanceof VarInsnNode v2 && v2.getOpcode() == Opcodes.ILOAD && v1.var == v2.var && n2 instanceof JumpInsnNode ji) {
                    if (ji.getOpcode() == Opcodes.IF_ICMPNE) {
                        // Never jumps -> remove v1, v2, ji (if contiguous/safe)
                        if (noLabelsBetween(v1, ji)) {
                            AbstractInsnNode after = ji.getNext();
                            mn.instructions.remove(v1);
                            mn.instructions.remove(v2);
                            mn.instructions.remove(ji);
                            stats.opaqueRemoved++;
                            changed = true;
                            cur = after;
                            continue;
                        }
                    } else if (ji.getOpcode() == Opcodes.IF_ICMPEQ) {
                        if (noLabelsBetween(v1, ji)) {
                            AbstractInsnNode after = ji.getNext();
                            mn.instructions.remove(v1);
                            mn.instructions.remove(v2);
                            mn.instructions.set(ji, new JumpInsnNode(Opcodes.GOTO, ji.label));
                            stats.opaqueRemoved++;
                            changed = true;
                            cur = after;
                            continue;
                        }
                    }
                }
            }
            // Constant single-operand branch: constInt; IFEQ..IFLE L
            Integer cv = getConstInt(cur);
            if (cv != null) {
                AbstractInsnNode n1 = nextExec(cur);
                if (n1 instanceof JumpInsnNode ji && noLabelsBetween(cur, ji)) {
                    Boolean taken = evalUnaryJump(ji.getOpcode(), cv);
                    if (taken != null) {
                        AbstractInsnNode after = ji.getNext();
                        mn.instructions.remove(cur);
                        if (taken) {
                            mn.instructions.set(ji, new JumpInsnNode(Opcodes.GOTO, ji.label));
                        } else {
                            mn.instructions.remove(ji);
                        }
                        stats.constBranchRemoved++;
                        changed = true;
                        cur = after;
                        continue;
                    }
                }
            }
            cur = next;
        }
        return changed;
    }

    static Boolean evalUnaryJump(int op, int v) {
        return switch (op) {
            case Opcodes.IFEQ -> v == 0;
            case Opcodes.IFNE -> v != 0;
            case Opcodes.IFLT -> v < 0;
            case Opcodes.IFGE -> v >= 0;
            case Opcodes.IFGT -> v > 0;
            case Opcodes.IFLE -> v <= 0;
            default -> null;
        };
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
        while (p != null && (p instanceof LabelNode || p instanceof LineNumberNode || p instanceof FrameNode)) {
            p = p.getNext();
        }
        return p;
    }

    static boolean pruneDeadCode(MethodNode mn, Stats stats) {
        int n = mn.instructions.size();
        if (n == 0) return false;
        Map<AbstractInsnNode, Integer> idxMap = new IdentityHashMap<>(n * 2);
        AbstractInsnNode[] arr = mn.instructions.toArray();
        for (int i = 0; i < arr.length; i++) idxMap.put(arr[i], i);

        boolean[] reach = new boolean[arr.length];
        Deque<Integer> q = new ArrayDeque<>();
        reach[0] = true;
        q.add(0);

        boolean progress = true;
        while (progress) {
            while (!q.isEmpty()) {
                int i = q.poll();
                AbstractInsnNode insn = arr[i];
                int op = insn.getOpcode();

                if (insn instanceof JumpInsnNode ji) {
                    Integer ti = idxMap.get(ji.label);
                    if (ti != null && !reach[ti]) { reach[ti] = true; q.add(ti); }
                    if (op != Opcodes.GOTO && op != Opcodes.JSR && i + 1 < arr.length && !reach[i + 1]) {
                        reach[i + 1] = true; q.add(i + 1);
                    }
                } else if (insn instanceof LookupSwitchInsnNode ls) {
                    Integer di = idxMap.get(ls.dflt);
                    if (di != null && !reach[di]) { reach[di] = true; q.add(di); }
                    for (LabelNode l : ls.labels) {
                        Integer li = idxMap.get(l);
                        if (li != null && !reach[li]) { reach[li] = true; q.add(li); }
                    }
                } else if (insn instanceof TableSwitchInsnNode ts) {
                    Integer di = idxMap.get(ts.dflt);
                    if (di != null && !reach[di]) { reach[di] = true; q.add(di); }
                    for (LabelNode l : ts.labels) {
                        Integer li = idxMap.get(l);
                        if (li != null && !reach[li]) { reach[li] = true; q.add(li); }
                    }
                } else if (op == Opcodes.IRETURN || op == Opcodes.LRETURN || op == Opcodes.FRETURN
                        || op == Opcodes.DRETURN || op == Opcodes.ARETURN || op == Opcodes.RETURN
                        || op == Opcodes.ATHROW || op == Opcodes.RET) {
                    // terminates block
                } else {
                    if (i + 1 < arr.length && !reach[i + 1]) {
                        reach[i + 1] = true; q.add(i + 1);
                    }
                }
            }
            progress = false;
            if (mn.tryCatchBlocks != null) {
                for (TryCatchBlockNode tcb : mn.tryCatchBlocks) {
                    Integer si = idxMap.get(tcb.start);
                    Integer ei = idxMap.get(tcb.end);
                    Integer hi = idxMap.get(tcb.handler);
                    if (si == null || ei == null || hi == null) continue;
                    boolean hasLiveProtected = false;
                    for (int k = si; k < ei; k++) {
                        if (reach[k] && arr[k].getOpcode() >= 0) { hasLiveProtected = true; break; }
                    }
                    if (hasLiveProtected && !reach[hi]) {
                        reach[hi] = true;
                        q.add(hi);
                        progress = true;
                    }
                }
            }
        }

        boolean removed = false;
        // Remove unreachable TryCatchBlocks first
        if (mn.tryCatchBlocks != null) {
            Iterator<TryCatchBlockNode> tIt = mn.tryCatchBlocks.iterator();
            while (tIt.hasNext()) {
                TryCatchBlockNode tcb = tIt.next();
                Integer si = idxMap.get(tcb.start);
                Integer ei = idxMap.get(tcb.end);
                Integer hi = idxMap.get(tcb.handler);
                boolean live = false;
                if (si != null && ei != null && hi != null && reach[hi]) {
                    for (int k = si; k < ei; k++) {
                        if (reach[k] && arr[k].getOpcode() >= 0) { live = true; break; }
                    }
                }
                if (!live) {
                    tIt.remove();
                    removed = true;
                }
            }
        }

        // Remove unreachable real instructions (keep labels only if still referenced)
        Set<LabelNode> referencedLabels = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (!reach[i]) continue;
            AbstractInsnNode insn = arr[i];
            if (insn instanceof JumpInsnNode ji) referencedLabels.add(ji.label);
            else if (insn instanceof LookupSwitchInsnNode ls) {
                referencedLabels.add(ls.dflt); referencedLabels.addAll(ls.labels);
            } else if (insn instanceof TableSwitchInsnNode ts) {
                referencedLabels.add(ts.dflt); referencedLabels.addAll(ts.labels);
            }
        }
        if (mn.tryCatchBlocks != null) {
            for (TryCatchBlockNode tcb : mn.tryCatchBlocks) {
                referencedLabels.add(tcb.start);
                referencedLabels.add(tcb.end);
                referencedLabels.add(tcb.handler);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            AbstractInsnNode insn = arr[i];
            if (!reach[i]) {
                if (insn instanceof LabelNode lbl) {
                    if (!referencedLabels.contains(lbl)) {
                        mn.instructions.remove(lbl);
                    }
                } else {
                    if (insn.getOpcode() >= 0) stats.deadInsnsRemoved++;
                    mn.instructions.remove(insn);
                    removed = true;
                }
            } else if (insn.getOpcode() == Opcodes.NOP) {
                mn.instructions.remove(insn);
                removed = true;
            }
        }
        return removed;
    }

    static void cleanLocalVars(MethodNode mn) {
        if (mn.localVariables == null || mn.localVariables.isEmpty()) return;
        Map<AbstractInsnNode, Integer> pos = new IdentityHashMap<>();
        int idx = 0;
        for (AbstractInsnNode x = mn.instructions.getFirst(); x != null; x = x.getNext()) {
            pos.put(x, idx++);
        }
        mn.localVariables.removeIf(lv -> {
            Integer s = pos.get(lv.start);
            Integer e = pos.get(lv.end);
            return s == null || e == null || s > e;
        });
    }

    // ==================== Pass 1D: Switch Unflattening ====================

    static final int TOP = Integer.MIN_VALUE + 7; // sentinel handled via wrapper
    static class Val {
        static final Val TOP_VAL = new Val(false, 0);
        final boolean isConst;
        final int value;
        Val(boolean c, int v) { isConst = c; value = v; }
        static Val of(int v) { return new Val(true, v); }
        @Override public boolean equals(Object o) {
            return o instanceof Val other && isConst == other.isConst && (!isConst || value == other.value);
        }
    }

    static Map<Integer, Val> joinMaps(Map<Integer, Val> a, Map<Integer, Val> b) {
        if (a == null) return new HashMap<>(b);
        Map<Integer, Val> out = new HashMap<>();
        Set<Integer> keys = new HashSet<>(a.keySet());
        keys.addAll(b.keySet());
        for (Integer k : keys) {
            Val va = a.get(k);
            Val vb = b.get(k);
            if (va == null || vb == null) out.put(k, Val.TOP_VAL);
            else if (va.equals(vb)) out.put(k, va);
            else out.put(k, Val.TOP_VAL);
        }
        return out;
    }

    static LabelNode resolveSwitchTarget(AbstractInsnNode targetLabel, int key, int[] outVar) {
        AbstractInsnNode p = targetLabel;
        Set<AbstractInsnNode> seen = new HashSet<>();
        while (p != null && seen.add(p)) {
            if (p instanceof LabelNode || p instanceof LineNumberNode || p instanceof FrameNode || p.getOpcode() == Opcodes.NOP) {
                p = p.getNext();
                continue;
            }
            if (p.getOpcode() == Opcodes.GOTO && p instanceof JumpInsnNode ji) {
                p = ji.label;
                continue;
            }
            if (p instanceof VarInsnNode vi && vi.getOpcode() == Opcodes.ILOAD) {
                AbstractInsnNode sw = nextExec(vi);
                if (sw instanceof LookupSwitchInsnNode ls && noLabelsBetween(vi, ls)) {
                    outVar[0] = vi.var;
                    for (int i = 0; i < ls.keys.size(); i++) {
                        if (ls.keys.get(i) == key) return ls.labels.get(i);
                    }
                    return ls.dflt;
                }
                if (sw instanceof TableSwitchInsnNode ts && noLabelsBetween(vi, ts)) {
                    outVar[0] = vi.var;
                    if (key >= ts.min && key <= ts.max) return ts.labels.get(key - ts.min);
                    return ts.dflt;
                }
            }
            return null;
        }
        return null;
    }

    static boolean isDispatcherHead(AbstractInsnNode targetLabel, int[] outVar) {
        return resolveSwitchTarget(targetLabel, 0, outVar) != null;
    }

    static boolean unflattenSwitches(MethodNode mn, Stats stats) {
        boolean changed = false;
        AbstractInsnNode[] arr = mn.instructions.toArray();
        int n = arr.length;
        if (n == 0) return false;
        Map<AbstractInsnNode, Integer> idxMap = new IdentityHashMap<>(n * 2);
        for (int i = 0; i < n; i++) idxMap.put(arr[i], i);

        // First collapse direct <const>; LOOKUPSWITCH/TABLESWITCH on stack
        for (int i = 0; i + 1 < n; i++) {
            Integer cv = getConstInt(arr[i]);
            if (cv != null && noLabelsBetween(arr[i], arr[i + 1])) {
                if (arr[i + 1] instanceof LookupSwitchInsnNode ls) {
                    LabelNode tgt = ls.dflt;
                    for (int k = 0; k < ls.keys.size(); k++) if (ls.keys.get(k) == cv) { tgt = ls.labels.get(k); break; }
                    mn.instructions.remove(arr[i]);
                    mn.instructions.set(ls, new JumpInsnNode(Opcodes.GOTO, tgt));
                    stats.switchJumpsUnflattened++;
                    return true;
                } else if (arr[i + 1] instanceof TableSwitchInsnNode ts) {
                    LabelNode tgt = (cv >= ts.min && cv <= ts.max) ? ts.labels.get(cv - ts.min) : ts.dflt;
                    mn.instructions.remove(arr[i]);
                    mn.instructions.set(ts, new JumpInsnNode(Opcodes.GOTO, tgt));
                    stats.switchJumpsUnflattened++;
                    return true;
                }
            }
        }

        // Dataflow: track constant int local variables per instruction
        @SuppressWarnings("unchecked")
        Map<Integer, Val>[] inState = new Map[n];
        inState[0] = new HashMap<>();
        Deque<Integer> work = new ArrayDeque<>();
        work.add(0);

        while (!work.isEmpty()) {
            int i = work.poll();
            Map<Integer, Val> st = new HashMap<>(inState[i]);
            AbstractInsnNode insn = arr[i];
            int op = insn.getOpcode();

            if (insn instanceof VarInsnNode vi && op == Opcodes.ISTORE) {
                // check if previous exec insn pushed a constant int cleanly
                AbstractInsnNode prev = prevExecInSameBlock(arr, i);
                Integer cv = prev == null ? null : getConstInt(prev);
                st.put(vi.var, cv != null ? Val.of(cv) : Val.TOP_VAL);
            } else if (insn instanceof IincInsnNode ii) {
                Val curV = st.get(ii.var);
                st.put(ii.var, (curV != null && curV.isConst) ? Val.of(curV.value + ii.incr) : Val.TOP_VAL);
            } else if (op == Opcodes.LSTORE || op == Opcodes.FSTORE || op == Opcodes.DSTORE || op == Opcodes.ASTORE) {
                if (insn instanceof VarInsnNode vi) st.put(vi.var, Val.TOP_VAL);
            }

            List<Integer> succs = new ArrayList<>();
            if (insn instanceof JumpInsnNode ji) {
                Integer ti = idxMap.get(ji.label);
                if (ti != null) succs.add(ti);
                if (op != Opcodes.GOTO && op != Opcodes.JSR && i + 1 < n) succs.add(i + 1);
            } else if (insn instanceof LookupSwitchInsnNode ls) {
                Integer di = idxMap.get(ls.dflt);
                if (di != null) succs.add(di);
                for (LabelNode l : ls.labels) { Integer li = idxMap.get(l); if (li != null) succs.add(li); }
            } else if (insn instanceof TableSwitchInsnNode ts) {
                Integer di = idxMap.get(ts.dflt);
                if (di != null) succs.add(di);
                for (LabelNode l : ts.labels) { Integer li = idxMap.get(l); if (li != null) succs.add(li); }
            } else if (op == Opcodes.IRETURN || op == Opcodes.LRETURN || op == Opcodes.FRETURN
                    || op == Opcodes.DRETURN || op == Opcodes.ARETURN || op == Opcodes.RETURN
                    || op == Opcodes.ATHROW || op == Opcodes.RET) {
                // none
            } else {
                if (i + 1 < n) succs.add(i + 1);
            }

            for (int s : succs) {
                Map<Integer, Val> nextMap = joinMaps(inState[s], st);
                if (!nextMap.equals(inState[s])) {
                    inState[s] = nextMap;
                    work.add(s);
                }
            }
        }

        // Retarget GOTOs (and conditional jumps) whose target is a switch dispatcher on v when inState[i][v] is Const
        int[] varOut = new int[1];
        for (int i = 0; i < n; i++) {
            if (inState[i] == null) continue;
            if (arr[i] instanceof JumpInsnNode ji && (ji.getOpcode() == Opcodes.GOTO || isDispatcherHead(ji.label, varOut))) {
                if (!isDispatcherHead(ji.label, varOut)) continue;
                Val v = inState[i].get(varOut[0]);
                if (v != null && v.isConst) {
                    LabelNode realTarget = resolveSwitchTarget(ji.label, v.value, varOut);
                    if (realTarget != null && realTarget != ji.label) {
                        ji.label = realTarget;
                        stats.switchJumpsUnflattened++;
                        changed = true;
                    }
                }
            }
        }
        return changed;
    }

    static AbstractInsnNode prevExecInSameBlock(AbstractInsnNode[] arr, int i) {
        for (int k = i - 1; k >= 0; k--) {
            AbstractInsnNode a = arr[k];
            if (a instanceof LabelNode) return null;
            if (a instanceof LineNumberNode || a instanceof FrameNode || a.getOpcode() == Opcodes.NOP) continue;
            return a;
        }
        return null;
    }

    // ==================== Pass 1C: Constant Pool Eval & Expression Folding ====================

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
        final Object val; // Integer or Long
        final AbstractInsnNode start;
        final AbstractInsnNode end;
        CItem(Object val, AbstractInsnNode s, AbstractInsnNode e) {
            this.val = val; this.start = s; this.end = e;
        }
    }

    static boolean replaceSpan(InsnList list, AbstractInsnNode start, AbstractInsnNode end, AbstractInsnNode replacement) {
        // Ensure no LabelNode inside (start..end]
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
                if (cur instanceof LabelNode) {
                    stack.clear();
                    cur = next;
                    continue;
                }
                if (cur instanceof LineNumberNode || cur instanceof FrameNode || cur.getOpcode() == Opcodes.NOP) {
                    cur = next;
                    continue;
                }

                int op = cur.getOpcode();
                Integer ci = getConstInt(cur);
                if (ci != null) {
                    stack.push(new CItem(ci, cur, cur));
                    cur = next;
                    continue;
                }
                Long cl = getConstLong(cur);
                if (cl != null) {
                    stack.push(new CItem(cl, cur, cur));
                    cur = next;
                    continue;
                }

                // DUP on top category-1 constant -> replace DUP with explicit constant push so spans stay disjoint
                if (op == Opcodes.DUP && !stack.isEmpty() && stack.peek() != NON_CONST && !(stack.peek().val instanceof Long)) {
                    CItem top = stack.peek();
                    AbstractInsnNode cloneInsn = makeConstInsn(top.val);
                    mn.instructions.set(cur, cloneInsn);
                    stack.push(new CItem(top.val, cloneInsn, cloneInsn));
                    roundChanged = true;
                    anyChanged = true;
                    cur = next;
                    continue;
                }

                // SWAP on two top category-1 constants (if adjacent) -> replace [a.start..SWAP] with [push b, push a]
                if (op == Opcodes.SWAP && stack.size() >= 2) {
                    CItem b = stack.pop();
                    CItem a = stack.pop();
                    if (a != NON_CONST && b != NON_CONST && !(a.val instanceof Long) && !(b.val instanceof Long)
                        && adjacentInsn(a.end, b.start) && noLabelsBetween(a.start, cur)) {
                        AbstractInsnNode pB = makeConstInsn(b.val);
                        AbstractInsnNode pA = makeConstInsn(a.val);
                        mn.instructions.insertBefore(a.start, pB);
                        mn.instructions.insertBefore(a.start, pA);
                        AbstractInsnNode p = a.start;
                        while (p != null) {
                            AbstractInsnNode nx = p.getNext();
                            mn.instructions.remove(p);
                            if (p == cur) break;
                            p = nx;
                        }
                        stack.push(new CItem(b.val, pB, pB));
                        stack.push(new CItem(a.val, pA, pA));
                        roundChanged = true;
                        anyChanged = true;
                        cur = next;
                        continue;
                    } else {
                        stack.push(a);
                        stack.push(b);
                    }
                }

                // Detect GETSTATIC [I; <const_int>; IALOAD directly by prev node of idxItem.start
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
                                stack.pop(); // idxItem
                                if (!stack.isEmpty()) stack.pop(); // NON_CONST marker for GETSTATIC
                                stack.push(new CItem(pool[idxVal], rep, rep));
                                stats.poolReadsFolded++;
                                roundChanged = true;
                                anyChanged = true;
                                cur = next;
                                continue;
                            }
                        }
                    }
                }

                // Unary ops
                if (!stack.isEmpty() && stack.peek() != NON_CONST) {
                    Object res = evalUnary(cur, stack.peek().val);
                    if (res != null) {
                        CItem a = stack.pop();
                        AbstractInsnNode rep = makeConstInsn(res);
                        if (replaceSpan(mn.instructions, a.start, cur, rep)) {
                            if (res instanceof Integer || res instanceof Long) {
                                stack.push(new CItem(res, rep, rep));
                            } else {
                                stack.clear(); // Double/Float not tracked for further op folding yet
                            }
                            stats.constExprFolded++;
                            roundChanged = true;
                            anyChanged = true;
                            cur = next;
                            continue;
                        } else {
                            stack.push(a);
                        }
                    }
                }

                // Binary ops
                if (stack.size() >= 2) {
                    CItem b = stack.pop();
                    CItem a = stack.pop();
                    if (a != NON_CONST && b != NON_CONST && adjacentInsn(a.end, b.start) && adjacentInsn(b.end, cur)) {
                        Object res = evalBinary(op, a.val, b.val);
                        if (res != null) {
                            AbstractInsnNode rep = makeConstInsn(res);
                            if (replaceSpan(mn.instructions, a.start, cur, rep)) {
                                stack.push(new CItem(res, rep, rep));
                                stats.constExprFolded++;
                                roundChanged = true;
                                anyChanged = true;
                                cur = next;
                                continue;
                            }
                        }
                    }
                    stack.push(a);
                    stack.push(b);
                }

                // Fallback: clear stack on non-folded instruction (or push NON_CONST placeholder for GETSTATIC)
                if (op == Opcodes.GETSTATIC) {
                    stack.push(NON_CONST);
                } else {
                    stack.clear();
                }
                cur = next;
            }
        }
        return anyChanged;
    }

    static boolean adjacentInsn(AbstractInsnNode a, AbstractInsnNode b) {
        AbstractInsnNode p = a.getNext();
        while (p != null && p != b) {
            if (p instanceof LabelNode || p.getOpcode() >= 0) return false;
            p = p.getNext();
        }
        return p == b;
    }

    static AbstractInsnNode prevExecBefore(AbstractInsnNode n) {
        AbstractInsnNode p = n.getPrevious();
        while (p != null && (p instanceof LineNumberNode || p instanceof FrameNode || p.getOpcode() == Opcodes.NOP)) {
            p = p.getPrevious();
        }
        return p;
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
                && "intBitsToFloat".equals(mi.name) && "(I)F".equals(mi.desc)) {
                return Float.intBitsToFloat(x);
            }
        }
        if (a instanceof Long x) {
            if (op == Opcodes.LNEG) return -x;
            if (op == Opcodes.L2I) return (int) (long) x;
            if (insn instanceof MethodInsnNode mi && "java/lang/Double".equals(mi.owner)
                && "longBitsToDouble".equals(mi.name) && "(J)D".equals(mi.desc)) {
                return Double.longBitsToDouble(x);
            }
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

    // ==================== Pure Static int[] Pool Mini-Interpreter ====================

    static void recoverPools(ClassNode cn, Map<String, int[]> pools, Stats stats) {
        Set<String> intArrFields = new HashSet<>();
        for (FieldNode fn : cn.fields) {
            if ((fn.access & Opcodes.ACC_STATIC) != 0 && "[I".equals(fn.desc)) {
                intArrFields.add(fn.name);
            }
        }
        if (intArrFields.isEmpty()) return;

        for (MethodNode mn : cn.methods) {
            if ((mn.access & Opcodes.ACC_STATIC) == 0 || !"()V".equals(mn.desc) || "<clinit>".equals(mn.name)) continue;
            if (!isPureIntPoolInit(cn.name, intArrFields, mn)) continue;
            Map<String, int[]> simOut = simulateIntPoolInit(cn.name, mn);
            if (simOut != null) {
                for (var ent : simOut.entrySet()) {
                    if (!pools.containsKey(ent.getKey()) && ent.getValue() != null) {
                        pools.put(ent.getKey(), ent.getValue());
                        stats.poolsRecovered++;
                    }
                }
            }
        }
    }

    static boolean isPureIntPoolInit(String owner, Set<String> intArrFields, MethodNode mn) {
        boolean hasPut = false;
        for (AbstractInsnNode insn : mn.instructions) {
            int op = insn.getOpcode();
            if (op < 0) continue;
            if (insn instanceof MethodInsnNode || insn instanceof InvokeDynamicInsnNode || insn instanceof TypeInsnNode) {
                return false;
            }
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

    static Map<String, int[]> simulateIntPoolInit(String owner, MethodNode mn) {
        AbstractInsnNode[] arr = mn.instructions.toArray();
        Map<LabelNode, Integer> lblIdx = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof LabelNode l) lblIdx.put(l, i);
        }
        Map<String, int[]> statics = new HashMap<>();
        Object[] locals = new Object[Math.max(32, mn.maxLocals + 8)];
        Deque<Object> st = new ArrayDeque<>();
        int pc = 0;
        int steps = 0;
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
                case Opcodes.IINC -> {
                    IincInsnNode ii = (IincInsnNode) insn;
                    locals[ii.var] = ((Integer) locals[ii.var]) + ii.incr;
                }
                case Opcodes.NEWARRAY -> {
                    int len = (Integer) st.pop();
                    if (len < 0 || len > 100_000) return null;
                    st.push(new int[len]);
                }
                case Opcodes.ARRAYLENGTH -> st.push(((int[]) st.pop()).length);
                case Opcodes.IALOAD -> {
                    int idx = (Integer) st.pop();
                    int[] a = (int[]) st.pop();
                    st.push(a[idx]);
                }
                case Opcodes.IASTORE -> {
                    int val = (Integer) st.pop();
                    int idx = (Integer) st.pop();
                    int[] a = (int[]) st.pop();
                    a[idx] = val;
                }
                case Opcodes.POP -> st.pop();
                case Opcodes.DUP -> st.push(st.peek());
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
                    pc = lblIdx.get(tgt);
                    continue;
                }
                case Opcodes.TABLESWITCH -> {
                    int key = (Integer) st.pop();
                    TableSwitchInsnNode ts = (TableSwitchInsnNode) insn;
                    LabelNode tgt = (key >= ts.min && key <= ts.max) ? ts.labels.get(key - ts.min) : ts.dflt;
                    pc = lblIdx.get(tgt);
                    continue;
                }
                case Opcodes.RETURN -> { return statics; }
                default -> { return null; }
            }
            pc++;
        }
        return statics;
    }

    static void pruneUnusedPools(ClassNode cn, Map<String, int[]> pools, Stats stats) {
        // Count remaining GETSTATIC references to each recovered pool outside pure pool init methods
        Set<String> stillRead = new HashSet<>();
        Set<MethodNode> initMethods = new HashSet<>();
        for (MethodNode mn : cn.methods) {
            if ((mn.access & Opcodes.ACC_STATIC) != 0 && "()V".equals(mn.desc) && !"<clinit>".equals(mn.name)
                && isPureIntPoolInit(cn.name, pools.keySet(), mn)) {
                initMethods.add(mn);
                continue;
            }
            for (AbstractInsnNode insn : mn.instructions) {
                if (insn instanceof FieldInsnNode fi && fi.owner.equals(cn.name) && pools.containsKey(fi.name)) {
                    stillRead.add(fi.name);
                }
            }
        }
        for (String fName : new HashSet<>(pools.keySet())) {
            if (stillRead.contains(fName)) continue;
            // Remove field if private/synthetic or obfuscated name
            cn.fields.removeIf(fn -> fn.name.equals(fName));
            stats.poolFieldsPruned++;
            // Remove INVOKESTATIC calls to initMethods whose ONLY puts were unreferenced pools
            for (MethodNode initM : initMethods) {
                boolean touchesLive = false;
                for (AbstractInsnNode insn : initM.instructions) {
                    if (insn instanceof FieldInsnNode fi && fi.owner.equals(cn.name) && stillRead.contains(fi.name)) {
                        touchesLive = true;
                        break;
                    }
                }
                if (!touchesLive) {
                    for (MethodNode m : cn.methods) {
                        Iterator<AbstractInsnNode> it = m.instructions.iterator();
                        while (it.hasNext()) {
                            AbstractInsnNode insn = it.next();
                            if (insn instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKESTATIC
                                && mi.owner.equals(cn.name) && mi.name.equals(initM.name) && mi.desc.equals(initM.desc)) {
                                it.remove();
                            }
                        }
                    }
                    cn.methods.remove(initM);
                }
            }
        }
    }
}
