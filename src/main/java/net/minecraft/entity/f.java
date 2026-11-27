package net.minecraft.entity;

import java.util.concurrent.Callable;

class f implements Callable<String> {
   f(Entity var1) {
      this.cwB = var1;
   }

   public String IH() {
      return this.cwB.cuY.toString();
   }
}
