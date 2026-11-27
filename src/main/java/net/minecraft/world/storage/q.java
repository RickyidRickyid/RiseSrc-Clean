package net.minecraft.world.storage;

import java.util.concurrent.Callable;

class q implements Callable<String> {
   q(o var1) {
      this.dXK = var1;
   }

   public String IH() {
      return String.format("ID %02d - %s, ver %d. Features enabled: %b", this.dXK.dHb.axB(), this.dXK.dHb.axu(), this.dXK.dHb.axx(), this.dXK.dHH);
   }
}
