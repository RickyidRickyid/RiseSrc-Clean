package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

class q extends ak {
   q(p var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
   }

   @Override
   public boolean H(ItemStack var1) {
      return super.H(var1) && var1.bP() == Items.cTU && !this.Hv();
   }
}
