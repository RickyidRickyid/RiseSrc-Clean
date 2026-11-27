package net.optifine.util;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class ac {
   private static final y eQA = a(
      new String[][]{
         {"sun.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"},
         {"jdk.internal.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"}
      }
   );
   private static final y eQB = a(new String[][]{{"sun.misc.VM", "maxDirectMemory"}, {"jdk.internal.misc.VM", "maxDirectMemory"}});

   public static long aKd() {
      return eQA == null ? -1L : eQA.aKb();
   }

   public static long aKe() {
      return eQB == null ? -1L : eQB.aKb();
   }

   private static y a(String[][] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         String[] var3 = var0[var2];

         try {
            return p(var3);
         } catch (Throwable var5) {
            var1.add(var5);
         }
      }

      for (Throwable var7 : var1) {
         net.minecraft.src.a.warn(var7.getClass().getName() + ": " + var7.getMessage());
      }

      return null;
   }

   private static y p(String[] var0) {
      if (var0.length < 2) {
         return null;
      } else {
         Class var1 = Class.forName(var0[0]);
         Method var2 = var1.getMethod(var0[1]);
         var2.setAccessible(true);
         Object var3 = null;

         for (int var4 = 2; var4 < var0.length; var4++) {
            String var5 = var0[var4];
            var3 = var2.invoke(var3);
            var2 = var3.getClass().getMethod(var5);
            var2.setAccessible(true);
         }

         return new ad(var2, var3);
      }
   }
}
