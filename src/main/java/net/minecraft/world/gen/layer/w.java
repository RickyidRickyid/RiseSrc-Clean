package net.minecraft.world.gen.layer;

public class w extends a {
   public w(long var1, a var3) {
      super(var1);
      super.dSB = var3;
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int var5 = var1 >> 1;
      int var6 = var2 >> 1;
      int var7 = (var3 >> 1) + 2;
      int var8 = (var4 >> 1) + 2;
      int[] var9 = this.dSB.B(var5, var6, var7, var8);
      int var10 = var7 - 1 << 1;
      int var11 = var8 - 1 << 1;
      int[] var12 = x.iG(var10 * var11);

      for (int var13 = 0; var13 < var8 - 1; var13++) {
         int var14 = (var13 << 1) * var10;
         int var15 = 0;
         int var16 = var9[var15 + 0 + (var13 + 0) * var7];

         for (int var17 = var9[var15 + 0 + (var13 + 1) * var7]; var15 < var7 - 1; var15++) {
            this.b((long)(var15 + var5 << 1), (long)(var13 + var6 << 1));
            int var18 = var9[var15 + 1 + (var13 + 0) * var7];
            int var19 = var9[var15 + 1 + (var13 + 1) * var7];
            var12[var14] = var16;
            var12[var14++ + var10] = this.bl(var16, var17);
            var12[var14] = this.bl(var16, var18);
            var12[var14++ + var10] = this.C(var16, var18, var17, var19);
            var16 = var18;
            var17 = var19;
         }
      }

      int[] var20 = x.iG(var3 * var4);

      for (int var22 = 0; var22 < var4; var22++) {
         System.arraycopy(var12, (var22 + (var2 & 1)) * var10 + (var1 & 1), var20, var22 * var3, var3);
      }

      return var20;
   }

   public static a a(long var0, a var2, int var3) {
      Object var4 = var2;

      for (int var5 = 0; var5 < var3; var5++) {
         var4 = new w(var0 + (long)var5, (a)var4);
      }

      return (a)var4;
   }

   protected int bl(int var1, int var2) {
      int var3 = this.iB(2);
      return var3 == 0 ? var1 : var2;
   }
}
