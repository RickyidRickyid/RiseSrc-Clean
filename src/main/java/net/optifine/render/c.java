package net.optifine.render;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.ao;
import net.minecraft.util.bt;
import net.minecraft.util.y;
import net.minecraft.world.World;

public class c {
   public static final int ewN = 63;
   public static final ao[][] ewO = cP(false);
   public static final ao[][] ewP = cP(true);
   private static int tU = 0;
   private static int ewQ = -1;
   private static int ewR = 16;
   private static World ewS = null;
   private static int ewT = Integer.MIN_VALUE;
   private static int ewU = Integer.MIN_VALUE;

   public static int a(World var0, Entity var1, int var2) {
      int var3 = bt.aI(var1.gW) >> 4;
      int var4 = bt.aI(var1.gX) >> 4;
      int var5 = bt.aI(var1.gY) >> 4;
      net.minecraft.world.chunk.a var6 = var0.aN(var3, var5);
      int var7 = var3 - var2;
      int var8 = var3 + var2;
      int var9 = var5 - var2;
      int var10 = var5 + var2;
      if (var0 != ewS || var3 != ewT || var5 != ewU) {
         tU = 0;
         ewR = 16;
         ewS = var0;
         ewT = var3;
         ewU = var5;
      }

      if (tU == 0) {
         ewQ = -1;
      }

      int var11 = ewQ;
      switch (tU) {
         case 0:
            var8 = var3;
            var10 = var5;
            break;
         case 1:
            var7 = var3;
            var10 = var5;
            break;
         case 2:
            var8 = var3;
            var9 = var5;
            break;
         case 3:
            var7 = var3;
            var9 = var5;
      }

      for (int var12 = var7; var12 < var8; var12++) {
         for (int var13 = var9; var13 < var10; var13++) {
            net.minecraft.world.chunk.a var14 = var0.aN(var12, var13);
            if (!var14.isEmpty()) {
               net.minecraft.world.chunk.storage.g[] var15 = var14.ayi();

               for (int var16 = var15.length - 1; var16 > var11; var16--) {
                  net.minecraft.world.chunk.storage.g var17 = var15[var16];
                  if (var17 != null && !var17.isEmpty()) {
                     if (var16 > var11) {
                        var11 = var16;
                     }
                     break;
                  }
               }

               try {
                  Map var21 = var14.ayv();
                  if (!var21.isEmpty()) {
                     for (net.minecraft.util.b var18 : var21.keySet()) {
                        int var19 = var18.xg() >> 4;
                        if (var19 > var11) {
                           var11 = var19;
                        }
                     }
                  }
               } catch (ConcurrentModificationException var20) {
               }

               y[] var22 = var14.ayw();

               for (int var24 = var22.length - 1; var24 > var11; var24--) {
                  y var25 = var22[var24];
                  if (!var25.isEmpty() && (var14 != var6 || var24 != var4 || var25.size() != 1)) {
                     if (var24 > var11) {
                        var11 = var24;
                     }
                     break;
                  }
               }
            }
         }
      }

      if (tU < 3) {
         ewQ = var11;
         var11 = ewR;
      } else {
         ewR = var11;
         ewQ = -1;
      }

      tU = (tU + 1) % 4;
      return var11 << 4;
   }

   public static boolean le() {
      return tU == 0;
   }

   private static ao[][] cP(boolean var0) {
      byte var1 = 64;
      ao[][] var2 = new ao[64][];

      for (int var3 = 0; var3 < 64; var3++) {
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < ao.dzT.length; var5++) {
            ao var6 = ao.dzT[var5];
            ao var7 = var0 ? var6.ato() : var6;
            int var8 = 1 << var7.ordinal();
            if ((var3 & var8) != 0) {
               var4.add(var6);
            }
         }

         ao[] var9 = var4.toArray(new ao[var4.size()]);
         var2[var3] = var9;
      }

      return var2;
   }

   public static ao[] jB(int var0) {
      int var1 = ~var0 & 63;
      return ewP[var1];
   }

   public static void aX() {
      ewS = null;
   }
}
