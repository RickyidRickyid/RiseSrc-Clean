package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

class ac implements ab {
   public ItemStack cKZ;
   public ag cLa;
   public ItemStack cLb;
   public ag cLc;

   public ac(Item var1, ag var2, Item var3, ag var4) {
      this.cKZ = new ItemStack(var1);
      this.cLa = var2;
      this.cLb = new ItemStack(var3);
      this.cLc = var4;
   }

   @Override
   public void a(net.minecraft.village.b var1, Random var2) {
      int var3 = 1;
      if (this.cLa != null) {
         var3 = this.cLa.e(var2);
      }

      int var4 = 1;
      if (this.cLc != null) {
         var4 = this.cLc.e(var2);
      }

      var1.add(
         new net.minecraft.village.a(
            new ItemStack(this.cKZ.bP(), var3, this.cKZ.yP()), new ItemStack(Items.cVi), new ItemStack(this.cLb.bP(), var4, this.cLb.yP())
         )
      );
   }
}
