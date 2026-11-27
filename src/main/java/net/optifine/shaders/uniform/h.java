package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class h extends n {
   private int[] eNH;
   private static final int eNI = Integer.MIN_VALUE;

   public h(String var1) {
      super(var1);
      this.aIk();
   }

   public void km(int var1) {
      int var2 = this.Sw();
      int var3 = this.eNH[var2];
      if (var1 != var3) {
         this.eNH[var2] = var1;
         int var4 = this.aJA();
         if (var4 >= 0) {
            ARBShaderObjects.glUniform1iARB(var4, var1);
            this.aJC();
         }
      }
   }

   public int aIf() {
      int var1 = this.Sw();
      return this.eNH[var1];
   }

   @Override
   protected void kq(int var1) {
      if (var1 >= this.eNH.length) {
         int[] var2 = this.eNH;
         int[] var3 = new int[var1 + 10];
         System.arraycopy(var2, 0, var3, 0, var2.length);

         for (int var4 = var2.length; var4 < var3.length; var4++) {
            var3[var4] = Integer.MIN_VALUE;
         }

         this.eNH = var3;
      }
   }

   @Override
   protected void aIk() {
      this.eNH = new int[]{Integer.MIN_VALUE};
   }
}
