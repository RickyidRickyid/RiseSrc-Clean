package net.minecraft.inventory;

import net.minecraft.item.ItemStack;

class f extends ak {
   public f(e var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
   }

   @Override
   public boolean H(ItemStack var1) {
      return var1 != null && var1.bP().as(var1);
   }

   @Override
   public int Hx() {
      return 64;
   }
}
