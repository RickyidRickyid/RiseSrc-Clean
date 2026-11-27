import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.zip.*;
public class CheckStrFlow {
  public static void main(String[] a) throws Exception {
    try (ZipFile zf = new ZipFile("D:/Download/RiseSrc-Clean/work/client-pass1-deobf.jar")) {
      for (String cls : new String[]{"hackclient/rise/a","hackclient/rise/ahm","hackclient/rise/zq","hackclient/rise/go","hackclient/rise/abs"}) {
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(zf.getInputStream(zf.getEntry(cls + ".class")).readAllBytes()).accept(cn, 0);
        System.out.println("=== " + cls + " ===");
        for (MethodNode m : cn.methods) {
          if (!"<clinit>".equals(m.name)) continue;
          int idx = 0;
          for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof MethodInsnNode mi && !mi.owner.startsWith("java/") && !mi.owner.startsWith("javax/")) {
              System.out.println("  @" + idx + " CALL " + mi.owner + "." + mi.name + mi.desc);
            } else if (insn instanceof FieldInsnNode fi && insn.getOpcode() == Opcodes.PUTSTATIC) {
              System.out.println("  @" + idx + " PUTSTATIC " + fi.owner + "." + fi.name + ":" + fi.desc);
            }
            idx++;
          }
        }
      }
    }
  }
}
