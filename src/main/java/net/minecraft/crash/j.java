package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;

class j implements Callable<String> {
   j(int var1, Block var2) {
      this.csM = var1;
      this.csN = var2;
   }

   public String IH() {
      try {
         return String.format("ID #%d (%s // %s)", this.csM, this.csN.yo(), this.csN.getClass().getCanonicalName());
      } catch (Throwable var2) {
         return "ID #" + this.csM;
      }
   }
}
