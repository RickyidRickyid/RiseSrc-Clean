package net.optifine.shaders;

public class ag {
   public static net.optifine.shaders.config.o a(String var0, net.optifine.shaders.config.o[] var1) {
      if (var1 == null) {
         return null;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            net.optifine.shaders.config.o var3 = var1[var2];
            if (var3.getName().equals(var0)) {
               return var3;
            }
         }

         return null;
      }
   }

   public static net.optifine.shaders.config.aa a(net.optifine.shaders.config.aa[] var0, net.optifine.shaders.config.o[] var1, boolean var2) {
      if (var0 == null) {
         return null;
      } else {
         for (int var3 = 0; var3 < var0.length; var3++) {
            net.optifine.shaders.config.aa var4 = var0[var3];
            if (a(var4, var1, var2)) {
               return var4;
            }
         }

         return null;
      }
   }

   public static boolean a(net.optifine.shaders.config.aa var0, net.optifine.shaders.config.o[] var1, boolean var2) {
      if (var0 == null) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         String[] var3 = var0.aJc();

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            net.optifine.shaders.config.o var6 = a(var5, var1);
            if (var6 != null) {
               String var7 = var2 ? var6.aIb() : var6.Tz();
               String var8 = var0.jN(var5);
               if (!net.minecraft.src.a.a(var7, var8)) {
                  return false;
               }
            }
         }

         return true;
      }
   }
}
