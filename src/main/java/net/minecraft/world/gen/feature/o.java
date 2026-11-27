package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class o extends a {
   private static final IBlockState dRJ = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbj);
   private static final IBlockState dRK = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbj).a(BlockOldLeaf.aZX, false);
   private final boolean dRL;

   public o(boolean var1, boolean var2) {
      super(var1);
      this.dRL = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = var2.nextInt(3) + 5;
      if (this.dRL) {
         var4 += var2.nextInt(7);
      }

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
            Block var16 = var1.L(var3.arK()).dg();
            if ((var16 == Blocks.cOu || var16 == Blocks.cOv || var16 == Blocks.cPC) && var3.xg() < 256 - var4 - 1) {
               this.af(var1, var3.arK());

               for (int var17 = var3.xg() - 3 + var4; var17 <= var3.xg() + var4; var17++) {
                  int var19 = var17 - (var3.xg() + var4);
                  int var21 = 1 - var19 / 2;

                  for (int var22 = var3.xf() - var21; var22 <= var3.xf() + var21; var22++) {
                     int var11 = var22 - var3.xf();

                     for (int var12 = var3.xj() - var21; var12 <= var3.xj() + var21; var12++) {
                        int var13 = var12 - var3.xj();
                        if (Math.abs(var11) != var21 || Math.abs(var13) != var21 || var2.nextInt(2) != 0 && var19 != 0) {
                           net.minecraft.util.b var14 = new net.minecraft.util.b(var22, var17, var12);
                           Block var15 = var1.L(var14).dg();
                           if (var15.xO() == Material.bhM || var15.xO() == Material.bhV) {
                              this.N(var1, var14, dRK);
                           }
                        }
                     }
                  }
               }

               for (int var18 = 0; var18 < var4; var18++) {
                  Block var20 = var1.L(var3.hq(var18)).dg();
                  if (var20.xO() == Material.bhM || var20.xO() == Material.bhV) {
                     this.N(var1, var3.hq(var18), dRJ);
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
}
