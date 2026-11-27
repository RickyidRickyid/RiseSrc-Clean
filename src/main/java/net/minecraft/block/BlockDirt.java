package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockDirt extends Block {
   public static final PropertyEnum<BlockDirt$DirtType> aXa = PropertyEnum.c("variant", BlockDirt$DirtType.class);
   public static final PropertyBool aXb = PropertyBool.cv("snowy");

   protected BlockDirt() {
      super(Material.bhO);
      this.h(this.aWe.AE().a(aXa, BlockDirt$DirtType.aXc).a(aXb, false));
      this.a(a.csV);
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(aXa).yQ();
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      if (var1.b(aXa) == BlockDirt$DirtType.aXe) {
         Block var4 = var2.L(var3.arJ()).dg();
         var1 = var1.a(aXb, var4 == Blocks.cQb || var4 == Blocks.cPZ);
      }

      return var1;
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(this, 1, BlockDirt$DirtType.aXc.yP()));
      var3.add(new ItemStack(this, 1, BlockDirt$DirtType.aXd.yP()));
      var3.add(new ItemStack(this, 1, BlockDirt$DirtType.aXe.yP()));
   }

   @Override
   public int f(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      return var3.dg() != this ? 0 : var3.b(aXa).yP();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aXa, BlockDirt$DirtType.aP(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aXa).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXa, aXb);
   }

   @Override
   public int d(IBlockState var1) {
      BlockDirt$DirtType var2 = var1.b(aXa);
      if (var2 == BlockDirt$DirtType.aXe) {
         var2 = BlockDirt$DirtType.aXc;
      }

      return var2.yP();
   }
}
