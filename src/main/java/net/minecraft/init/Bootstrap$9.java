package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.material.Material;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

class Bootstrap$9 extends a {
   private final a cSt = new a();

   @Override
   public ItemStack b(e var1, ItemStack var2) {
      ao var3 = BlockDispenser.aQ(var1.zS());
      World var4 = var1.df();
      double var5 = var1.getX() + (double)((float)var3.att() * 1.125F);
      double var7 = var1.getY() + (double)((float)var3.atu() * 1.125F);
      double var9 = var1.getZ() + (double)((float)var3.atv() * 1.125F);
      b var11 = var1.dh().x(var3);
      Material var12 = var4.L(var11).dg().xO();
      double var13;
      if (Material.bhT.equals(var12)) {
         var13 = 1.0;
      } else {
         if (!Material.bhM.equals(var12) || !Material.bhT.equals(var4.L(var11.arK()).dg().xO())) {
            return this.cSt.a(var1, var2);
         }

         var13 = 0.0;
      }

      net.minecraft.entity.item.b var15 = new net.minecraft.entity.item.b(var4, var5, var7 + var13, var9);
      var4.H(var15);
      var2.ge(1);
      return var2;
   }

   @Override
   protected void b(e var1) {
      var1.df().e(1000, var1.dh(), 0);
   }
}
