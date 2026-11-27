package net.minecraft.world;

import java.util.concurrent.Callable;

class x implements Callable<String> {
   x(World var1, net.minecraft.util.b var2) {
      this.dGU = var2;
   }

   public String IH() {
      return net.minecraft.crash.i.Z(this.dGU);
   }
}
