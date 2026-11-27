package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ak extends ao {
   private final IBlockState dSq;

   public ak(BlockTallGrass$EnumType var1) {
      this.dSq = Blocks.cOZ.yz().a(BlockTallGrass.bfV, var1);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      Block var4;
      while (((var4 = var1.L(var3).dg()).xO() == Material.bhM || var4.xO() == Material.bhV) && var3.xg() > 0) {
         var3 = var3.arK();
      }

      for (int var5 = 0; var5 < 128; var5++) {
         net.minecraft.util.b var6 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var6) && Blocks.cOZ.f(var1, var6, this.dSq)) {
            var1.a(var6, this.dSq, 2);
         }
      }

      return true;
   }
}
