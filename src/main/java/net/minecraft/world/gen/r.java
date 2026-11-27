package net.minecraft.world.gen;

import java.util.Random;

public class r extends q {
   private final int[] dQP = new int[512];
   public double dDW;
   public double dDX;
   public double dDY;
   private static final double[] dQQ = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] dQR = new double[]{1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0};
   private static final double[] dQS = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};
   private static final double[] dQT = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] dQU = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};

   public r() {
      this(new Random());
   }

   public r(Random var1) {
      this.dDW = var1.nextDouble() * 256.0;
      this.dDX = var1.nextDouble() * 256.0;
      this.dDY = var1.nextDouble() * 256.0;
      int var2 = 0;

      while (var2 < 256) {
         this.dQP[var2] = var2++;
      }

      for (int var5 = 0; var5 < 256; var5++) {
         int var3 = var1.nextInt(256 - var5) + var5;
         int var4 = this.dQP[var5];
         this.dQP[var5] = this.dQP[var3];
         this.dQP[var3] = var4;
         this.dQP[var5 + 256] = this.dQP[var5];
      }
   }

   public final double ar(double var1, double var3, double var5) {
      return var3 + var1 * (var5 - var3);
   }

   public final double a(int var1, double var2, double var4) {
      int var6 = var1 & 15;
      return dQT[var6] * var2 + dQU[var6] * var4;
   }

   public final double b(int var1, double var2, double var4, double var6) {
      int var8 = var1 & 15;
      return dQQ[var8] * var2 + dQR[var8] * var4 + dQS[var8] * var6;
   }

   public void a(double[] var1, double var2, double var4, double var6, int var8, int var9, int var10, double var11, double var13, double var15, double var17) {
      if (var9 == 1) {
         int var19 = 0;
         int var20 = 0;
         int var21 = 0;
         int var22 = 0;
         double var23 = 0.0;
         double var25 = 0.0;
         int var27 = 0;
         double var28 = 1.0 / var17;

         for (int var30 = 0; var30 < var8; var30++) {
            double var31 = var2 + (double)var30 * var11 + this.dDW;
            int var33 = (int)var31;
            if (var31 < (double)var33) {
               var33--;
            }

            int var34 = var33 & 0xFF;
            var31 -= (double)var33;
            double var35 = var31 * var31 * var31 * (var31 * (var31 * 6.0 - 15.0) + 10.0);

            for (int var37 = 0; var37 < var10; var37++) {
               double var38 = var6 + (double)var37 * var15 + this.dDY;
               int var40 = (int)var38;
               if (var38 < (double)var40) {
                  var40--;
               }

               int var41 = var40 & 0xFF;
               var38 -= (double)var40;
               double var42 = var38 * var38 * var38 * (var38 * (var38 * 6.0 - 15.0) + 10.0);
               var19 = this.dQP[var34] + 0;
               var20 = this.dQP[var19] + var41;
               var21 = this.dQP[var34 + 1] + 0;
               var22 = this.dQP[var21] + var41;
               var23 = this.ar(var35, this.a(this.dQP[var20], var31, var38), this.b(this.dQP[var22], var31 - 1.0, 0.0, var38));
               var25 = this.ar(var35, this.b(this.dQP[var20 + 1], var31, 0.0, var38 - 1.0), this.b(this.dQP[var22 + 1], var31 - 1.0, 0.0, var38 - 1.0));
               double var44 = this.ar(var42, var23, var25);
               int var46 = var27++;
               var1[var46] += var44 * var28;
            }
         }
      } else {
         int var66 = 0;
         double var68 = 1.0 / var17;
         int var71 = -1;
         int var73 = 0;
         int var24 = 0;
         int var77 = 0;
         int var26 = 0;
         int var80 = 0;
         int var82 = 0;
         double var29 = 0.0;
         double var85 = 0.0;
         double var86 = 0.0;
         double var87 = 0.0;

         for (int var88 = 0; var88 < var8; var88++) {
            double var90 = var2 + (double)var88 * var11 + this.dDW;
            int var92 = (int)var90;
            if (var90 < (double)var92) {
               var92--;
            }

            int var93 = var92 & 0xFF;
            var90 -= (double)var92;
            double var94 = var90 * var90 * var90 * (var90 * (var90 * 6.0 - 15.0) + 10.0);

            for (int var95 = 0; var95 < var10; var95++) {
               double var45 = var6 + (double)var95 * var15 + this.dDY;
               int var47 = (int)var45;
               if (var45 < (double)var47) {
                  var47--;
               }

               int var48 = var47 & 0xFF;
               var45 -= (double)var47;
               double var49 = var45 * var45 * var45 * (var45 * (var45 * 6.0 - 15.0) + 10.0);

               for (int var51 = 0; var51 < var9; var51++) {
                  double var52 = var4 + (double)var51 * var13 + this.dDX;
                  int var54 = (int)var52;
                  if (var52 < (double)var54) {
                     var54--;
                  }

                  int var55 = var54 & 0xFF;
                  var52 -= (double)var54;
                  double var56 = var52 * var52 * var52 * (var52 * (var52 * 6.0 - 15.0) + 10.0);
                  if (var51 == 0 || var55 != var71) {
                     var71 = var55;
                     var73 = this.dQP[var93] + var55;
                     var24 = this.dQP[var73] + var48;
                     var77 = this.dQP[var73 + 1] + var48;
                     var26 = this.dQP[var93 + 1] + var55;
                     var80 = this.dQP[var26] + var48;
                     var82 = this.dQP[var26 + 1] + var48;
                     var29 = this.ar(var94, this.b(this.dQP[var24], var90, var52, var45), this.b(this.dQP[var80], var90 - 1.0, var52, var45));
                     var85 = this.ar(var94, this.b(this.dQP[var77], var90, var52 - 1.0, var45), this.b(this.dQP[var82], var90 - 1.0, var52 - 1.0, var45));
                     var86 = this.ar(
                        var94, this.b(this.dQP[var24 + 1], var90, var52, var45 - 1.0), this.b(this.dQP[var80 + 1], var90 - 1.0, var52, var45 - 1.0)
                     );
                     var87 = this.ar(
                        var94, this.b(this.dQP[var77 + 1], var90, var52 - 1.0, var45 - 1.0), this.b(this.dQP[var82 + 1], var90 - 1.0, var52 - 1.0, var45 - 1.0)
                     );
                  }

                  double var58 = this.ar(var56, var29, var85);
                  double var60 = this.ar(var56, var86, var87);
                  double var62 = this.ar(var49, var58, var60);
                  int var64 = var66++;
                  var1[var64] += var62 * var68;
               }
            }
         }
      }
   }
}
