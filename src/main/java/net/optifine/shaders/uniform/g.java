package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class g extends n {
   private float[] eNF;
   private static final float eNG = -Float.MAX_VALUE;

   public g(String var1) {
      super(var1);
      this.aIk();
   }

   public void cf(float var1) {
      int var2 = this.Sw();
      float var3 = this.eNF[var2];
      if (var1 != var3) {
         this.eNF[var2] = var1;
         int var4 = this.aJA();
         if (var4 >= 0) {
            ARBShaderObjects.glUniform1fARB(var4, var1);
            this.aJC();
         }
      }
   }

   public float getValue() {
      int var1 = this.Sw();
      return this.eNF[var1];
   }

   @Override
   protected void kq(int var1) {
      if (var1 >= this.eNF.length) {
         float[] var2 = this.eNF;
         float[] var3 = new float[var1 + 10];
         System.arraycopy(var2, 0, var3, 0, var2.length);

         for (int var4 = var2.length; var4 < var3.length; var4++) {
            var3[var4] = -Float.MAX_VALUE;
         }

         this.eNF = var3;
      }
   }

   @Override
   protected void aIk() {
      this.eNF = new float[]{-Float.MAX_VALUE};
   }
}
