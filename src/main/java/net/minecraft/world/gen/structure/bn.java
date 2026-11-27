package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.world.World;

public class bn extends br {
   private bs dUK;
   private bs dUL;
   private final List<br> dUM = Lists.newArrayList();

   public bn() {
   }

   public bn(Random var1, int var2, int var3, net.minecraft.util.ao var4) {
      super(0);
      this.dTZ = var4;
      switch (this.dTZ) {
         case dzI:
         case dzJ:
            this.dTY = new w(var2, 39, var3, var2 + 58 - 1, 61, var3 + 58 - 1);
            break;
         default:
            this.dTY = new w(var2, 39, var3, var2 + 58 - 1, 61, var3 + 58 - 1);
      }

      List var5 = this.n(var1);
      this.dUK.dVb = true;
      this.dUM.add(new bk(this.dTZ, this.dUK));
      this.dUM.add(new bo(this.dTZ, this.dUL, var1));
      ArrayList var6 = Lists.newArrayList();
      var6.add(new bx());
      var6.add(new bz());
      var6.add(new ca());
      var6.add(new bw());
      var6.add(new by());
      var6.add(new bm());
      var6.add(new bl());

      for (bs var8 : var5) {
         if (!var8.dVb && !var8.azM()) {
            for (bp var10 : var6) {
               if (var10.a(var8)) {
                  this.dUM.add(var10.a(this.dTZ, var8, var1));
                  break;
               }
            }
         }
      }

      int var14 = this.dTY.dTS;
      int var15 = this.bp(9, 22);
      int var16 = this.bq(9, 22);

      for (br var11 : this.dUM) {
         var11.azD().ad(var15, var14, var16);
      }

      w var18 = w.i(this.bp(1, 1), this.iH(1), this.bq(1, 1), this.bp(23, 21), this.iH(8), this.bq(23, 21));
      w var19 = w.i(this.bp(34, 1), this.iH(1), this.bq(34, 1), this.bp(56, 21), this.iH(8), this.bq(56, 21));
      w var12 = w.i(this.bp(22, 22), this.iH(13), this.bq(22, 22), this.bp(35, 35), this.iH(17), this.bq(35, 35));
      int var13 = var1.nextInt();
      this.dUM.add(new bv(this.dTZ, var18, var13++));
      this.dUM.add(new bv(this.dTZ, var19, var13++));
      this.dUM.add(new bq(this.dTZ, var12));
   }

