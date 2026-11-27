package net.minecraft.init;

import net.minecraft.dispenser.a;
import net.minecraft.dispenser.c;
import net.minecraft.dispenser.e;
import net.minecraft.item.ItemStack;
import net.minecraft.item.by;

class Bootstrap$5 implements c {
   private final a cSr = new a();

   @Override
   public ItemStack a(e var1, ItemStack var2) {
      return by.gb(var2.yP()) ? new Bootstrap$5$1(this, var2).a(var1, var2) : this.cSr.a(var1, var2);
   }
}
