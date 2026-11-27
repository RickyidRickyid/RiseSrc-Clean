package net.minecraft.world.biome;

import java.util.Random;

class t extends z {
   t(r var1, int var2, j var3) {
      super(var2, var3);
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return var1.nextBoolean() ? r.dKT : r.dKU;
   }
}
