package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;

class r implements Callable<String> {
   r(o var1) {
      this.dTG = var1;
   }

   public String IH() {
      return this.dTG.getClass().getCanonicalName();
   }
}