   private List<bs> n(Random var1) {
      bs[] var2 = new bs[75];

      for (int var3 = 0; var3 < 5; var3++) {
         for (int var4 = 0; var4 < 4; var4++) {
            boolean var5 = false;
            int var6 = af(var3, 0, var4);
            var2[var6] = new bs(var6);
         }
      }

      for (int var15 = 0; var15 < 5; var15++) {
         for (int var19 = 0; var19 < 4; var19++) {
            boolean var23 = true;
            int var27 = af(var15, 1, var19);
            var2[var27] = new bs(var27);
         }
      }

      for (int var16 = 1; var16 < 4; var16++) {
         for (int var20 = 0; var20 < 2; var20++) {
            byte var24 = 2;
            int var28 = af(var16, 2, var20);
            var2[var28] = new bs(var28);
         }
      }

      this.dUK = var2[dUT];

      for (int var17 = 0; var17 < 5; var17++) {
         for (int var21 = 0; var21 < 5; var21++) {
            for (int var25 = 0; var25 < 3; var25++) {
               int var29 = af(var17, var25, var21);
               if (var2[var29] != null) {
                  for (net.minecraft.util.ao var10 : net.minecraft.util.ao.values()) {
                     int var11 = var17 + var10.att();
                     int var12 = var25 + var10.atu();
                     int var13 = var21 + var10.atv();
                     if (var11 >= 0 && var11 < 5 && var13 >= 0 && var13 < 5 && var12 >= 0 && var12 < 3) {
                        int var14 = af(var11, var12, var13);
                        if (var2[var14] != null) {
                           if (var13 != var21) {
                              var2[var29].a(var10.ato(), var2[var14]);
                           } else {
                              var2[var29].a(var10, var2[var14]);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      bs var18;
      var2[dUU].a(net.minecraft.util.ao.dzH, var18 = new bs(1003));
      bs var22;
      var2[dUV].a(net.minecraft.util.ao.dzJ, var22 = new bs(1001));
      bs var26;
      var2[dUW].a(net.minecraft.util.ao.dzJ, var26 = new bs(1002));
      var18.dVb = true;
      var22.dVb = true;
      var26.dVb = true;
      this.dUK.dVc = true;
      this.dUL = var2[af(var1.nextInt(4), 0, 2)];
      this.dUL.dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzL.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzI.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzL.PK()].dUZ[net.minecraft.util.ao.dzI.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzL.PK()].dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzI.PK()].dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      this.dUL.dUZ[net.minecraft.util.ao.dzL.PK()].dUZ[net.minecraft.util.ao.dzI.PK()].dUZ[net.minecraft.util.ao.dzH.PK()].dVb = true;
      ArrayList var30 = Lists.newArrayList();

      for (bs var37 : var2) {
         if (var37 != null) {
            var37.azL();
            var30.add(var37);
         }
      }

      var18.azL();
      Collections.shuffle(var30, var1);
      int var32 = 1;

      for (bs var36 : var30) {
         int var38 = 0;
         int var39 = 0;

         while (var38 < 2 && var39 < 5) {
            var39++;
            int var40 = var1.nextInt(6);
            if (var36.dVa[var40]) {
               int var41 = net.minecraft.util.ao.hy(var40).ato().PK();
               var36.dVa[var40] = false;
               var36.dUZ[var40].dVa[var41] = false;
               if (var36.iJ(var32++) && var36.dUZ[var40].iJ(var32++)) {
                  var38++;
               } else {
                  var36.dVa[var40] = true;
                  var36.dUZ[var40].dVa[var41] = true;
               }
            }
         }
      }

      var30.add(var18);
      var30.add(var22);
      var30.add(var26);
      return var30;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      int var4 = Math.max(var1.awn(), 64) - this.dTY.dTS;
      this.a(var1, var3, 0, 0, 0, 58, var4, 58, false);
      this.a(false, 0, var1, var2, var3);
      this.a(true, 33, var1, var2, var3);
      this.c(var1, var2, var3);
      this.d(var1, var2, var3);
      this.e(var1, var2, var3);
      this.f(var1, var2, var3);
      this.g(var1, var2, var3);
      this.h(var1, var2, var3);

      for (int var5 = 0; var5 < 7; var5++) {
         int var6 = 0;

         while (var6 < 7) {
            if (var6 == 0 && var5 == 3) {
               var6 = 6;
            }

            int var7 = var5 * 9;
            int var8 = var6 * 9;

            for (int var9 = 0; var9 < 4; var9++) {
               for (int var10 = 0; var10 < 4; var10++) {
                  this.a(var1, dUO, var7 + var9, 0, var8 + var10, var3);
                  this.b(var1, dUO, var7 + var9, -1, var8 + var10, var3);
               }
            }

            if (var5 != 0 && var5 != 6) {
               var6 += 6;
            } else {
               var6++;
            }
         }
      }

      for (int var11 = 0; var11 < 5; var11++) {
         this.a(var1, var3, -1 - var11, 0 + var11 * 2, -1 - var11, -1 - var11, 23, 58 + var11, false);
         this.a(var1, var3, 58 + var11, 0 + var11 * 2, -1 - var11, 58 + var11, 23, 58 + var11, false);
         this.a(var1, var3, 0 - var11, 0 + var11 * 2, -1 - var11, 57 + var11, 23, -1 - var11, false);
         this.a(var1, var3, 0 - var11, 0 + var11 * 2, 58 + var11, 57 + var11, 23, 58 + var11, false);
      }

      for (br var13 : this.dUM) {
         if (var13.azD().b(var3)) {
            var13.a(var1, var2, var3);
         }
      }

      return true;
   }

   private void a(boolean var1, int var2, World var3, Random var4, w var5) {
      byte var6 = 24;
      if (this.a(var5, var2, 0, var2 + 23, 20)) {
         this.a(var3, var5, var2 + 0, 0, 0, var2 + 24, 0, 20, dUN, dUN, false);
         this.a(var3, var5, var2 + 0, 1, 0, var2 + 24, 10, 20, false);

         for (int var7 = 0; var7 < 4; var7++) {
            this.a(var3, var5, var2 + var7, var7 + 1, var7, var2 + var7, var7 + 1, 20, dUO, dUO, false);
            this.a(var3, var5, var2 + var7 + 7, var7 + 5, var7 + 7, var2 + var7 + 7, var7 + 5, 20, dUO, dUO, false);
            this.a(var3, var5, var2 + 17 - var7, var7 + 5, var7 + 7, var2 + 17 - var7, var7 + 5, 20, dUO, dUO, false);
            this.a(var3, var5, var2 + 24 - var7, var7 + 1, var7, var2 + 24 - var7, var7 + 1, 20, dUO, dUO, false);
            this.a(var3, var5, var2 + var7 + 1, var7 + 1, var7, var2 + 23 - var7, var7 + 1, var7, dUO, dUO, false);
            this.a(var3, var5, var2 + var7 + 8, var7 + 5, var7 + 7, var2 + 16 - var7, var7 + 5, var7 + 7, dUO, dUO, false);
         }

         this.a(var3, var5, var2 + 4, 4, 4, var2 + 6, 4, 20, dUN, dUN, false);
         this.a(var3, var5, var2 + 7, 4, 4, var2 + 17, 4, 6, dUN, dUN, false);
         this.a(var3, var5, var2 + 18, 4, 4, var2 + 20, 4, 20, dUN, dUN, false);
         this.a(var3, var5, var2 + 11, 8, 11, var2 + 13, 8, 20, dUN, dUN, false);
         this.a(var3, dUQ, var2 + 12, 9, 12, var5);
         this.a(var3, dUQ, var2 + 12, 9, 15, var5);
         this.a(var3, dUQ, var2 + 12, 9, 18, var5);
         int var11 = var1 ? var2 + 19 : var2 + 5;
         int var8 = var1 ? var2 + 5 : var2 + 19;

         for (byte var9 = 20; var9 >= 5; var9 -= 3) {
            this.a(var3, dUQ, var11, 5, var9, var5);
         }

         for (byte var12 = 19; var12 >= 7; var12 -= 3) {
            this.a(var3, dUQ, var8, 5, var12, var5);
         }

         for (int var13 = 0; var13 < 4; var13++) {
            int var10 = var1 ? var2 + (24 - (17 - var13 * 3)) : var2 + 17 - var13 * 3;
            this.a(var3, dUQ, var10, 5, 5, var5);
         }

         this.a(var3, dUQ, var8, 5, 5, var5);
         this.a(var3, var5, var2 + 11, 1, 12, var2 + 13, 7, 12, dUN, dUN, false);
         this.a(var3, var5, var2 + 12, 1, 11, var2 + 12, 7, 13, dUN, dUN, false);
      }
   }

   private void c(World var1, Random var2, w var3) {
      if (this.a(var3, 22, 5, 35, 17)) {
         this.a(var1, var3, 25, 0, 0, 32, 8, 20, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, 24, 2, 5 + var4 * 4, 24, 4, 5 + var4 * 4, dUO, dUO, false);
            this.a(var1, var3, 22, 4, 5 + var4 * 4, 23, 4, 5 + var4 * 4, dUO, dUO, false);
            this.a(var1, dUO, 25, 5, 5 + var4 * 4, var3);
            this.a(var1, dUO, 26, 6, 5 + var4 * 4, var3);
            this.a(var1, dUR, 26, 5, 5 + var4 * 4, var3);
            this.a(var1, var3, 33, 2, 5 + var4 * 4, 33, 4, 5 + var4 * 4, dUO, dUO, false);
            this.a(var1, var3, 34, 4, 5 + var4 * 4, 35, 4, 5 + var4 * 4, dUO, dUO, false);
            this.a(var1, dUO, 32, 5, 5 + var4 * 4, var3);
            this.a(var1, dUO, 31, 6, 5 + var4 * 4, var3);
            this.a(var1, dUR, 31, 5, 5 + var4 * 4, var3);
            this.a(var1, var3, 27, 6, 5 + var4 * 4, 30, 6, 5 + var4 * 4, dUN, dUN, false);
         }
      }
   }

   private void d(World var1, Random var2, w var3) {
      if (this.a(var3, 15, 20, 42, 21)) {
         this.a(var1, var3, 15, 0, 21, 42, 0, 21, dUN, dUN, false);
         this.a(var1, var3, 26, 1, 21, 31, 3, 21, false);
         this.a(var1, var3, 21, 12, 21, 36, 12, 21, dUN, dUN, false);
         this.a(var1, var3, 17, 11, 21, 40, 11, 21, dUN, dUN, false);
         this.a(var1, var3, 16, 10, 21, 41, 10, 21, dUN, dUN, false);
         this.a(var1, var3, 15, 7, 21, 42, 9, 21, dUN, dUN, false);
         this.a(var1, var3, 16, 6, 21, 41, 6, 21, dUN, dUN, false);
         this.a(var1, var3, 17, 5, 21, 40, 5, 21, dUN, dUN, false);
         this.a(var1, var3, 21, 4, 21, 36, 4, 21, dUN, dUN, false);
         this.a(var1, var3, 22, 3, 21, 26, 3, 21, dUN, dUN, false);
         this.a(var1, var3, 31, 3, 21, 35, 3, 21, dUN, dUN, false);
         this.a(var1, var3, 23, 2, 21, 25, 2, 21, dUN, dUN, false);
         this.a(var1, var3, 32, 2, 21, 34, 2, 21, dUN, dUN, false);
         this.a(var1, var3, 28, 4, 20, 29, 4, 21, dUO, dUO, false);
         this.a(var1, dUO, 27, 3, 21, var3);
         this.a(var1, dUO, 30, 3, 21, var3);
         this.a(var1, dUO, 26, 2, 21, var3);
         this.a(var1, dUO, 31, 2, 21, var3);
         this.a(var1, dUO, 25, 1, 21, var3);
         this.a(var1, dUO, 32, 1, 21, var3);

         for (int var4 = 0; var4 < 7; var4++) {
            this.a(var1, dUP, 28 - var4, 6 + var4, 21, var3);
            this.a(var1, dUP, 29 + var4, 6 + var4, 21, var3);
         }

         for (int var5 = 0; var5 < 4; var5++) {
            this.a(var1, dUP, 28 - var5, 9 + var5, 21, var3);
            this.a(var1, dUP, 29 + var5, 9 + var5, 21, var3);
         }

         this.a(var1, dUP, 28, 12, 21, var3);
         this.a(var1, dUP, 29, 12, 21, var3);

         for (int var6 = 0; var6 < 3; var6++) {
            this.a(var1, dUP, 22 - var6 * 2, 8, 21, var3);
            this.a(var1, dUP, 22 - var6 * 2, 9, 21, var3);
            this.a(var1, dUP, 35 + var6 * 2, 8, 21, var3);
            this.a(var1, dUP, 35 + var6 * 2, 9, 21, var3);
         }

         this.a(var1, var3, 15, 13, 21, 42, 15, 21, false);
         this.a(var1, var3, 15, 1, 21, 15, 6, 21, false);
         this.a(var1, var3, 16, 1, 21, 16, 5, 21, false);
         this.a(var1, var3, 17, 1, 21, 20, 4, 21, false);
         this.a(var1, var3, 21, 1, 21, 21, 3, 21, false);
         this.a(var1, var3, 22, 1, 21, 22, 2, 21, false);
         this.a(var1, var3, 23, 1, 21, 24, 1, 21, false);
         this.a(var1, var3, 42, 1, 21, 42, 6, 21, false);
         this.a(var1, var3, 41, 1, 21, 41, 5, 21, false);
         this.a(var1, var3, 37, 1, 21, 40, 4, 21, false);
         this.a(var1, var3, 36, 1, 21, 36, 3, 21, false);
         this.a(var1, var3, 33, 1, 21, 34, 1, 21, false);
         this.a(var1, var3, 35, 1, 21, 35, 2, 21, false);
      }
   }

   private void e(World var1, Random var2, w var3) {
      if (this.a(var3, 21, 21, 36, 36)) {
         this.a(var1, var3, 21, 0, 22, 36, 0, 36, dUN, dUN, false);
         this.a(var1, var3, 21, 1, 22, 36, 23, 36, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, 21 + var4, 13 + var4, 21 + var4, 36 - var4, 13 + var4, 21 + var4, dUO, dUO, false);
            this.a(var1, var3, 21 + var4, 13 + var4, 36 - var4, 36 - var4, 13 + var4, 36 - var4, dUO, dUO, false);
            this.a(var1, var3, 21 + var4, 13 + var4, 22 + var4, 21 + var4, 13 + var4, 35 - var4, dUO, dUO, false);
            this.a(var1, var3, 36 - var4, 13 + var4, 22 + var4, 36 - var4, 13 + var4, 35 - var4, dUO, dUO, false);
         }

         this.a(var1, var3, 25, 16, 25, 32, 16, 32, dUN, dUN, false);
         this.a(var1, var3, 25, 17, 25, 25, 19, 25, dUO, dUO, false);
         this.a(var1, var3, 32, 17, 25, 32, 19, 25, dUO, dUO, false);
         this.a(var1, var3, 25, 17, 32, 25, 19, 32, dUO, dUO, false);
         this.a(var1, var3, 32, 17, 32, 32, 19, 32, dUO, dUO, false);
         this.a(var1, dUO, 26, 20, 26, var3);
         this.a(var1, dUO, 27, 21, 27, var3);
         this.a(var1, dUR, 27, 20, 27, var3);
         this.a(var1, dUO, 26, 20, 31, var3);
         this.a(var1, dUO, 27, 21, 30, var3);
         this.a(var1, dUR, 27, 20, 30, var3);
         this.a(var1, dUO, 31, 20, 31, var3);
         this.a(var1, dUO, 30, 21, 30, var3);
         this.a(var1, dUR, 30, 20, 30, var3);
         this.a(var1, dUO, 31, 20, 26, var3);
         this.a(var1, dUO, 30, 21, 27, var3);
         this.a(var1, dUR, 30, 20, 27, var3);
         this.a(var1, var3, 28, 21, 27, 29, 21, 27, dUN, dUN, false);
         this.a(var1, var3, 27, 21, 28, 27, 21, 29, dUN, dUN, false);
         this.a(var1, var3, 28, 21, 30, 29, 21, 30, dUN, dUN, false);
         this.a(var1, var3, 30, 21, 28, 30, 21, 29, dUN, dUN, false);
      }
   }

   private void f(World var1, Random var2, w var3) {
      if (this.a(var3, 0, 21, 6, 58)) {
         this.a(var1, var3, 0, 0, 21, 6, 0, 57, dUN, dUN, false);
         this.a(var1, var3, 0, 1, 21, 6, 7, 57, false);
         this.a(var1, var3, 4, 4, 21, 6, 4, 53, dUN, dUN, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, var4, var4 + 1, 21, var4, var4 + 1, 57 - var4, dUO, dUO, false);
         }

         for (byte var5 = 23; var5 < 53; var5 += 3) {
            this.a(var1, dUQ, 5, 5, var5, var3);
         }

         this.a(var1, dUQ, 5, 5, 52, var3);

         for (int var6 = 0; var6 < 4; var6++) {
            this.a(var1, var3, var6, var6 + 1, 21, var6, var6 + 1, 57 - var6, dUO, dUO, false);
         }

         this.a(var1, var3, 4, 1, 52, 6, 3, 52, dUN, dUN, false);
         this.a(var1, var3, 5, 1, 51, 5, 3, 53, dUN, dUN, false);
      }

      if (this.a(var3, 51, 21, 58, 58)) {
         this.a(var1, var3, 51, 0, 21, 57, 0, 57, dUN, dUN, false);
         this.a(var1, var3, 51, 1, 21, 57, 7, 57, false);
         this.a(var1, var3, 51, 4, 21, 53, 4, 53, dUN, dUN, false);

         for (int var7 = 0; var7 < 4; var7++) {
            this.a(var1, var3, 57 - var7, var7 + 1, 21, 57 - var7, var7 + 1, 57 - var7, dUO, dUO, false);
         }

         for (byte var8 = 23; var8 < 53; var8 += 3) {
            this.a(var1, dUQ, 52, 5, var8, var3);
         }

         this.a(var1, dUQ, 52, 5, 52, var3);
         this.a(var1, var3, 51, 1, 52, 53, 3, 52, dUN, dUN, false);
         this.a(var1, var3, 52, 1, 51, 52, 3, 53, dUN, dUN, false);
      }

      if (this.a(var3, 0, 51, 57, 57)) {
         this.a(var1, var3, 7, 0, 51, 50, 0, 57, dUN, dUN, false);
         this.a(var1, var3, 7, 1, 51, 50, 10, 57, false);

         for (int var9 = 0; var9 < 4; var9++) {
            this.a(var1, var3, var9 + 1, var9 + 1, 57 - var9, 56 - var9, var9 + 1, 57 - var9, dUO, dUO, false);
         }
      }
   }

   private void g(World var1, Random var2, w var3) {
      if (this.a(var3, 7, 21, 13, 50)) {
         this.a(var1, var3, 7, 0, 21, 13, 0, 50, dUN, dUN, false);
         this.a(var1, var3, 7, 1, 21, 13, 10, 50, false);
         this.a(var1, var3, 11, 8, 21, 13, 8, 53, dUN, dUN, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, var4 + 7, var4 + 5, 21, var4 + 7, var4 + 5, 54, dUO, dUO, false);
         }

         for (byte var5 = 21; var5 <= 45; var5 += 3) {
            this.a(var1, dUQ, 12, 9, var5, var3);
         }
      }

      if (this.a(var3, 44, 21, 50, 54)) {
         this.a(var1, var3, 44, 0, 21, 50, 0, 50, dUN, dUN, false);
         this.a(var1, var3, 44, 1, 21, 50, 10, 50, false);
         this.a(var1, var3, 44, 8, 21, 46, 8, 53, dUN, dUN, false);

         for (int var6 = 0; var6 < 4; var6++) {
            this.a(var1, var3, 50 - var6, var6 + 5, 21, 50 - var6, var6 + 5, 54, dUO, dUO, false);
         }

         for (byte var7 = 21; var7 <= 45; var7 += 3) {
            this.a(var1, dUQ, 45, 9, var7, var3);
         }
      }

      if (this.a(var3, 8, 44, 49, 54)) {
         this.a(var1, var3, 14, 0, 44, 43, 0, 50, dUN, dUN, false);
         this.a(var1, var3, 14, 1, 44, 43, 10, 50, false);

         for (byte var8 = 12; var8 <= 45; var8 += 3) {
            this.a(var1, dUQ, var8, 9, 45, var3);
            this.a(var1, dUQ, var8, 9, 52, var3);
            if (var8 == 12 || var8 == 18 || var8 == 24 || var8 == 33 || var8 == 39 || var8 == 45) {
               this.a(var1, dUQ, var8, 9, 47, var3);
               this.a(var1, dUQ, var8, 9, 50, var3);
               this.a(var1, dUQ, var8, 10, 45, var3);
               this.a(var1, dUQ, var8, 10, 46, var3);
               this.a(var1, dUQ, var8, 10, 51, var3);
               this.a(var1, dUQ, var8, 10, 52, var3);
               this.a(var1, dUQ, var8, 11, 47, var3);
               this.a(var1, dUQ, var8, 11, 50, var3);
               this.a(var1, dUQ, var8, 12, 48, var3);
               this.a(var1, dUQ, var8, 12, 49, var3);
            }
         }

         for (int var9 = 0; var9 < 3; var9++) {
            this.a(var1, var3, 8 + var9, 5 + var9, 54, 49 - var9, 5 + var9, 54, dUN, dUN, false);
         }

         this.a(var1, var3, 11, 8, 54, 46, 8, 54, dUO, dUO, false);
         this.a(var1, var3, 14, 8, 44, 43, 8, 53, dUN, dUN, false);
      }
   }

   private void h(World var1, Random var2, w var3) {
      if (this.a(var3, 14, 21, 20, 43)) {
         this.a(var1, var3, 14, 0, 21, 20, 0, 43, dUN, dUN, false);
         this.a(var1, var3, 14, 1, 22, 20, 14, 43, false);
         this.a(var1, var3, 18, 12, 22, 20, 12, 39, dUN, dUN, false);
         this.a(var1, var3, 18, 12, 21, 20, 12, 21, dUO, dUO, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.a(var1, var3, var4 + 14, var4 + 9, 21, var4 + 14, var4 + 9, 43 - var4, dUO, dUO, false);
         }

         for (byte var5 = 23; var5 <= 39; var5 += 3) {
            this.a(var1, dUQ, 19, 13, var5, var3);
         }
      }

      if (this.a(var3, 37, 21, 43, 43)) {
         this.a(var1, var3, 37, 0, 21, 43, 0, 43, dUN, dUN, false);
         this.a(var1, var3, 37, 1, 22, 43, 14, 43, false);
         this.a(var1, var3, 37, 12, 22, 39, 12, 39, dUN, dUN, false);
         this.a(var1, var3, 37, 12, 21, 39, 12, 21, dUO, dUO, false);

         for (int var6 = 0; var6 < 4; var6++) {
            this.a(var1, var3, 43 - var6, var6 + 9, 21, 43 - var6, var6 + 9, 43 - var6, dUO, dUO, false);
         }

         for (byte var7 = 23; var7 <= 39; var7 += 3) {
            this.a(var1, dUQ, 38, 13, var7, var3);
         }
      }

      if (this.a(var3, 15, 37, 42, 43)) {
         this.a(var1, var3, 21, 0, 37, 36, 0, 43, dUN, dUN, false);
         this.a(var1, var3, 21, 1, 37, 36, 14, 43, false);
         this.a(var1, var3, 21, 12, 37, 36, 12, 39, dUN, dUN, false);

         for (int var8 = 0; var8 < 4; var8++) {
            this.a(var1, var3, 15 + var8, var8 + 9, 43 - var8, 42 - var8, var8 + 9, 43 - var8, dUO, dUO, false);
         }

         for (byte var9 = 21; var9 <= 36; var9 += 3) {
            this.a(var1, dUQ, var9, 13, 38, var3);
         }
      }
   }
}
