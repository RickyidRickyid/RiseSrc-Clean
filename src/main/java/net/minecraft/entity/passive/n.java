package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLivingBase;

class n extends net.minecraft.entity.ai.b {
   public n(l var1) {
      super(var1, EntityLivingBase.class, 1.4, true);
   }

   @Override
   protected double V(EntityLivingBase var1) {
      return (double)(4.0F + var1.width);
   }
}
