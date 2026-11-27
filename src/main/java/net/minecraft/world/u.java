package net.minecraft.world;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPortal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.aq;
import net.minecraft.util.bq;
import net.minecraft.util.bt;

public class u {
   private final ai dGb;
   private final Random dGc;
   private final bq<v> dGd = new bq<>();
   private final List<Long> dGe = Lists.newArrayList();

   public u(ai var1) {
      this.dGb = var1;
      this.dGc = new Random(var1.awp());
   }

   public void g(Entity var1, float var2) {
      if (this.dGb.dGB.getDimensionId() != 1) {
         if (!this.h(var1, var2)) {
            this.ay(var1);
            this.h(var1, var2);
         }
      } else {
         int var3 = bt.aI(var1.gW);
         int var4 = bt.aI(var1.gX) - 1;
         int var5 = bt.aI(var1.gY);
         boolean var6 = true;
         boolean var7 = false;

         for (int var8 = -2; var8 <= 2; var8++) {
            for (int var9 = -2; var9 <= 2; var9++) {
               for (int var10 = -1; var10 < 3; var10++) {
                  int var11 = var3 + var9 * 1 + var8 * 0;
                  int var12 = var4 + var10;
                  int var13 = var5 + var9 * 0 - var8 * 1;
                  boolean var14 = var10 < 0;
                  this.dGb.d(new net.minecraft.util.b(var11, var12, var13), var14 ? Blocks.cPr.yz() : Blocks.cOs.yz());
               }
            }
         }

         var1.b((double)var3, (double)var4, (double)var5, var1.pn, 0.0F);
         var1.uf = var1.ug = var1.uh = 0.0;
      }
   }

   public boolean h(Entity var1, float var2) {
      short var3 = 128;
      double var4 = -1.0;
      int var6 = bt.aI(var1.gW);
      int var7 = bt.aI(var1.gY);
      boolean var8 = true;
      Object var9 = net.minecraft.util.b.dxd;
      long var10 = b.aM(var6, var7);
      if (this.dGd.C(var10)) {
         v var12 = this.dGd.B(var10);
         var4 = 0.0;
         var9 = var12;
         var12.dGf = this.dGb.getTotalWorldTime();
         var8 = false;
      } else {
         net.minecraft.util.b var30 = new net.minecraft.util.b(var1);

         for (int var13 = -128; var13 <= 128; var13++) {
            for (int var15 = -128; var15 <= 128; var15++) {
               net.minecraft.util.b var16 = var30.C(var13, this.dGb.awy() - 1 - var30.xg(), var15);

               while (var16.xg() >= 0) {
                  net.minecraft.util.b var14 = var16.arK();
                  if (this.dGb.L(var16).dg() == Blocks.cQq) {
                     while (this.dGb.L(var14 = var16.arK()).dg() == Blocks.cQq) {
                        var16 = var14;
                     }

                     double var17 = var16.i(var30);
                     if (var4 < 0.0 || var17 < var4) {
                        var4 = var17;
                        var9 = var16;
                     }
                  }

                  var16 = var14;
               }
            }
         }
      }

      if (var4 >= 0.0) {
         if (var8) {
            this.dGd.a(var10, new v(this, (net.minecraft.util.b)var9, this.dGb.getTotalWorldTime()));
            this.dGe.add(var10);
         }

         double var31 = (double)((net.minecraft.util.b)var9).xf() + 0.5;
         double var32 = (double)((net.minecraft.util.b)var9).xg() + 0.5;
         double var34 = (double)((net.minecraft.util.b)var9).xj() + 0.5;
         BlockPattern$PatternHelper var18 = Blocks.cQq.M(this.dGb, (net.minecraft.util.b)var9);
         boolean var19 = var18.AR().atp().atn() == aq.dAf;
         double var20 = var18.AR().atx() == net.minecraft.util.ap.dzX ? (double)var18.AQ().xj() : (double)var18.AQ().xf();
         var32 = (double)(var18.AQ().xg() + 1) - var1.UT().dDX * (double)var18.AU();
         if (var19) {
            var20++;
         }

         if (var18.AR().atx() == net.minecraft.util.ap.dzX) {
            var34 = var20 + (1.0 - var1.UT().dDW) * (double)var18.AT() * (double)var18.AR().atp().atn().atE();
         } else {
            var31 = var20 + (1.0 - var1.UT().dDW) * (double)var18.AT() * (double)var18.AR().atp().atn().atE();
         }

         float var22 = 0.0F;
         float var23 = 0.0F;
         float var24 = 0.0F;
         float var25 = 0.0F;
         if (var18.AR().ato() == var1.UU()) {
            var22 = 1.0F;
            var23 = 1.0F;
         } else if (var18.AR().ato() == var1.UU().ato()) {
            var22 = -1.0F;
            var23 = -1.0F;
         } else if (var18.AR().ato() == var1.UU().atp()) {
            var24 = 1.0F;
            var25 = -1.0F;
         } else {
            var24 = -1.0F;
            var25 = 1.0F;
         }

         double var26 = var1.uf;
         double var28 = var1.uh;
         var1.uf = var26 * (double)var22 + var28 * (double)var25;
         var1.uh = var26 * (double)var24 + var28 * (double)var23;
         var1.pn = var2 - (float)(var1.UU().ato().atm() * 90) + (float)(var18.AR().atm() * 90);
         var1.b(var31, var32, var34, var1.pn, var1.po);
         return true;
      } else {
         return false;
      }
   }

