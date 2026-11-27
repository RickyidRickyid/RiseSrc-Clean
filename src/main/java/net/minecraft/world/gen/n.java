package net.minecraft.world.gen;

import com.google.common.base.Objects;
import java.util.Random;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class n extends m {
   protected void a(long var1, int var3, int var4, net.minecraft.world.chunk.f var5, double var6, double var8, double var10) {
      this.a(var1, var3, var4, var5, var6, var8, var10, 1.0F + this.tc.nextFloat() * 6.0F, 0.0F, 0.0F, -1, -1, 0.5);
   }

   protected void a(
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
      double var19 = (double)(var3 * 16 + 8);
      double var21 = (double)(var4 * 16 + 8);
      float var23 = 0.0F;
      float var24 = 0.0F;
      Random var25 = new Random(var1);
      if (var16 <= 0) {
         int var26 = this.dQN * 16 - 16;
         var16 = var26 - var25.nextInt(var26 / 4);
      }

      boolean var66 = false;
      if (var15 == -1) {
         var15 = var16 / 2;
         var66 = true;
      }

      int var27 = var25.nextInt(var16 / 2) + var16 / 4;

      for (boolean var28 = var25.nextInt(6) == 0; var15 < var16; var15++) {
         double var29 = 1.5 + (double)(bt.bx((float)var15 * (float) Math.PI / (float)var16) * var12 * 1.0F);
         double var31 = var29 * var17;
         float var33 = bt.bB(var14);
         float var34 = bt.bx(var14);
         var6 += (double)(bt.bB(var13) * var33);
         var8 += (double)var34;
         var10 += (double)(bt.bx(var13) * var33);
         if (var28) {
            var14 *= 0.92F;
         } else {
            var14 *= 0.7F;
         }

         var14 += var24 * 0.1F;
         var13 += var23 * 0.1F;
         var24 *= 0.9F;
         var23 *= 0.75F;
         var24 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 2.0F;
         var23 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 4.0F;
         if (!var66 && var15 == var27 && var12 > 1.0F && var16 > 0) {
            this.a(
               var25.nextLong(),
               var3,
               var4,
               var5,
               var6,
               var8,
               var10,
               var25.nextFloat() * 0.5F + 0.5F,
               var13 - (float) (Math.PI / 2),
               var14 / 3.0F,
               var15,
               var16,
               1.0
            );
            this.a(
               var25.nextLong(),
               var3,
               var4,
               var5,
               var6,
               var8,
               var10,
               var25.nextFloat() * 0.5F + 0.5F,
               var13 + (float) (Math.PI / 2),
               var14 / 3.0F,
               var15,
               var16,
               1.0
            );
            return;
         }

         if (var66 || var25.nextInt(4) != 0) {
            double var35 = var6 - var19;
            double var37 = var10 - var21;
            double var39 = (double)(var16 - var15);
            double var41 = (double)(var12 + 2.0F + 16.0F);
            if (var35 * var35 + var37 * var37 - var39 * var39 > var41 * var41) {
               return;
            }

            if (var6 >= var19 - 16.0 - var29 * 2.0
               && var10 >= var21 - 16.0 - var29 * 2.0
               && var6 <= var19 + 16.0 + var29 * 2.0
               && var10 <= var21 + 16.0 + var29 * 2.0) {
               int var43 = bt.aI(var6 - var29) - var3 * 16 - 1;
               int var44 = bt.aI(var6 + var29) - var3 * 16 + 1;
               int var45 = bt.aI(var8 - var31) - 1;
               int var46 = bt.aI(var8 + var31) + 1;
               int var47 = bt.aI(var10 - var29) - var4 * 16 - 1;
               int var48 = bt.aI(var10 + var29) - var4 * 16 + 1;
               if (var43 < 0) {
                  var43 = 0;
               }

               if (var44 > 16) {
                  var44 = 16;
               }

               if (var45 < 1) {
                  var45 = 1;
               }

               if (var46 > 248) {
                  var46 = 248;
               }

               if (var47 < 0) {
                  var47 = 0;
               }

               if (var48 > 16) {
                  var48 = 16;
               }

               boolean var49 = false;

               for (int var50 = var43; !var49 && var50 < var44; var50++) {
                  for (int var51 = var47; !var49 && var51 < var48; var51++) {
                     for (int var52 = var46 + 1; !var49 && var52 >= var45 - 1; var52--) {
                        if (var52 >= 0 && var52 < 256) {
                           IBlockState var53 = var5.S(var50, var52, var51);
                           if (var53.dg() == Blocks.cOA || var53.dg() == Blocks.cOB) {
                              var49 = true;
                           }

                           if (var52 != var45 - 1 && var50 != var43 && var50 != var44 - 1 && var51 != var47 && var51 != var48 - 1) {
                              var52 = var45;
                           }
                        }
                     }
                  }
               }

               if (!var49) {
                  net.minecraft.util.g var67 = new net.minecraft.util.g();

                  for (int var68 = var43; var68 < var44; var68++) {
                     double var69 = ((double)(var68 + var3 * 16) + 0.5 - var6) / var29;

                     for (int var54 = var47; var54 < var48; var54++) {
                        double var55 = ((double)(var54 + var4 * 16) + 0.5 - var10) / var29;
                        boolean var57 = false;
                        if (var69 * var69 + var55 * var55 < 1.0) {
                           for (int var58 = var46; var58 > var45; var58--) {
                              double var59 = ((double)(var58 - 1) + 0.5 - var8) / var31;
                              if (var59 > -0.7 && var69 * var69 + var59 * var59 + var55 * var55 < 1.0) {
                                 IBlockState var61 = var5.S(var68, var58, var54);
                                 IBlockState var62 = (IBlockState)Objects.firstNonNull(var5.S(var68, var58 + 1, var54), Blocks.cOs.yz());
                                 if (var61.dg() == Blocks.cOu || var61.dg() == Blocks.cQO) {
                                    var57 = true;
                                 }

                                 if (this.a(var61, var62)) {
                                    if (var58 - 1 < 10) {
                                       var5.a(var68, var58, var54, Blocks.cOD.yz());
                                    } else {
                                       var5.a(var68, var58, var54, Blocks.cOs.yz());
                                       if (var62.dg() == Blocks.cOE) {
                                          var5.a(var68, var58 + 1, var54, var62.b(BlockSand.bdz) == BlockSand$EnumType.bdB ? Blocks.cSe.yz() : Blocks.cOS.yz());
                                       }

                                       if (var57 && var5.S(var68, var58 - 1, var54).dg() == Blocks.cOv) {
                                          var67.E(var68 + var3 * 16, 0, var54 + var4 * 16);
                                          var5.a(var68, var58 - 1, var54, this.bes.aF(var67).dKp.dg().yz());
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var66) {
                     break;
                  }
               }
            }
         }
      }
   }

   protected boolean a(IBlockState var1, IBlockState var2) {
      return var1.dg() == Blocks.cOt
         || var1.dg() == Blocks.cOv
         || var1.dg() == Blocks.cOu
         || var1.dg() == Blocks.cRR
         || var1.dg() == Blocks.cRM
         || var1.dg() == Blocks.cOS
         || var1.dg() == Blocks.cSe
         || var1.dg() == Blocks.cQO
         || var1.dg() == Blocks.cPZ
         || (var1.dg() == Blocks.cOE || var1.dg() == Blocks.cOF) && var2.dg().xO() != Material.bhT;
   }

   @Override
   protected void a(World var1, int var2, int var3, int var4, int var5, net.minecraft.world.chunk.f var6) {
      int var7 = this.tc.nextInt(this.tc.nextInt(this.tc.nextInt(15) + 1) + 1);
      if (this.tc.nextInt(7) != 0) {
         var7 = 0;
      }

      for (int var8 = 0; var8 < var7; var8++) {
         double var9 = (double)(var2 * 16 + this.tc.nextInt(16));
         double var11 = (double)this.tc.nextInt(this.tc.nextInt(120) + 8);
         double var13 = (double)(var3 * 16 + this.tc.nextInt(16));
         int var15 = 1;
         if (this.tc.nextInt(4) == 0) {
            this.a(this.tc.nextLong(), var4, var5, var6, var9, var11, var13);
            var15 += this.tc.nextInt(4);
         }

         for (int var16 = 0; var16 < var15; var16++) {
            float var17 = this.tc.nextFloat() * (float) Math.PI * 2.0F;
            float var18 = (this.tc.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float var19 = this.tc.nextFloat() * 2.0F + this.tc.nextFloat();
            if (this.tc.nextInt(10) == 0) {
               var19 *= this.tc.nextFloat() * this.tc.nextFloat() * 3.0F + 1.0F;
            }

            this.a(this.tc.nextLong(), var4, var5, var6, var9, var11, var13, var19, var17, var18, 0, 0, 1.0);
         }
      }
   }
}
