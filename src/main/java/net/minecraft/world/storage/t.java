package net.minecraft.world.storage;

import java.util.concurrent.Callable;

class t implements Callable<String> {
   t(o var1) {
      this.dXN = var1;
   }

   public String IH() {
      return String.format("%d game time, %d day time", this.dXN.dXp, this.dXN.dfv);
   }
}
