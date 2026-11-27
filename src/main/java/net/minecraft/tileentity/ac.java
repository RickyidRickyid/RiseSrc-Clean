package net.minecraft.tileentity;

import net.minecraft.init.Blocks;
import net.minecraft.world.World;

class ac extends b {
   ac(ab var1) {
      this.dwC = var1;
   }

   @Override
   public void eQ(int var1) {
      this.dwC.bes.c(this.dwC.bcD, Blocks.cPu, var1, 0);
   }

   @Override
   public World XV() {
      return this.dwC.bes;
   }

   @Override
   public net.minecraft.util.b XW() {
      return this.dwC.bcD;
   }

   @Override
   public void a(c var1) {
      super.a(var1);
      if (this.XV() != null) {
         this.XV().P(this.dwC.bcD);
      }
   }
}
