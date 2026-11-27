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
import net.minecraft.item.b;

public class BlockColored extends Block {
   public static final PropertyEnum<b> aWU = PropertyEnum.c("color", b.class);

   public BlockColored(Material var1) {
      super(var1);
      this.h(this.aWe.AE().a(aWU, b.cXS));
      this.a(a.csV);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(aWU).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (b var7 : b.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(aWU).lQ();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWU, b.fS(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWU).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWU);
   }
}
