package net.minecraft.entity;

import java.util.concurrent.Callable;

class e implements Callable<String> {
   e(Entity var1) {
      this.cwA = var1;
   }

   public String IH() {
      return this.cwA.yH();
   }
}
