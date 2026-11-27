package net.optifine;

import net.minecraft.block.state.IBlockState;

class t implements y {
   @Override
   public int c(IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3) {
      net.minecraft.world.biome.j var4 = s.B(var2, var3);
      return s.ebI != null && var4 == net.minecraft.world.biome.j.dJB ? s.ebI.b(var4, var3) : var4.bj(var3);
   }

   @Override
   public boolean aBi() {
      return false;
   }
}
