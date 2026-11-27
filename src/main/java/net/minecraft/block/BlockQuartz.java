package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockQuartz extends Block {
   public static final PropertyEnum<BlockQuartz$EnumType> bca = PropertyEnum.c("variant", BlockQuartz$EnumType.class);

   public BlockQuartz() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(bca, BlockQuartz$EnumType.bcc));
      this.a(a.csV);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      if (var7 == BlockQuartz$EnumType.bce.yP()) {
         switch (var3.atx()) {
            case dzZ:
               return this.yz().a(bca, BlockQuartz$EnumType.bcg);
            case dzX:
               return this.yz().a(bca, BlockQuartz$EnumType.bcf);
            case dzY:
            default:
               return this.yz().a(bca, BlockQuartz$EnumType.bce);
         }
      } else {
         return var7 == BlockQuartz$EnumType.bcd.yP() ? this.yz().a(bca, BlockQuartz$EnumType.bcd) : this.yz().a(bca, BlockQuartz$EnumType.bcc);
      }
   }

   @Override
   public int d(IBlockState var1) {
      BlockQuartz$EnumType var2 = var1.b(bca);
      return var2 != BlockQuartz$EnumType.bcf && var2 != BlockQuartz$EnumType.bcg ? var2.yP() : BlockQuartz$EnumType.bce.yP();
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      BlockQuartz$EnumType var2 = var1.b(bca);
      return var2 != BlockQuartz$EnumType.bcf && var2 != BlockQuartz$EnumType.bcg
         ? super.f(var1)
         : new ItemStack(Item.I(this), 1, BlockQuartz$EnumType.bce.yP());
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, BlockQuartz$EnumType.bcc.yP()));
      var3.add(new ItemStack(var1, 1, BlockQuartz$EnumType.bcd.yP()));
      var3.add(new ItemStack(var1, 1, BlockQuartz$EnumType.bce.yP()));
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bho;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bca, BlockQuartz$EnumType.bf(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bca).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bca);
   }
}
