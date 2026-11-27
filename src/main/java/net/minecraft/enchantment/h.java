package net.minecraft.enchantment;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class h extends a {
   protected h(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuB);
      this.ee("digging");
   }

   @Override
   public int ei(int var1) {
      return 1 + 10 * (var1 - 1);
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 5;
   }

   @Override
   public boolean T(ItemStack var1) {
      return var1.bP() == Items.cUy || super.T(var1);
   }
}
