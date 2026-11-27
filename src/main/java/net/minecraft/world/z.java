package net.minecraft.world;

import java.util.concurrent.Callable;

class z implements Callable<String> {
   z(World var1) {
      this.dGW = var1;
   }

   public String IH() {
      return this.dGW.dGo.size() + " total; " + this.dGW.dGo;
   }
}
