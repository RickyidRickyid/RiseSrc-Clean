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

public class BlockPlanks extends Block {
   public static final PropertyEnum<BlockPlanks$EnumType> bbg = PropertyEnum.c("variant", BlockPlanks$EnumType.class);

   public BlockPlanks() {
      super(Material.bhP);
      this.h(this.aWe.AE().a(bbg, BlockPlanks$EnumType.bbh));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bbg).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockPlanks$EnumType var7 : BlockPlanks$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bbg, BlockPlanks$EnumType.bd(var1));
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bbg).zn();
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bbg).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbg);
   }
}
