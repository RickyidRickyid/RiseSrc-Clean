package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.cr;

public class BlockStone extends Block {
   public static final PropertyEnum<BlockStone$EnumType> beU = PropertyEnum.c("variant", BlockStone$EnumType.class);

   public BlockStone() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(beU, BlockStone$EnumType.beV));
      this.a(a.csV);
   }

   @Override
   public String yn() {
      return cr.go(this.yo() + "." + BlockStone$EnumType.beV.yo() + ".name");
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(beU).zX();
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return var1.b(beU) == BlockStone$EnumType.beV ? Item.I(Blocks.cOw) : Item.I(Blocks.cOt);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(beU).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockStone$EnumType var7 : BlockStone$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(beU, BlockStone$EnumType.bo(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(beU).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, beU);
   }
}
