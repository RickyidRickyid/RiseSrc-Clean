package net.minecraft.util;

public class AxisAlignedBB {
   public final double dwX;
   public final double dwY;
   public final double dwZ;
   public final double dxa;
   public final double dxb;
   public final double dxc;

   public AxisAlignedBB(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.dwX = Math.min(var1, var7);
      this.dwY = Math.min(var3, var9);
      this.dwZ = Math.min(var5, var11);
      this.dxa = Math.max(var1, var7);
      this.dxb = Math.max(var3, var9);
      this.dxc = Math.max(var5, var11);
   }

   public AxisAlignedBB(b var1, b var2) {
      this.dwX = (double)var1.xf();
      this.dwY = (double)var1.xg();
      this.dwZ = (double)var1.xj();
      this.dxa = (double)var2.xf();
      this.dxb = (double)var2.xg();
      this.dxc = (double)var2.xj();
   }

   public AxisAlignedBB ae(double var1, double var3, double var5) {
      double var7 = this.dwX;
      double var9 = this.dwY;
      double var11 = this.dwZ;
      double var13 = this.dxa;
      double var15 = this.dxb;
      double var17 = this.dxc;
      if (var1 < 0.0) {
         var7 += var1;
      } else if (var1 > 0.0) {
         var13 += var1;
      }

      if (var3 < 0.0) {
         var9 += var3;
      } else if (var3 > 0.0) {
         var15 += var3;
      }

      if (var5 < 0.0) {
         var11 += var5;
      } else if (var5 > 0.0) {
         var17 += var5;
      }

      return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
   }

   public AxisAlignedBB af(double var1, double var3, double var5) {
      double var7 = this.dwX - var1;
      double var9 = this.dwY - var3;
      double var11 = this.dwZ - var5;
      double var13 = this.dxa + var1;
      double var15 = this.dxb + var3;
      double var17 = this.dxc + var5;
      return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
   }

   public AxisAlignedBB p(AxisAlignedBB var1) {
      double var2 = Math.min(this.dwX, var1.dwX);
      double var4 = Math.min(this.dwY, var1.dwY);
      double var6 = Math.min(this.dwZ, var1.dwZ);
      double var8 = Math.max(this.dxa, var1.dxa);
      double var10 = Math.max(this.dxb, var1.dxb);
      double var12 = Math.max(this.dxc, var1.dxc);
      return new AxisAlignedBB(var2, var4, var6, var8, var10, var12);
   }

   public static AxisAlignedBB h(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = Math.min(var0, var6);
      double var14 = Math.min(var2, var8);
      double var16 = Math.min(var4, var10);
      double var18 = Math.max(var0, var6);
      double var20 = Math.max(var2, var8);
      double var22 = Math.max(var4, var10);
      return new AxisAlignedBB(var12, var14, var16, var18, var20, var22);
   }

   public AxisAlignedBB ag(double var1, double var3, double var5) {
      return new AxisAlignedBB(this.dwX + var1, this.dwY + var3, this.dwZ + var5, this.dxa + var1, this.dxb + var3, this.dxc + var5);
   }

