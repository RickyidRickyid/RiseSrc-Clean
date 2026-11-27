package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public abstract class BlockSlab extends Block {
   public static final PropertyEnum<BlockSlab$EnumBlockHalf> bem = PropertyEnum.c("half", BlockSlab$EnumBlockHalf.class);

   public BlockSlab(Material var1) {
      super(var1);
      if (this.yX()) {
         this.aVJ = true;
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }

      this.aN(255);
   }

   @Override
   protected boolean yk() {
      return false;
   }

   @Override
   public void c(l var1, b var2) {
      if (this.yX()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         IBlockState var3 = var1.L(var2);
         if (var3.dg() == this) {
            if (var3.b(bem) == BlockSlab$EnumBlockHalf.ben) {
               this.a(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
            }
         }
      }
   }

   @Override
   public void yj() {
      if (this.yX()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.c(var1, var2);
      super.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public boolean xX() {
      return this.yX();
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = super.a(var1, var2, var3, var4, var5, var6, var7, var8).a(bem, BlockSlab$EnumBlockHalf.beo);
      return this.yX() ? var9 : (var3 == ao.dzG || var3 != ao.dzH && !((double)var5 <= 0.5) ? var9.a(bem, BlockSlab$EnumBlockHalf.ben) : var9);
   }

   @Override
   public int a(Random var1) {
      return this.yX() ? 2 : 1;
   }

   @Override
   public boolean xS() {
      return this.yX();
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      if (this.yX()) {
         return super.a(var1, var2, var3);
      } else if (var3 != ao.dzH && var3 != ao.dzG && !super.a(var1, var2, var3)) {
         return false;
      } else {
         b var4 = var2.x(var3.ato());
         IBlockState var5 = var1.L(var2);
         IBlockState var6 = var1.L(var4);
         boolean var7 = t(var5.dg()) && var5.b(bem) == BlockSlab$EnumBlockHalf.ben;
         boolean var8 = t(var6.dg()) && var6.b(bem) == BlockSlab$EnumBlockHalf.ben;
         return var8
            ? var3 == ao.dzG || var3 == ao.dzH && super.a(var1, var2, var3) || !t(var5.dg()) || !var7
            : var3 == ao.dzH || var3 == ao.dzG && super.a(var1, var2, var3) || !t(var5.dg()) || var7;
      }
   }

   protected static boolean t(Block var0) {
      return var0 == Blocks.cPm || var0 == Blocks.cRe || var0 == Blocks.cSh;
   }

   public abstract String bm(int var1);

   @Override
   public int f(World var1, b var2) {
      return super.f(var1, var2) & 7;
   }

   public abstract boolean yX();

   public abstract IProperty<?> zQ();

   public abstract Object F(ItemStack var1);
}
