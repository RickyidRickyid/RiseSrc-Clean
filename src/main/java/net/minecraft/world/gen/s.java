package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.util.bt;

public class s extends q {
   private final r[] dQV;
   private final int dQW;

   public s(Random var1, int var2) {
      this.dQW = var2;
      this.dQV = new r[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.dQV[var3] = new r(var1);
      }
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8, double var10, double var12) {
      if (var1 == null) {
         var1 = new double[var5 * var6 * var7];
      } else {
         for (int var14 = 0; var14 < var1.length; var14++) {
            var1[var14] = 0.0;
         }
      }

      double var27 = 1.0;

      for (int var16 = 0; var16 < this.dQW; var16++) {
         double var17 = (double)var2 * var27 * var8;
         double var19 = (double)var3 * var27 * var10;
         double var21 = (double)var4 * var27 * var12;
         long var23 = bt.aJ(var17);
         long var25 = bt.aJ(var21);
         var17 -= (double)var23;
         var21 -= (double)var25;
         var23 %= 16777216L;
         var25 %= 16777216L;
         var17 += (double)var23;
         var21 += (double)var25;
         this.dQV[var16].a(var1, var17, var19, var21, var5, var6, var7, var8 * var27, var10 * var27, var12 * var27, var27);
         var27 /= 2.0;
      }

      return var1;
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10) {
      return this.a(var1, var2, 10, var3, var4, 1, var5, var6, 1.0, var8);
   }
}
