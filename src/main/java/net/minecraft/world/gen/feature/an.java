package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class an extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 10; var4++) {
         int var5 = var3.xf() + var2.nextInt(8) - var2.nextInt(8);
         int var6 = var3.xg() + var2.nextInt(4) - var2.nextInt(4);
         int var7 = var3.xj() + var2.nextInt(8) - var2.nextInt(8);
         if (var1.aG(new net.minecraft.util.b(var5, var6, var7)) && Blocks.cQP.d(var1, new net.minecraft.util.b(var5, var6, var7))) {
            var1.a(new net.minecraft.util.b(var5, var6, var7), Blocks.cQP.yz(), 2);
         }
      }

      return true;
   }
}
