package net.minecraft.world.gen.layer;

public class s extends a {
   private final a dSS;
   private final a dST;

   public s(long var1, a var3, a var4) {
      super(var1);
      this.dSS = var3;
      this.dST = var4;
   }

   @Override
   public void O(long var1) {
      this.dSS.O(var1);
      this.dST.O(var1);
      super.O(var1);
   }

   @Override
   public int[] B(int var1, int var2, int var3, int var4) {
      int[] var5 = this.dSS.B(var1, var2, var3, var4);
      int[] var6 = this.dST.B(var1, var2, var3, var4);
      int[] var7 = x.iG(var3 * var4);

      for (int var8 = 0; var8 < var3 * var4; var8++) {
         if (var5[var8] == net.minecraft.world.biome.j.dJv.dKE || var5[var8] == net.minecraft.world.biome.j.dJT.dKE) {
            var7[var8] = var5[var8];
         } else if (var6[var8] == net.minecraft.world.biome.j.dJC.dKE) {
            if (var5[var8] == net.minecraft.world.biome.j.dJH.dKE) {
               var7[var8] = net.minecraft.world.biome.j.dJG.dKE;
            } else if (var5[var8] != net.minecraft.world.biome.j.dJJ.dKE && var5[var8] != net.minecraft.world.biome.j.dJK.dKE) {
               var7[var8] = var6[var8] & 0xFF;
            } else {
               var7[var8] = net.minecraft.world.biome.j.dJK.dKE;
            }
         } else {
            var7[var8] = var5[var8];
         }
      }

      return var7;
   }
}
