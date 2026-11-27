package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ar;
import net.minecraft.item.b;
import net.minecraft.world.World;

class Bootstrap$13 extends a {
   private boolean cSo = true;

   @Override
   protected ItemStack b(e var1, ItemStack var2) {
      if (b.cXS == b.fR(var2.yP())) {
         World var3 = var1.df();
         net.minecraft.util.b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
         if (ar.a(var2, var3, var4)) {
            if (!var3.dGM) {
               var3.e(2005, var4, 0);
            }
         } else {
            this.cSo = false;
         }

         return var2;
      } else {
         return super.b(var1, var2);
      }
   }

   @Override
   protected void b(e var1) {
      if (this.cSo) {
         var1.df().e(1000, var1.dh(), 0);
      } else {
         var1.df().e(1001, var1.dh(), 0);
      }
   }
}
