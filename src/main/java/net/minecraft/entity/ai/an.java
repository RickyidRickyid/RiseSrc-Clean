package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;

public class an extends av {
   net.minecraft.entity.passive.y cCA;
   EntityLivingBase cCB;
   private int cCC;

   public an(net.minecraft.entity.passive.y var1) {
      super(var1, false);
      this.cCA = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (!this.cCA.abX()) {
         return false;
      } else {
         EntityLivingBase var1 = this.cCA.abZ();
         if (var1 == null) {
            return false;
         } else {
            this.cCB = var1.Wq();
            int var2 = var1.Wr();
            return var2 != this.cCC && this.a(this.cCB, false) && this.cCA.b(this.cCB, var1);
         }
      }
   }

   @Override
   public void Xs() {
      this.cCS.S(this.cCB);
      EntityLivingBase var1 = this.cCA.abZ();
      if (var1 != null) {
         this.cCC = var1.Wr();
      }

      super.Xs();
   }
}
