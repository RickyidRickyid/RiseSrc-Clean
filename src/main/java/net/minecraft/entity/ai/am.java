package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;

public class am extends av {
   net.minecraft.entity.passive.y cCx;
   EntityLivingBase cCy;
   private int cCz;

   public am(net.minecraft.entity.passive.y var1) {
      super(var1, false);
      this.cCx = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (!this.cCx.abX()) {
         return false;
      } else {
         EntityLivingBase var1 = this.cCx.abZ();
         if (var1 == null) {
            return false;
         } else {
            this.cCy = var1.Wo();
            int var2 = var1.Wp();
            return var2 != this.cCz && this.a(this.cCy, false) && this.cCx.b(this.cCy, var1);
         }
      }
   }

   @Override
   public void Xs() {
      this.cCS.S(this.cCy);
      EntityLivingBase var1 = this.cCx.abZ();
      if (var1 != null) {
         this.cCz = var1.Wp();
      }

      super.Xs();
   }
}
