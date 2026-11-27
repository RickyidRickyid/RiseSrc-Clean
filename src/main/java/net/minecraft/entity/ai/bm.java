package net.minecraft.entity.ai;

import java.util.Random;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class bm {
   private static Vec3 cDQ = new Vec3(0.0, 0.0, 0.0);

   public static Vec3 a(net.minecraft.entity.j var0, int var1, int var2) {
      return c(var0, var1, var2, null);
   }

   public static Vec3 a(net.minecraft.entity.j var0, int var1, int var2, Vec3 var3) {
      cDQ = var3.am(var0.gW, var0.gX, var0.gY);
      return c(var0, var1, var2, cDQ);
   }

   public static Vec3 b(net.minecraft.entity.j var0, int var1, int var2, Vec3 var3) {
      cDQ = new Vec3(var0.gW, var0.gX, var0.gY).v(var3);
      return c(var0, var1, var2, cDQ);
   }

   private static Vec3 c(net.minecraft.entity.j var0, int var1, int var2, Vec3 var3) {
      Random var4 = var0.Wn();
      boolean var5 = false;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      float var9 = -99999.0F;
      boolean var10;
      if (var0.Vt()) {
         double var11 = var0.Vq().ao((double)bt.aI(var0.gW), (double)bt.aI(var0.gX), (double)bt.aI(var0.gY)) + 4.0;
         double var13 = (double)(var0.Vr() + (float)var1);
         var10 = var11 < var13 * var13;
      } else {
         var10 = false;
      }

      for (int var17 = 0; var17 < 10; var17++) {
         int var12 = var4.nextInt(2 * var1 + 1) - var1;
         int var19 = var4.nextInt(2 * var2 + 1) - var2;
         int var14 = var4.nextInt(2 * var1 + 1) - var1;
         if (var3 == null || (double)var12 * var3.dDW + (double)var14 * var3.dDY >= 0.0) {
            if (var0.Vt() && var1 > 1) {
               net.minecraft.util.b var15 = var0.Vq();
               if (var0.gW > (double)var15.xf()) {
                  var12 -= var4.nextInt(var1 / 2);
               } else {
                  var12 += var4.nextInt(var1 / 2);
               }

               if (var0.gY > (double)var15.xj()) {
                  var14 -= var4.nextInt(var1 / 2);
               } else {
                  var14 += var4.nextInt(var1 / 2);
               }
            }

            var12 += bt.aI(var0.gW);
            var19 += bt.aI(var0.gX);
            var14 += bt.aI(var0.gY);
            net.minecraft.util.b var22 = new net.minecraft.util.b(var12, var19, var14);
            if (!var10 || var0.ae(var22)) {
               float var16 = var0.ad(var22);
               if (var16 > var9) {
                  var9 = var16;
                  var6 = var12;
                  var7 = var19;
                  var8 = var14;
                  var5 = true;
               }
            }
         }
      }

      return var5 ? new Vec3((double)var6, (double)var7, (double)var8) : null;
   }
}
