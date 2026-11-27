import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.*;
import java.util.zip.*;
public class AuditNatives {
  public static void main(String[] a) throws Exception {
    Set<String> nativeClasses = new TreeSet<>();
    Set<String> referencedTypes = new TreeSet<>();
    try (ZipFile zf = new ZipFile("D:/Download/RiseSrc-Clean/work/client-pass2-clean.jar")) {
      var en = zf.entries();
      while (en.hasMoreElements()) {
        var e = en.nextElement();
        if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);
        boolean isNat = cn.methods.stream().anyMatch(m -> (m.access & Opcodes.ACC_NATIVE) != 0);
        if (!isNat) continue;
        nativeClasses.add(cn.name);
        if (cn.superName != null && !cn.superName.startsWith("java/")) referencedTypes.add(cn.superName);
        for (var itf : cn.interfaces) if (!itf.startsWith("java/")) referencedTypes.add(itf);
        for (var f : cn.fields) collectDesc(f.desc, referencedTypes);
        for (var m : cn.methods) {
          collectDesc(m.desc, referencedTypes);
          for (var insn : m.instructions) {
            if (insn instanceof MethodInsnNode mi && !mi.owner.startsWith("java/")) referencedTypes.add(mi.owner);
            if (insn instanceof FieldInsnNode fi && !fi.owner.startsWith("java/")) referencedTypes.add(fi.owner);
            if (insn instanceof TypeInsnNode ti && !ti.desc.startsWith("java/")) referencedTypes.add(ti.desc);
          }
        }
        System.out.println("NATIVE_CLS: " + cn.name + " super=" + cn.superName + " methods=" + cn.methods.size());
      }
    }
    System.out.println("ALL_NATIVE_COUNT=" + nativeClasses.size() + " -> " + nativeClasses);
    System.out.println("ALL_REFERENCED_NONJDK_TYPES=" + referencedTypes.size() + " -> " + referencedTypes);
  }
  static void collectDesc(String d, Set<String> out) {
    int i = 0;
    while ((i = d.indexOf('L', i)) >= 0) {
      int end = d.indexOf(';', i);
      if (end > i) {
        String t = d.substring(i + 1, end);
        if (!t.startsWith("java/") && !t.startsWith("javax/")) out.add(t);
        i = end + 1;
      } else break;
    }
  }
}
