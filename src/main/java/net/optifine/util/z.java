package net.optifine.util;

import net.minecraft.util.bt;

public class z {
   public static final float eQr = (float) Math.PI;
   public static final float eQs = (float) (Math.PI * 2);
   public static final float eQt = (float) (Math.PI / 2);
   private static final float[] eQu = new float[65536];

   public static float cn(float var0) {
      return eQu[(int)((double)(var0 + 1.0F) * 32767.5) & 65535];
   }

   public static float co(float var0) {
      return (float) (Math.PI / 2) - eQu[(int)((double)(var0 + 1.0F) * 32767.5) & 65535];
   }

   public static int u(int[] var0) {
      if (var0.length <= 0) {
         return 0;
      } else {
         int var1 = v(var0);
         return var1 / var0.length;
      }
   }

   public static int v(int[] var0) {
      if (var0.length <= 0) {
         return 0;
      } else {
         int var1 = 0;

         for (int var2 = 0; var2 < var0.length; var2++) {
            int var3 = var0[var2];
            var1 += var3;
         }

         return var1;
      }
   }

   public static int ky(int var0) {
      int var1 = bt.hO(var0);
      return var0 == var1 ? var1 : var1 / 2;
   }

   public static boolean L(float var0, float var1, float var2) {
      return Math.abs(var0 - var1) <= var2;
   }

   public static float cp(float var0) {
      return var0 * 180.0F / bt.dCj;
   }

   public static float cq(float var0) {
      return var0 / 180.0F * bt.dCj;
   }

   public static float ba(double var0) {
      return (float)((double)Math.round(var0 * 1.0E8) / 1.0E8);
   }

   static {
      for (int var0 = 0; var0 < 65536; var0++) {
         eQu[var0] = (float)Math.asin((double)var0 / 32767.5 - 1.0);
      }

      for (int var1 = -1; var1 < 2; var1++) {
         eQu[(int)(((double)var1 + 1.0) * 32767.5) & 65535] = (float)Math.asin((double)var1);
      }
   }
}
