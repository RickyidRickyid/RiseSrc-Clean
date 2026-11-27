package net.minecraft.world.gen.feature;

import com.google.common.base.Predicates;
import java.util.Random;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlab$EnumBlockHalf;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.ar;
import net.minecraft.world.World;

public class j extends ao {
   private static final BlockStateHelper dRz = BlockStateHelper.y(Blocks.cOE).a(BlockSand.bdz, Predicates.equalTo(BlockSand$EnumType.bdA));
   private final IBlockState dRA = Blocks.cPm.yz().a(BlockStoneSlab.bfx, BlockStoneSlab$EnumType.bfz).a(BlockSlab.bem, BlockSlab$EnumBlockHalf.beo);
   private final IBlockState dRB = Blocks.cOS.yz();
   private final IBlockState dRC = Blocks.cOA.yz();

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      while (var1.aG(var3) && var3.xg() > 2) {
         var3 = var3.arK();
      }

      if (!dRz.o(var1.L(var3))) {
         return false;
      } else {
         for (int var4 = -2; var4 <= 2; var4++) {
            for (int var5 = -2; var5 <= 2; var5++) {
               if (var1.aG(var3.C(var4, -1, var5)) && var1.aG(var3.C(var4, -2, var5))) {
                  return false;
               }
            }
         }

         for (int var7 = -1; var7 <= 0; var7++) {
            for (int var12 = -2; var12 <= 2; var12++) {
               for (int var6 = -2; var6 <= 2; var6++) {
                  var1.a(var3.C(var12, var7, var6), this.dRB, 2);
               }
            }
         }

         var1.a(var3, this.dRC, 2);

         for (net.minecraft.util.ao var13 : ar.dAj) {
            var1.a(var3.x(var13), this.dRC, 2);
         }

         for (int var9 = -2; var9 <= 2; var9++) {
            for (int var14 = -2; var14 <= 2; var14++) {
               if (var9 == -2 || var9 == 2 || var14 == -2 || var14 == 2) {
                  var1.a(var3.C(var9, 1, var14), this.dRB, 2);
               }
            }
         }

         var1.a(var3.C(2, 1, 0), this.dRA, 2);
         var1.a(var3.C(-2, 1, 0), this.dRA, 2);
         var1.a(var3.C(0, 1, 2), this.dRA, 2);
         var1.a(var3.C(0, 1, -2), this.dRA, 2);

         for (int var10 = -1; var10 <= 1; var10++) {
            for (int var15 = -1; var15 <= 1; var15++) {
               if (var10 == 0 && var15 == 0) {
                  var1.a(var3.C(var10, 4, var15), this.dRB, 2);
               } else {
                  var1.a(var3.C(var10, 4, var15), this.dRA, 2);
               }
            }
         }

         for (int var11 = 1; var11 <= 3; var11++) {
            var1.a(var3.C(-1, var11, -1), this.dRB, 2);
            var1.a(var3.C(-1, var11, 1), this.dRB, 2);
            var1.a(var3.C(1, var11, -1), this.dRB, 2);
            var1.a(var3.C(1, var11, 1), this.dRB, 2);
         }

         return true;
      }
   }
}
