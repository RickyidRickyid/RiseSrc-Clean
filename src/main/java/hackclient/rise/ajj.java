package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;

public final class ajj implements aeh {
   public static Vector2f c(Vector3d var0, Vector3d var1) {
      Vector3d var2 = var1.f(var0);
      double var3 = Math.hypot(var2.getX(), var2.getZ());
      if (ah(var2.getX()) && ah(var2.getY()) && ah(var2.getZ()) && ah(var3)) {
         float var5 = (float)(net.minecraft.util.bt.z(var2.getZ(), var2.getX()) * 180.0F / (float)Math.PI) - 90.0F;
         float var6 = (float)(-(net.minecraft.util.bt.z(var2.getY(), var3) * 180.0F / (float)Math.PI));
         return new Vector2f(var5, var6);
      } else {
         return aHu.bki == null ? new Vector2f(0.0F, 0.0F) : new Vector2f(aHu.bki.pn, aHu.bki.po);
      }
   }

   public static Vector2f z(Entity var0) {
      if (A(var0) && aHu.bki != null) {
         return d(var0.Uz().x(0.0, Math.max(0.0, Math.min(aHu.bki.gX - var0.gX + (double)aHu.bki.getEyeHeight(), (var0.Ve().dxb - var0.Ve().dwY) * 0.9)), 0.0));
      } else {
         return aHu.bki == null ? new Vector2f(0.0F, 0.0F) : new Vector2f(aHu.bki.pn, aHu.bki.po);
      }
   }

   public static Vec3 b(net.minecraft.util.b var0, net.minecraft.util.ao var1) {
      double var2 = (double)var0.xf() + 0.5;
      double var4 = (double)var0.xg() + 0.5;
      double var6 = (double)var0.xj() + 0.5;
      var2 += (double)var1.aty().xf() * 0.5;
      var4 += (double)var1.aty().xg() * 0.5;
      var6 += (double)var1.aty().xj() * 0.5;
      return new Vec3(var2, var4, var6);
   }

   public static Vector2f a(Entity var0, boolean var1, double var2) {
      Vector2f var4 = z(var0);
      if (var1 && A(var0) && ah(var2) && !(var2 <= 0.0)) {
         net.minecraft.util.ce var5 = aep.c(var4, var2);
         if (var5 != null && var5.dCK == net.minecraft.util.cf.dCP) {
            return var4;
         } else {
            for (double var6 = 1.0; var6 >= 0.0; var6 -= 0.25 + Math.random() * 0.1) {
               for (double var8 = 1.0; var8 >= -0.5; var8 -= 0.5) {
                  for (double var10 = 1.0; var10 >= -0.5; var10 -= 0.5) {
                     Vector2f var12 = d(
                        var0.Uz().x((var0.Ve().dxa - var0.Ve().dwX) * var8, (var0.Ve().dxb - var0.Ve().dwY) * var6, (var0.Ve().dxc - var0.Ve().dwZ) * var10)
                     );
                     net.minecraft.util.ce var13 = aep.c(var12, var2);
                     if (var13 != null && var13.dCK == net.minecraft.util.cf.dCP) {
                        return var12;
                     }
                  }
               }
            }

            return var4;
         }
      } else {
         return var4;
      }
   }

   public static Vector2f a(Entity var0, AxisAlignedBB var1, boolean var2, double var3, boolean var5) {
      return a(var0, var1, var2, var3, var5, 0.0F);
   }

   public static Vector2f a(Entity var0, AxisAlignedBB var1, boolean var2, double var3, boolean var5, float var6) {
      if (var1 != null && !var1.arI()) {
         Vec3 var7 = var2 ? i(var1) : h(var1);
         return h(a(var0, var1, var7, var3, var5, var6));
      } else {
         return z(var0);
      }
   }

   public static Vec3 a(Entity var0, AxisAlignedBB var1, Vec3 var2, double var3, boolean var5, float var6) {
      if (var0 != null && var1 != null && var2 != null) {
         Vec3 var7 = aHu.bki.aQ(1.0F);
         Vec3 var8 = i(var1);
         Vector2f var9 = h(var2);
         Vector2f var10 = h(var8);
         if (a(var10, var0, var3, var5, var6)) {
            return var8;
         } else {
            Vec3 var11 = null;
            double var12 = Double.MAX_VALUE;

            for (Vec3 var15 : a(var1, var2)) {
               Vector2f var16 = h(var15);
               if (a(var16, var0, var3, var5, var6)) {
                  double var17 = (double)Math.abs(net.minecraft.util.bt.bN(var16.getX() - var9.getX()));
                  double var19 = (double)Math.abs(var16.getY() - var9.getY());
                  double var21 = var15.y(var7) + (var17 + var19) * 1.0E-5;
                  if (var21 < var12) {
                     var12 = var21;
                     var11 = var15;
                  }
               }
            }

            return var11 == null ? var2 : var11;
         }
      } else {
         return var2;
      }
   }

