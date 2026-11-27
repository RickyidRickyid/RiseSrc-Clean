package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class bh {
   private final net.minecraft.entity.p cDG;
   private float cDH;
   private float cDI;
   private boolean cDJ;
   private double gW;
   private double gX;
   private double gY;

   public bh(net.minecraft.entity.p var1) {
      this.cDG = var1;
   }

   public void b(Entity var1, float var2, float var3) {
      this.gW = var1.gW;
      if (var1 instanceof EntityLivingBase) {
         this.gX = var1.gX + (double)var1.getEyeHeight();
      } else {
         this.gX = (var1.Ve().dwY + var1.Ve().dxb) / 2.0;
      }

      this.gY = var1.gY;
      this.cDH = var2;
      this.cDI = var3;
      this.cDJ = true;
   }

   public void d(double var1, double var3, double var5, float var7, float var8) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      this.cDH = var7;
      this.cDI = var8;
      this.cDJ = true;
   }

   public void XP() {
      this.cDG.po = 0.0F;
      if (this.cDJ) {
         this.cDJ = false;
         double var1 = this.gW - this.cDG.gW;
         double var3 = this.gX - (this.cDG.gX + (double)this.cDG.getEyeHeight());
         double var5 = this.gY - this.cDG.gY;
         double var7 = (double)bt.aG(var1 * var1 + var5 * var5);
         float var9 = (float)(bt.z(var5, var1) * 180.0 / Math.PI) - 90.0F;
         float var10 = (float)(-(bt.z(var3, var7) * 180.0 / Math.PI));
         this.cDG.po = this.v(this.cDG.po, var10, this.cDI);
         this.cDG.pp = this.v(this.cDG.pp, var9, this.cDH);
      } else {
         this.cDG.pp = this.v(this.cDG.pp, this.cDG.cxY, 10.0F);
      }

      float var11 = bt.bN(this.cDG.pp - this.cDG.cxY);
      if (!this.cDG.VG().ajw()) {
         if (var11 < -75.0F) {
            this.cDG.pp = this.cDG.cxY - 75.0F;
         }

         if (var11 > 75.0F) {
            this.cDG.pp = this.cDG.cxY + 75.0F;
         }
      }
   }

   private float v(float var1, float var2, float var3) {
      float var4 = bt.bN(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      return var1 + var4;
   }

   public boolean XQ() {
      return this.cDJ;
   }

   public double XR() {
      return this.gW;
   }

   public double XS() {
      return this.gX;
   }

   public double XT() {
      return this.gY;
   }
}
