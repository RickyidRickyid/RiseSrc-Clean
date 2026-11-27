package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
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

public abstract class BlockStoneSlab extends BlockSlab {
   public static final PropertyBool bfw = PropertyBool.cv("seamless");
   public static final PropertyEnum<BlockStoneSlab$EnumType> bfx = PropertyEnum.c("variant", BlockStoneSlab$EnumType.class);

   public BlockStoneSlab() {
      super(Material.bhQ);
      IBlockState var1 = this.aWe.AE();
      if (this.yX()) {
         var1 = var1.a(bfw, false);
      } else {
         var1 = var1.a(bem, BlockSlab$EnumBlockHalf.beo);
      }

      this.h(var1.a(bfx, BlockStoneSlab$EnumType.bfy));
      this.a(a.csV);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cPm);
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cPm);
   }

   @Override
   public String bm(int var1) {
      return super.yo() + "." + BlockStoneSlab$EnumType.bq(var1).yo();
   }

   @Override
   public IProperty<?> zQ() {
      return bfx;
   }

   @Override
   public Object F(ItemStack var1) {
      return BlockStoneSlab$EnumType.bq(var1.yP() & 7);
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      if (var1 != Item.I(Blocks.cPl)) {
         for (BlockStoneSlab$EnumType var7 : BlockStoneSlab$EnumType.values()) {
            if (var7 != BlockStoneSlab$EnumType.bfA) {
               var3.add(new ItemStack(var1, 1, var7.yP()));
            }
         }
      }
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz().a(bfx, BlockStoneSlab$EnumType.bq(var1 & 7));
      if (this.yX()) {
         var2 = var2.a(bfw, (var1 & 8) != 0);
      } else {
         var2 = var2.a(bem, (var1 & 8) == 0 ? BlockSlab$EnumBlockHalf.beo : BlockSlab$EnumBlockHalf.ben);
      }

      return var2;
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bfx).yP();
      if (this.yX()) {
         if (var1.b(bfw)) {
            var2 |= 8;
         }
      } else if (var1.b(bem) == BlockSlab$EnumBlockHalf.ben) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return this.yX() ? new BlockState(this, bfw, bfx) : new BlockState(this, bem, bfx);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bfx).yP();
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(bfx).Aa();
   }
}
