package net.optifine;

import net.minecraft.block.state.IBlockState;

class w implements y {
   @Override
   public int c(IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3) {
      return s.ebG != null ? s.ebG.A(var2, var3) : net.minecraft.world.c.avH();
   }

   @Override
   public boolean aBi() {
      return s.ebG == null;
   }
}
