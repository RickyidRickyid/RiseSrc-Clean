package net.minecraft.init;

import java.util.Random;
import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.dispenser.h;
import net.minecraft.entity.projectile.g;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.world.World;

class Bootstrap$8 extends a {
   @Override
   public ItemStack b(e var1, ItemStack var2) {
      ao var3 = BlockDispenser.aQ(var1.zS());
      h var4 = BlockDispenser.a(var1);
      double var5 = var4.getX() + (double)((float)var3.att() * 0.3F);
      double var7 = var4.getY() + (double)((float)var3.atu() * 0.3F);
      double var9 = var4.getZ() + (double)((float)var3.atv() * 0.3F);
      World var11 = var1.df();
      Random var12 = var11.dGA;
      double var13 = var12.nextGaussian() * 0.05 + (double)var3.att();
      double var15 = var12.nextGaussian() * 0.05 + (double)var3.atu();
      double var17 = var12.nextGaussian() * 0.05 + (double)var3.atv();
      var11.H(new g(var11, var5, var7, var9, var13, var15, var17));
      var2.ge(1);
      return var2;
   }

   @Override
   protected void b(e var1) {
      var1.df().e(1009, var1.dh(), 0);
   }
}
