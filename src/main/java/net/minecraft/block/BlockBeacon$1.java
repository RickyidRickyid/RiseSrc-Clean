package net.minecraft.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.ai;
import net.minecraft.world.chunk.a;

class BlockBeacon$1 implements Runnable {
   BlockBeacon$1(World var1, b var2) {
      this.aWw = var1;
      this.aWx = var2;
   }

   @Override
   public void run() {
      a var1 = this.aWw.aK(this.aWx);

      for (int var2 = this.aWx.xg() - 1; var2 >= 0; var2--) {
         b var3 = new b(this.aWx.xf(), var2, this.aWx.xj());
         if (!var1.aM(var3)) {
            break;
         }

         IBlockState var4 = this.aWw.L(var3);
         if (var4.dg() == Blocks.cRq) {
            ((ai)this.aWw).f(new BlockBeacon$1$1(this, var3));
         }
      }
   }
}
