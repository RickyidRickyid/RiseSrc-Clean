package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockSand extends BlockFalling {
   public static final PropertyEnum<BlockSand$EnumType> bdz = PropertyEnum.c("variant", BlockSand$EnumType.class);

   public BlockSand() {
      this.h(this.aWe.AE().a(bdz, BlockSand$EnumType.bdA));
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bdz).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockSand$EnumType var7 : BlockSand$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bdz).lQ();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdz, BlockSand$EnumType.bj(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bdz).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdz);
   }
}
