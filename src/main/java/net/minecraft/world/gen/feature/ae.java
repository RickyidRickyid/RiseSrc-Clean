package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ar;
import net.minecraft.world.World;

public class ae extends a {
   private static final IBlockState dSf = Blocks.cOK.yz().a(BlockNewLog.baF, BlockPlanks$EnumType.bbl);
   private static final IBlockState dSg = Blocks.cOM.yz().a(BlockNewLeaf.baE, BlockPlanks$EnumType.bbl).a(BlockLeaves.aZX, false);

   public ae(boolean var1) {
      super(var1);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = var2.nextInt(3) + var2.nextInt(3) + 5;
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
            Block var21 = var1.L(var3.arK()).dg();
            if ((var21 == Blocks.cOu || var21 == Blocks.cOv) && var3.xg() < 256 - var4 - 1) {
               this.af(var1, var3.arK());
               net.minecraft.util.ao var22 = ar.dAj.g(var2);
               int var23 = var4 - var2.nextInt(4) - 1;
               int var24 = 3 - var2.nextInt(3);
               int var25 = var3.xf();
               int var11 = var3.xj();
               int var12 = 0;

               for (int var13 = 0; var13 < var4; var13++) {
                  int var14 = var3.xg() + var13;
                  if (var13 >= var23 && var24 > 0) {
                     var25 += var22.att();
                     var11 += var22.atv();
                     var24--;
                  }

                  net.minecraft.util.b var15 = new net.minecraft.util.b(var25, var14, var11);
                  Material var16 = var1.L(var15).dg().xO();
                  if (var16 == Material.bhM || var16 == Material.bhV) {
                     this.aj(var1, var15);
                     var12 = var14;
                  }
               }

               net.minecraft.util.b var29 = new net.minecraft.util.b(var25, var12, var11);

               for (int var31 = -3; var31 <= 3; var31++) {
                  for (int var34 = -3; var34 <= 3; var34++) {
                     if (Math.abs(var31) != 3 || Math.abs(var34) != 3) {
                        this.ak(var1, var29.C(var31, 0, var34));
                     }
                  }
               }

               var29 = var29.arJ();

               for (int var32 = -1; var32 <= 1; var32++) {
                  for (int var35 = -1; var35 <= 1; var35++) {
                     this.ak(var1, var29.C(var32, 0, var35));
                  }
               }

               this.ak(var1, var29.hv(2));
               this.ak(var1, var29.hu(2));
               this.ak(var1, var29.ht(2));
               this.ak(var1, var29.hs(2));
               var25 = var3.xf();
               var11 = var3.xj();
               net.minecraft.util.ao var33 = ar.dAj.g(var2);
               if (var33 != var22) {
                  int var36 = var23 - var2.nextInt(2) - 1;
                  int var37 = 1 + var2.nextInt(3);
                  var12 = 0;

                  for (int var17 = var36; var17 < var4 && var37 > 0; var37--) {
                     if (var17 >= 1) {
                        int var18 = var3.xg() + var17;
                        var25 += var33.att();
                        var11 += var33.atv();
                        net.minecraft.util.b var19 = new net.minecraft.util.b(var25, var18, var11);
                        Material var20 = var1.L(var19).dg().xO();
                        if (var20 == Material.bhM || var20 == Material.bhV) {
                           this.aj(var1, var19);
                           var12 = var18;
                        }
                     }

                     var17++;
                  }

                  if (var12 > 0) {
                     net.minecraft.util.b var38 = new net.minecraft.util.b(var25, var12, var11);

                     for (int var40 = -2; var40 <= 2; var40++) {
                        for (int var42 = -2; var42 <= 2; var42++) {
                           if (Math.abs(var40) != 2 || Math.abs(var42) != 2) {
                              this.ak(var1, var38.C(var40, 0, var42));
                           }
                        }
                     }

                     var38 = var38.arJ();

                     for (int var41 = -1; var41 <= 1; var41++) {
                        for (int var43 = -1; var43 <= 1; var43++) {
                           this.ak(var1, var38.C(var41, 0, var43));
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

   private void aj(World var1, net.minecraft.util.b var2) {
      this.N(var1, var2, dSf);
   }

   private void ak(World var1, net.minecraft.util.b var2) {
      Material var3 = var1.L(var2).dg().xO();
      if (var3 == Material.bhM || var3 == Material.bhV) {
         this.N(var1, var2, dSg);
      }
   }
}
