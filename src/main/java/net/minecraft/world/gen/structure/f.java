package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.init.Blocks;

class f extends aa {
   f() {
   }

   @Override
   public void a(Random var1, int var2, int var3, int var4, boolean var5) {
      if (var1.nextFloat() < 0.4F) {
         this.dUc = Blocks.cOw.yz();
      } else {
         this.dUc = Blocks.cPq.yz();
      }
   }
}
