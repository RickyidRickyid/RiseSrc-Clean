package net.optifine;

import net.minecraft.block.state.IBlockState;

class v implements y {
   @Override
   public int c(IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3) {
      return s.ebF != null ? s.ebF.A(var2, var3) : net.minecraft.world.c.avG();
   }

   @Override
   public boolean aBi() {
      return s.ebF == null;
   }
}
