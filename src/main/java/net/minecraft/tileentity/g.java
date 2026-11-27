package net.minecraft.tileentity;

import java.util.concurrent.Callable;
import net.minecraft.block.state.IBlockState;

class g implements Callable<String> {
   g(d var1) {
      this.duy = var1;
   }

   public String IH() {
      IBlockState var1 = this.duy.bes.L(this.duy.bcD);
      int var2 = var1.dg().c(var1);
      if (var2 < 0) {
         return "Unknown? (Got " + var2 + ")";
      } else {
         String var3 = String.format("%4s", Integer.toBinaryString(var2)).replace(" ", "0");
         return String.format("%1$d / 0x%1$X / 0b%2$s", var2, var3);
      }
   }
}
