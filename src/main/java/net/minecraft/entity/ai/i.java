package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class i extends e {
   net.minecraft.entity.monster.d cAy;
   EntityLivingBase cAz;

   public i(net.minecraft.entity.monster.d var1) {
      this.cAy = var1;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cAy.VI();
      return this.cAy.ZO() > 0 || var1 != null && this.cAy.U((Entity)var1) < 9.0;
   }

   @Override
   public void Xs() {
      this.cAy.VG().ajx();
      this.cAz = this.cAy.VI();
   }

   @Override
   public void Xq() {
      this.cAz = null;
   }

   @Override
   public void Xr() {
      if (this.cAz == null) {
         this.cAy.fm(-1);
      } else if (this.cAy.U((Entity)this.cAz) > 49.0) {
         this.cAy.fm(-1);
      } else if (!this.cAy.VH().am(this.cAz)) {
         this.cAy.fm(-1);
      } else {
         this.cAy.fm(1);
      }
   }
}
