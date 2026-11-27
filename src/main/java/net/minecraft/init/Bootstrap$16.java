package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

class Bootstrap$16 extends a {
   private boolean cSq = true;

   @Override
   protected ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      BlockPumpkin var5 = (BlockPumpkin)Blocks.cQm;
      if (var3.aG(var4) && var5.N(var3, var4)) {
         if (!var3.dGM) {
            var3.a(var4, var5.yz(), 3);
         }

         var2.dap--;
      } else {
         this.cSq = false;
      }

      return var2;
   }

   @Override
   protected void b(e var1) {
      if (this.cSq) {
         var1.df().e(1000, var1.dh(), 0);
      } else {
         var1.df().e(1001, var1.dh(), 0);
      }
   }
}
