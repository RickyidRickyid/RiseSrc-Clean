package net.minecraft.potion;

import net.minecraft.util.ResourceLocation;

public class c extends a {
   protected c(int var1, ResourceLocation var2, boolean var3, int var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public double a(int var1, net.minecraft.entity.ai.attributes.a var2) {
      return this.dkr == a.dkd.dkr ? (double)(-0.5F * (float)(var1 + 1)) : 1.3 * (double)(var1 + 1);
   }
}
