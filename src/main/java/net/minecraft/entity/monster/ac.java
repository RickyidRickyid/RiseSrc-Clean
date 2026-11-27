package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;

class ac extends net.minecraft.entity.ai.v {
   public ac(ab var1) {
      super(var1, true);
   }

   @Override
   protected void a(net.minecraft.entity.j var1, EntityLivingBase var2) {
      super.a(var1, var2);
      if (var1 instanceof ab) {
         ((ab)var1).ao(var2);
      }
   }
}
