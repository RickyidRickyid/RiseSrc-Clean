package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class r extends a {
   protected r(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuA);
      this.ee("knockback");
   }

   @Override
   public int ei(int var1) {
      return 5 + 20 * (var1 - 1);
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 2;
   }
}
