import CleanBytecode.Writer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

public final class BuildOfflinePatch implements Opcodes {
   static final String CORE = "rip/vantage/network/core/a";
   static final String HANDLER = "rip/vantage/network/handler/c";
   static final String CONFIG = "rise/local/config/ConfigRuntime";
   static final String RAW_MOUSE = "rise/local/input/RawMouseInput";
   static final Set<String> DISABLED = Collections.emptySet();

   static void reset(MethodNode var0) {
      var0.access &= -1281;
      var0.instructions.clear();
      var0.tryCatchBlocks.clear();
      if (var0.localVariables != null) {
         var0.localVariables.clear();
      }

      var0.visibleLocalVariableAnnotations = null;
      var0.invisibleLocalVariableAnnotations = null;
      var0.maxStack = 32;
      var0.maxLocals = 16;
   }

   static void defaults(MethodNode var0) {
      reset(var0);
      Type var1 = Type.getReturnType(var0.desc);
      switch (var1.getSort()) {
         case 0:
            var0.instructions.add(new InsnNode(177));
            break;
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         default:
            var0.instructions.add(new InsnNode(3));
            var0.instructions.add(new InsnNode(172));
            break;
         case 6:
            var0.instructions.add(new InsnNode(11));
            var0.instructions.add(new InsnNode(174));
            break;
         case 7:
            var0.instructions.add(new InsnNode(9));
            var0.instructions.add(new InsnNode(173));
            break;
         case 8:
            var0.instructions.add(new InsnNode(14));
            var0.instructions.add(new InsnNode(175));
            break;
         case 9:
         case 10:
            if (var1.equals(Type.getType(String.class))) {
               var0.instructions.add(new LdcInsnNode(""));
            } else {
               var0.instructions.add(new InsnNode(1));
            }

            var0.instructions.add(new InsnNode(176));
      }
   }

   static void objectConstructor(MethodNode var0) {
      reset(var0);
      var0.instructions.add(new VarInsnNode(25, 0));
      var0.instructions.add(new MethodInsnNode(183, "java/lang/Object", "<init>", "()V", false));
   }

   static void initialize(InsnList var0, ClassNode var1, String var2, String var3) {
      FieldNode var4 = var1.fields.stream().filter(var1x -> var1x.name.equals(var2)).findFirst().orElseThrow();
      boolean var5 = (var4.access & 8) != 0;
      if (!var5) {
         var0.add(new VarInsnNode(25, 0));
      }

      var0.add(new TypeInsnNode(187, var3));
      var0.add(new InsnNode(89));
      var0.add(new MethodInsnNode(183, var3, "<init>", "()V", false));
      var0.add(new FieldInsnNode(var5 ? 179 : 181, var1.name, var2, "L" + var3 + ";"));
   }

   static void fieldReturn(MethodNode var0, String var1, String var2, String var3, boolean var4) {
      reset(var0);
      if (!var4) {
         var0.instructions.add(new VarInsnNode(25, 0));
      }

      var0.instructions.add(new FieldInsnNode(var4 ? 178 : 180, var1, var2, var3));
      var0.instructions.add(new InsnNode(176));
   }

