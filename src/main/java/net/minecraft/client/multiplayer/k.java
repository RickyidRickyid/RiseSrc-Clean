package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;

class k implements Callable<String> {
   k(j var1) {
      this.bHL = var1;
   }

   public String IH() {
      return this.bHL.bHG.size() + " total; " + this.bHL.bHG;
   }
}
