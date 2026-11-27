package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.player.EntityPlayer;

class y implements Predicate<T> {
   y(x var1, Predicate var2, net.minecraft.entity.j var3) {
      this.cIa = var1;
      this.cHY = var2;
      this.cHZ = var3;
   }

   public boolean W(T var1) {
      if (this.cHY != null && !this.cHY.apply(var1)) {
         return false;
      } else if (var1 instanceof d) {
         return false;
      } else {
         if (var1 instanceof EntityPlayer) {
            double var2 = x.a(this.cIa);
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

            if ((double)var1.T(this.cHZ) > var2) {
               return false;
            }
         }

         return x.a(this.cIa, var1, false);
      }
   }
}
