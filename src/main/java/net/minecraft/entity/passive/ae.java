package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class ae implements ab {
   public ItemStack cLd;
   public ag cLe;

   public ae(Item var1, ag var2) {
      this.cLd = new ItemStack(var1);
      this.cLe = var2;
   }

   @Override
   public void a(net.minecraft.village.b var1, Random var2) {
      int var3 = 1;
      if (this.cLe != null) {
         var3 = this.cLe.e(var2);
      }

      ItemStack var4 = new ItemStack(Items.cVi, var3, 0);
      ItemStack var5 = new ItemStack(this.cLd.bP(), 1, this.cLd.yP());
      var5 = net.minecraft.enchantment.l.a(var2, var5, 5 + var2.nextInt(15));
      var1.add(new net.minecraft.village.a(var4, var5));
   }
}
