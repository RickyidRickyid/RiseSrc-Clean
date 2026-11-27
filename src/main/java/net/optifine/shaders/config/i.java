package net.optifine.shaders.config;

public class i {
   private float aTH = 1.0F;
   private float bFp = 0.0F;
   private float bFq = 0.0F;

   public i(float var1, float var2, float var3) {
      this.aTH = var1;
      this.bFp = var2;
      this.bFq = var3;
   }

   public float aIq() {
      return this.aTH;
   }

   public float aIr() {
      return this.bFp;
   }

   public float aIs() {
      return this.bFq;
   }

   @Override
   public String toString() {
      return this.aTH + ", " + this.bFp + ", " + this.bFq;
   }
}
