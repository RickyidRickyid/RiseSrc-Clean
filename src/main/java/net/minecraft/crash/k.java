package net.minecraft.crash;

import java.util.concurrent.Callable;

class k implements Callable<String> {
   k(int var1) {
      this.csO = var1;
   }

   public String IH() {
      if (this.csO < 0) {
         return "Unknown? (Got " + this.csO + ")";
      } else {
         String var1 = String.format("%4s", Integer.toBinaryString(this.csO)).replace(" ", "0");
         return String.format("%1$d / 0x%1$X / 0b%2$s", this.csO, var1);
      }
   }
}