   static void stubNetwork(ClassNode var0) {
      for (MethodNode var2 : var0.methods) {
         if (var0.name.equals("rip/vantage/network/handler/b")
            && (var2.desc.equals("(Lrip/vantage/commons/packet/impl/server/protection/f;)V") || var2.name.equals("q"))) {
            for (AbstractInsnNode var6 : var2.instructions.toArray()) {
               if (var6 instanceof FieldInsnNode var7 && var7.owner.startsWith("hackclient/rise/") && var7.desc.equals("Ljava/util/concurrent/Executor;")) {
                  var7.owner = "rise/local/config/ConfigRuntime";
                  var7.name = "MAIN_THREAD";
               }

               if (var6 instanceof MethodInsnNode var9 && var9.owner.equals("rip/vantage/util/a")) {
                  if (var9.name.equals("n") && var9.desc.equals("(Lhackclient/rise/gj;)[Ljava/lang/String;")) {
                     var9.owner = "rise/local/config/ConfigRuntime";
                     var9.name = "moduleAliases";
                     var9.desc = "(Ljava/lang/Object;)[Ljava/lang/String;";
                  } else if (var9.name.equals("a") && (var9.desc.equals("(Ljava/lang/Runnable;)V") || var9.desc.equals("(Lrip/vantage/util/c;)V"))) {
                     var9.owner = "rise/local/config/ConfigRuntime";
                     var9.name = "onMainThread";
                     var9.desc = "(Ljava/lang/Runnable;)V";
                  }
               }

               if (var6 instanceof InvokeDynamicInsnNode var10 && var10.desc.endsWith("Lrip/vantage/util/c;")) {
                  var10.desc = var10.desc.substring(0, var10.desc.length() - "Lrip/vantage/util/c;".length()) + "Ljava/lang/Runnable;";
               }

               if (var6 instanceof MethodInsnNode var11 && var11.owner.equals("java/lang/String") && var11.name.equals("contains")) {
                  var11.setOpcode(184);
                  var11.owner = "rise/local/config/ConfigRuntime";
                  var11.name = "containsDelimiter";
                  var11.desc = "(Ljava/lang/String;Ljava/lang/CharSequence;)Z";
               }

               if (var6 instanceof MethodInsnNode var12
                  && var12.owner.equals("java/lang/String")
                  && var12.name.equals("split")
                  && var12.desc.equals("(Ljava/lang/String;)[Ljava/lang/String;")) {
                  var12.setOpcode(184);
                  var12.owner = "rise/local/config/ConfigRuntime";
                  var12.name = "splitConfig";
                  var12.desc = "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;";
               }
            }
         } else if (var0.name.equals("rip/vantage/network/handler/c") && var2.name.equals("sendMessage")) {
            reset(var2);
            var2.instructions.add(new VarInsnNode(25, 1));
            var2.instructions.add(new MethodInsnNode(184, "rise/local/config/ConfigRuntime", "sendMessage", "(Ljava/lang/String;)V", false));
            var2.instructions.add(new InsnNode(177));
         } else if (var2.name.equals("<init>")) {
            objectConstructor(var2);
            if (var0.name.equals("rip/vantage/network/core/a")) {
               initialize(var2.instructions, var0, "eVw", "rip/vantage/commons/util/time/a");
               initialize(var2.instructions, var0, "dgH", "rip/vantage/network/handler/c");
               initialize(var2.instructions, var0, "eVu", "rip/vantage/network/handler/b");
               var2.instructions.add(new VarInsnNode(25, 0));
               var2.instructions.add(new InsnNode(4));
               var2.instructions.add(new FieldInsnNode(181, "rip/vantage/network/core/a", "eVv", "Z"));
               var2.instructions.add(new VarInsnNode(25, 0));
               var2.instructions.add(new LdcInsnNode("rise.offline.username"));
               var2.instructions.add(new LdcInsnNode("User"));
               var2.instructions
                  .add(new MethodInsnNode(184, "java/lang/System", "getProperty", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", false));
               var2.instructions.add(new FieldInsnNode(181, "rip/vantage/network/core/a", "aFx", "Ljava/lang/String;"));
            } else {
               String var3 = var0.name.equals("rip/vantage/network/handler/c") ? "eVF" : "eVC";
               initialize(var2.instructions, var0, var3, "rip/vantage/commons/util/time/a");
            }

            var2.instructions.add(new InsnNode(177));
         } else if (var2.name.equals("<clinit>") && var0.name.equals("rip/vantage/network/core/a")) {
            reset(var2);
            var2.instructions.add(new TypeInsnNode(187, "rip/vantage/network/core/a"));
            var2.instructions.add(new InsnNode(89));
            var2.instructions.add(new MethodInsnNode(183, "rip/vantage/network/core/a", "<init>", "()V", false));
            var2.instructions.add(new FieldInsnNode(179, "rip/vantage/network/core/a", "eVs", "Lrip/vantage/network/core/a;"));
            var2.instructions.add(new InsnNode(177));
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("aLC")) {
            fieldReturn(var2, "rip/vantage/network/core/a", "eVs", "Lrip/vantage/network/core/a;", true);
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("aLL")) {
            fieldReturn(var2, "rip/vantage/network/core/a", "dgH", "Lrip/vantage/network/handler/c;", false);
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("aLK")) {
            fieldReturn(var2, "rip/vantage/network/core/a", "eVu", "Lrip/vantage/network/handler/b;", false);
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("bX")) {
            fieldReturn(var2, "rip/vantage/network/core/a", "aFx", "Ljava/lang/String;", false);
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("aLM")) {
            fieldReturn(var2, "rip/vantage/network/core/a", "eVw", "Lrip/vantage/commons/util/time/a;", false);
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("km")) {
            reset(var2);
            var2.instructions.add(new VarInsnNode(25, 0));
            var2.instructions.add(new VarInsnNode(25, 1));
            var2.instructions.add(new FieldInsnNode(181, "rip/vantage/network/core/a", "aFx", "Ljava/lang/String;"));
            var2.instructions.add(new InsnNode(177));
         } else if (var0.name.equals("rip/vantage/network/core/a") && var2.name.equals("f")) {
            reset(var2);
            var2.instructions.add(new VarInsnNode(25, 0));
            var2.instructions.add(new VarInsnNode(25, 1));
            var2.instructions.add(new FieldInsnNode(181, "rip/vantage/network/core/a", "eVw", "Lrip/vantage/commons/util/time/a;"));
            var2.instructions.add(new InsnNode(177));
         } else {
            defaults(var2);
         }
      }
   }

   static AbstractInsnNode previous(AbstractInsnNode var0) {
      do {
         var0 = var0.getPrevious();
      } while (var0 != null && var0.getOpcode() < 0);

      return var0;
   }

   static AbstractInsnNode next(AbstractInsnNode var0) {
      do {
         var0 = var0.getNext();
      } while (var0 != null && var0.getOpcode() < 0);

      return var0;
   }

   static boolean patch(ClassNode var0) {
      boolean var1 = false;
      if (!var0.name.equals("rip/vantage/network/core/a")
         && !var0.name.equals("rip/vantage/network/handler/c")
         && !var0.name.equals("rip/vantage/network/handler/b")) {
         for (MethodNode var3 : var0.methods) {
            if (var0.name.equals("net/minecraft/util/cb")) {
               if (var3.name.equals("aug")) {
                  reset(var3);
                  var3.instructions.add(new VarInsnNode(25, 0));
                  var3.instructions.add(new MethodInsnNode(184, "rise/local/input/RawMouseInput", "update", "(Ljava/lang/Object;)V", false));
                  var3.instructions.add(new InsnNode(177));
                  var1 = true;
               }

               if (var3.name.equals("aue") || var3.name.equals("auf")) {
                  InsnList var4 = new InsnList();
                  var4.add(new InsnNode(var3.name.equals("aue") ? 4 : 3));
                  var4.add(new MethodInsnNode(184, "rise/local/input/RawMouseInput", "capture", "(Z)V", false));
                  if (var3.name.equals("auf")) {
                     var3.instructions.insert(var4);
                  } else {
                     for (AbstractInsnNode var8 : var3.instructions.toArray()) {
                        if (var8.getOpcode() == 177) {
                           var3.instructions.insertBefore(var8, var4);
                           break;
                        }
                     }
                  }

                  var1 = true;
               }
            }

            if (var0.name.equals("net/minecraft/client/renderer/EntityRenderer") && var3.name.equals("a") && var3.desc.equals("(FJ)V")) {
               var3.instructions.insert(new MethodInsnNode(184, "rise/local/input/RawMouseInput", "syncFocus", "()V", false));
               var1 = true;
            }

            if (var0.name.equals("hackclient/rise/agg") && var3.name.equals("tN")) {
               reset(var3);
               var3.instructions.add(new VarInsnNode(25, 0));
               var3.instructions.add(new MethodInsnNode(184, "rise/local/config/ConfigRuntime", "loadFile", "(Ljava/lang/Object;)Z", false));
               var3.instructions.add(new InsnNode(172));
               var1 = true;
            }

            if (var0.name.equals("hackclient/rise/ack") && var3.name.equals("qT")) {
               reset(var3);
               var3.instructions.add(new MethodInsnNode(184, "rise/local/config/ConfigRuntime", "featuredTuples", "()Ljava/util/ArrayList;", false));
               var3.instructions.add(new InsnNode(176));
               var1 = true;
            }

            if (var0.name.equals("hackclient/rise/aaw") && Arrays.asList("init", "a", "oM", "oN", "oP").contains(var3.name)) {
               defaults(var3);
               var1 = true;
            }

            if (var0.name.equals("hackclient/rise/abs") && var3.name.equals("<init>")) {
               objectConstructor(var3);
               var3.instructions.add(new InsnNode(177));
               var1 = true;
            }

            if (var0.name.equals("hackclient/rise/abs") && var3.name.equals("<clinit>")) {
               defaults(var3);
               var1 = true;
            }

            for (AbstractInsnNode var15 : var3.instructions.toArray()) {
               if (var0.name.equals("hackclient/rise/ack")
                  && var15 instanceof MethodInsnNode var16
                  && var16.owner.equals("hackclient/rise/aem")
                  && var16.name.equals("aY")) {
                  var16.owner = "rise/local/config/ConfigRuntime";
                  var16.name = "fetchUrl";
                  var1 = true;
               }

               if (var0.name.equals("hackclient/rise/adx") && var15 instanceof TypeInsnNode && ((TypeInsnNode)var15).desc.equals("hackclient/rise/aap")) {
                  ((TypeInsnNode)var15).desc = "hackclient/rise/aeb";
                  if (var15.getOpcode() == 187) {
                     var3.instructions.insertBefore(var15, new MethodInsnNode(184, "rise/local/config/ConfigRuntime", "restoreProfile", "()V", false));
                  }

                  var1 = true;
               }

               if (var0.name.equals("hackclient/rise/adx") && var15 instanceof MethodInsnNode && ((MethodInsnNode)var15).owner.equals("hackclient/rise/aap")) {
                  ((MethodInsnNode)var15).owner = "hackclient/rise/aeb";
                  if (((MethodInsnNode)var15).name.equals("<init>")) {
                     var3.instructions.insert(var15, new MethodInsnNode(184, "OfflineBootstrap", "clientReady", "()V", false));
                  }

                  var1 = true;
               }

               if (var0.name.equals("hackclient/rise/al")
                  && var15 instanceof TypeInsnNode
                  && var15.getOpcode() == 187
                  && DISABLED.contains(((TypeInsnNode)var15).desc)) {
                  AbstractInsnNode var17 = previous(var15);
                  AbstractInsnNode var9 = next(var15);
                  AbstractInsnNode var10 = next(var9);
                  AbstractInsnNode var11 = next(var10);
                  if (var17 instanceof VarInsnNode
                     && var17.getOpcode() == 25
                     && var9.getOpcode() == 89
                     && var10 instanceof MethodInsnNode
                     && var11 instanceof MethodInsnNode
                     && ((MethodInsnNode)var11).name.equals("a")) {
                     var3.instructions.remove(var17);
                     var3.instructions.remove(var15);
                     var3.instructions.remove(var9);
                     var3.instructions.remove(var10);
                     var3.instructions.remove(var11);
                     var1 = true;
                  }
               }
            }
         }

         return var1;
      } else {
         stubNetwork(var0);
         return true;
      }
   }

   public static void main(String[] var0) throws Exception {
      int var1 = 0;
      ArrayList var2 = new ArrayList();

      try (
         ZipFile var3 = new ZipFile(var0[0]);
         JarOutputStream var4 = new JarOutputStream(Files.newOutputStream(Paths.get(var0[1])));
      ) {
         Enumeration var5 = var3.entries();

         while (var5.hasMoreElements()) {
            ZipEntry var6 = (ZipEntry)var5.nextElement();
            if (var6.getName().endsWith(".class")) {
               ClassReader var7 = new ClassReader(var3.getInputStream(var6));
               String[] var8 = var7.getInterfaces();
               String[] var9 = new String[var8.length + 1];
               var9[0] = var7.getSuperName();
               System.arraycopy(var8, 0, var9, 1, var8.length);
               CleanBytecode.HIERARCHY.put(var7.getClassName(), var9);
            }
         }

         var5 = var3.entries();

         while (var5.hasMoreElements()) {
            ZipEntry var15 = (ZipEntry)var5.nextElement();
            if (var15.getName().endsWith(".class")) {
               ClassNode var16 = new ClassNode();
               new ClassReader(var3.getInputStream(var15)).accept(var16, 4);
               if (patch(var16)) {
                  Writer var17 = new Writer();
                  var16.accept(var17);
                  var4.putNextEntry(new JarEntry(var15.getName()));
                  var4.write(var17.toByteArray());
                  var4.closeEntry();
                  var2.add(var16.name);
                  var1++;
               }
            }
         }
      }

      Files.write(Paths.get(var0[2]), var2);
      System.out.println("Offline classes patched: " + var1 + " " + var2);
   }
}
