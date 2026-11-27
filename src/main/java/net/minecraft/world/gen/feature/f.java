package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class f extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 10; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var5)) {
            int var6 = 1 + var2.nextInt(var2.nextInt(3) + 1);

            for (int var7 = 0; var7 < var6; var7++) {
               if (Blocks.cQc.p(var1, var5)) {
                  var1.a(var5.hq(var7), Blocks.cQc.yz(), 2);
               }
            }
         }
      }

      return true;
   }
}
