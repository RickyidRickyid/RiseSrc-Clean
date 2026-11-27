import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.util.*;
import java.util.zip.*;
public class VerifyCoreClasses {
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
      System.out.println("MC_WORLD_SUBS:");
      for (var cn : m.values()) if ("net/minecraft/world/w".equals(cn.superName)) System.out.println("  " + cn.name + " methods=" + cn.methods.size());
      System.out.println("MC_UTIL_3D:");
      for (var cn : m.values()) {
        if (cn.name.startsWith("net/minecraft/util/") && cn.fields.size() >= 3 && cn.fields.size() <= 8) {
          boolean hasXYZ = cn.fields.stream().anyMatch(f -> "D".equals(f.desc) || "I".equals(f.desc));
          if (hasXYZ && cn.methods.size() >= 6 && cn.methods.size() <= 35) {
            List<String> fs = new ArrayList<>();
            for (var f : cn.fields) fs.add(f.name + ":" + f.desc);
            System.out.println("  " + cn.name + " super=" + cn.superName + " m=" + cn.methods.size() + " f=" + fs);
          }
        }
      }
      System.out.println("GUI_CLASSES:");
      for (String g : new String[]{"net/minecraft/client/gui/cz","net/minecraft/client/gui/FontRenderer","net/minecraft/client/gui/ah","net/minecraft/client/gui/az"}) {
        var cn = m.get(g);
        if (cn != null) System.out.println("  " + g + " super=" + cn.superName + " m=" + cn.methods.size() + " f=" + cn.fields.size());
      }
      System.out.println("REFLECTIVE_STRS:");
      for (var cn : m.values()) {
        for (var mn : cn.methods) {
          for (var insn : mn.instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String s) {
              if (s.startsWith("net.minecraft.") || s.startsWith("hackclient.rise.") || s.startsWith("net.optifine.") || s.startsWith("com.alan.")) {
                System.out.println("  " + cn.name + "." + mn.name + " -> \"" + s + "\"");
              }
            }
          }
        }
      }
    }
  }
}
