package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class h implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      IBlockState var16 = Block.aL(var15[0]);
      return var16.dg().xT() == -1 ? null : new g(var2, var3, var5, var7, var9, var11, var13, var16).Jh();
   }
}
