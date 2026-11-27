package net.minecraft.server;

import java.util.concurrent.Callable;

class MinecraftServer$3 implements Callable<String> {
   MinecraftServer$3(MinecraftServer var1) {
      this.doI = var1;
   }

   public String IH() {
      return this.doI.dnX.alQ() + " / " + this.doI.dnX.getMaxPlayers() + "; " + this.doI.dnX.ann();
   }
}
