package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.aj;

class BlockSkull$1 implements Predicate<BlockWorldState> {
   public boolean a(BlockWorldState var1) {
      return var1.zG() != null && var1.zG().dg() == Blocks.cRw && var1.AM() instanceof aj && ((aj)var1.AM()).arF() == 1;
   }
}
