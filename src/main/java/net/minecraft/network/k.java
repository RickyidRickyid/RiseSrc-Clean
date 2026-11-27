package net.minecraft.network;

import java.util.concurrent.Callable;

class k implements Callable<String> {
   k(h var1, Packet var2) {
      this.dcC = var2;
   }

   public String IH() {
      return this.dcC.getClass().getCanonicalName();
   }
}
