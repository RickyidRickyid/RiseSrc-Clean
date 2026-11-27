package net.minecraft.entity.monster;

import net.minecraft.entity.ai.bh;
import net.minecraft.entity.ai.bk;
import net.minecraft.util.bt;

class u extends bk {
   private final r cHU;

   public u(r var1) {
      super(var1);
      this.cHU = var1;
   }

   @Override
   public void XY() {
      if (this.cDM && !this.cHU.VG().ajw()) {
         double var1 = this.gW - this.cHU.gW;
         double var3 = this.gX - this.cHU.gX;
         double var5 = this.gY - this.cHU.gY;
         double var7 = var1 * var1 + var3 * var3 + var5 * var5;
         var7 = (double)bt.aG(var7);
         var3 /= var7;
         float var9 = (float)(bt.z(var5, var1) * 180.0 / Math.PI) - 90.0F;
         this.cHU.pn = this.w(this.cHU.pn, var9, 30.0F);
         this.cHU.cxY = this.cHU.pn;
         float var10 = (float)(this.NV * this.cHU.a(net.minecraft.entity.aj.czI).Yn());
         this.cHU.aX(this.cHU.WR() + (var10 - this.cHU.WR()) * 0.125F);
         double var11 = Math.sin((double)(this.cHU.aUE + this.cHU.getEntityId()) * 0.5) * 0.05;
         double var13 = Math.cos((double)(this.cHU.pn * (float) Math.PI / 180.0F));
         double var15 = Math.sin((double)(this.cHU.pn * (float) Math.PI / 180.0F));
         this.cHU.uf += var11 * var13;
         this.cHU.uh += var11 * var15;
         var11 = Math.sin((double)(this.cHU.aUE + this.cHU.getEntityId()) * 0.75) * 0.05;
         this.cHU.ug += var11 * (var15 + var13) * 0.25;
         this.cHU.ug = this.cHU.ug + (double)this.cHU.WR() * var3 * 0.1;
         bh var17 = this.cHU.VD();
         double var18 = this.cHU.gW + var1 / var7 * 2.0;
         double var20 = (double)this.cHU.getEyeHeight() + this.cHU.gX + var3 / var7 * 1.0;
         double var22 = this.cHU.gY + var5 / var7 * 2.0;
         double var24 = var17.XR();
         double var26 = var17.XS();
         double var28 = var17.XT();
         if (!var17.XQ()) {
            var24 = var18;
            var26 = var20;
            var28 = var22;
         }

         this.cHU.VD().d(var24 + (var18 - var24) * 0.125, var26 + (var20 - var26) * 0.125, var28 + (var22 - var28) * 0.125, 10.0F, 40.0F);
         this.cHU.be(true);
      } else {
         this.cHU.aX(0.0F);
         this.cHU.be(false);
      }
   }
}
