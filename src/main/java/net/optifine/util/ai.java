package net.optifine.util;

public class ai {
   private float eQF;
   private float eQG;
   private float eQH;
   private long eQI;

   public ai(float var1, float var2) {
      this(var1, var2, var2);
   }

   public ai(float var1, float var2, float var3) {
      this.eQF = var1;
      this.eQG = var2;
      this.eQH = var3;
      this.eQI = System.currentTimeMillis();
   }

   public float aKf() {
      return this.eQF;
   }

   public float aKg() {
      return this.eQG;
   }

   public float aKh() {
      return this.eQH;
   }

   public long aKi() {
      return this.eQI;
   }

   public float P(float var1, float var2, float var3) {
      this.eQG = var2;
      this.eQH = var3;
      return this.cr(var1);
   }

   public float cr(float var1) {
      long var2 = System.currentTimeMillis();
      float var4 = this.eQF;
      long var5 = this.eQI;
      float var7 = (float)(var2 - var5) / 1000.0F;
      float var8 = var1 >= var4 ? this.eQG : this.eQH;
      float var9 = q(var4, var1, var7, var8);
      this.eQF = var9;
      this.eQI = var2;
      return var9;
   }

   public static float q(float var0, float var1, float var2, float var3) {
      if (var2 <= 0.0F) {
         return var0;
      } else {
         float var4 = var1 - var0;
         float var5;
         if (var3 > 0.0F && var2 < var3 && Math.abs(var4) > 1.0E-6F) {
            float var6 = var3 / var2;
            float var7 = 4.61F;
            float var8 = 0.13F;
            float var9 = 10.0F;
            float var10 = 4.61F - 1.0F / (0.13F + var6 / 10.0F);
            float var11 = var2 / var3 * var10;
            var11 = ae.F(var11, 0.0F, 1.0F);
            var5 = var0 + var4 * var11;
         } else {
            var5 = var1;
         }

         return var5;
      }
   }
}
