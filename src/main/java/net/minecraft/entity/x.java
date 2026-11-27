package net.minecraft.entity;

import java.util.concurrent.Callable;

class x implements Callable<String> {
   x(w var1, int var2) {
      this.cyP = var2;
   }

   public String IH() {
      String var1 = "Once per " + this.cyP + " ticks";
      if (this.cyP == Integer.MAX_VALUE) {
         var1 = "Maximum (" + var1 + ")";
      }

      return var1;
   }
}
