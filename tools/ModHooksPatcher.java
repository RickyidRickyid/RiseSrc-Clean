import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Applies targeted ASM hooks to baseline MC classes (GuiScreen, Minecraft, EntityRenderer,
 * LayerArmorBase, GuiIngame, ItemRenderer) from work/client-pass3-remapped.jar into out/
 * without modifying the baseline jar or exclude.txt.
 */
public class ModHooksPatcher {
    private static final String HOOKS = "hackclient/rise/ModHooks";

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: ModHooksPatcher <baseline-jar> <out-class-dir>");
            System.exit(1);
        }
        Path baselineJar = Paths.get(args[0]);
        Path outDir = Paths.get(args[1]);
        // [0] inputFix, [1] camBob, [2] handBob, [3] eyeHeight, [4] redArmor, [5] healthTrail,
        // [6] handRender, [7] blockhit, [8] rod, [9] mcUseQueue, [10] mcLeftFilter, [11] mcWheel,
        // [12] ofZoomSuppress, [13] smoothZoomFov, [14] lanReturnFix
        int[] counts = new int[15];

        try (ZipFile zf = new ZipFile(baselineJar.toFile())) {
            writePatched(zf, outDir, "net/minecraft/client/gui/bp.class", data -> patchGuiScreen(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/d.class", data -> patchMinecraft(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/renderer/EntityRenderer.class", data -> patchEntityRenderer(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/renderer/entity/layers/LayerArmorBase.class", data -> patchLayerArmorBase(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/gui/z.class", data -> patchGuiIngame(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/renderer/ItemRenderer.class", data -> patchItemRenderer(data, counts));
            writePatched(zf, outDir, "net/minecraft/client/gui/aa.class", data -> patchGuiIngameMenu(data, counts));
        }

        System.out.printf(
            "[ModHooksPatcher] Patched: inputFix=%d, camBob=%d, handBob=%d, eyeHeight=%d, redArmor=%d, healthTrail=%d, handRender=%d, blockhit=%d, rod=%d, mcUseQueue=%d, mcLeftFilter=%d, mcWheel=%d, ofZoom=%d, smoothZoom=%d, lanFix=%d%n",
            counts[0], counts[1], counts[2], counts[3], counts[4], counts[5],
            counts[6], counts[7], counts[8], counts[9], counts[10], counts[11], counts[12], counts[13], counts[14]);

        if (counts[0] < 1 || counts[1] < 1 || counts[2] < 1 || counts[3] < 1 || counts[4] < 1
            || counts[5] != 1 || counts[6] != 1 || counts[7] < 4 || counts[8] != 1
            || counts[9] != 1 || counts[10] != 1 || counts[11] != 1 || counts[12] != 1 || counts[13] != 1 || counts[14] != 1) {
            throw new IllegalStateException("Unexpected ASM hook counts: " + Arrays.toString(counts));
        }
    }

    @FunctionalInterface
    interface BytePatcher {
        byte[] apply(byte[] input) throws Exception;
    }

    private static void writePatched(ZipFile zf, Path outDir, String entryName, BytePatcher patcher) throws Exception {
        ZipEntry ze = zf.getEntry(entryName);
        if (ze == null) {
            throw new FileNotFoundException("Missing entry in baseline jar: " + entryName);
        }
        byte[] orig = zf.getInputStream(ze).readAllBytes();
        byte[] patched = patcher.apply(orig);
        Path dest = outDir.resolve(entryName);
        Files.createDirectories(dest.getParent());
        Files.write(dest, patched);
    }

    private static byte[] patchGuiScreen(byte[] data, int[] counts) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(0);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if ("handleKeyboardInput".equals(name) && "()V".equals(desc)) {
                    return new MethodVisitor(Opcodes.ASM9, mv) {
                        @Override
                        public void visitMethodInsn(int opcode, String owner, String mname, String mdesc, boolean itf) {
                            if (opcode == Opcodes.INVOKESTATIC && "org/lwjgl/input/Keyboard".equals(owner)
                                && "getEventKeyState".equals(mname) && "()Z".equals(mdesc)) {
                                counts[0]++;
                                super.visitMethodInsn(Opcodes.INVOKESTATIC, HOOKS, "shouldAcceptKeyEvent", "()Z", false);
                            } else {
                                super.visitMethodInsn(opcode, owner, mname, mdesc, itf);
                            }
                        }
                    };
                }
                return mv;
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    private static byte[] patchMinecraft(byte[] data, int[] counts) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(data).accept(cn, 0);
        for (MethodNode mn : cn.methods) {
            // BE()V = Minecraft.runTick()
            if ("BE".equals(mn.name) && "()V".equals(mn.desc)) {
                boolean replacedFirstUsingItem = false;
                for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                    if (insn instanceof MethodInsnNode mi) {
                        if (!replacedFirstUsingItem && mi.getOpcode() == Opcodes.INVOKEVIRTUAL
                            && "net/minecraft/client/entity/c".equals(mi.owner)
                            && "isUsingItem".equals(mi.name) && "()Z".equals(mi.desc)) {
                            MethodInsnNode rep = new MethodInsnNode(
                                Opcodes.INVOKESTATIC, HOOKS, "trackUsingItem", "(Lnet/minecraft/client/entity/c;)Z", false);
                            mn.instructions.set(mi, rep);
                            insn = rep;
                            replacedFirstUsingItem = true;
                            counts[9]++;
                        } else if (mi.getOpcode() == Opcodes.INVOKESTATIC
                            && "org/lwjgl/input/Mouse".equals(mi.owner)
                            && "getEventDWheel".equals(mi.name) && "()I".equals(mi.desc)) {
                            MethodInsnNode rep = new MethodInsnNode(
                                Opcodes.INVOKESTATIC, HOOKS, "consumeMouseWheelForZoom", "()I", false);
                            mn.instructions.set(mi, rep);
                            insn = rep;
                            counts[11]++;
                        }
                    }
                }
            }
            // R(Z)V = sendClickBlockToController(boolean leftClick)
            if ("R".equals(mn.name) && "(Z)V".equals(mn.desc)) {
                InsnList pre = new InsnList();
                pre.add(new VarInsnNode(Opcodes.ILOAD, 1));
                pre.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "filterLeftClickHold", "(Z)Z", false));
                pre.add(new VarInsnNode(Opcodes.ISTORE, 1));
                mn.instructions.insert(pre);
                counts[10]++;
            }
        }
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static byte[] patchEntityRenderer(byte[] data, int[] counts) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(data).accept(cn, 0);
        for (MethodNode mn : cn.methods) {
            final boolean isCameraSetup = "b".equals(mn.name) && "(FI)V".equals(mn.desc);
            final boolean isHandRender = "a".equals(mn.name) && "(FIZZZ)V".equals(mn.desc);
            final boolean isGetFov = "b".equals(mn.name) && "(FZ)F".equals(mn.desc);

            for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                if (insn instanceof MethodInsnNode mi) {
                    if (mi.getOpcode() == Opcodes.INVOKEVIRTUAL && "hackclient/rise/Event_gb".equals(mi.owner)
                        && "isCancelled".equals(mi.name) && "()Z".equals(mi.desc)) {
                        if (isCameraSetup) {
                            MethodInsnNode rep = new MethodInsnNode(
                                Opcodes.INVOKESTATIC, HOOKS, "isCameraBobCancelled", "(Lhackclient/rise/Event_gb;)Z", false);
                            mn.instructions.set(mi, rep);
                            insn = rep;
                            counts[1]++;
                            continue;
                        }
                        if (isHandRender) {
                            MethodInsnNode rep = new MethodInsnNode(
                                Opcodes.INVOKESTATIC, HOOKS, "isHandBobCancelled", "(Lhackclient/rise/Event_gb;)Z", false);
                            mn.instructions.set(mi, rep);
                            insn = rep;
                            counts[2]++;
                            continue;
                        }
                    }
                    if (mi.getOpcode() == Opcodes.INVOKEVIRTUAL && "net/minecraft/entity/Entity".equals(mi.owner)
                        && "getEyeHeight".equals(mi.name) && "()F".equals(mi.desc)) {
                        MethodInsnNode rep = new MethodInsnNode(
                            Opcodes.INVOKESTATIC, HOOKS, "getCameraEyeHeight", "(Lnet/minecraft/entity/Entity;)F", false);
                        mn.instructions.set(mi, rep);
                        insn = rep;
                        counts[3]++;
                        continue;
                    }
                    if (isGetFov && mi.getOpcode() == Opcodes.INVOKESTATIC
                        && "net/minecraft/client/settings/a".equals(mi.owner)
                        && "a".equals(mi.name) && "(Lnet/minecraft/client/settings/d;)Z".equals(mi.desc)) {
                        MethodInsnNode rep = new MethodInsnNode(
                            Opcodes.INVOKESTATIC, HOOKS, "isOptiFineZoomDown", "(Lnet/minecraft/client/settings/d;)Z", false);
                        mn.instructions.set(mi, rep);
                        insn = rep;
                        counts[12]++;
                    }
                }
            }

            if (isGetFov) {
                // Inject SmoothZoom FOV interpolation right before `aload_3; instanceof EntityLivingBase`
                // (after the join LabelNode / FrameNode so both OptiFine zoom branches merge here).
                for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                    if (insn instanceof TypeInsnNode tin && tin.getOpcode() == Opcodes.INSTANCEOF
                        && "net/minecraft/entity/EntityLivingBase".equals(tin.desc)) {
                        AbstractInsnNode prev = tin.getPrevious();
                        if (prev instanceof VarInsnNode vin && vin.getOpcode() == Opcodes.ALOAD && vin.var == 3) {
                            InsnList fovCall = new InsnList();
                            fovCall.add(new VarInsnNode(Opcodes.FLOAD, 4));
                            fovCall.add(new VarInsnNode(Opcodes.ILOAD, 2));
                            fovCall.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "applySmoothZoom", "(FZ)F", false));
                            fovCall.add(new VarInsnNode(Opcodes.FSTORE, 4));
                            mn.instructions.insertBefore(vin, fovCall);
                            counts[13]++;
                            break;
                        }
                    }
                }
            }
        }
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static byte[] patchLayerArmorBase(byte[] data, int[] counts) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(0);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                if ("Ot".equals(name) && "()Z".equals(desc)) {
                    counts[4]++;
                    MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                    mv.visitCode();
                    mv.visitMethodInsn(Opcodes.INVOKESTATIC, HOOKS, "shouldCombineArmorTextures", "()Z", false);
                    mv.visitInsn(Opcodes.IRETURN);
                    mv.visitMaxs(1, 1);
                    mv.visitEnd();
                    return null;
                }
                return super.visitMethod(access, name, desc, sig, ex);
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    private static byte[] patchItemRenderer(byte[] data, int[] counts) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(data).accept(cn, 0);
        for (MethodNode mn : cn.methods) {
            // renderItemInFirstPerson(float): record swing + visual use-swing at method entry
            if ("ay".equals(mn.name) && "(F)V".equals(mn.desc)) {
                InsnList pre = new InsnList();
                pre.add(new VarInsnNode(Opcodes.FLOAD, 1));
                pre.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "onHandRender", "(F)V", false));
                mn.instructions.insert(pre);
                counts[6]++;

                // Inside the "using item" tableswitch every pose calls n(equip, 0.0F); replace the
                // literal 0.0F (FCONST_0 right before INVOKEVIRTUAL n(FF)V) with the 1.7 swing progress.
                for (AbstractInsnNode insn = mn.instructions.getFirst(); insn != null; insn = insn.getNext()) {
                    if (insn instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKEVIRTUAL
                        && "net/minecraft/client/renderer/ItemRenderer".equals(mi.owner)
                        && "n".equals(mi.name) && "(FF)V".equals(mi.desc)) {
                        AbstractInsnNode prev = mi.getPrevious();
                        if (prev != null && prev.getOpcode() == Opcodes.FCONST_0) {
                            mn.instructions.insert(prev, new MethodInsnNode(
                                Opcodes.INVOKESTATIC, HOOKS, "blockhitProgress", "(F)F", false));
                            counts[7]++;
                        }
                    }
                }
            }
            // n(FF)V: 1.7 fishing rod pose
            if ("n".equals(mn.name) && "(FF)V".equals(mn.desc)) {
                LabelNode vanilla = new LabelNode();
                InsnList pre = new InsnList();
                pre.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "isRodPose", "()Z", false));
                pre.add(new JumpInsnNode(Opcodes.IFEQ, vanilla));
                pre.add(new VarInsnNode(Opcodes.FLOAD, 1));
                pre.add(new VarInsnNode(Opcodes.FLOAD, 2));
                pre.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "nRod", "(FF)V", false));
                pre.add(new InsnNode(Opcodes.RETURN));
                pre.add(vanilla);
                // Branch target needs a StackMapTable frame (ClassWriter(0) does not compute frames).
                // Locals/stack are identical to the implicit method-entry frame, so F_SAME is exact
                // and every original delta-encoded frame after it stays valid.
                pre.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
                mn.instructions.insert(pre);
                counts[8]++;
            }
        }
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }

    private static byte[] patchGuiIngame(byte[] data, int[] counts) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(data).accept(cn, 0);
        for (MethodNode mn : cn.methods) {
            if ("g".equals(mn.name) && "(Lnet/minecraft/client/gui/ScaledResolution;)V".equals(mn.desc)) {
                AbstractInsnNode[] insns = mn.instructions.toArray();
                for (int i = 0; i < insns.length; i++) {
                    if (insns[i] instanceof IntInsnNode iin && iin.getOpcode() == Opcodes.BIPUSH && iin.operand == 54) {
                        for (int j = i - 1; j >= Math.max(0, i - 25); j--) {
                            if (insns[j] instanceof VarInsnNode vin && vin.getOpcode() == Opcodes.ILOAD && vin.var == 4
                                && j + 1 < insns.length && insns[j + 1] instanceof JumpInsnNode jin && jin.getOpcode() == Opcodes.IFEQ) {
                                mn.instructions.insert(vin, new MethodInsnNode(
                                    Opcodes.INVOKESTATIC, HOOKS, "filterHealthTrail", "(Z)Z", false));
                                counts[5]++;
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        }
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }

    /**
     * Fixes Rise's missing 'break' in GuiIngameMenu (net/minecraft/client/gui/aa.actionPerformed)
     * after case 7 (Open to LAN -> GuiShareToLan cg), which otherwise fell through into case 8
     * (Reconnect) and crashed with NPE in GuiConnecting when bi.dx was null.
     */
    private static byte[] patchGuiIngameMenu(byte[] data, int[] counts) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(data).accept(cn, 0);
        for (MethodNode mn : cn.methods) {
            if ("actionPerformed".equals(mn.name) && "(Lnet/minecraft/client/gui/GuiButton;)V".equals(mn.desc)) {
                AbstractInsnNode[] insns = mn.instructions.toArray();
                for (int i = 0; i < insns.length; i++) {
                    if (insns[i] instanceof TypeInsnNode tin && tin.getOpcode() == Opcodes.NEW
                        && "net/minecraft/client/gui/cg".equals(tin.desc)) {
                        for (int j = i + 1; j < Math.min(insns.length, i + 10); j++) {
                            if (insns[j] instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKEVIRTUAL
                                && "net/minecraft/client/d".equals(mi.owner)
                                && "a".equals(mi.name) && "(Lnet/minecraft/client/gui/bp;)V".equals(mi.desc)) {
                                mn.instructions.insert(mi, new InsnNode(Opcodes.RETURN));
                                counts[14]++;
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        }
        ClassWriter cw = new ClassWriter(0);
        cn.accept(cw);
        return cw.toByteArray();
    }
}
