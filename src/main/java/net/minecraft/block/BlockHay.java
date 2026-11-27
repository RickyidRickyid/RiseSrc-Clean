package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockHay extends BlockRotatedPillar {
   public BlockHay() {
      super(Material.bhN, MapColor.bhs);
      this.h(this.aWe.AE().a(bdy, ap.dzY));
      this.a(a.csV);
   }

   @Override
   public IBlockState aM(int var1) {
      ap var2 = ap.dzY;
      int var3 = var1 & 12;
      if (var3 == 4) {
         var2 = ap.dzX;
      } else if (var3 == 8) {
         var2 = ap.dzZ;
      }

      return this.yz().a(bdy, var2);
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;
      ap var3 = var1.b(bdy);
      if (var3 == ap.dzX) {
         var2 |= 4;
      } else if (var3 == ap.dzZ) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdy);
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Item.I(this), 1, 0);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return super.a(var1, var2, var3, var4, var5, var6, var7, var8).a(bdy, var3.atx());
   }
}
