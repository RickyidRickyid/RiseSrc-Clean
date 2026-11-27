import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.*;
import java.util.zip.*;
public class CheckClinit {
  public static void main(String[] a) throws Exception {
    try (ZipFile zf = new ZipFile("D:/Download/RiseSrc-Clean/work/client-pass1-deobf.jar")) {
      var en = zf.entries();
      while (en.hasMoreElements()) {
        ZipEntry e = en.nextElement();
        if (!e.getName().startsWith("hackclient/rise/") || !e.getName().endsWith(".class")) continue;
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, 0);
        boolean hasDecryptor = cn.methods.stream().anyMatch(m -> "o0Oo000O0oO".equals(m.name) && "(ILjava/lang/String;)Ljava/lang/String;".equals(m.desc) && m.instructions.size() > 0);
        boolean hasPoolArr = cn.fields.stream().anyMatch(f -> (f.access & Opcodes.ACC_STATIC) != 0 && ("[Ljava/lang/Object;".equals(f.desc) || "[Ljava/lang/String;".equals(f.desc)) && f.name.length() >= 8);
        if (!hasDecryptor && !hasPoolArr) continue;
        Set<String> calls = new TreeSet<>();
        for (MethodNode m : cn.methods) {
          if (!"<clinit>".equals(m.name)) continue;
          for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof MethodInsnNode mi && !mi.owner.equals(cn.name) && !mi.owner.startsWith("java/")) calls.add(mi.owner + "." + mi.name);
            if (insn instanceof FieldInsnNode fi && !fi.owner.equals(cn.name) && !fi.owner.startsWith("java/")) calls.add("F:" + fi.owner + "." + fi.name);
          }
        }
        System.out.println(cn.name + " decryptor=" + hasDecryptor + " poolArr=" + hasPoolArr + " clinitNonJdk=" + calls);
      }
    }
  }
}
