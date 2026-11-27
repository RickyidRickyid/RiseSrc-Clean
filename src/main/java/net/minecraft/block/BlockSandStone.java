package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockSandStone extends Block {
   public static final PropertyEnum<BlockSandStone$EnumType> bdI = PropertyEnum.c("type", BlockSandStone$EnumType.class);

   public BlockSandStone() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(bdI, BlockSandStone$EnumType.bdJ));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bdI).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockSandStone$EnumType var7 : BlockSandStone$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bhc;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdI, BlockSandStone$EnumType.bk(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bdI).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdI);
   }
}
