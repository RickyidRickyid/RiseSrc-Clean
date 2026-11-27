package net.minecraft.tileentity;

import net.minecraft.block.BlockDaylightDetector;
import net.minecraft.util.bi;

public class r extends d implements bi {
   @Override
   public void jR() {
      if (this.bes != null && !this.bes.dGM && this.bes.getTotalWorldTime() % 20L == 0L) {
         this.aXW = this.ahX();
         if (this.aXW instanceof BlockDaylightDetector) {
            ((BlockDaylightDetector)this.aXW).w(this.bes, this.bcD);
         }
      }
   }
}
