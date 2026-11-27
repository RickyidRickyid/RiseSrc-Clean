package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockStoneBrick extends Block {
   public static final PropertyEnum<BlockStoneBrick$EnumType> bfi = PropertyEnum.c("variant", BlockStoneBrick$EnumType.class);
   public static final int bfj = BlockStoneBrick$EnumType.bfn.yP();
   public static final int bfk = BlockStoneBrick$EnumType.bfo.yP();
   public static final int bfl = BlockStoneBrick$EnumType.bfp.yP();
   public static final int bfm = BlockStoneBrick$EnumType.bfq.yP();

   public BlockStoneBrick() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(bfi, BlockStoneBrick$EnumType.bfn));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bfi).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockStoneBrick$EnumType var7 : BlockStoneBrick$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bfi, BlockStoneBrick$EnumType.bp(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bfi).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bfi);
   }
}
