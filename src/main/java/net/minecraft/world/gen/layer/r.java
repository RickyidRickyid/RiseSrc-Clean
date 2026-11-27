package net.minecraft.world.gen.layer;

public class r extends a {
   public r(long var1, a var3) {
      super(var1);
      this.dSB = var3;
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = this.dSB.B(var1, var2, var3, var4);
      int[] var6 = x.iG(var3 * var4);

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            this.b((long)(var8 + var1), (long)(var7 + var2));
            var6[var8 + var7 * var3] = var5[var8 + var7 * var3] > 0 ? this.iB(299999) + 2 : 0;
         }
      }

      return var6;
   }
}
