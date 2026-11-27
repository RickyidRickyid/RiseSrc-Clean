package net.minecraft.tileentity;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;

class f implements Callable<String> {
   f(d var1) {
      this.dux = var1;
   }

   public String IH() {
      int var1 = Block.i(this.dux.bes.L(this.dux.bcD).dg());

      try {
         return String.format("ID #%d (%s // %s)", var1, Block.aK(var1).yo(), Block.aK(var1).getClass().getCanonicalName());
      } catch (Throwable var3) {
         return "ID #" + var1;
      }
   }
}
