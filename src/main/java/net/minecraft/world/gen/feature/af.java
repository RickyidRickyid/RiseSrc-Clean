package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class af extends al {
   private final IBlockState dSh;
   private final IBlockState dSi;

   public af(IBlockState var1, IBlockState var2) {
      super(false);
      this.dSi = var1;
      this.dSh = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      Block var4;
      while (((var4 = var1.L(var3).dg()).xO() == Material.bhM || var4.xO() == Material.bhV) && var3.xg() > 0) {
         var3 = var3.arK();
      }

      Block var5 = var1.L(var3).dg();
      if (var5 == Blocks.cOv || var5 == Blocks.cOu) {
         var3 = var3.arJ();
         this.N(var1, var3, this.dSi);

         for (int var6 = var3.xg(); var6 <= var3.xg() + 2; var6++) {
            int var7 = var6 - var3.xg();
            int var8 = 2 - var7;

            for (int var9 = var3.xf() - var8; var9 <= var3.xf() + var8; var9++) {
               int var10 = var9 - var3.xf();

               for (int var11 = var3.xj() - var8; var11 <= var3.xj() + var8; var11++) {
                  int var12 = var11 - var3.xj();
                  if (Math.abs(var10) != var8 || Math.abs(var12) != var8 || var2.nextInt(2) != 0) {
                     net.minecraft.util.b var13 = new net.minecraft.util.b(var9, var6, var11);
                     if (!var1.L(var13).dg().isFullBlock()) {
                        this.N(var1, var13, this.dSh);
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
