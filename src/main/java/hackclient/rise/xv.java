package hackclient.rise;

import net.minecraft.util.Vec3;

final class xv {
   private final Vec3 arU;
   double arV;
   float arW;

   xv(Vec3 var1, double var2, float var4) {
      this.arU = var1;
      this.arV = var2;
      this.arW = var4;
   }

   public void A(double var1) {
      this.arV += var1;
   }

   public Vec3 mM() {
      return this.arU;
   }

   public double mN() {
      return this.arV;
   }

   public float mO() {
      return this.arW;
   }

   public void p(float var1) {
      this.arW = var1;
   }
}
