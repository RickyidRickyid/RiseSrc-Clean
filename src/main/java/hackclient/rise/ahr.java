package hackclient.rise;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;

public final class ahr {
   public static double l(double var0, double var2) {
      if (var0 == var2) {
         return var0;
      } else {
         if (var0 > var2) {
            double var4 = var0;
            var0 = var2;
            var2 = var4;
         }

         return ThreadLocalRandom.current().nextDouble(var0, var2);
      }
   }

   public static double a(double var0, int var2) {
      try {
         BigDecimal var3 = BigDecimal.valueOf(var0);
         return var3.setScale(var2, RoundingMode.HALF_UP).doubleValue();
      } catch (Exception var4) {
         return 0.0;
      }
   }

   public static float f(float var0, float var1) {
      float var2 = (float)Math.round(var0 / var1);
      return var1 * var2;
   }

   public static double a(double var0, int var2, double var3) {
      double var5 = var3 / 2.0;
      double var7 = Math.floor(var0 / var3) * var3;
      return var0 >= var7 + var5
         ? new BigDecimal(Math.ceil(var0 / var3) * var3).setScale(var2, RoundingMode.HALF_UP).doubleValue()
         : new BigDecimal(var7).setScale(var2, RoundingMode.HALF_UP).doubleValue();
   }

   public static double m(double var0, double var2) {
      double var4 = (double)Math.round(var0 / var2) * var2;
      var4 *= 1000.0;
      var4 = (double)((int)var4);
      return var4 / 1000.0;
   }

   public static double n(double var0, double var2, double var4) {
      return var0 + var4 * (var2 - var0);
   }

   public static float e(float var0, float var1, float var2) {
      return var0 + var2 * (var1 - var0);
   }

   public static double d(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var6 - var0;
      double var14 = var8 - var2;
      double var16 = var10 - var4;
      return (double)net.minecraft.util.bt.aG(var12 * var12 + var14 * var14 + var16 * var16);
   }

   public static double c(double var0, double var2, double var4) {
      return Math.max(var0, Math.min(var2, var4));
   }

   public static double n(double var0, double var2) {
      return Math.min(Math.abs(var0 - var2), Math.min(Math.abs(var0 - 360.0) - Math.abs(var2 - 0.0), Math.abs(var2 - 360.0) - Math.abs(var0 - 0.0)));
   }

   public static double b(Vector3d var0, Vector3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      double var6 = Math.toDegrees(Math.atan2(var4, var2)) - 90.0;
      return (double)net.minecraft.util.bt.bN((float)var6);
   }

   @Generated
   private ahr() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
