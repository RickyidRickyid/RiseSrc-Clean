package net.minecraft.tileentity;

import java.util.concurrent.Callable;

class e implements Callable<String> {
   e(d var1) {
      this.duw = var1;
   }

   public String IH() {
      return d.dut.get(this.duw.getClass()) + " // " + this.duw.getClass().getCanonicalName();
   }
}
