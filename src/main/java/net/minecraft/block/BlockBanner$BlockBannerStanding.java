package net.minecraft.block;

import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockBanner$BlockBannerStanding extends BlockBanner {
   public BlockBanner$BlockBannerStanding() {
      this.h(this.aWe.AE().a(aWu, 0));
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.L(var2.arK()).dg().xO().Ai()) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }

      super.a(var1, var2, var3, var4);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWu, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWu);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWu);
   }
}
