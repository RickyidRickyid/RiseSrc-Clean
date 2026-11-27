package net.minecraft.crash;

import java.util.concurrent.Callable;

class c implements Callable<String> {
   c(a var1) {
   }

   public String IH() {
      return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version");
   }
}
