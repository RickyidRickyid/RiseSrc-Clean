package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;

class l implements Callable<String> {
   l(j var1) {
      this.bHM = var1;
   }

   public String IH() {
      return this.bHM.bHH.size() + " total; " + this.bHM.bHH;
   }
}
