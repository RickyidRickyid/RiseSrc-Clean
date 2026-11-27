package net.minecraft.block.state.pattern;

import com.google.common.base.Objects;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.util.ao;
import net.minecraft.util.b;

public class BlockPattern$PatternHelper {
   private final b bjn;
   private final ao bjo;
   private final ao bjp;
   private final LoadingCache<b, BlockWorldState> bjq;
   private final int bjr;
   private final int bjs;
   private final int bjt;

   public BlockPattern$PatternHelper(b var1, ao var2, ao var3, LoadingCache<b, BlockWorldState> var4, int var5, int var6, int var7) {
      this.bjn = var1;
      this.bjo = var2;
      this.bjp = var3;
      this.bjq = var4;
      this.bjr = var5;
      this.bjs = var6;
      this.bjt = var7;
   }

   public b AQ() {
      return this.bjn;
   }

   public ao AR() {
      return this.bjo;
   }

   public ao AS() {
      return this.bjp;
   }

   public int AT() {
      return this.bjr;
   }

   public int AU() {
      return this.bjs;
   }

   public BlockWorldState n(int var1, int var2, int var3) {
      return (BlockWorldState)this.bjq.getUnchecked(BlockPattern.a(this.bjn, this.AR(), this.AS(), var1, var2, var3));
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("up", this.bjp).add("forwards", this.bjo).add("frontTopLeft", this.bjn).toString();
   }
}
