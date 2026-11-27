package net.minecraft.item;

import com.google.common.base.Function;

class bu implements Function<ItemStack, String> {
   bu(String[] var1) {
      this.cZZ = var1;
   }

   public String ax(ItemStack var1) {
      int var2 = var1.yP();
      if (var2 < 0 || var2 >= this.cZZ.length) {
         var2 = 0;
      }

      return this.cZZ[var2];
   }
}
