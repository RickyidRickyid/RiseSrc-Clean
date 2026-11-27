package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class y extends s {
   private static final IBlockState dRW = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbi);
   private static final IBlockState dRX = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbi).a(BlockLeaves.aZX, false);
   private static final IBlockState dRY = Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXe);
   private final boolean dRZ;

   public y(boolean var1, boolean var2) {
      super(var1, 13, 15, dRW, dRX);
      this.dRZ = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = this.m(var2);
      if (!this.a(var1, var2, var3, var4)) {
         return false;
      } else {
         this.a(var1, var3.xf(), var3.xj(), var3.xg() + var4, 0, var2);

         for (int var5 = 0; var5 < var4; var5++) {
            Block var6 = var1.L(var3.hq(var5)).dg();
            if (var6.xO() == Material.bhM || var6.xO() == Material.bhV) {
               this.N(var1, var3.hq(var5), this.dRP);
            }

            if (var5 < var4 - 1) {
               var6 = var1.L(var3.C(1, var5, 0)).dg();
               if (var6.xO() == Material.bhM || var6.xO() == Material.bhV) {
                  this.N(var1, var3.C(1, var5, 0), this.dRP);
               }

               var6 = var1.L(var3.C(1, var5, 1)).dg();
               if (var6.xO() == Material.bhM || var6.xO() == Material.bhV) {
                  this.N(var1, var3.C(1, var5, 1), this.dRP);
               }

               var6 = var1.L(var3.C(0, var5, 1)).dg();
               if (var6.xO() == Material.bhM || var6.xO() == Material.bhV) {
                  this.N(var1, var3.C(0, var5, 1), this.dRP);
               }
            }
         }

         return true;
      }
   }

   private void a(World var1, int var2, int var3, int var4, int var5, Random var6) {
      int var7 = var6.nextInt(5) + (this.dRZ ? this.dRO : 3);
      int var8 = 0;

      for (int var9 = var4 - var7; var9 <= var4; var9++) {
         int var10 = var4 - var9;
         int var11 = var5 + bt.bL((float)var10 / (float)var7 * 3.5F);
         this.h(var1, new net.minecraft.util.b(var2, var9, var3), var11 + (var10 > 0 && var11 == var8 && (var9 & 1) == 0 ? 1 : 0));
         var8 = var11;
      }
   }

   @Override
   public void c(World var1, Random var2, net.minecraft.util.b var3) {
      this.ah(var1, var3.arN().arL());
      this.ah(var1, var3.hv(2).arL());
      this.ah(var1, var3.arN().ht(2));
      this.ah(var1, var3.hv(2).ht(2));

      for (int var4 = 0; var4 < 5; var4++) {
         int var5 = var2.nextInt(64);
         int var6 = var5 % 8;
         int var7 = var5 / 8;
         if (var6 == 0 || var6 == 7 || var7 == 0 || var7 == 7) {
            this.ah(var1, var3.C(-3 + var6, 0, -3 + var7));
         }
      }
   }

   private void ah(World var1, net.minecraft.util.b var2) {
      for (int var3 = -2; var3 <= 2; var3++) {
         for (int var4 = -2; var4 <= 2; var4++) {
            if (Math.abs(var3) != 2 || Math.abs(var4) != 2) {
               this.ai(var1, var2.C(var3, 0, var4));
            }
         }
      }
   }

   private void ai(World var1, net.minecraft.util.b var2) {
      for (int var3 = 2; var3 >= -3; var3--) {
         net.minecraft.util.b var4 = var2.hq(var3);
         Block var5 = var1.L(var4).dg();
         if (var5 == Blocks.cOu || var5 == Blocks.cOv) {
            this.N(var1, var4, dRY);
            break;
         }

         if (var5.xO() != Material.bhM && var3 < 0) {
            break;
         }
      }
   }
}
