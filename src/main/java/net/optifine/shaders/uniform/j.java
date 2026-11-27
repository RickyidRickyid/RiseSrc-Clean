package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class j extends n {
   private int[][] eNL;
   private static final int eNM = Integer.MIN_VALUE;

   public j(String var1) {
      super(var1);
      this.aIk();
   }

   public void bU(int var1, int var2) {
      int var3 = this.Sw();
      int[] var4 = this.eNL[var3];
      if (var4[0] != var1 || var4[1] != var2) {
         var4[0] = var1;
         var4[1] = var2;
         int var5 = this.aJA();
         if (var5 >= 0) {
            ARBShaderObjects.glUniform2iARB(var5, var1, var2);
            this.aJC();
         }
      }
   }

   public int[] aJy() {
      int var1 = this.Sw();
      return this.eNL[var1];
   }

   @Override
   protected void kq(int var1) {
      if (var1 >= this.eNL.length) {
         int[][] var2 = this.eNL;
         int[][] var3 = new int[var1 + 10][];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.eNL = var3;
      }

      if (this.eNL[var1] == null) {
         this.eNL[var1] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
      }
   }

   @Override
   protected void aIk() {
      this.eNL = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE}};
   }
}
