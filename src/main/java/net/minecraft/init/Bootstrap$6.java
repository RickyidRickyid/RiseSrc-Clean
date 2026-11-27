package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bs;
import net.minecraft.util.ao;

class Bootstrap$6 extends a {
   @Override
   public ItemStack b(e var1, ItemStack var2) {
      ao var3 = BlockDispenser.aQ(var1.zS());
      double var4 = var1.getX() + (double)var3.att();
      double var6 = (double)((float)var1.dh().xg() + 0.2F);
      double var8 = var1.getZ() + (double)var3.atv();
      Entity var10 = bs.a(var1.df(), var2.yP(), var4, var6, var8);
      if (var10 instanceof EntityLivingBase && var2.aeZ()) {
         var10.ef(var2.getDisplayName());
      }

      var2.ge(1);
      return var2;
   }
}
