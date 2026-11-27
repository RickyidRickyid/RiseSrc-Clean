package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;

class ar<T extends EntityLivingBase> extends net.minecraft.entity.ai.ag {
   public ar(ap var1, Class<T> var2) {
      super(var1, var2, true);
   }

   @Override
   public boolean Xo() {
      float var1 = this.cCS.ag(1.0F);
      return !(var1 >= 0.5F) && super.Xo();
   }
}
