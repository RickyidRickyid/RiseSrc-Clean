package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;

class n implements Predicate<EntityLivingBase> {
   n(m var1) {
      this.cAS = var1;
   }

   public boolean W(EntityLivingBase var1) {
      double var2 = this.cAS.Xz();
      if (var1.isSneaking()) {
         var2 *= 0.8F;
      }

      return !var1.isInvisible() && !((double)var1.T(this.cAS.cAN) > var2) && av.a(this.cAS.cAN, var1, false, true);
   }
}
