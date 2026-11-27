package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class x extends a {
   public x(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuw);
      this.ee("waterWalker");
   }

   @Override
   public int ei(int var1) {
      return var1 * 10;
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + 15;
   }

   @Override
   public int TQ() {
      return 3;
   }
}
