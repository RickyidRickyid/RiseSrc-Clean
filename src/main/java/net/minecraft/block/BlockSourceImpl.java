package net.minecraft.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.e;
import net.minecraft.tileentity.d;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockSourceImpl implements e {
   private final World bes;
   private final b bet;

   public BlockSourceImpl(World var1, b var2) {
      this.bes = var1;
      this.bet = var2;
   }

   @Override
   public World df() {
      return this.bes;
   }

   @Override
   public double getX() {
      return (double)this.bet.xf() + 0.5;
   }

   @Override
   public double getY() {
      return (double)this.bet.xg() + 0.5;
   }

   @Override
   public double getZ() {
      return (double)this.bet.xj() + 0.5;
   }

   @Override
   public b dh() {
      return this.bet;
   }

   @Override
   public int zS() {
      IBlockState var1 = this.bes.L(this.bet);
      return var1.dg().c(var1);
   }

   @Override
   public <T extends d> T zT() {
      return (T)this.bes.K(this.bet);
   }
}
