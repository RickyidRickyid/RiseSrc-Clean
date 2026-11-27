package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

class d extends ak {
   public d(c var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
   }

   @Override
   public boolean H(ItemStack var1) {
      return var1 != null && (var1.bP() == Items.cVi || var1.bP() == Items.cSC || var1.bP() == Items.cSE || var1.bP() == Items.cSD);
   }

   @Override
   public int Hx() {
      return 1;
   }
}
