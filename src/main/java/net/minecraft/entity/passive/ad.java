package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;

class ad implements ab {
   @Override
   public void a(net.minecraft.village.b var1, Random var2) {
      net.minecraft.enchantment.a var3 = net.minecraft.enchantment.a.ctt[var2.nextInt(net.minecraft.enchantment.a.ctt.length)];
      int var4 = bt.b(var2, var3.TP(), var3.TQ());
      ItemStack var5 = Items.cVx.a(new net.minecraft.enchantment.g(var3, var4));
      int var6 = 2 + var2.nextInt(5 + var4 * 10) + 3 * var4;
      if (var6 > 64) {
         var6 = 64;
      }

      var1.add(new net.minecraft.village.a(new ItemStack(Items.cUf), new ItemStack(Items.cVi, var6), var5));
   }
}
