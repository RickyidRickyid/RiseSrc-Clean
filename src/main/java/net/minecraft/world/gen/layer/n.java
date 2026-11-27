package net.minecraft.world.gen.layer;

public class n extends a {
   public n(long var1) {
      super(var1);
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = x.iG(var3 * var4);

      for (int var6 = 0; var6 < var4; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            this.b((long)(var1 + var7), (long)(var2 + var6));
            var5[var7 + var6 * var3] = this.iB(10) == 0 ? 1 : 0;
         }
      }

      if (var1 > -var3 && var1 <= 0 && var2 > -var4 && var2 <= 0) {
         var5[-var1 + -var2 * var3] = 1;
      }

      return var5;
   }
}
