import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

public class InspectObf {
    static final Set<String> JAVA_KEYWORDS = Set.of(
        "abstract","assert","boolean","break","byte","case","catch","char","class","const",
        "continue","default","do","double","else","enum","extends","final","finally","float",
        "for","goto","if","implements","import","instanceof","int","interface","long","native",
        "new","package","private","protected","public","return","short","static","strictfp",
        "super","switch","synchronized","this","throw","throws","transient","try","void",
        "volatile","while","true","false","null","_","var","yield","record","sealed","permits"
    );

    static boolean isIllegalIdent(String name) {
        if (name == null || name.isEmpty()) return true;
        if ("<init>".equals(name) || "<clinit>".equals(name)) return false;
        if (JAVA_KEYWORDS.contains(name)) return true;
        if (!Character.isJavaIdentifierStart(name.charAt(0))) return true;
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) return true;
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        String jarPath = "D:/Download/RiseSrc-Clean/libs/original-client.jar";
        int totalClasses = 0;
        int hcClasses = 0;
        int intArrayClasses = 0;
        int opaquePredCount = 0;
        int doubleBitsCount = 0;
        int floatBitsCount = 0;
        int lookupSwitchCount = 0;
        int tableSwitchCount = 0;
        int malformedVarargs = 0;
        List<String> illegalClasses = new ArrayList<>();
        List<String> illegalMembers = new ArrayList<>();
        List<String> poolSamples = new ArrayList<>();
        Set<Integer> initOpcodes = new TreeSet<>();
        Set<String> initExternalCalls = new TreeSet<>();

        try (ZipFile zf = new ZipFile(jarPath)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                totalClasses++;
                byte[] bytes = zf.getInputStream(e).readAllBytes();
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(bytes).accept(cn, 0);

                String internal = cn.name;
                String[] parts = internal.split("/");
                for (String p : parts) {
                    // Inner class names may start with digit like Foo$1 or Foo$2, check simple outer segment and after $
                    int dol = p.indexOf('$');
                    if (dol < 0) {
                        if (isIllegalIdent(p)) {
                            illegalClasses.add(internal);
                            break;
                        }
                    } else {
                        String outer = p.substring(0, dol);
                        if (isIllegalIdent(outer)) {
                            illegalClasses.add(internal);
                            break;
                        }
                    }
                }

                for (FieldNode fn : cn.fields) {
                    if (isIllegalIdent(fn.name)) {
                        illegalMembers.add("FIELD " + internal + "." + fn.name + " " + fn.desc);
                    }
                }

                boolean isHc = internal.startsWith("hackclient/rise/");
                if (isHc) hcClasses++;

                Set<String> intArrFields = new HashSet<>();
                for (FieldNode fn : cn.fields) {
                    if ((fn.access & Opcodes.ACC_STATIC) != 0 && "[I".equals(fn.desc)) {
                        intArrFields.add(fn.name);
                    }
                }
                if (isHc && !intArrFields.isEmpty()) {
                    // check if initialized in clinit or pure helper
                    List<String> putTo = new ArrayList<>();
                    for (MethodNode mn : cn.methods) {
                        for (AbstractInsnNode insn : mn.instructions) {
                            if (insn.getOpcode() == Opcodes.PUTSTATIC) {
                                FieldInsnNode fi = (FieldInsnNode) insn;
                                if (fi.owner.equals(internal) && intArrFields.contains(fi.name)) {
                                    putTo.add(mn.name + mn.desc + "->" + fi.name);
                                    if (mn.instructions.size() > 20) {
                                        for (AbstractInsnNode x : mn.instructions) {
                                            if (x.getOpcode() >= 0) initOpcodes.add(x.getOpcode());
                                            if (x instanceof MethodInsnNode mi) {
                                                initExternalCalls.add(mi.owner + "." + mi.name + mi.desc);
                                            }
                                            if (x instanceof FieldInsnNode ffi && !ffi.owner.equals(internal)) {
                                                initExternalCalls.add("FLD:" + ffi.owner + "." + ffi.name);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!putTo.isEmpty()) {
                        intArrayClasses++;
                        if (poolSamples.size() < 40) {
                            poolSamples.add(internal + " fields=" + intArrFields + " putIn=" + putTo);
                        }
                    }
                }

                for (MethodNode mn : cn.methods) {
                    if (isIllegalIdent(mn.name)) {
                        illegalMembers.add("METHOD " + internal + "." + mn.name + mn.desc);
                    }
                    if ((mn.access & Opcodes.ACC_VARARGS) != 0) {
                        Type[] argsT = Type.getArgumentTypes(mn.desc);
                        if (argsT.length == 0 || argsT[argsT.length - 1].getSort() != Type.ARRAY) {
                            malformedVarargs++;
                        }
                    }
                    AbstractInsnNode[] insns = mn.instructions.toArray();
                    for (int i = 0; i < insns.length; i++) {
                        AbstractInsnNode a = insns[i];
                        if (a.getOpcode() == Opcodes.LOOKUPSWITCH) lookupSwitchCount++;
                        if (a.getOpcode() == Opcodes.TABLESWITCH) tableSwitchCount++;
                        if (a instanceof MethodInsnNode mi) {
                            if ("java/lang/Double".equals(mi.owner) && "longBitsToDouble".equals(mi.name)) doubleBitsCount++;
                            if ("java/lang/Float".equals(mi.owner) && "intBitsToFloat".equals(mi.name)) floatBitsCount++;
                        }
                        if (i + 2 < insns.length
                            && insns[i] instanceof VarInsnNode v1 && v1.getOpcode() == Opcodes.ILOAD
                            && insns[i + 1] instanceof VarInsnNode v2 && v2.getOpcode() == Opcodes.ILOAD
                            && v1.var == v2.var
                            && (insns[i + 2].getOpcode() == Opcodes.IF_ICMPNE || insns[i + 2].getOpcode() == Opcodes.IF_ICMPEQ)) {
                            opaquePredCount++;
                        }
                    }
                }
            }
        }
        System.out.println("TOTAL_CLASSES=" + totalClasses + " HC_CLASSES=" + hcClasses);
        System.out.println("HC_INT_ARRAY_CLASSES=" + intArrayClasses);
        System.out.println("OPAQUE_PRED=" + opaquePredCount + " DOUBLE_BITS=" + doubleBitsCount + " FLOAT_BITS=" + floatBitsCount);
        System.out.println("LOOKUPSWITCH=" + lookupSwitchCount + " TABLESWITCH=" + tableSwitchCount + " MALFORMED_VARARGS=" + malformedVarargs);
        System.out.println("ILLEGAL_CLASSES=" + illegalClasses.size() + " -> " + illegalClasses);
        System.out.println("ILLEGAL_MEMBERS=" + illegalMembers.size());
        illegalMembers.stream().limit(40).forEach(System.out::println);
        System.out.println("POOL_SAMPLES:");
        poolSamples.forEach(System.out::println);
        System.out.println("INIT_EXTERNAL_CALLS=" + initExternalCalls);
        System.out.println("INIT_OPCODES_COUNT=" + initOpcodes.size() + " -> " + initOpcodes);
    }
}
