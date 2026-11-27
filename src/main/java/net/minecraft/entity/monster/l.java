package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

class l extends net.minecraft.entity.ai.e {
   private final k cHD;
   public int cHE;

   public l(k var1) {
      this.cHD = var1;
   }

   @Override
   public boolean Xo() {
      return this.cHD.VI() != null;
   }

   @Override
   public void Xs() {
      this.cHE = 0;
   }

   @Override
   public void Xq() {
      this.cHD.bd(false);
   }

   @Override
   public void Xr() {
      EntityLivingBase var1 = this.cHD.VI();
      double var2 = 64.0;
      if (var1.U(this.cHD) < 4096.0 && this.cHD.aj(var1)) {
         World var4 = this.cHD.bes;
         this.cHE++;
         if (this.cHE == 10) {
            var4.b(null, 1007, new net.minecraft.util.b(this.cHD), 0);
         }

         if (this.cHE == 20) {
            double var5 = 4.0;
            Vec3 var7 = this.cHD.O(1.0F);
            double var8 = var1.gW - (this.cHD.gW + var7.dDW * 4.0);
            double var10 = var1.Ve().dwY + (double)(var1.height / 2.0F) - (0.5 + this.cHD.gX + (double)(this.cHD.height / 2.0F));
            double var12 = var1.gY - (this.cHD.gY + var7.dDY * 4.0);
            var4.b(null, 1008, new net.minecraft.util.b(this.cHD), 0);
            net.minecraft.entity.projectile.e var14 = new net.minecraft.entity.projectile.e(var4, this.cHD, var8, var10, var12);
            var14.cNR = this.cHD.ZX();
            var14.gW = this.cHD.gW + var7.dDW * 4.0;
            var14.gX = this.cHD.gX + (double)(this.cHD.height / 2.0F) + 0.5;
            var14.gY = this.cHD.gY + var7.dDY * 4.0;
            var4.H(var14);
            this.cHE = -40;
         }
      } else if (this.cHE > 0) {
         this.cHE--;
      }

      this.cHD.bd(this.cHE > 10);
   }
}