   public boolean ay(Entity var1) {
      byte var2 = 16;
      double var3 = -1.0;
      int var5 = bt.aI(var1.gW);
      int var6 = bt.aI(var1.gX);
      int var7 = bt.aI(var1.gY);
      int var8 = var5;
      int var9 = var6;
      int var10 = var7;
      int var11 = 0;
      int var12 = this.dGc.nextInt(4);
      net.minecraft.util.g var13 = new net.minecraft.util.g();

      for (int var14 = var5 - 16; var14 <= var5 + 16; var14++) {
         double var15 = (double)var14 + 0.5 - var1.gW;

         for (int var17 = var7 - 16; var17 <= var7 + 16; var17++) {
            double var18 = (double)var17 + 0.5 - var1.gY;

            label294:
            for (int var20 = this.dGb.awy() - 1; var20 >= 0; var20--) {
               if (this.dGb.aG(var13.E(var14, var20, var17))) {
                  while (var20 > 0 && this.dGb.aG(var13.E(var14, var20 - 1, var17))) {
                     var20--;
                  }

                  for (int var21 = var12; var21 < var12 + 4; var21++) {
                     int var22 = var21 % 2;
                     int var23 = 1 - var22;
                     if (var21 % 4 >= 2) {
                        var22 = -var22;
                        var23 = -var23;
                     }

                     for (int var24 = 0; var24 < 3; var24++) {
                        for (int var25 = 0; var25 < 4; var25++) {
                           for (int var26 = -1; var26 < 4; var26++) {
                              int var27 = var14 + (var25 - 1) * var22 + var24 * var23;
                              int var28 = var20 + var26;
                              int var29 = var17 + (var25 - 1) * var23 - var24 * var22;
                              var13.E(var27, var28, var29);
                              if (var26 < 0 && !this.dGb.L(var13).dg().xO().Ai() || var26 >= 0 && !this.dGb.aG(var13)) {
                                 continue label294;
                              }
                           }
                        }
                     }

                     double var55 = (double)var20 + 0.5 - var1.gX;
                     double var65 = var15 * var15 + var55 * var55 + var18 * var18;
                     if (var3 < 0.0 || var65 < var3) {
                        var3 = var65;
                        var8 = var14;
                        var9 = var20;
                        var10 = var17;
                        var11 = var21 % 4;
                     }
                  }
               }
            }
         }
      }

      if (var3 < 0.0) {
         for (int var31 = var5 - 16; var31 <= var5 + 16; var31++) {
            double var33 = (double)var31 + 0.5 - var1.gW;

            for (int var35 = var7 - 16; var35 <= var7 + 16; var35++) {
               double var37 = (double)var35 + 0.5 - var1.gY;

               label231:
               for (int var40 = this.dGb.awy() - 1; var40 >= 0; var40--) {
                  if (this.dGb.aG(var13.E(var31, var40, var35))) {
                     while (var40 > 0 && this.dGb.aG(var13.E(var31, var40 - 1, var35))) {
                        var40--;
                     }

                     for (int var43 = var12; var43 < var12 + 2; var43++) {
                        int var47 = var43 % 2;
                        int var51 = 1 - var47;

                        for (int var56 = 0; var56 < 4; var56++) {
                           for (int var61 = -1; var61 < 4; var61++) {
                              int var66 = var31 + (var56 - 1) * var47;
                              int var70 = var40 + var61;
                              int var71 = var35 + (var56 - 1) * var51;
                              var13.E(var66, var70, var71);
                              if (var61 < 0 && !this.dGb.L(var13).dg().xO().Ai() || var61 >= 0 && !this.dGb.aG(var13)) {
                                 continue label231;
                              }
                           }
                        }

                        double var57 = (double)var40 + 0.5 - var1.gX;
                        double var67 = var33 * var33 + var57 * var57 + var37 * var37;
                        if (var3 < 0.0 || var67 < var3) {
                           var3 = var67;
                           var8 = var31;
                           var9 = var40;
                           var10 = var35;
                           var11 = var43 % 2;
                        }
                     }
                  }
               }
            }
         }
      }

      int var32 = var8;
      int var34 = var9;
      int var16 = var10;
      int var36 = var11 % 2;
      int var38 = 1 - var36;
      if (var11 % 4 >= 2) {
         var36 = -var36;
         var38 = -var38;
      }

      if (var3 < 0.0) {
         var9 = bt.F(var9, 70, this.dGb.awy() - 10);
         var34 = var9;

         for (int var19 = -1; var19 <= 1; var19++) {
            for (int var41 = 1; var41 < 3; var41++) {
               for (int var44 = -1; var44 < 3; var44++) {
                  int var48 = var32 + (var41 - 1) * var36 + var19 * var38;
                  int var52 = var34 + var44;
                  int var58 = var16 + (var41 - 1) * var38 - var19 * var36;
                  boolean var62 = var44 < 0;
                  this.dGb.d(new net.minecraft.util.b(var48, var52, var58), var62 ? Blocks.cPr.yz() : Blocks.cOs.yz());
               }
            }
         }
      }

      IBlockState var39 = Blocks.cQq.yz().a(BlockPortal.bbt, var36 != 0 ? net.minecraft.util.ap.dzX : net.minecraft.util.ap.dzZ);

      for (int var42 = 0; var42 < 4; var42++) {
         for (int var45 = 0; var45 < 4; var45++) {
            for (int var49 = -1; var49 < 4; var49++) {
               int var53 = var32 + (var45 - 1) * var36;
               int var59 = var34 + var49;
               int var63 = var16 + (var45 - 1) * var38;
               boolean var68 = var45 == 0 || var45 == 3 || var49 == -1 || var49 == 3;
               this.dGb.a(new net.minecraft.util.b(var53, var59, var63), var68 ? Blocks.cPr.yz() : var39, 2);
            }
         }

         for (int var46 = 0; var46 < 4; var46++) {
            for (int var50 = -1; var50 < 4; var50++) {
               int var54 = var32 + (var46 - 1) * var36;
               int var60 = var34 + var50;
               int var64 = var16 + (var46 - 1) * var38;
               net.minecraft.util.b var69 = new net.minecraft.util.b(var54, var60, var64);
               this.dGb.c(var69, this.dGb.L(var69).dg());
            }
         }
      }

      return true;
   }

   public void H(long var1) {
      if (var1 % 100L == 0L) {
         Iterator var3 = this.dGe.iterator();
         long var4 = var1 - 300L;

         while (var3.hasNext()) {
            Long var6 = (Long)var3.next();
            v var7 = this.dGd.B(var6);
            if (var7 == null || var7.dGf < var4) {
               var3.remove();
               this.dGd.E(var6);
            }
         }
      }
   }
}
