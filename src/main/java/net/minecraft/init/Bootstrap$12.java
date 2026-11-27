package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockTNT;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

class Bootstrap$12 extends a {
   private boolean cSn = true;

   @Override
   protected ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      if (var3.aG(var4)) {
         var3.d(var4, Blocks.cPt.yz());
         if (var2.d(1, var3.dGA)) {
            var2.dap = 0;
         }
      } else if (var3.L(var4).dg() == Blocks.cPo) {
         Blocks.cPo.b(var3, var4, Blocks.cPo.yz().a(BlockTNT.bfU, true));
         var3.aL(var4);
      } else {
         this.cSn = false;
      }

      return var2;
   }

   @Override
   protected void b(e var1) {
      if (this.cSn) {
         var1.df().e(1000, var1.dh(), 0);
      } else {
         var1.df().e(1001, var1.dh(), 0);
      }
   }
}
