package net.minecraft.enchantment;

import net.minecraft.util.ResourceLocation;

public class k extends a {
   protected k(int var1, ResourceLocation var2, int var3, z var4) {
      super(var1, var2, var3, var4);
      this.ee("fishingSpeed");
   }

   @Override
   public int ei(int var1) {
      return 15 + (var1 - 1) * 9;
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 3;
   }
}
