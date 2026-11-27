package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class l extends n {
   private float[][] eNJ;
   private static final float eNO = -Float.MAX_VALUE;

   public l(String var1) {
      super(var1);
      this.aIk();
   }

   public void p(float var1, float var2, float var3, float var4) {
      int var5 = this.Sw();
      float[] var6 = this.eNJ[var5];
      if (var6[0] != var1 || var6[1] != var2 || var6[2] != var3 || var6[3] != var4) {
         var6[0] = var1;
         var6[1] = var2;
         var6[2] = var3;
         var6[3] = var4;
         int var7 = this.aJA();
         if (var7 >= 0) {
            ARBShaderObjects.glUniform4fARB(var7, var1, var2, var3, var4);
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
         this.eNJ[var1] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
      }
   }

   @Override
   protected void aIk() {
      this.eNJ = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
   }
}