   public static boolean a(Vector2f var0, Entity var1, double var2, boolean var4) {
      return a(var0, var1, var2, var4, 0.0F);
   }

   public static boolean a(Vector2f var0, Entity var1, double var2, boolean var4, float var5) {
      net.minecraft.util.ce var6 = aep.a(var0, var2, var5, aHu.bki, var4);
      return var6 != null && var6.dCK == net.minecraft.util.cf.dCP && var6.dCM == var1;
   }

   private static Vec3 h(AxisAlignedBB var0) {
      double var1 = var0.dxb - var0.dwY;
      double var3 = var0.dwY + Math.max(0.0, Math.min(aHu.bki.gX - var0.dwY + (double)aHu.bki.getEyeHeight(), var1 * 0.9));
      return new Vec3(var0.dwX + (var0.dxa - var0.dwX) / 2.0, var3, var0.dwZ + (var0.dxc - var0.dwZ) / 2.0);
   }

   private static List<Vec3> a(AxisAlignedBB var0, Vec3 var1) {
      double[] var2 = new double[]{0.05, 0.25, 0.5, 0.75, 0.95};
      double[] var3 = new double[]{0.05, 0.2, 0.35, 0.5, 0.65, 0.8, 0.95};
      ArrayList var4 = new ArrayList(var2.length * var3.length * 4 + var2.length * var2.length * 2 + 2);
      var4.add(var1);
      var4.add(h(var0));

      for (double var8 : var3) {
         for (double var13 : var2) {
            var4.add(a(var0, 0.01, var8, var13));
            var4.add(a(var0, 0.99, var8, var13));
            var4.add(a(var0, var13, var8, 0.01));
            var4.add(a(var0, var13, var8, 0.99));
         }
      }

      for (double var18 : var2) {
         for (double var22 : var2) {
            var4.add(a(var0, var18, 0.02, var22));
            var4.add(a(var0, var18, 0.98, var22));
         }
      }

      return var4;
   }

   private static Vec3 a(AxisAlignedBB var0, double var1, double var3, double var5) {
      return new Vec3(var0.dwX + (var0.dxa - var0.dwX) * var1, var0.dwY + (var0.dxb - var0.dwY) * var3, var0.dwZ + (var0.dxc - var0.dwZ) * var5);
   }

   public static Vec3 i(AxisAlignedBB var0) {
      Vec3 var1 = aHu.bki.aQ(1.0F);
      return new Vec3(
         c(var1.dDW, var0.dwX + 0.03, var0.dxa - 0.03), c(var1.dDX, var0.dwY + 0.03, var0.dxb - 0.03), c(var1.dDY, var0.dwZ + 0.03, var0.dxc - 0.03)
      );
   }

   private static double c(double var0, double var2, double var4) {
      return var2 > var4 ? (var2 + var4) / 2.0 : Math.max(var2, Math.min(var4, var0));
   }

   private static boolean A(Entity var0) {
      return var0 != null && var0.Ve() != null && !var0.Ve().arI() && ah(var0.gW) && ah(var0.gX) && ah(var0.gY);
   }

   private static boolean ah(double var0) {
      return !Double.isNaN(var0) && !Double.isInfinite(var0);
   }

   public static Vector2f a(Vec3 var0, net.minecraft.util.ao var1) {
      return a(new Vector3d(var0.dDW, var0.dDX, var0.dDY), var1);
   }

   public static Vector2f h(Vec3 var0) {
      return c(aHu.bki.Uz().x(0.0, (double)aHu.bki.getEyeHeight(), 0.0), new Vector3d(var0.dDW, var0.dDX, var0.dDY));
   }

   public static Vector2f w(net.minecraft.util.b var0) {
      return c(aHu.bki.Uz().x(0.0, (double)aHu.bki.getEyeHeight(), 0.0), new Vector3d((double)var0.xf(), (double)var0.xg(), (double)var0.xj()).x(0.5, 0.5, 0.5));
   }

   public static Vector2f d(Vector3d var0) {
      return c(aHu.bki.Uz().x(0.0, (double)aHu.bki.getEyeHeight(), 0.0), var0);
   }

