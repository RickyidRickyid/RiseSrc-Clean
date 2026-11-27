package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class p extends m {
   private final float[] dQO = new float[1024];

   protected void c(
      long var1,
      int var3,
      int var4,
      net.minecraft.world.chunk.f var5,
      double var6,
      double var8,
      double var10,
      float var12,
      float var13,
      float var14,
      int var15,
      int var16,
      double var17
   ) {
      Random var19 = new Random(var1);
      double var20 = (double)(var3 * 16 + 8);
      double var22 = (double)(var4 * 16 + 8);
      float var24 = 0.0F;
      float var25 = 0.0F;
      if (var16 <= 0) {
         int var26 = this.dQN * 16 - 16;
         var16 = var26 - var19.nextInt(var26 / 4);
      }

      boolean var64 = false;
      if (var15 == -1) {
         var15 = var16 / 2;
         var64 = true;
      }

      float var27 = 1.0F;

      for (int var28 = 0; var28 < 256; var28++) {
         if (var28 == 0 || var19.nextInt(3) == 0) {
            var27 = 1.0F + var19.nextFloat() * var19.nextFloat() * 1.0F;
         }

         this.dQO[var28] = var27 * var27;
      }

      for (; var15 < var16; var15++) {
         double var65 = 1.5 + (double)(bt.bx((float)var15 * (float) Math.PI / (float)var16) * var12 * 1.0F);
         double var30 = var65 * var17;
         var65 *= (double)var19.nextFloat() * 0.25 + 0.75;
         var30 *= (double)var19.nextFloat() * 0.25 + 0.75;
         float var32 = bt.bB(var14);
         float var33 = bt.bx(var14);
         var6 += (double)(bt.bB(var13) * var32);
         var8 += (double)var33;
         var10 += (double)(bt.bx(var13) * var32);
         var14 *= 0.7F;
         var14 += var25 * 0.05F;
         var13 += var24 * 0.05F;
         var25 *= 0.8F;
         var24 *= 0.5F;
         var25 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 2.0F;
         var24 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 4.0F;
         if (var64 || var19.nextInt(4) != 0) {
            double var34 = var6 - var20;
            double var36 = var10 - var22;
            double var38 = (double)(var16 - var15);
            double var40 = (double)(var12 + 2.0F + 16.0F);
            if (var34 * var34 + var36 * var36 - var38 * var38 > var40 * var40) {
               return;
            }

            if (var6 >= var20 - 16.0 - var65 * 2.0
               && var10 >= var22 - 16.0 - var65 * 2.0
               && var6 <= var20 + 16.0 + var65 * 2.0
               && var10 <= var22 + 16.0 + var65 * 2.0) {
               int var42 = bt.aI(var6 - var65) - var3 * 16 - 1;
               int var43 = bt.aI(var6 + var65) - var3 * 16 + 1;
               int var44 = bt.aI(var8 - var30) - 1;
               int var45 = bt.aI(var8 + var30) + 1;
               int var46 = bt.aI(var10 - var65) - var4 * 16 - 1;
               int var47 = bt.aI(var10 + var65) - var4 * 16 + 1;
               if (var42 < 0) {
                  var42 = 0;
               }

               if (var43 > 16) {
                  var43 = 16;
               }

               if (var44 < 1) {
                  var44 = 1;
               }

               if (var45 > 248) {
                  var45 = 248;
               }

               if (var46 < 0) {
                  var46 = 0;
               }

               if (var47 > 16) {
                  var47 = 16;
               }

               boolean var48 = false;

               for (int var49 = var42; !var48 && var49 < var43; var49++) {
                  for (int var50 = var46; !var48 && var50 < var47; var50++) {
                     for (int var51 = var45 + 1; !var48 && var51 >= var44 - 1; var51--) {
                        if (var51 >= 0 && var51 < 256) {
                           IBlockState var52 = var5.S(var49, var51, var50);
                           if (var52.dg() == Blocks.cOA || var52.dg() == Blocks.cOB) {
                              var48 = true;
                           }

                           if (var51 != var44 - 1 && var49 != var42 && var49 != var43 - 1 && var50 != var46 && var50 != var47 - 1) {
                              var51 = var44;
                           }
                        }
                     }
                  }
               }

               if (!var48) {
                  net.minecraft.util.g var68 = new net.minecraft.util.g();

                  for (int var69 = var42; var69 < var43; var69++) {
                     double var70 = ((double)(var69 + var3 * 16) + 0.5 - var6) / var65;

                     for (int var53 = var46; var53 < var47; var53++) {
                        double var54 = ((double)(var53 + var4 * 16) + 0.5 - var10) / var65;
                        boolean var56 = false;
                        if (var70 * var70 + var54 * var54 < 1.0) {
                           for (int var57 = var45; var57 > var44; var57--) {
                              double var58 = ((double)(var57 - 1) + 0.5 - var8) / var30;
                              if ((var70 * var70 + var54 * var54) * (double)this.dQO[var57 - 1] + var58 * var58 / 6.0 < 1.0) {
                                 IBlockState var60 = var5.S(var69, var57, var53);
                                 if (var60.dg() == Blocks.cOu) {
                                    var56 = true;
                                 }

                                 if (var60.dg() == Blocks.cOt || var60.dg() == Blocks.cOv || var60.dg() == Blocks.cOu) {
                                    if (var57 - 1 < 10) {
                                       var5.a(var69, var57, var53, Blocks.cOC.yz());
                                    } else {
                                       var5.a(var69, var57, var53, Blocks.cOs.yz());
                                       if (var56 && var5.S(var69, var57 - 1, var53).dg() == Blocks.cOv) {
                                          var68.E(var69 + var3 * 16, 0, var53 + var4 * 16);
                                          var5.a(var69, var57 - 1, var53, this.bes.aF(var68).dKp);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var64) {
                     break;
                  }
               }
            }
         }
      }
   }

   @Override
   protected void a(World var1, int var2, int var3, int var4, int var5, net.minecraft.world.chunk.f var6) {
      if (this.tc.nextInt(50) == 0) {
         double var7 = (double)(var2 * 16 + this.tc.nextInt(16));
         double var9 = (double)(this.tc.nextInt(this.tc.nextInt(40) + 8) + 20);
         double var11 = (double)(var3 * 16 + this.tc.nextInt(16));
         boolean var13 = true;

         for (int var14 = 0; var14 < 1; var14++) {
            float var15 = this.tc.nextFloat() * (float) Math.PI * 2.0F;
            float var16 = (this.tc.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float var17 = (this.tc.nextFloat() * 2.0F + this.tc.nextFloat()) * 2.0F;
            this.c(this.tc.nextLong(), var4, var5, var6, var7, var9, var11, var17, var15, var16, 0, 0, 3.0);
         }
      }
   }
}
