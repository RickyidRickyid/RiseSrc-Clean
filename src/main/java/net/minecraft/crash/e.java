package net.minecraft.crash;

import java.util.concurrent.Callable;

class e implements Callable<String> {
   e(a var1) {
   }

   public String IH() {
      return System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor");
   }
}
