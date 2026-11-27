package net.minecraft.entity;

import java.util.concurrent.Callable;

class d implements Callable<String> {
   d(Entity var1) {
      this.cwz = var1;
   }

   public String IH() {
      return n.ae(this.cwz) + " (" + this.cwz.getClass().getCanonicalName() + ")";
   }
}
