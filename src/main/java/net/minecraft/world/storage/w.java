package net.minecraft.world.storage;

import java.util.concurrent.Callable;

class w implements Callable<String> {
   w(o var1) {
      this.dXQ = var1;
   }

   public String IH() {
      return String.format("Rain time: %d (now: %b), thunder time: %d (now: %b)", this.dXQ.dXv, this.dXQ.dXu, this.dXQ.dXx, this.dXQ.dXw);
   }
}
