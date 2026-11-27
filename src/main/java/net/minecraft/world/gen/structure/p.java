package net.minecraft.world.gen.structure;

import java.util.concurrent.Callable;

class p implements Callable<String> {
   p(o var1, int var2, int var3) {
      this.dTD = var1;
      this.dTB = var2;
      this.dTC = var3;
   }

   public String IH() {
      return this.dTD.bm(this.dTB, this.dTC) ? "True" : "False";
   }
}
