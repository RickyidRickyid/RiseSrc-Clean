package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class af implements ab {
   public ItemStack cLf;
   public ag cLg;

   public af(Item var1, ag var2) {
      this.cLf = new ItemStack(var1);
      this.cLg = var2;
   }

   public af(ItemStack var1, ag var2) {
      this.cLf = var1;
      this.cLg = var2;
   }

   @Override
   public void a(net.minecraft.village.b var1, Random var2) {
      int var3 = 1;
      if (this.cLg != null) {
         var3 = this.cLg.e(var2);
      }

      ItemStack var4;
      ItemStack var5;
      if (var3 < 0) {
         var4 = new ItemStack(Items.cVi, 1, 0);
         var5 = new ItemStack(this.cLf.bP(), -var3, this.cLf.yP());
      } else {
         var4 = new ItemStack(Items.cVi, var3, 0);
         var5 = new ItemStack(this.cLf.bP(), 1, this.cLf.yP());
      }

      var1.add(new net.minecraft.village.a(var4, var5));
   }
}
