package net.minecraft.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class am extends ak {
   public am(ab var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public boolean H(ItemStack var1) {
      return net.minecraft.tileentity.y.aX(var1) || am(var1);
   }

   @Override
   public int J(ItemStack var1) {
      return am(var1) ? 1 : super.J(var1);
   }

   public static boolean am(ItemStack var0) {
      return var0 != null && var0.bP() != null && var0.bP() == Items.cTQ;
   }
}
