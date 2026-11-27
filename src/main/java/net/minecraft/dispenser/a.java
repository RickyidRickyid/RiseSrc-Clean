package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.world.World;

public class a implements c {
   @Override
   public final ItemStack a(e var1, ItemStack var2) {
      ItemStack var3 = this.b(var1, var2);
      this.b(var1);
      this.a(var1, BlockDispenser.aQ(var1.zS()));
      return var3;
   }

   protected ItemStack b(e var1, ItemStack var2) {
      ao var3 = BlockDispenser.aQ(var1.zS());
      h var4 = BlockDispenser.a(var1);
      ItemStack var5 = var2.ge(1);
      a(var1.df(), var5, 6, var3, var4);
      return var2;
   }

   public static void a(World var0, ItemStack var1, int var2, ao var3, h var4) {
      double var5 = var4.getX();
      double var7 = var4.getY();
      double var9 = var4.getZ();
      if (var3.atx() == ap.dzY) {
         var7 -= 0.125;
      } else {
         var7 -= 0.15625;
      }

      net.minecraft.entity.item.i var11 = new net.minecraft.entity.item.i(var0, var5, var7, var9, var1);
      double var12 = var0.dGA.nextDouble() * 0.1 + 0.2;
      var11.uf = (double)var3.att() * var12;
      var11.ug = 0.2F;
      var11.uh = (double)var3.atv() * var12;
      var11.uf = var11.uf + var0.dGA.nextGaussian() * 0.0075F * (double)var2;
      var11.ug = var11.ug + var0.dGA.nextGaussian() * 0.0075F * (double)var2;
      var11.uh = var11.uh + var0.dGA.nextGaussian() * 0.0075F * (double)var2;
      var0.H(var11);
   }

   protected void b(e var1) {
      var1.df().e(1000, var1.dh(), 0);
   }

   protected void a(e var1, ao var2) {
      var1.df().e(2000, var1.dh(), this.s(var2));
   }

   private int s(ao var1) {
      return var1.att() + 1 + (var1.atv() + 1) * 3;
   }
}
