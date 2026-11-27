package net.minecraft.block;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockLilyPad extends BlockBush {
   protected BlockLilyPad() {
      float var1 = 0.5F;
      float var2 = 0.015625F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.015625F, 1.0F);
      this.a(a.csW);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      if (var6 == null || !(var6 instanceof net.minecraft.entity.item.b)) {
         super.a(var1, var2, var3, var4, var5, var6);
      }
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47
         ? new AxisAlignedBB(
            (double)var2.xf() + this.aVT,
            (double)var2.xg() + this.aVU,
            (double)var2.xj() + this.aVV,
            (double)var2.xf() + this.aVW,
            (double)var2.xg() + this.aVX,
            (double)var2.xj() + this.aVY
         )
         : new AxisAlignedBB(
            (double)var2.xf() + 0.0625,
            (double)var2.xg(),
            (double)var2.xj() + 0.0625,
            (double)var2.xf() + 0.9375,
            (double)var2.xg() + 0.09375,
            (double)var2.xj() + 0.9375
         );
   }

   @Override
   public int yh() {
      return 7455580;
   }

   @Override
   public int e(IBlockState var1) {
      return 7455580;
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return 2129968;
   }

   @Override
   protected boolean l(Block var1) {
      return var1 == Blocks.cOB;
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      if (var2.xg() >= 0 && var2.xg() < 256) {
         IBlockState var4 = var1.L(var2.arK());
         return var4.dg().xO() == Material.bhT && var4.b(BlockLiquid.bat) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int c(IBlockState var1) {
      return 0;
   }
}
