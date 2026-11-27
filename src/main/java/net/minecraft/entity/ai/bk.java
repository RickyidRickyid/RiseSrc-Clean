package net.minecraft.entity.ai;

import net.minecraft.util.bt;

public class bk {
   protected net.minecraft.entity.p cDF;
   protected double gW;
   protected double gX;
   protected double gY;
   protected double NV;
   protected boolean cDM;

   public bk(net.minecraft.entity.p var1) {
      this.cDF = var1;
      this.gW = var1.gW;
      this.gX = var1.gX;
      this.gY = var1.gY;
   }

   public boolean XX() {
      return this.cDM;
   }

   public double getSpeed() {
      return this.NV;
   }

   public void k(double var1, double var3, double var5, double var7) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      this.NV = var7;
      this.cDM = true;
   }

   public void XY() {
      this.cDF.aW(0.0F);
      if (this.cDM) {
         this.cDM = false;
         int var1 = bt.aI(this.cDF.Ve().dwY + 0.5);
         double var2 = this.gW - this.cDF.gW;
         double var4 = this.gY - this.cDF.gY;
         double var6 = this.gX - (double)var1;
         double var8 = var2 * var2 + var6 * var6 + var4 * var4;
         if (var8 >= 2.5000003E-7F) {
            float var10 = (float)(bt.z(var4, var2) * 180.0 / Math.PI) - 90.0F;
            this.cDF.pn = this.w(this.cDF.pn, var10, 30.0F);
            this.cDF.aX((float)(this.NV * this.cDF.a(net.minecraft.entity.aj.czI).Yn()));
            if (var6 > 0.0 && var2 * var2 + var4 * var4 < 1.0) {
               this.cDF.VF().XN();
            }
         }
      }
   }

   protected float w(float var1, float var2, float var3) {
      float var4 = bt.bN(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      float var5 = var1 + var4;
      if (var5 < 0.0F) {
         var5 += 360.0F;
      } else if (var5 > 360.0F) {
         var5 -= 360.0F;
      }

      return var5;
   }

   public double getX() {
      return this.gW;
   }

   public double getY() {
      return this.gX;
   }

   public double getZ() {
      return this.gY;
   }
}
