package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class i extends a {
   protected i(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuD);
      this.ee("durability");
   }

   @Override
   public int ei(int var1) {
      return 5 + (var1 - 1) * 8;
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 3;
   }

   @Override
   public boolean T(ItemStack var1) {
      return var1.aeP() || super.T(var1);
   }

   public static boolean a(ItemStack var0, int var1, Random var2) {
      return (!(var0.bP() instanceof net.minecraft.item.y) || !(var2.nextFloat() < 0.6F)) && var2.nextInt(var1 + 1) > 0;
   }
}
