package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class p extends j {
   public p(int var1) {
      super(var1);
      this.dKz.clear();
      this.dKp = Blocks.cOE.yz();
      this.dKq = Blocks.cOE.yz();
      this.dKx.dIR = -999;
      this.dKx.dIU = 2;
      this.dKx.dIW = 50;
      this.dKx.dIX = 10;
      this.dKz.clear();
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      super.a(var1, var2, var3);
      if (var2.nextInt(1000) == 0) {
         int var4 = var2.nextInt(16) + 8;
         int var5 = var2.nextInt(16) + 8;
         net.minecraft.util.b var6 = var1.aQ(var3.C(var4, 0, var5)).arJ();
         new net.minecraft.world.gen.feature.j().b(var1, var2, var6);
      }
   }
}
