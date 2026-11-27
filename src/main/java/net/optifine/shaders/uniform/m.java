package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class m extends n {
   private int[][] eNL;
   private static final int eNP = Integer.MIN_VALUE;

   public m(String var1) {
      super(var1);
      this.aIk();
   }

   public void N(int var1, int var2, int var3, int var4) {
      int var5 = this.Sw();
      int[] var6 = this.eNL[var5];
      if (var6[0] != var1 || var6[1] != var2 || var6[2] != var3 || var6[3] != var4) {
         var6[0] = var1;
         var6[1] = var2;
         var6[2] = var3;
         var6[3] = var4;
         int var7 = this.aJA();
         if (var7 >= 0) {
            ARBShaderObjects.glUniform4iARB(var7, var1, var2, var3, var4);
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
         this.eNL[var1] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
      }
   }

   @Override
   protected void aIk() {
      this.eNL = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}};
   }
}
