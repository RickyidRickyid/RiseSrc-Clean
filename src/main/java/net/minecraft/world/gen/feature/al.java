package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCocoa;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ar;
import net.minecraft.world.World;

public class al extends a {
   private static final IBlockState dSr = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbh);
   private static final IBlockState dSs = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbh).a(BlockLeaves.aZX, false);
   private final int dSt;
   private final boolean dSu;
   private final IBlockState dSv;
   private final IBlockState dSw;

   public al(boolean var1) {
      this(var1, 4, dSr, dSs, false);
   }

   public al(boolean var1, int var2, IBlockState var3, IBlockState var4, boolean var5) {
      super(var1);
      this.dSt = var2;
      this.dSv = var3;
      this.dSw = var4;
      this.dSu = var5;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = var2.nextInt(3) + this.dSt;
      boolean var5 = true;
      if (var3.xg() >= 1 && var3.xg() + var4 + 1 <= 256) {
         for (int var6 = var3.xg(); var6 <= var3.xg() + 1 + var4; var6++) {
            byte var7 = 1;
            if (var6 == var3.xg()) {
               var7 = 0;
            }

            if (var6 >= var3.xg() + 1 + var4 - 2) {
               var7 = 2;
            }

            net.minecraft.util.g var8 = new net.minecraft.util.g();

            for (int var9 = var3.xf() - var7; var9 <= var3.xf() + var7 && var5; var9++) {
               for (int var10 = var3.xj() - var7; var10 <= var3.xj() + var7 && var5; var10++) {
                  if (var6 < 0 || var6 >= 256) {
                     var5 = false;
                  } else if (!this.L(var1.L(var8.E(var9, var6, var10)).dg())) {
                     var5 = false;
                  }
               }
            }
         }

         if (!var5) {
            return false;
         } else {
            Block var19 = var1.L(var3.arK()).dg();
            if ((var19 == Blocks.cOu || var19 == Blocks.cOv || var19 == Blocks.cPC) && var3.xg() < 256 - var4 - 1) {
               this.af(var1, var3.arK());
               byte var20 = 3;
               boolean var21 = false;

               for (int var22 = var3.xg() - 3 + var4; var22 <= var3.xg() + var4; var22++) {
                  int var26 = var22 - (var3.xg() + var4);
                  int var11 = 1 - var26 / 2;

                  for (int var12 = var3.xf() - var11; var12 <= var3.xf() + var11; var12++) {
                     int var13 = var12 - var3.xf();

                     for (int var14 = var3.xj() - var11; var14 <= var3.xj() + var11; var14++) {
                        int var15 = var14 - var3.xj();
                        if (Math.abs(var13) != var11 || Math.abs(var15) != var11 || var2.nextInt(2) != 0 && var26 != 0) {
                           net.minecraft.util.b var16 = new net.minecraft.util.b(var12, var22, var14);
                           Block var17 = var1.L(var16).dg();
                           if (var17.xO() == Material.bhM || var17.xO() == Material.bhV || var17.xO() == Material.bhX) {
                              this.N(var1, var16, this.dSw);
                           }
                        }
                     }
                  }
               }

               for (int var23 = 0; var23 < var4; var23++) {
                  Block var27 = var1.L(var3.hq(var23)).dg();
                  if (var27.xO() == Material.bhM || var27.xO() == Material.bhV || var27.xO() == Material.bhX) {
                     this.N(var1, var3.hq(var23), this.dSv);
                     if (this.dSu && var23 > 0) {
                        if (var2.nextInt(3) > 0 && var1.aG(var3.C(-1, var23, 0))) {
                           this.b(var1, var3.C(-1, var23, 0), BlockVine.bgC);
                        }

                        if (var2.nextInt(3) > 0 && var1.aG(var3.C(1, var23, 0))) {
                           this.b(var1, var3.C(1, var23, 0), BlockVine.bgE);
                        }

                        if (var2.nextInt(3) > 0 && var1.aG(var3.C(0, var23, -1))) {
                           this.b(var1, var3.C(0, var23, -1), BlockVine.bgD);
                        }

                        if (var2.nextInt(3) > 0 && var1.aG(var3.C(0, var23, 1))) {
                           this.b(var1, var3.C(0, var23, 1), BlockVine.bgB);
                        }
                     }
                  }
               }

               if (this.dSu) {
                  for (int var24 = var3.xg() - 3 + var4; var24 <= var3.xg() + var4; var24++) {
                     int var28 = var24 - (var3.xg() + var4);
                     int var30 = 2 - var28 / 2;
                     net.minecraft.util.g var32 = new net.minecraft.util.g();

                     for (int var34 = var3.xf() - var30; var34 <= var3.xf() + var30; var34++) {
                        for (int var35 = var3.xj() - var30; var35 <= var3.xj() + var30; var35++) {
                           var32.E(var34, var24, var35);
                           if (var1.L(var32).dg().xO() == Material.bhV) {
                              net.minecraft.util.b var36 = var32.arN();
                              net.minecraft.util.b var37 = var32.arO();
                              net.minecraft.util.b var38 = var32.arL();
                              net.minecraft.util.b var18 = var32.arM();
                              if (var2.nextInt(4) == 0 && var1.L(var36).dg().xO() == Material.bhM) {
                                 this.c(var1, var36, BlockVine.bgC);
                              }

                              if (var2.nextInt(4) == 0 && var1.L(var37).dg().xO() == Material.bhM) {
                                 this.c(var1, var37, BlockVine.bgE);
                              }

                              if (var2.nextInt(4) == 0 && var1.L(var38).dg().xO() == Material.bhM) {
                                 this.c(var1, var38, BlockVine.bgD);
                              }

                              if (var2.nextInt(4) == 0 && var1.L(var18).dg().xO() == Material.bhM) {
                                 this.c(var1, var18, BlockVine.bgB);
                              }
                           }
                        }
                     }
                  }

                  if (var2.nextInt(5) == 0 && var4 > 5) {
                     for (int var25 = 0; var25 < 2; var25++) {
                        for (net.minecraft.util.ao var31 : ar.dAj) {
                           if (var2.nextInt(4 - var25) == 0) {
                              net.minecraft.util.ao var33 = var31.ato();
                              this.a(var1, var2.nextInt(3), var3.C(var33.att(), var4 - 5 + var25, var33.atv()), var31);
                           }
                        }
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void a(World var1, int var2, net.minecraft.util.b var3, net.minecraft.util.ao var4) {
      this.N(var1, var3, Blocks.cRf.yz().a(BlockCocoa.aWS, var2).a(BlockCocoa.aWZ, var4));
   }

   private void b(World var1, net.minecraft.util.b var2, PropertyBool var3) {
      this.N(var1, var2, Blocks.cQF.yz().a(var3, true));
   }

   private void c(World var1, net.minecraft.util.b var2, PropertyBool var3) {
      this.b(var1, var2, var3);
      int var4 = 4;

      for (net.minecraft.util.b var5 = var2.arK(); var1.L(var5).dg().xO() == Material.bhM && var4 > 0; var4--) {
         this.b(var1, var5, var3);
         var5 = var5.arK();
      }
   }
}
