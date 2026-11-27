package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class f extends a {
   public f(int var1, ResourceLocation var2, boolean var3, int var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public void a(EntityLivingBase var1, net.minecraft.entity.ai.attributes.c var2, int var3) {
      super.a(var1, var2, var3);
      if (var1.getHealth() > var1.getMaxHealth()) {
         var1.aY(var1.getMaxHealth());
      }
   }
}
