package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.monster.ae;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockSilverfish extends Block {
   public static final PropertyEnum<BlockSilverfish$EnumType> bdU = PropertyEnum.c("variant", BlockSilverfish$EnumType.class);

   public BlockSilverfish() {
      super(Material.bin);
      this.h(this.aWe.AE().a(bdU, BlockSilverfish$EnumType.bdV));
      this.L(0.0F);
      this.a(a.csW);
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   public static boolean w(IBlockState var0) {
      Block var1 = var0.dg();
      return var0 == Blocks.cOt.yz().a(BlockStone.beU, BlockStone$EnumType.beV) || var1 == Blocks.cOw || var1 == Blocks.cQx;
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      switch ((BlockSilverfish$EnumType)var1.b(bdU)) {
         case bdW:
            return new ItemStack(Blocks.cOw);
         case bdX:
            return new ItemStack(Blocks.cQx);
         case bdY:
            return new ItemStack(Blocks.cQx, 1, BlockStoneBrick$EnumType.bfo.yP());
         case bdZ:
            return new ItemStack(Blocks.cQx, 1, BlockStoneBrick$EnumType.bfp.yP());
         case bea:
            return new ItemStack(Blocks.cQx, 1, BlockStoneBrick$EnumType.bfq.yP());
         default:
            return new ItemStack(Blocks.cOt);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM && var1.SU().gy("doTileDrops")) {
         ae var6 = new ae(var1);
         var6.b((double)var2.xf() + 0.5, (double)var2.xg(), (double)var2.xj() + 0.5, 0.0F, 0.0F);
         var1.H(var6);
         var6.VM();
      }
   }

   @Override
   public int f(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      return var3.dg().c(var3);
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockSilverfish$EnumType var7 : BlockSilverfish$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdU, BlockSilverfish$EnumType.bl(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bdU).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdU);
   }
}
