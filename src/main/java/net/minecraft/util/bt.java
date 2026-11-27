package net.minecraft.util;

import java.util.Random;
import java.util.UUID;

public class bt {
   public static final float dCe = bK(2.0F);
   private static final int dCf = 12;
   private static final int dCg = 4095;
   private static final int dCh = 4096;
   private static final int dCi = 1024;
   public static final float dCj = net.optifine.util.z.ba(Math.PI);
   public static final float dCk = net.optifine.util.z.ba(Math.PI * 2);
   public static final float dCl = net.optifine.util.z.ba(Math.PI / 2);
   private static final float dCm = net.optifine.util.z.ba(651.8986469044033);
   public static final float dCn = net.optifine.util.z.ba(Math.PI / 180.0);
   private static final float[] dCo = new float[4096];
   public static boolean dCp = false;
   private static final float[] dCq = new float[65536];
   private static final int[] dCr;
   private static final double dCs;
   private static final double[] dCt;
   private static final double[] dCu;

   public static float bx(float var0) {
      return dCp ? dCo[(int)(var0 * dCm) & 4095] : dCq[(int)(var0 * 10430.378F) & 65535];
   }

   public static float bB(float var0) {
      return dCp ? dCo[(int)(var0 * dCm + 1024.0F) & 4095] : dCq[(int)(var0 * 10430.378F + 16384.0F) & 65535];
   }

   public static float bK(float var0) {
      return (float)Math.sqrt((double)var0);
   }

   public static float aG(double var0) {
      return (float)Math.sqrt(var0);
   }

   public static int bL(float var0) {
      int var1 = (int)var0;
      return var0 < (float)var1 ? var1 - 1 : var1;
   }

   public static int aH(double var0) {
      return (int)(var0 + 1024.0) - 1024;
   }

   public static int aI(double var0) {
      int var2 = (int)var0;
      return var0 < (double)var2 ? var2 - 1 : var2;
   }

   public static long aJ(double var0) {
      long var2 = (long)var0;
      return var0 < (double)var2 ? var2 - 1L : var2;
   }

   public static int aK(double var0) {
      return (int)(var0 >= 0.0 ? var0 : -var0 + 1.0);
   }

   public static float bz(float var0) {
      return var0 >= 0.0F ? var0 : -var0;
   }

   public static int hN(int var0) {
      return var0 >= 0 ? var0 : -var0;
   }

   public static int bM(float var0) {
      int var1 = (int)var0;
      return var0 > (float)var1 ? var1 + 1 : var1;
   }

   public static int aL(double var0) {
      int var2 = (int)var0;
      return var0 > (double)var2 ? var2 + 1 : var2;
   }

