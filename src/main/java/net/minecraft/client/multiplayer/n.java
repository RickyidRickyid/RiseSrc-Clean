package net.minecraft.client.multiplayer;

import java.util.concurrent.Callable;

class n implements Callable<String> {
   n(j var1) {
      this.bHO = var1;
   }

   public String IH() {
      return this.bHO.bHI.BS() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
   }
}
