package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

class m extends ak {
   m(j var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
   }

   @Override
   public boolean H(ItemStack var1) {
      return var1.bP() == Items.cUq && net.minecraft.item.b.fR(var1.yP()) == net.minecraft.item.b.cYd;
   }
}