   public static int F(int var0, int var1, int var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static float I(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static double aj(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   public static double ak(double var0, double var2, double var4) {
      return var4 < 0.0 ? var0 : (var4 > 1.0 ? var2 : var0 + (var2 - var0) * var4);
   }

   public static double y(double var0, double var2) {
      if (var0 < 0.0) {
         var0 = -var0;
      }

      if (var2 < 0.0) {
         var2 = -var2;
      }

      return var0 > var2 ? var0 : var2;
   }

   public static int aH(int var0, int var1) {
      return var0 < 0 ? -((-var0 - 1) / var1) - 1 : var0 / var1;
   }

   public static int b(Random var0, int var1, int var2) {
      return var1 >= var2 ? var1 : var0.nextInt(var2 - var1 + 1) + var1;
   }

   public static float b(Random var0, float var1, float var2) {
      return var1 >= var2 ? var1 : var0.nextFloat() * (var2 - var1) + var1;
   }

   public static double b(Random var0, double var1, double var3) {
      return var1 >= var3 ? var1 : var0.nextDouble() * (var3 - var1) + var1;
   }

   public static double a(long[] var0) {
      long var1 = 0L;

      for (long var6 : var0) {
         var1 += var6;
      }

      return (double)var1 / (double)var0.length;
   }

   public static boolean y(float var0, float var1) {
      return bz(var1 - var0) < 1.0E-5F;
   }

   public static int aI(int var0, int var1) {
      return (var0 % var1 + var1) % var1;
   }

   public static float bN(float var0) {
      var0 %= 360.0F;
      if (var0 >= 180.0F) {
         var0 -= 360.0F;
      }

      if (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   public static double aM(double var0) {
      var0 %= 360.0;
      if (var0 >= 180.0) {
         var0 -= 360.0;
      }

      if (var0 < -180.0) {
         var0 += 360.0;
      }

      return var0;
   }

   public static int w(String var0, int var1) {
      try {
         return Integer.parseInt(var0);
      } catch (Throwable var3) {
         return var1;
      }
   }

   public static int j(String var0, int var1, int var2) {
      return Math.max(var2, w(var0, var1));
   }

   public static double d(String var0, double var1) {
      try {
         return Double.parseDouble(var0);
      } catch (Throwable var4) {
         return var1;
      }
   }

   public static double c(String var0, double var1, double var3) {
      return Math.max(var3, d(var0, var1));
   }

   public static int hO(int var0) {
      int var1 = var0 - 1;
      var1 |= var1 >> 1;
      var1 |= var1 >> 2;
      var1 |= var1 >> 4;
      var1 |= var1 >> 8;
      var1 |= var1 >> 16;
      return var1 + 1;
   }

   private static boolean hP(int var0) {
      return var0 != 0 && (var0 & var0 - 1) == 0;
   }

   private static int hQ(int var0) {
      var0 = hP(var0) ? var0 : hO(var0);
      return dCr[(int)((long)var0 * 125613361L >> 27) & 31];
   }

   public static int hR(int var0) {
      return hQ(var0) - (hP(var0) ? 0 : 1);
   }

   public static int aJ(int var0, int var1) {
      if (var1 == 0) {
         return 0;
      } else if (var0 == 0) {
         return var1;
      } else {
         if (var0 < 0) {
            var1 *= -1;
         }

         int var2 = var0 % var1;
         return var2 == 0 ? var0 : var0 + var1 - var2;
      }
   }

   public static int J(float var0, float var1, float var2) {
      return G(bL(var0 * 255.0F), bL(var1 * 255.0F), bL(var2 * 255.0F));
   }

   public static int G(int var0, int var1, int var2) {
      int var3 = (var0 << 8) + var1;
      return (var3 << 8) + var2;
   }

   public static int aK(int var0, int var1) {
      int var2 = (var0 & 0xFF0000) >> 16;
      int var3 = (var1 & 0xFF0000) >> 16;
      int var4 = (var0 & 0xFF00) >> 8;
      int var5 = (var1 & 0xFF00) >> 8;
      int var6 = (var0 & 0xFF) >> 0;
      int var7 = (var1 & 0xFF) >> 0;
      int var8 = (int)((float)var2 * (float)var3 / 255.0F);
      int var9 = (int)((float)var4 * (float)var5 / 255.0F);
      int var10 = (int)((float)var6 * (float)var7 / 255.0F);
      return var0 & 0xFF000000 | var8 << 16 | var9 << 8 | var10;
   }

   public static double aN(double var0) {
      return var0 - Math.floor(var0);
   }

   public static long g(Vec3i var0) {
      return H(var0.xf(), var0.xg(), var0.xj());
   }

   public static long H(int var0, int var1, int var2) {
      long var3 = (long)(var0 * 3129871) ^ (long)var2 * 116129781L ^ (long)var1;
      return var3 * var3 * 42317861L + var3 * 11L;
   }

   public static UUID h(Random var0) {
      long var1 = var0.nextLong() & -61441L | 16384L;
      long var3 = var0.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
      return new UUID(var1, var3);
   }

   public static double al(double var0, double var2, double var4) {
      return (var0 - var2) / (var4 - var2);
   }

   public static double z(double var0, double var2) {
      double var4 = var2 * var2 + var0 * var0;
      if (Double.isNaN(var4)) {
         return Double.NaN;
      } else {
         boolean var6 = var0 < 0.0;
         if (var6) {
            var0 = -var0;
         }

         boolean var7 = var2 < 0.0;
         if (var7) {
            var2 = -var2;
         }

         boolean var8 = var0 > var2;
         if (var8) {
            double var9 = var2;
            var2 = var0;
            var0 = var9;
         }

         double var28 = aO(var4);
         var2 *= var28;
         var0 *= var28;
         double var11 = dCs + var0;
         int var13 = (int)Double.doubleToRawLongBits(var11);
         double var14 = dCt[var13];
         double var16 = dCu[var13];
         double var18 = var11 - dCs;
         double var20 = var0 * var16 - var2 * var18;
         double var22 = (6.0 + var20 * var20) * var20 * 0.16666666666666666;
         double var24 = var14 + var22;
         if (var8) {
            var24 = (Math.PI / 2) - var24;
         }

         if (var7) {
            var24 = Math.PI - var24;
         }

         if (var6) {
            var24 = -var24;
         }

         return var24;
      }
   }

   public static double aO(double var0) {
      double var2 = 0.5 * var0;
      long var4 = Double.doubleToRawLongBits(var0);
      var4 = 6910469410427058090L - (var4 >> 1);
      var0 = Double.longBitsToDouble(var4);
      return var0 * (1.5 - var2 * var0 * var0);
   }

   public static int K(float var0, float var1, float var2) {
      int var3 = (int)(var0 * 6.0F) % 6;
      float var4 = var0 * 6.0F - (float)var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var4 * var1);
      float var7 = var2 * (1.0F - (1.0F - var4) * var1);
      float var8;
      float var9;
      float var10;
      switch (var3) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         case 5:
            var8 = var2;
            var9 = var5;
            var10 = var6;
            break;
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + var0 + ", " + var1 + ", " + var2);
      }

      int var11 = F((int)(var8 * 255.0F), 0, 255);
      int var12 = F((int)(var9 * 255.0F), 0, 255);
      int var13 = F((int)(var10 * 255.0F), 0, 255);
      return var11 << 16 | var12 << 8 | var13;
   }

   static {
      for (int var0 = 0; var0 < 65536; var0++) {
         dCq[var0] = (float)Math.sin((double)var0 * Math.PI * 2.0 / 65536.0);
      }

      for (int var5 = 0; var5 < dCo.length; var5++) {
         dCo[var5] = net.optifine.util.z.ba(Math.sin((double)var5 * Math.PI * 2.0 / 4096.0));
      }

      dCr = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
      dCs = 1.7592186E13F;
      dCt = new double[257];
      dCu = new double[257];

      for (int var6 = 0; var6 < 257; var6++) {
         double var1 = (double)var6 / 256.0;
         double var3 = Math.asin(var1);
         dCu[var6] = Math.cos(var3);
         dCt[var6] = var3;
      }
   }
}
