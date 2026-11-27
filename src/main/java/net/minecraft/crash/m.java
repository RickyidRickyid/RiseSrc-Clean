package net.minecraft.crash;

import java.util.concurrent.Callable;
import net.minecraft.block.state.IBlockState;

class m implements Callable<String> {
   m(IBlockState var1) {
      this.csQ = var1;
   }

   public String IH() {
      return this.csQ.toString();
   }
}
