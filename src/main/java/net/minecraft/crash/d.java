package net.minecraft.crash;

import java.util.concurrent.Callable;

class d implements Callable<String> {
   d(a var1) {
   }

   public String IH() {
      return System.getProperty("java.version") + ", " + System.getProperty("java.vendor");
   }
}
