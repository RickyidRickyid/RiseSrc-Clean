package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ah extends a {
   private static final IBlockState dSk = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbh);
   private static final IBlockState dSl = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbh).a(BlockOldLeaf.aZX, false);

   public ah() {
      super(false);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = var2.nextInt(4) + 5;

      while (var1.L(var3.arK()).dg().xO() == Material.bhT) {
         var3 = var3.arK();
      }

      boolean var5 = true;
      if (var3.xg() >= 1 && var3.xg() + var4 + 1 <= 256) {
         for (int var6 = var3.xg(); var6 <= var3.xg() + 1 + var4; var6++) {
            byte var7 = 1;
            if (var6 == var3.xg()) {
               var7 = 0;
            }

            if (var6 >= var3.xg() + 1 + var4 - 2) {
               var7 = 3;
            }

            net.minecraft.util.g var8 = new net.minecraft.util.g();

            for (int var9 = var3.xf() - var7; var9 <= var3.xf() + var7 && var5; var9++) {
               for (int var10 = var3.xj() - var7; var10 <= var3.xj() + var7 && var5; var10++) {
                  if (var6 >= 0 && var6 < 256) {
                     Block var11 = var1.L(var8.E(var9, var6, var10)).dg();
                     if (var11.xO() != Material.bhM && var11.xO() != Material.bhV) {
                        if (var11 != Blocks.cOB && var11 != Blocks.cOA) {
                           var5 = false;
                        } else if (var6 > var3.xg()) {
                           var5 = false;
                        }
                     }
                  } else {
                     var5 = false;
                  }
               }
            }
         }

         if (!var5) {
            return false;
         } else {
            Block var17 = var1.L(var3.arK()).dg();
            if ((var17 == Blocks.cOu || var17 == Blocks.cOv) && var3.xg() < 256 - var4 - 1) {
               this.af(var1, var3.arK());

               for (int var18 = var3.xg() - 3 + var4; var18 <= var3.xg() + var4; var18++) {
                  int var21 = var18 - (var3.xg() + var4);
                  int var24 = 2 - var21 / 2;

                  for (int var26 = var3.xf() - var24; var26 <= var3.xf() + var24; var26++) {
                     int var28 = var26 - var3.xf();

                     for (int var12 = var3.xj() - var24; var12 <= var3.xj() + var24; var12++) {
                        int var13 = var12 - var3.xj();
                        if (Math.abs(var28) != var24 || Math.abs(var13) != var24 || var2.nextInt(2) != 0 && var21 != 0) {
                           net.minecraft.util.b var14 = new net.minecraft.util.b(var26, var18, var12);
                           if (!var1.L(var14).dg().isFullBlock()) {
                              this.N(var1, var14, dSl);
                           }
                        }
                     }
                  }
               }

               for (int var19 = 0; var19 < var4; var19++) {
                  Block var22 = var1.L(var3.hq(var19)).dg();
                  if (var22.xO() == Material.bhM || var22.xO() == Material.bhV || var22 == Blocks.cOA || var22 == Blocks.cOB) {
                     this.N(var1, var3.hq(var19), dSk);
                  }
               }

               for (int var20 = var3.xg() - 3 + var4; var20 <= var3.xg() + var4; var20++) {
                  int var23 = var20 - (var3.xg() + var4);
                  int var25 = 2 - var23 / 2;
                  net.minecraft.util.g var27 = new net.minecraft.util.g();

                  for (int var29 = var3.xf() - var25; var29 <= var3.xf() + var25; var29++) {
                     for (int var30 = var3.xj() - var25; var30 <= var3.xj() + var25; var30++) {
                        var27.E(var29, var20, var30);
                        if (var1.L(var27).dg().xO() == Material.bhV) {
                           net.minecraft.util.b var31 = var27.arN();
                           net.minecraft.util.b var32 = var27.arO();
                           net.minecraft.util.b var15 = var27.arL();
                           net.minecraft.util.b var16 = var27.arM();
                           if (var2.nextInt(4) == 0 && var1.L(var31).dg().xO() == Material.bhM) {
                              this.a(var1, var31, BlockVine.bgC);
                           }

                           if (var2.nextInt(4) == 0 && var1.L(var32).dg().xO() == Material.bhM) {
                              this.a(var1, var32, BlockVine.bgE);
                           }

                           if (var2.nextInt(4) == 0 && var1.L(var15).dg().xO() == Material.bhM) {
                              this.a(var1, var15, BlockVine.bgD);
                           }

                           if (var2.nextInt(4) == 0 && var1.L(var16).dg().xO() == Material.bhM) {
                              this.a(var1, var16, BlockVine.bgB);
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

   private void a(World var1, net.minecraft.util.b var2, PropertyBool var3) {
      IBlockState var4 = Blocks.cQF.yz().a(var3, true);
      this.N(var1, var2, var4);
      int var5 = 4;

      for (net.minecraft.util.b var6 = var2.arK(); var1.L(var6).dg().xO() == Material.bhM && var5 > 0; var5--) {
         this.N(var1, var6, var4);
         var6 = var6.arK();
      }
   }
}
