package net.minecraft.block;

import net.minecraft.init.Blocks;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.j;
import net.minecraft.util.b;

class BlockBeacon$1$1 implements Runnable {
   BlockBeacon$1$1(BlockBeacon$1 var1, b var2) {
      this.aWz = var1;
      this.aWy = var2;
   }

   @Override
   public void run() {
      d var1 = this.aWz.aWw.K(this.aWy);
      if (var1 instanceof j) {
         ((j)var1).aqV();
         this.aWz.aWw.c(this.aWy, Blocks.cRq, 1, 0);
      }
   }
}
