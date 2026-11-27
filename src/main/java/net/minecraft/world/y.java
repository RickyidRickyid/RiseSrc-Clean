package net.minecraft.world;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;

class y implements Callable<String> {
   y(World var1, Block var2) {
      this.dGV = var2;
   }

   public String IH() {
      try {
         return String.format("ID #%d (%s // %s)", Block.i(this.dGV), this.dGV.yo(), this.dGV.getClass().getCanonicalName());
      } catch (Throwable var2) {
         return "ID #" + Block.i(this.dGV);
      }
   }
}
