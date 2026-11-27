package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class k extends ao {
   private BlockDoublePlant$EnumPlantType dRD;

   public void a(BlockDoublePlant$EnumPlantType var1) {
      this.dRD = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      boolean var4 = false;

      for (int var5 = 0; var5 < 64; var5++) {
         net.minecraft.util.b var6 = var3.C(var2.nextInt(8) - var2.nextInt(8), var2.nextInt(4) - var2.nextInt(4), var2.nextInt(8) - var2.nextInt(8));
         if (var1.aG(var6) && (!var1.dGB.awR() || var6.xg() < 254) && Blocks.cRX.d(var1, var6)) {
            Blocks.cRX.a(var1, var6, this.dRD, 2);
            var4 = true;
         }
      }

      return var4;
   }
}
