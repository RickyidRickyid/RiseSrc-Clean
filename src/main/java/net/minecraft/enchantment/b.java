package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class b extends a {
   public b(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuE);
      this.ee("arrowDamage");
   }

   @Override
   public int ei(int var1) {
      return 1 + (var1 - 1) * 10;
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + 15;
   }

   @Override
   public int TQ() {
      return 5;
   }
}
