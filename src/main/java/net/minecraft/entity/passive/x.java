package net.minecraft.entity.passive;

import net.minecraft.util.bt;

class x extends net.minecraft.entity.ai.e {
   private final w cKF;

   public x(w var1) {
      this.cKF = var1;
   }

   @Override
   public boolean Xo() {
      return true;
   }

   @Override
   public void Xr() {
      int var1 = this.cKF.Ws();
      if (var1 > 100) {
         this.cKF.y(0.0F, 0.0F, 0.0F);
      } else if (this.cKF.Wn().nextInt(50) == 0 || !this.cKF.cvU || !this.cKF.abW()) {
         float var2 = this.cKF.Wn().nextFloat() * (float) Math.PI * 2.0F;
         float var3 = bt.bB(var2) * 0.2F;
         float var4 = -0.1F + this.cKF.Wn().nextFloat() * 0.2F;
         float var5 = bt.bx(var2) * 0.2F;
         this.cKF.y(var3, var4, var5);
      }
   }
}
