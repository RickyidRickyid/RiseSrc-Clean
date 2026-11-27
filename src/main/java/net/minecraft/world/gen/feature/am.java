package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ar;
import net.minecraft.world.World;

public class am extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      while (var3.xg() < 128) {
         if (var1.aG(var3)) {
            for (net.minecraft.util.ao var7 : ar.dAj.atG()) {
               if (Blocks.cQF.a(var1, var3, var7)) {
                  IBlockState var8 = Blocks.cQF
                     .yz()
                     .a(BlockVine.bgB, var7 == net.minecraft.util.ao.dzI)
                     .a(BlockVine.bgC, var7 == net.minecraft.util.ao.dzL)
                     .a(BlockVine.bgD, var7 == net.minecraft.util.ao.dzJ)
                     .a(BlockVine.bgE, var7 == net.minecraft.util.ao.dzK);
                  var1.a(var3, var8, 2);
                  break;
               }
            }
         } else {
            var3 = var3.C(var2.nextInt(4) - var2.nextInt(4), 0, var2.nextInt(4) - var2.nextInt(4));
         }

         var3 = var3.arJ();
      }

      return true;
   }
}
