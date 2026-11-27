package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class e extends a {
   public e(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuE);
      this.ee("arrowKnockback");
   }

   @Override
   public int ei(int var1) {
      return 12 + (var1 - 1) * 20;
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + 25;
   }

   @Override
   public int TQ() {
      return 2;
   }
}
