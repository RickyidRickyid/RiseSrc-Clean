package net.minecraft.util;

import net.minecraft.entity.player.EntityPlayer;

public class Vec3 {
   public double dDW;
   public double dDX;
   public double dDY;

   public Vec3(double var1, double var3, double var5) {
      if (var1 == -0.0) {
         var1 = 0.0;
      }

      if (var3 == -0.0) {
         var3 = 0.0;
      }

      if (var5 == -0.0) {
         var5 = 0.0;
      }

      this.dDW = var1;
      this.dDX = var3;
      this.dDY = var5;
   }

   public Vec3(Vec3i var1) {
      this((double)var1.xf(), (double)var1.xg(), (double)var1.xj());
   }

   public Vec3 s(Vec3 var1) {
      return new Vec3(var1.dDW - this.dDW, var1.dDX - this.dDX, var1.dDY - this.dDY);
   }

   public Vec3 auD() {
      double var1 = (double)bt.aG(this.dDW * this.dDW + this.dDX * this.dDX + this.dDY * this.dDY);
      return var1 < 1.0E-4 ? new Vec3(0.0, 0.0, 0.0) : new Vec3(this.dDW / var1, this.dDX / var1, this.dDY / var1);
   }

   public double t(Vec3 var1) {
      return this.dDW * var1.dDW + this.dDX * var1.dDX + this.dDY * var1.dDY;
   }

   public Vec3 u(Vec3 var1) {
      return new Vec3(this.dDX * var1.dDY - this.dDY * var1.dDX, this.dDY * var1.dDW - this.dDW * var1.dDY, this.dDW * var1.dDX - this.dDX * var1.dDW);
   }

   public Vec3 v(Vec3 var1) {
      return this.am(var1.dDW, var1.dDX, var1.dDY);
   }

   public Vec3 am(double var1, double var3, double var5) {
      return this.an(-var1, -var3, -var5);
   }

   public Vec3 w(Vec3 var1) {
      return this.an(var1.dDW, var1.dDX, var1.dDY);
   }

   public Vec3 an(double var1, double var3, double var5) {
      return new Vec3(this.dDW + var1, this.dDX + var3, this.dDY + var5);
   }

   public double x(Vec3 var1) {
      double var2 = var1.dDW - this.dDW;
      double var4 = var1.dDX - this.dDX;
      double var6 = var1.dDY - this.dDY;
      return (double)bt.aG(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public double N(EntityPlayer var1) {
      return this.x(new Vec3(var1.gW, var1.gX, var1.gY));
   }

   public double y(Vec3 var1) {
      double var2 = var1.dDW - this.dDW;
      double var4 = var1.dDX - this.dDX;
      double var6 = var1.dDY - this.dDY;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public double auE() {
      return (double)bt.aG(this.dDW * this.dDW + this.dDX * this.dDX + this.dDY * this.dDY);
   }

   public Vec3 a(Vec3 var1, double var2) {
      double var4 = var1.dDW - this.dDW;
      double var6 = var1.dDX - this.dDX;
      double var8 = var1.dDY - this.dDY;
      if (var4 * var4 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.dDW) / var4;
         return var10 >= 0.0 && var10 <= 1.0 ? new Vec3(this.dDW + var4 * var10, this.dDX + var6 * var10, this.dDY + var8 * var10) : null;
      }
   }

   public Vec3 b(Vec3 var1, double var2) {
      double var4 = var1.dDW - this.dDW;
      double var6 = var1.dDX - this.dDX;
      double var8 = var1.dDY - this.dDY;
      if (var6 * var6 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.dDX) / var6;
         return var10 >= 0.0 && var10 <= 1.0 ? new Vec3(this.dDW + var4 * var10, this.dDX + var6 * var10, this.dDY + var8 * var10) : null;
      }
   }

   public Vec3 c(Vec3 var1, double var2) {
      double var4 = var1.dDW - this.dDW;
      double var6 = var1.dDX - this.dDX;
      double var8 = var1.dDY - this.dDY;
      if (var8 * var8 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.dDY) / var8;
         return var10 >= 0.0 && var10 <= 1.0 ? new Vec3(this.dDW + var4 * var10, this.dDX + var6 * var10, this.dDY + var8 * var10) : null;
      }
   }

   @Override
   public String toString() {
      return "(" + this.dDW + ", " + this.dDX + ", " + this.dDY + ")";
   }

   public Vec3 bO(float var1) {
      float var2 = bt.bB(var1);
      float var3 = bt.bx(var1);
      double var4 = this.dDW;
      double var6 = this.dDX * (double)var2 + this.dDY * (double)var3;
      double var8 = this.dDY * (double)var2 - this.dDX * (double)var3;
      return new Vec3(var4, var6, var8);
   }

   public Vec3 aP(double var1) {
      return new Vec3(this.dDW * var1, this.dDX * var1, this.dDY * var1);
   }

   public Vec3 bP(float var1) {
      float var2 = bt.bB(var1);
      float var3 = bt.bx(var1);
      double var4 = this.dDW * (double)var2 + this.dDY * (double)var3;
      double var6 = this.dDX;
      double var8 = this.dDY * (double)var2 - this.dDW * (double)var3;
      return new Vec3(var4, var6, var8);
   }
}
