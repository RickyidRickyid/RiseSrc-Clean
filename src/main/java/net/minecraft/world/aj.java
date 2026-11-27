package net.minecraft.world;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;

class aj implements Predicate<EntityLivingBase> {
   aj(ai var1) {
      this.dHC = var1;
   }

   public boolean W(EntityLivingBase var1) {
      return var1 != null && var1.UE() && this.dHC.aM(var1.yY());
   }
}
