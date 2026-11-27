package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class b extends a {
   protected b(int var1, ResourceLocation var2, boolean var3, int var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public void a(EntityLivingBase var1, net.minecraft.entity.ai.attributes.c var2, int var3) {
      var1.bb(var1.WU() - (float)(4 * (var3 + 1)));
      super.a(var1, var2, var3);
   }

   @Override
   public void b(EntityLivingBase var1, net.minecraft.entity.ai.attributes.c var2, int var3) {
      var1.bb(var1.WU() + (float)(4 * (var3 + 1)));
      super.b(var1, var2, var3);
   }
}
