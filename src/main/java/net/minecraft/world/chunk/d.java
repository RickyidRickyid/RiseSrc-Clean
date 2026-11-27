package net.minecraft.world.chunk;

import java.util.concurrent.Callable;

class d implements Callable<String> {
   d(a var1, net.minecraft.util.b var2) {
      this.dMu = var2;
   }

   public String IH() {
      return net.minecraft.crash.i.Z(this.dMu);
   }
}
