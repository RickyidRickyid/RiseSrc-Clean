package net.minecraft.network;

import java.util.concurrent.Callable;

class ah implements Callable<String> {
   ah(ab var1, r var2) {
      this.ddF = var2;
   }

   public String IH() {
      return this.ddF.toString();
   }
}
