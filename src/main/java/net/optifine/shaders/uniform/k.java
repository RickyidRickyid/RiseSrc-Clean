package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class k extends n {
   private float[][] eNJ;
   private static final float eNN = -Float.MAX_VALUE;

   public k(String var1) {
      super(var1);
      this.aIk();
   }

   public void O(float var1, float var2, float var3) {
      int var4 = this.Sw();
      float[] var5 = this.eNJ[var4];
      if (var5[0] != var1 || var5[1] != var2 || var5[2] != var3) {
         var5[0] = var1;
         var5[1] = var2;
         var5[2] = var3;
         int var6 = this.aJA();
         if (var6 >= 0) {
            ARBShaderObjects.glUniform3fARB(var6, var1, var2, var3);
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
         this.eNJ[var1] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   @Override
   protected void aIk() {
      this.eNJ = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
   }
}
