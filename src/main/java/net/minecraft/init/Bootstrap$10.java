package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.item.aj;
import net.minecraft.util.b;

class Bootstrap$10 extends a {
   private final a cSl = new a();

   @Override
   public ItemStack b(e var1, ItemStack var2) {
      aj var3 = (aj)var2.bP();
      b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      if (var3.ac(var1.df(), var4)) {
         var2.r(Items.cTQ);
         var2.dap = 1;
         return var2;
      } else {
         return this.cSl.a(var1, var2);
      }
   }
}
