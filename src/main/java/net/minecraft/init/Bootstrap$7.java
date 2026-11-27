package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.entity.item.h;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;

class Bootstrap$7 extends a {
   @Override
   public ItemStack b(e var1, ItemStack var2) {
      ao var3 = BlockDispenser.aQ(var1.zS());
      double var4 = var1.getX() + (double)var3.att();
      double var6 = (double)((float)var1.dh().xg() + 0.2F);
      double var8 = var1.getZ() + (double)var3.atv();
      h var10 = new h(var1.df(), var4, var6, var8, var2);
      var1.df().H(var10);
      var2.ge(1);
      return var2;
   }

   @Override
   protected void b(e var1) {
      var1.df().e(1002, var1.dh(), 0);
   }
}
