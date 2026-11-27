package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

class h extends net.minecraft.entity.ai.e {
   private final e cHz;

   public h(e var1) {
      this.cHz = var1;
   }

   @Override
   public boolean Xo() {
      return this.cHz.bes.SU().gy("mobGriefing") && this.cHz.ZT().dg().xO() != Material.bhM && this.cHz.Wn().nextInt(2000) == 0;
   }

   @Override
   public void Xr() {
      Random var1 = this.cHz.Wn();
      World var2 = this.cHz.bes;
      int var3 = bt.aI(this.cHz.gW - 1.0 + var1.nextDouble() * 2.0);
      int var4 = bt.aI(this.cHz.gX + var1.nextDouble() * 2.0);
      int var5 = bt.aI(this.cHz.gY - 1.0 + var1.nextDouble() * 2.0);
      net.minecraft.util.b var6 = new net.minecraft.util.b(var3, var4, var5);
      Block var7 = var2.L(var6).dg();
      Block var8 = var2.L(var6.arK()).dg();
      if (this.a(var2, var6, this.cHz.ZT().dg(), var7, var8)) {
         var2.a(var6, this.cHz.ZT(), 3);
         this.cHz.E(Blocks.cOs.yz());
      }
   }

   private boolean a(World var1, net.minecraft.util.b var2, Block var3, Block var4, Block var5) {
      return var3.d(var1, var2) && var4.xO() == Material.bhM && var5.xO() != Material.bhM && var5.xS();
   }
}
