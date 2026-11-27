package net.minecraft.entity;

import java.util.concurrent.Callable;

class g implements Callable<String> {
   g(Entity var1) {
      this.cwC = var1;
   }

   public String IH() {
      return this.cwC.cva.toString();
   }
}
