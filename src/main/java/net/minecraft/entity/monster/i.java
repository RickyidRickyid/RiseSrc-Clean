package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

class i extends net.minecraft.entity.ai.e {
   private final e cHA;

   public i(e var1) {
      this.cHA = var1;
   }

   @Override
   public boolean Xo() {
      return this.cHA.bes.SU().gy("mobGriefing") && this.cHA.ZT().dg().xO() == Material.bhM && this.cHA.Wn().nextInt(20) == 0;
   }

   @Override
   public void Xr() {
      Random var1 = this.cHA.Wn();
      World var2 = this.cHA.bes;
      int var3 = bt.aI(this.cHA.gW - 2.0 + var1.nextDouble() * 4.0);
      int var4 = bt.aI(this.cHA.gX + var1.nextDouble() * 3.0);
      int var5 = bt.aI(this.cHA.gY - 2.0 + var1.nextDouble() * 4.0);
      net.minecraft.util.b var6 = new net.minecraft.util.b(var3, var4, var5);
      IBlockState var7 = var2.L(var6);
      Block var8 = var7.dg();
      if (e.cHu.contains(var8)) {
         this.cHA.E(var7);
         var2.d(var6, Blocks.cOs.yz());
      }
   }
}
