import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.*;
import java.util.zip.*;
public class ExtractModeAndCmdNames {
  public static void main(String[] a) throws Exception {
    try (ZipFile zf = new ZipFile("D:/Download/RiseSrc-Clean/work/client-pass2-clean.jar")) {
      Map<String, ClassNode> m = new LinkedHashMap<>();
      var en = zf.entries();
      while (en.hasMoreElements()) {
        var e = en.nextElement();
        if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
        ClassNode cn = new ClassNode(Opcodes.ASM9);
        new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);
        m.put(cn.name, cn);
      }
      var ub = m.get("net/minecraft/util/b");
      System.out.println("util/b: super=" + ub.superName + " m=" + ub.methods.size() + " f=" + ub.fields.size());
      for (var cn : m.values()) {
        for (var mn : cn.methods) {
          for (var insn : mn.instructions) {
            if (insn instanceof LdcInsnNode l && "0123456789abcdef".equals(l.cst)) {
              System.out.println("FONT_RENDERER=" + cn.name + " methods=" + cn.methods.size());
            }
          }
        }
      }
      // Check how many modes get a constant String first arg in NEW Mode(...); ...; INVOKESPECIAL <init>
      Set<String> modeClasses = new HashSet<>();
      for (var cn : m.values()) if ("hackclient/rise/aks".equals(cn.superName)) modeClasses.add(cn.name);
      Map<String, String> modeNames = new LinkedHashMap<>();
      for (var cn : m.values()) {
        for (var mn : cn.methods) {
          AbstractInsnNode[] arr = mn.instructions.toArray();
          for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKESPECIAL
                && "<init>".equals(mi.name) && modeClasses.contains(mi.owner)) {
              // look backwards up to 8 insns for first LDC String
              for (int k = i - 1; k >= Math.max(0, i - 10); k--) {
                if (arr[k] instanceof LdcInsnNode l && l.cst instanceof String s) {
                  modeNames.putIfAbsent(mi.owner, cn.name + " -> " + s);
                  break;
                }
              }
            }
          }
        }
      }
      System.out.println("MODE_NAMES_FOUND=" + modeNames.size() + " / " + modeClasses.size());
      modeNames.entrySet().stream().limit(20).forEach(System.out::println);

      // Check Command (extends hackclient/rise/s) names from super("name", ...)
      for (var cn : m.values()) {
        if (!"hackclient/rise/s".equals(cn.superName)) continue;
        String found = "?";
        for (var mn : cn.methods) {
          if (!"<init>".equals(mn.name)) continue;
          for (var insn : mn.instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String s) { found = s; break; }
          }
        }
        System.out.println("CMD " + cn.name + " -> " + found);
      }
    }
  }
}
