package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.player.EntityPlayer;

class ah implements Predicate<T> {
   ah(ag var1, Predicate var2) {
      this.cCq = var1;
      this.cCp = var2;
   }

   public boolean W(T var1) {
      if (this.cCp != null && !this.cCp.apply(var1)) {
         return false;
      } else {
         if (var1 instanceof EntityPlayer) {
            double var2 = this.cCq.XH();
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

            if ((double)var1.T(this.cCq.cCS) > var2) {
               return false;
            }
         }

         return this.cCq.a(var1, false);
      }
   }
}
