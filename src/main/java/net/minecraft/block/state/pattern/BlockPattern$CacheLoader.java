package net.minecraft.block.state.pattern;

import com.google.common.cache.CacheLoader;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.util.b;
import net.minecraft.world.World;

class BlockPattern$CacheLoader extends CacheLoader<b, BlockWorldState> {
   private final World bjl;
   private final boolean bjm;

   public BlockPattern$CacheLoader(World var1, boolean var2) {
      this.bjl = var1;
      this.bjm = var2;
   }

   public BlockWorldState F(b var1) {
      return new BlockWorldState(this.bjl, var1, this.bjm);
   }
}
