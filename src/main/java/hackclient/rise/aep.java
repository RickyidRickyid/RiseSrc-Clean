package hackclient.rise;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ah;

public final class aep implements aeh {
   public static net.minecraft.util.ce c(Vector2f var0, double var1) {
      return a(var0, var1, 0.0F);
   }

   public static boolean t(Entity var0) {
      int var1 = 16 * aHu.aLB.bRR;
      Vector2f var2 = ajj.z(var0);
      if (ahr.n((double)aHu.bki.pn, (double)var2.x) > (double)aHu.aLB.clt) {
         return false;
      } else if (!(var0.cvI > 100.0) && var0 instanceof EntityPlayer) {
         for (double var11 = 1.0; var11 >= -1.0; var11 -= 0.5) {
            for (double var5 = 1.0; var5 >= -1.0; var5--) {
               for (double var7 = 1.0; var7 >= -1.0; var7--) {
                  Vector2f var9 = ajj.d(
                     var0.Uz().x((var0.Ve().dxa - var0.Ve().dwX) * var5, (var0.Ve().dxb - var0.Ve().dwY) * var11, (var0.Ve().dxc - var0.Ve().dwZ) * var7)
                  );
                  net.minecraft.util.ce var10 = a(var9, (double)var1, 0.2F);
                  if (var10 != null && var10.dCK == net.minecraft.util.cf.dCP) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         net.minecraft.util.ce var3 = a(var2, (double)var1, 0.2F);
         return var3 != null && var3.dCK == net.minecraft.util.cf.dCP;
      }
   }

   public static net.minecraft.util.ce a(Vector2f var0, double var1, float var3) {
      return a(var0, var1, var3, aHu.bki);
   }

   public static net.minecraft.util.ce a(Vector2f var0, double var1, float var3, Entity var4) {
      return a(var0, var1, var3, var4, false);
   }

   public static net.minecraft.util.ce a(Vector2f var0, double var1, float var3, Entity var4, boolean var5) {
      float var6 = aHu.bka.caw;
      net.minecraft.util.ce var7 = null;
      if (var4 != null && aHu.bkd != null) {
         if (!var5) {
            var7 = var4.a(var1, var0.x, var0.y);
         }

         double var8 = var1;
         Vec3 var10 = var4.aQ(var6);
         if (var7 != null) {
            var8 = var7.dei.x(var10);
         }

         Vec3 var11 = aHu.bki.t(var0.y, var0.x);
         Vec3 var12 = var10.an(var11.dDW * var1, var11.dDX * var1, var11.dDY * var1);
         Entity var13 = null;
         Vec3 var14 = null;
         var var16 = aHu.bkd.a(var4, var4.Ve().ae(var11.dDW * var1, var11.dDX * var1, var11.dDY * var1).af(1.0, 1.0, 1.0), Predicates.and(ah.dyZ, Entity::UA));
         double var17 = var8;

         for (Entity var20 : var16) {
            float var21 = var20.UJ() + var3;
            AxisAlignedBB var22 = var20.Ve().af((double)var21, (double)var21, (double)var21);
            net.minecraft.util.ce var23 = var22.c(var10, var12);
            if (var22.o(var10)) {
               if (var17 >= 0.0) {
                  var13 = var20;
                  var14 = var23 == null ? var10 : var23.dei;
                  var17 = 0.0;
               }
            } else if (var23 != null) {
               double var24 = var10.x(var23.dei);
               if (var24 < var17 || var17 == 0.0) {
                  var13 = var20;
                  var14 = var23.dei;
                  var17 = var24;
               }
            }
         }

         if (var13 != null && (var17 < var8 || var7 == null)) {
            var7 = new net.minecraft.util.ce(var13, var14);
         }

         return var7;
      } else {
         return null;
      }
   }

   public static boolean a(Vector2f var0, net.minecraft.util.ao var1, net.minecraft.util.b var2, boolean var3) {
      net.minecraft.util.ce var4 = aHu.bki.a(4.5, var0.x, var0.y);
      if (var4 == null) {
         return false;
      } else {
         Vec3 var5 = var4.dei;
         return var5 == null ? false : var4.dh().equals(var2) && (!var3 || var4.dCL == var1);
      }
   }

   public static boolean a(net.minecraft.util.ao var0, net.minecraft.util.b var1, boolean var2) {
      net.minecraft.util.ce var3 = aHu.bkA;
      if (var3 == null) {
         return false;
      } else {
         Vec3 var4 = var3.dei;
         return var4 != null && var3.dh() != null ? var3.dh().equals(var1) && (!var2 || var3.dCL == var0) : false;
      }
   }

   public static Boolean a(Vector2f var0, net.minecraft.util.b var1) {
      return a(var0, net.minecraft.util.ao.dzH, var1, false);
   }

   public static Boolean a(Vector2f var0, net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      return a(var0, var2, var1, true);
   }
}
