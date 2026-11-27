package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.v;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockEndPortal extends BlockContainer {
   protected BlockEndPortal(Material var1) {
      super(var1);
      this.J(1.0F);
   }

   @Override
   public d a(World var1, int var2) {
      return new v();
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.0625F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var3 == ao.dzG && super.a(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (var4.cva == null && var4.cuY == null && !var1.dGM) {
         var4.ez(1);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      double var5 = (double)((float)var2.xf() + var4.nextFloat());
      double var7 = (double)((float)var2.xg() + 0.8F);
      double var9 = (double)((float)var2.xj() + var4.nextFloat());
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      var1.a(as.dAx, var5, var7, var9, 0.0, 0.0, 0.0);
   }

   @Override
   public Item e(World var1, b var2) {
      return null;
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bhD;
   }
}
