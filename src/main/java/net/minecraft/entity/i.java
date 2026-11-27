package net.minecraft.entity;

import net.minecraft.util.bt;

public class i {
   private final EntityLivingBase cwI;
   private int cwJ;
   private float cwK;

   public i(EntityLivingBase var1) {
      this.cwI = var1;
   }

   public void Vm() {
      double var1 = this.cwI.gW - this.cwI.aTq;
      double var3 = this.cwI.gY - this.cwI.aTs;
      if (var1 * var1 + var3 * var3 > 2.5000003E-7F) {
         this.cwI.cxY = this.cwI.pp;
         this.cwI.pp = this.u(this.cwI.cxY, this.cwI.pp, 75.0F);
         this.cwK = this.cwI.pp;
         this.cwJ = 0;
      } else {
         float var5 = 75.0F;
         if (Math.abs(this.cwI.pp - this.cwK) > 15.0F) {
            this.cwJ = 0;
            this.cwK = this.cwI.pp;
         } else {
            this.cwJ++;
            byte var6 = 10;
            if (this.cwJ > 10) {
               var5 = Math.max(1.0F - (float)(this.cwJ - 10) / 10.0F, 0.0F) * 75.0F;
            }
         }

         this.cwI.cxY = this.u(this.cwI.pp, this.cwI.cxY, var5);
      }
   }

   private float u(float var1, float var2, float var3) {
      float var4 = bt.bN(var1 - var2);
      if (var4 < -var3) {
         var4 = -var3;
      }

      if (var4 >= var3) {
         var4 = var3;
      }

      return var1 - var4;
   }
}
