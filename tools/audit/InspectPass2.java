import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

public class InspectPass2 {
    public static void main(String[] args) throws Exception {
        String jar = "D:/Download/RiseSrc-Clean/work/client-pass1-deobf.jar";
        int synthFields = 0, synthMethods = 0, bridgeMethods = 0;
        List<String> remainingPoolClasses = new ArrayList<>();
        List<String> strDecryptors = new ArrayList<>();
        Set<String> strExternalCalls = new TreeSet<>();

        try (ZipFile zf = new ZipFile(jar)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                byte[] b = zf.getInputStream(e).readAllBytes();
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(b).accept(cn, 0);

                if (!(cn.name.startsWith("hackclient/rise/") || cn.name.startsWith("com/alan/")
                    || cn.name.startsWith("de/florianmichael/") || cn.name.startsWith("rise/local/"))) continue;

                for (FieldNode fn : cn.fields) {
                    if ((fn.access & Opcodes.ACC_SYNTHETIC) != 0) synthFields++;
                }
                for (MethodNode mn : cn.methods) {
                    if ((mn.access & Opcodes.ACC_SYNTHETIC) != 0) synthMethods++;
                    if ((mn.access & Opcodes.ACC_BRIDGE) != 0) bridgeMethods++;
                }

                if (!cn.name.startsWith("hackclient/rise/")) continue;

                Set<String> intReads = new TreeSet<>();
                for (MethodNode mn : cn.methods) {
                    if ("(ILjava/lang/String;)Ljava/lang/String;".equals(mn.desc) && (mn.access & Opcodes.ACC_STATIC) != 0) {
                        strDecryptors.add(cn.name + "." + mn.name + mn.desc + " insns=" + mn.instructions.size());
                        for (AbstractInsnNode insn : mn.instructions) {
                            if (insn instanceof MethodInsnNode mi && !mi.owner.equals(cn.name)) {
                                strExternalCalls.add(mi.owner + "." + mi.name + mi.desc);
                            }
                            if (insn instanceof FieldInsnNode fi && !fi.owner.equals(cn.name)) {
                                strExternalCalls.add("FLD:" + fi.owner + "." + fi.name);
                            }
                        }
                    }
                    for (AbstractInsnNode insn : mn.instructions) {
                        if (insn instanceof FieldInsnNode fi && fi.owner.equals(cn.name) && "[I".equals(fi.desc)) {
                            intReads.add(fi.name + "(" + mn.name + ")");
                        }
                    }
                }
                if (!intReads.isEmpty()) {
                    remainingPoolClasses.add(cn.name + " -> " + intReads);
                }
            }
        }
        System.out.println("SYNTH_FIELDS=" + synthFields + " SYNTH_METHODS=" + synthMethods + " BRIDGE_METHODS=" + bridgeMethods);
        System.out.println("REMAINING_INT_POOL_CLASSES=" + remainingPoolClasses.size());
        remainingPoolClasses.forEach(System.out::println);
        System.out.println("STR_DECRYPTORS=" + strDecryptors.size());
        strDecryptors.forEach(System.out::println);
        System.out.println("STR_EXTERNAL_CALLS=" + strExternalCalls);
    }
}
