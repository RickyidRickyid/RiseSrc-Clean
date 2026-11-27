package net.minecraft.world.storage;

import java.util.concurrent.Callable;

class x implements Callable<String> {
   x(o var1) {
      this.dXR = var1;
   }

   public String IH() {
      return String.format("Game mode: %s (ID %d). Hardcore: %b. Cheats: %b", this.dXR.dHG.getName(), this.dXR.dHG.axq(), this.dXR.dWU, this.dXR.dXy);
   }
}
