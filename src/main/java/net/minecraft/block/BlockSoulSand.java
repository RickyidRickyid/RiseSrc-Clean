package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockSoulSand extends Block {
   public BlockSoulSand() {
      super(Material.bib, MapColor.bhA);
      this.a(a.csV);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      float var4 = 0.125F;
      return new AxisAlignedBB(
         (double)var2.xf(), (double)var2.xg(), (double)var2.xj(), (double)(var2.xf() + 1), (double)((float)(var2.xg() + 1) - 0.125F), (double)(var2.xj() + 1)
      );
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      var4.uf *= 0.4;
      var4.uh *= 0.4;
   }
}
