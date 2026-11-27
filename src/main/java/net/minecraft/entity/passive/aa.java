package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class aa implements ab {
   public Item cKX;
   public ag cKY;

   public aa(Item var1, ag var2) {
      this.cKX = var1;
      this.cKY = var2;
   }

   @Override
   public void a(net.minecraft.village.b var1, Random var2) {
      int var3 = 1;
      if (this.cKY != null) {
         var3 = this.cKY.e(var2);
      }

      var1.add(new net.minecraft.village.a(new ItemStack(this.cKX, var3, 0), Items.cVi));
   }
}
