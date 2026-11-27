package net.minecraft.world;

import java.util.concurrent.Callable;

class aa implements Callable<String> {
   aa(World var1) {
      this.dGX = var1;
   }

   public String IH() {
      return this.dGX.dGD.HY();
   }
}
