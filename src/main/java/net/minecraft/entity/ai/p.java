package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

class p implements Predicate<Entity> {
   p(o var1) {
      this.cAY = var1;
   }

   public boolean C(Entity var1) {
      if (!(var1 instanceof EntityPlayer)) {
         return false;
      } else if (((EntityPlayer)var1).cLJ.cMZ) {
         return false;
      } else {
         double var2 = this.cAY.XA();
         if (var1.isSneaking()) {
            var2 *= 0.8F;
         }

         if (var1.isInvisible()) {
            float var4 = ((EntityPlayer)var1).acz();
            if (var4 < 0.1F) {
               var4 = 0.1F;
            }

            var2 *= (double)(0.7F * var4);
         }

         return !((double)var1.T(this.cAY.cAU) > var2) && av.a(this.cAY.cAU, (EntityLivingBase)var1, false, true);
      }
   }
}
