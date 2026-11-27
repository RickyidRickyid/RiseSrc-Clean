package net.minecraft.inventory;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class u extends ak {
   u(t var1, ab var2, int var3, int var4, int var5, int var6) {
      super(var2, var3, var4, var5);
      this.cWO = var6;
   }

   @Override
   public int Hx() {
      return 1;
   }

   @Override
   public boolean H(ItemStack var1) {
      return var1 != null
         && (
            var1.bP() instanceof net.minecraft.item.y
               ? ((net.minecraft.item.y)var1.bP()).cYX == this.cWO
               : (var1.bP() == Item.I(Blocks.cQm) || var1.bP() == Items.cVr) && this.cWO == 0
         );
   }

   @Override
   public String Hy() {
      return net.minecraft.item.y.cYV[this.cWO];
   }
}
