package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.init.Blocks;
import net.minecraft.util.ar;
import net.minecraft.world.World;

public class ab extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 64; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var5) && var1.L(var5.arK()).dg() == Blocks.cOu && Blocks.cQm.d(var1, var5)) {
            var1.a(var5, Blocks.cQm.yz().a(BlockPumpkin.aWZ, ar.dAj.g(var2)), 2);
         }
      }

      return true;
   }
}
