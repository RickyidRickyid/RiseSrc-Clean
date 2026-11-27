package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockRedSandstone extends Block {
   public static final PropertyEnum<BlockRedSandstone$EnumType> bcO = PropertyEnum.c("type", BlockRedSandstone$EnumType.class);

   public BlockRedSandstone() {
      super(Material.bhQ, BlockSand$EnumType.bdB.lQ());
      this.h(this.aWe.AE().a(bcO, BlockRedSandstone$EnumType.bcP));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bcO).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockRedSandstone$EnumType var7 : BlockRedSandstone$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bcO, BlockRedSandstone$EnumType.bh(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bcO).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bcO);
   }
}
