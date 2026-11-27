package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.BlockBush;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.ao;

public class l extends ao {
   private final BlockBush dQM;

   public l(BlockBush var1) {
      this.dQM = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 64; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var5) && (!var1.dGB.awR() || var5.xg() < 255) && this.dQM.f(var1, var5, this.dQM.yz())) {
            var1.a(var5, this.dQM.yz(), 2);
         }
      }

      return true;
   }
}
