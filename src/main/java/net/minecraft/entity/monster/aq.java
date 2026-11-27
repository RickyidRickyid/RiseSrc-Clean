package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

class aq extends net.minecraft.entity.ai.b {
   public aq(ap var1, Class<? extends Entity> var2) {
      super(var1, var2, 1.0, true);
   }

   @Override
   public boolean Xp() {
      float var1 = this.czT.ag(1.0F);
      if (var1 >= 0.5F && this.czT.Wn().nextInt(100) == 0) {
         this.czT.S(null);
         return false;
      } else {
         return super.Xp();
      }
   }

   @Override
   protected double V(EntityLivingBase var1) {
      return (double)(4.0F + var1.width);
   }
}
