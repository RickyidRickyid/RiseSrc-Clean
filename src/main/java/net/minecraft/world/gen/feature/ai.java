package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ai extends a {
   private static final IBlockState dSm = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbi);
   private static final IBlockState dSn = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbi).a(BlockLeaves.aZX, false);

   public ai() {
      super(false);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = var2.nextInt(5) + 7;
      int var5 = var4 - var2.nextInt(2) - 3;
      int var6 = var4 - var5;
      int var7 = 1 + var2.nextInt(var6 + 1);
      boolean var8 = true;
      if (var3.xg() >= 1 && var3.xg() + var4 + 1 <= 256) {
         for (int var9 = var3.xg(); var9 <= var3.xg() + 1 + var4 && var8; var9++) {
            int var10 = 1;
            if (var9 - var3.xg() < var5) {
               var10 = 0;
            } else {
               var10 = var7;
            }

            net.minecraft.util.g var11 = new net.minecraft.util.g();

            for (int var12 = var3.xf() - var10; var12 <= var3.xf() + var10 && var8; var12++) {
               for (int var13 = var3.xj() - var10; var13 <= var3.xj() + var10 && var8; var13++) {
                  if (var9 < 0 || var9 >= 256) {
                     var8 = false;
                  } else if (!this.L(var1.L(var11.E(var12, var9, var13)).dg())) {
                     var8 = false;
                  }
               }
            }
         }

         if (!var8) {
            return false;
         } else {
            Block var17 = var1.L(var3.arK()).dg();
            if ((var17 == Blocks.cOu || var17 == Blocks.cOv) && var3.xg() < 256 - var4 - 1) {
               this.af(var1, var3.arK());
               int var19 = 0;

               for (int var20 = var3.xg() + var4; var20 >= var3.xg() + var5; var20--) {
                  for (int var22 = var3.xf() - var19; var22 <= var3.xf() + var19; var22++) {
                     int var24 = var22 - var3.xf();

                     for (int var14 = var3.xj() - var19; var14 <= var3.xj() + var19; var14++) {
                        int var15 = var14 - var3.xj();
                        if (Math.abs(var24) != var19 || Math.abs(var15) != var19 || var19 <= 0) {
                           net.minecraft.util.b var16 = new net.minecraft.util.b(var22, var20, var14);
                           if (!var1.L(var16).dg().isFullBlock()) {
                              this.N(var1, var16, dSn);
                           }
                        }
                     }
                  }

                  if (var19 >= 1 && var20 == var3.xg() + var5 + 1) {
                     var19--;
                  } else if (var19 < var7) {
                     var19++;
                  }
               }

               for (int var21 = 0; var21 < var4 - 1; var21++) {
                  Block var23 = var1.L(var3.hq(var21)).dg();
                  if (var23.xO() == Material.bhM || var23.xO() == Material.bhV) {
                     this.N(var1, var3.hq(var21), dSm);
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
