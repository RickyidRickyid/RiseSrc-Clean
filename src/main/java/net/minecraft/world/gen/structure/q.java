package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;

class q implements Callable<String> {
   q(o var1, int var2, int var3) {
      this.dTE = var2;
      this.dTF = var3;
   }

   public String IH() {
      return String.valueOf(net.minecraft.world.b.aM(this.dTE, this.dTF));
   }
}