   public static Vector2f a(Vector3d var0, net.minecraft.util.ao var1) {
      double var2 = var0.getX() + 0.5;
      double var4 = var0.getY() + 0.5;
      double var6 = var0.getZ() + 0.5;
      var2 += (double)var1.aty().xf() * 0.5;
      var4 += (double)var1.aty().xg() * 0.5;
      var6 += (double)var1.aty().xj() * 0.5;
      return d(new Vector3d(var2, var4, var6));
   }

   public static Vector2f m(Vector2f var0) {
      Vector2f var1 = aHu.bki.Ep();
      float var2 = (float)((double)aHu.aLB.cjO * (1.0 + Math.random() / 1000000.0) * 0.6F + 0.2F);
      double var3 = (double)(var2 * var2 * var2 * 8.0F) * 0.15;
      float var5 = var1.x + (float)((double)Math.round((double)(var0.x - var1.x) / var3) * var3);
      float var6 = var1.y + (float)((double)Math.round((double)(var0.y - var1.y) / var3) * var3);
      return new Vector2f(var5, net.minecraft.util.bt.I(var6, -90.0F, 90.0F));
   }

   public static Vector2f b(Vector2f var0, Vector2f var1) {
      float var2 = (float)((double)aHu.aLB.cjO * (1.0 + Math.random() / 1000000.0) * 0.6F + 0.2F);
      double var3 = (double)(var2 * var2 * var2 * 8.0F) * 0.15;
      float var5 = var1.x + (float)((double)Math.round((double)(var0.x - var1.x) / var3) * var3);
      float var6 = var1.y + (float)((double)Math.round((double)(var0.y - var1.y) / var3) * var3);
      return new Vector2f(var5, net.minecraft.util.bt.I(var6, -90.0F, 90.0F));
   }

   public static Vector2f n(Vector2f var0) {
      Vector2f var1 = aHu.bki.Ep();
      float var2 = var1.x + net.minecraft.util.bt.bN(var0.x - var1.x);
      float var3 = net.minecraft.util.bt.I(var0.y, -90.0F, 90.0F);
      return new Vector2f(var2, var3);
   }

   public static Vector2f o(Vector2f var0) {
      if (var0 == null) {
         return null;
      } else {
         float var1 = var0.x + net.minecraft.util.bt.bN(aHu.bki.pn - var0.x);
         float var2 = aHu.bki.po;
         return new Vector2f(var1, var2);
      }
   }

   public static Vector2f d(Vector2f var0, double var1) {
      return a(bs.fl, var0, var1);
   }

   public static Vector2f a(Vector2f var0, Vector2f var1, double var2) {
      if (var2 != 0.0) {
         double var4 = (double)net.minecraft.util.bt.bN(var1.x - var0.x);
         double var6 = (double)(var1.y - var0.y);
         double var8 = Math.sqrt(var4 * var4 + var6 * var6);
         if (var8 < 1.0E-4) {
            return new Vector2f(0.0F, 0.0F);
         } else {
            double var10 = Math.abs(var4 / var8);
            double var12 = Math.abs(var6 / var8);
            double var14 = var2 * var10;
            double var16 = var2 * var12;
            float var18 = (float)Math.max(Math.min(var4, var14), -var14);
            float var19 = (float)Math.max(Math.min(var6, var16), -var16);
            return new Vector2f(var18, var19);
         }
      } else {
         return new Vector2f(0.0F, 0.0F);
      }
   }

   public static Vector2f e(Vector2f var0, double var1) {
      return b(bs.fl, var0, var1);
   }

   public static Vector2f b(Vector2f var0, Vector2f var1, double var2) {
      float var4 = var1.x;
      float var5 = var1.y;
      float var6 = var0.x;
      float var7 = var0.y;
      if (var2 != 0.0) {
         Vector2f var8 = d(var1, var2);
         var4 = var6 + var8.x;
         var5 = var7 + var8.y;

         for (int var9 = 1; var9 <= (int)((double)((float)net.minecraft.client.d.Cu() / 20.0F) + Math.random() * 10.0); var9++) {
            if ((double)(Math.abs(var8.x) + Math.abs(var8.y)) > 1.0E-4) {
               var4 = (float)((double)var4 + (Math.random() - 0.5) / 1000.0);
               var5 = (float)((double)var5 - Math.random() / 200.0);
            }

            Vector2f var10 = new Vector2f(var4, var5);
            Vector2f var11 = m(var10);
            var4 = var11.x;
            var5 = Math.max(-90.0F, Math.min(90.0F, var11.y));
         }
      }

      return new Vector2f(var4, var5);
   }

   @Generated
   private ajj() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
