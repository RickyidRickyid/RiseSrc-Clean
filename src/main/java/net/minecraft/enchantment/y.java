package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class y extends a {
   public y(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuz);
      this.ee("waterWorker");
   }

   @Override
   public int ei(int var1) {
      return 1;
   }

   @Override
   public int ej(int var1) {
      return this.ei(var1) + 40;
   }

   @Override
   public int TQ() {
      return 1;
   }
}
