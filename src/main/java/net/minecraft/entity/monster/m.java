package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

class m extends net.minecraft.entity.ai.e {
   private final k cHF;

   public m(k var1) {
      this.cHF = var1;
      this.eO(2);
   }

   @Override
   public boolean Xo() {
      return true;
   }

   @Override
   public void Xr() {
      if (this.cHF.VI() == null) {
         this.cHF.cxY = this.cHF.pn = -((float)bt.z(this.cHF.uf, this.cHF.uh)) * 180.0F / (float) Math.PI;
      } else {
         EntityLivingBase var1 = this.cHF.VI();
         double var2 = 64.0;
         if (var1.U(this.cHF) < 4096.0) {
            double var4 = var1.gW - this.cHF.gW;
            double var6 = var1.gY - this.cHF.gY;
            this.cHF.cxY = this.cHF.pn = -((float)bt.z(var4, var6)) * 180.0F / (float) Math.PI;
         }
      }
   }
}
