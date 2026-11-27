package net.minecraft.entity.monster;

import net.minecraft.entity.ai.bk;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.bt;

class o extends bk {
   private final k cHH;
   private int cHI;

   public o(k var1) {
      super(var1);
      this.cHH = var1;
   }

   @Override
   public void XY() {
      if (this.cDM) {
         double var1 = this.gW - this.cHH.gW;
         double var3 = this.gX - this.cHH.gX;
         double var5 = this.gY - this.cHH.gY;
         double var7 = var1 * var1 + var3 * var3 + var5 * var5;
         if (this.cHI-- <= 0) {
            this.cHI = this.cHI + this.cHH.Wn().nextInt(5) + 2;
            var7 = (double)bt.aG(var7);
            if (this.m(this.gW, this.gX, this.gY, var7)) {
               this.cHH.uf += var1 / var7 * 0.1;
               this.cHH.ug += var3 / var7 * 0.1;
               this.cHH.uh += var5 / var7 * 0.1;
            } else {
               this.cDM = false;
            }
         }
      }
   }

   private boolean m(double var1, double var3, double var5, double var7) {
      double var9 = (var1 - this.cHH.gW) / var7;
      double var11 = (var3 - this.cHH.gX) / var7;
      double var13 = (var5 - this.cHH.gY) / var7;
      AxisAlignedBB var15 = this.cHH.Ve();

      for (int var16 = 1; (double)var16 < var7; var16++) {
         var15 = var15.ag(var9, var11, var13);
         if (!this.cHH.bes.a(this.cHH, var15).isEmpty()) {
            return false;
         }
      }

      return true;
   }
}
