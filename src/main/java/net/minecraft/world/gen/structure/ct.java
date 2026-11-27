package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.init.Blocks;

class ct extends aa {
   ct() {
   }

   @Override
   public void a(Random var1, int var2, int var3, int var4, boolean var5) {
      if (var5) {
         float var6 = var1.nextFloat();
         if (var6 < 0.2F) {
            this.dUc = Blocks.cQx.aM(BlockStoneBrick.bfl);
         } else if (var6 < 0.5F) {
            this.dUc = Blocks.cQx.aM(BlockStoneBrick.bfk);
         } else if (var6 < 0.55F) {
            this.dUc = Blocks.cQw.aM(BlockSilverfish$EnumType.bdX.yP());
         } else {
            this.dUc = Blocks.cQx.yz();
         }
      } else {
         this.dUc = Blocks.cOs.yz();
      }
   }
}
