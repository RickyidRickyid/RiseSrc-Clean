package net.minecraft.enchantment;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class w extends a {
   protected w(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuB);
      this.ee("untouching");
   }

   @Override
   public int ei(int var1) {
      return 15;
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 1;
   }

   @Override
   public boolean a(a var1) {
      return super.a(var1) && var1.ctU != ctN.ctU;
   }

   @Override
   public boolean T(ItemStack var1) {
      return var1.bP() == Items.cUy || super.T(var1);
   }
}
