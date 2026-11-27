package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class i extends n {
   private float[][] eNJ;
   private static final float eNK = -Float.MAX_VALUE;

   public i(String var1) {
      super(var1);
      this.aIk();
   }

   public void E(float var1, float var2) {
      int var3 = this.Sw();
      float[] var4 = this.eNJ[var3];
      if (var4[0] != var1 || var4[1] != var2) {
         var4[0] = var1;
         var4[1] = var2;
         int var5 = this.aJA();
         if (var5 >= 0) {
            ARBShaderObjects.glUniform2fARB(var5, var1, var2);
            this.aJC();
         }
      }
   }

   public float[] aJx() {
      int var1 = this.Sw();
      return this.eNJ[var1];
   }

   @Override
   protected void kq(int var1) {
      if (var1 >= this.eNJ.length) {
         float[][] var2 = this.eNJ;
         float[][] var3 = new float[var1 + 10][];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.eNJ = var3;
      }

      if (this.eNJ[var1] == null) {
         this.eNJ[var1] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   @Override
   protected void aIk() {
      this.eNJ = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE}};
   }
}
