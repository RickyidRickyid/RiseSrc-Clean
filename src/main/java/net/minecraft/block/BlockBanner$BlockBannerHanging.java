package net.minecraft.block;

import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockBanner$BlockBannerHanging extends BlockBanner {
   public BlockBanner$BlockBannerHanging() {
      this.h(this.aWe.AE().a(aWt, ao.dzI));
   }

   @Override
   public void c(l var1, b var2) {
      ao var3 = var1.L(var2).b(aWt);
      float var4 = 0.0F;
      float var5 = 0.78125F;
      float var6 = 0.0F;
      float var7 = 1.0F;
      float var8 = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      switch (var3) {
         case dzI:
         default:
            this.a(0.0F, 0.0F, 0.875F, 1.0F, 0.78125F, 1.0F);
            break;
         case dzJ:
            this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.78125F, 0.125F);
            break;
         case dzK:
            this.a(0.875F, 0.0F, 0.0F, 1.0F, 0.78125F, 1.0F);
            break;
         case dzL:
            this.a(0.0F, 0.0F, 0.0F, 0.125F, 0.78125F, 1.0F);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      ao var5 = var3.b(aWt);
      if (!var1.L(var2.x(var5.ato())).dg().xO().Ai()) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }

      super.a(var1, var2, var3, var4);
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hy(var1);
      if (var2.atx() == ap.dzY) {
         var2 = ao.dzI;
      }

      return this.yz().a(aWt, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWt).PK();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWt);
   }
}
