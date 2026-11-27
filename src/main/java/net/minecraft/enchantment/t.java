package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class t extends a {
   public t(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuz);
      this.ee("oxygen");
   }

   @Override
   public int ei(int var1) {
      return 10 * var1;
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + 30;
   }

   @Override
   public int TQ() {
      return 3;
   }
}