   public double a(AxisAlignedBB var1, double var2) {
      if (var1.dxb > this.dwY && var1.dwY < this.dxb && var1.dxc > this.dwZ && var1.dwZ < this.dxc) {
         if (var2 > 0.0 && var1.dxa <= this.dwX) {
            double var6 = this.dwX - var1.dxa;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.dwX >= this.dxa) {
            double var4 = this.dxa - var1.dwX;
            if (var4 > var2) {
               var2 = var4;
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public double b(AxisAlignedBB var1, double var2) {
      if (var1.dxa > this.dwX && var1.dwX < this.dxa && var1.dxc > this.dwZ && var1.dwZ < this.dxc) {
         if (var2 > 0.0 && var1.dxb <= this.dwY) {
            double var6 = this.dwY - var1.dxb;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.dwY >= this.dxb) {
            double var4 = this.dxb - var1.dwY;
            if (var4 > var2) {
               var2 = var4;
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public double c(AxisAlignedBB var1, double var2) {
      if (var1.dxa > this.dwX && var1.dwX < this.dxa && var1.dxb > this.dwY && var1.dwY < this.dxb) {
         if (var2 > 0.0 && var1.dxc <= this.dwZ) {
            double var6 = this.dwZ - var1.dxc;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.dwZ >= this.dxc) {
            double var4 = this.dxc - var1.dwZ;
            if (var4 > var2) {
               var2 = var4;
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public boolean q(AxisAlignedBB var1) {
      return var1.dxa > this.dwX && var1.dwX < this.dxa && var1.dxb > this.dwY && var1.dwY < this.dxb && var1.dxc > this.dwZ && var1.dwZ < this.dxc;
   }

   public boolean o(Vec3 var1) {
      return var1.dDW > this.dwX && var1.dDW < this.dxa && var1.dDX > this.dwY && var1.dDX < this.dxb && var1.dDY > this.dwZ && var1.dDY < this.dxc;
   }

   public double arH() {
      double var1 = this.dxa - this.dwX;
      double var3 = this.dxb - this.dwY;
      double var5 = this.dxc - this.dwZ;
      return (var1 + var3 + var5) / 3.0;
   }

   public AxisAlignedBB ah(double var1, double var3, double var5) {
      double var7 = this.dwX + var1;
      double var9 = this.dwY + var3;
      double var11 = this.dwZ + var5;
      double var13 = this.dxa - var1;
      double var15 = this.dxb - var3;
      double var17 = this.dxc - var5;
      return new AxisAlignedBB(var7, var9, var11, var13, var15, var17);
   }

   public ce c(Vec3 var1, Vec3 var2) {
      Vec3 var3 = var1.a(var2, this.dwX);
      Vec3 var4 = var1.a(var2, this.dxa);
      Vec3 var5 = var1.b(var2, this.dwY);
      Vec3 var6 = var1.b(var2, this.dxb);
      Vec3 var7 = var1.c(var2, this.dwZ);
      Vec3 var8 = var1.c(var2, this.dxc);
      if (!this.p(var3)) {
         var3 = null;
      }

      if (!this.p(var4)) {
         var4 = null;
      }

      if (!this.q(var5)) {
         var5 = null;
      }

      if (!this.q(var6)) {
         var6 = null;
      }

      if (!this.r(var7)) {
         var7 = null;
      }

      if (!this.r(var8)) {
         var8 = null;
      }

      Vec3 var9 = null;
      if (var3 != null) {
         var9 = var3;
      }

      if (var4 != null && (var9 == null || var1.y(var4) < var1.y(var9))) {
         var9 = var4;
      }

      if (var5 != null && (var9 == null || var1.y(var5) < var1.y(var9))) {
         var9 = var5;
      }

      if (var6 != null && (var9 == null || var1.y(var6) < var1.y(var9))) {
         var9 = var6;
      }

      if (var7 != null && (var9 == null || var1.y(var7) < var1.y(var9))) {
         var9 = var7;
      }

      if (var8 != null && (var9 == null || var1.y(var8) < var1.y(var9))) {
         var9 = var8;
      }

      if (var9 == null) {
         return null;
      } else {
         Object var10 = null;
         if (var9 == var3) {
            var10 = ao.dzK;
         } else if (var9 == var4) {
            var10 = ao.dzL;
         } else if (var9 == var5) {
            var10 = ao.dzG;
         } else if (var9 == var6) {
            var10 = ao.dzH;
         } else if (var9 == var7) {
            var10 = ao.dzI;
         } else {
            var10 = ao.dzJ;
         }

         return new ce(var9, (ao)var10);
      }
   }

   private boolean p(Vec3 var1) {
      return var1 != null && var1.dDX >= this.dwY && var1.dDX <= this.dxb && var1.dDY >= this.dwZ && var1.dDY <= this.dxc;
   }

   private boolean q(Vec3 var1) {
      return var1 != null && var1.dDW >= this.dwX && var1.dDW <= this.dxa && var1.dDY >= this.dwZ && var1.dDY <= this.dxc;
   }

   private boolean r(Vec3 var1) {
      return var1 != null && var1.dDW >= this.dwX && var1.dDW <= this.dxa && var1.dDX >= this.dwY && var1.dDX <= this.dxb;
   }

   @Override
   public String toString() {
      return "box[" + this.dwX + ", " + this.dwY + ", " + this.dwZ + " -> " + this.dxa + ", " + this.dxb + ", " + this.dxc + "]";
   }

   public boolean arI() {
      return Double.isNaN(this.dwX)
         || Double.isNaN(this.dwY)
         || Double.isNaN(this.dwZ)
         || Double.isNaN(this.dxa)
         || Double.isNaN(this.dxb)
         || Double.isNaN(this.dxc);
   }
}
