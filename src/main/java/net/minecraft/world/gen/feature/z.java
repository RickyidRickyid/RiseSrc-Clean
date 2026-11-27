package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class z extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 64; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (Blocks.cQC.d(var1, var5) && var1.L(var5.arK()).dg() == Blocks.cOu) {
            var1.a(var5, Blocks.cQC.yz(), 2);
         }
      }

      return true;
   }
}
