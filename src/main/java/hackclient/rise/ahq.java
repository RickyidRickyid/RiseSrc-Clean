package hackclient.rise;

import net.minecraft.entity.Entity;

public class ahq {
   public static double m(double var0, double var2, double var4) {
      return var2 + (var0 - var2) * var4;
   }

   public static float d(float var0, float var1, float var2) {
      return var1 + (var0 - var1) * var2;
   }

   public static Vector3d a(Vector3d var0, Vector3d var1, double var2) {
      return new Vector3d(m(var0.getX(), var1.getX(), var2), m(var0.getY(), var1.getY(), var2), m(var0.getZ(), var1.getZ(), var2));
   }

   public static Vector3d a(Entity var0, float var1) {
      return new Vector3d(m(var0.gW, var0.aTq, (double)var1), m(var0.gX, var0.aTr, (double)var1), m(var0.gY, var0.aTs, (double)var1));
   }
}
