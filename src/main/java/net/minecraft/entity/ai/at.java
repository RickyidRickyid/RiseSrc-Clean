package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;

public class at extends e {
   private final net.minecraft.entity.passive.y cCP;
   private boolean cCQ;

   public at(net.minecraft.entity.passive.y var1) {
      this.cCP = var1;
      this.eO(5);
   }

   @Override
   public boolean Xo() {
      if (!this.cCP.abX()) {
         return false;
      } else if (this.cCP.isInWater()) {
         return false;
      } else if (!this.cCP.aO) {
         return false;
      } else {
         EntityLivingBase var1 = this.cCP.abZ();
         return var1 == null || (!(this.cCP.U(var1) < 144.0) || var1.Wo() == null) && this.cCQ;
      }
   }

   @Override
   public void Xs() {
      this.cCP.VG().ajx();
      this.cCP.aM(true);
   }

   @Override
   public void Xq() {
      this.cCP.aM(false);
   }

   public void aM(boolean var1) {
      this.cCQ = var1;
   }
}
