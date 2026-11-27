package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

class BlockPumpkin$1 implements Predicate<IBlockState> {
   public boolean o(IBlockState var1) {
      return var1 != null && (var1.dg() == Blocks.cQm || var1.dg() == Blocks.cQr);
   }
}
