package net.minecraft.world.gen.layer;

import java.util.concurrent.Callable;

class c implements Callable<String> {
   c(net.minecraft.world.biome.j var1) {
      this.dSF = var1;
   }

   public String IH() {
      return String.valueOf(this.dSF);
   }
}
