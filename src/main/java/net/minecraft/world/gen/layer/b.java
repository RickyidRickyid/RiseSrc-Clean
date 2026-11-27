package net.minecraft.world.gen.layer;

import java.util.concurrent.Callable;

class b implements Callable<String> {
   b(net.minecraft.world.biome.j var1) {
      this.dSE = var1;
   }

   public String IH() {
      return String.valueOf(this.dSE);
   }
}
