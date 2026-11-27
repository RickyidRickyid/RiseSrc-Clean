package net.minecraft.world.chunk;

import java.util.concurrent.Callable;

class c implements Callable<String> {
   c(a var1, net.minecraft.util.b var2) {
      this.dMt = var2;
   }

   public String IH() {
      return net.minecraft.crash.i.Z(this.dMt);
   }
}
