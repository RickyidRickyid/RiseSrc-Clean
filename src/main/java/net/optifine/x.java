package net.optifine;

import net.minecraft.block.state.IBlockState;

class x implements y {
   @Override
   public int c(IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3) {
      net.minecraft.world.biome.j var4 = s.B(var2, var3);
      return s.ebE != null ? s.ebE.b(var4, var3) : (net.optifine.reflect.g.eru.aEm() ? net.optifine.reflect.g.c(var4, net.optifine.reflect.g.eru) : var4.dKw);
   }

   @Override
   public boolean aBi() {
      return false;
   }
}
