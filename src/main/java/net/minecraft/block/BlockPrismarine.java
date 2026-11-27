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
import net.minecraft.util.cr;

public class BlockPrismarine extends Block {
   public static final PropertyEnum<BlockPrismarine$EnumType> bbJ = PropertyEnum.c("variant", BlockPrismarine$EnumType.class);
   public static final int bbK = BlockPrismarine$EnumType.bbN.yP();
   public static final int bbL = BlockPrismarine$EnumType.bbO.yP();
   public static final int bbM = BlockPrismarine$EnumType.bbP.yP();

   public BlockPrismarine() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(bbJ, BlockPrismarine$EnumType.bbN));
      this.a(a.csV);
   }

   @Override
   public String yn() {
      return cr.go(this.yo() + "." + BlockPrismarine$EnumType.bbN.yo() + ".name");
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bbJ) == BlockPrismarine$EnumType.bbN ? MapColor.bhx : MapColor.bhF;
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bbJ).yP();
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bbJ).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bbJ);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bbJ, BlockPrismarine$EnumType.be(var1));
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, bbK));
      var3.add(new ItemStack(var1, 1, bbL));
      var3.add(new ItemStack(var1, 1, bbM));
   }
}
