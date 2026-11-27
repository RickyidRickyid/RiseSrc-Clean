package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockOldLog extends BlockLog {
   public static final PropertyEnum<BlockPlanks$EnumType> baK = PropertyEnum.a("variant", BlockPlanks$EnumType.class, new BlockOldLog$1());

   public BlockOldLog() {
      this.h(this.aWe.AE().a(baK, BlockPlanks$EnumType.bbh).a(bau, BlockLog$EnumAxis.bax));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public MapColor b(IBlockState var1) {
      BlockPlanks$EnumType var2 = var1.b(baK);
      switch (BlockOldLog$2.baM[var1.b(bau).ordinal()]) {
         case 1:
         case 2:
         case 3:
         default:
            switch (BlockOldLog$2.baL[var2.ordinal()]) {
               case 1:
               default:
                  return BlockPlanks$EnumType.bbi.zn();
               case 2:
                  return BlockPlanks$EnumType.bbm.zn();
               case 3:
                  return MapColor.bho;
               case 4:
                  return BlockPlanks$EnumType.bbi.zn();
            }
         case 4:
            return var2.zn();
      }
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbh.yP()));
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbi.yP()));
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbj.yP()));
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbk.yP()));
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz().a(baK, BlockPlanks$EnumType.bd((var1 & 3) % 4));

      return switch (var1 & 12) {
         case 0 -> var2.a(bau, BlockLog$EnumAxis.bax);
         case 4 -> var2.a(bau, BlockLog$EnumAxis.baw);
         case 8 -> var2.a(bau, BlockLog$EnumAxis.bay);
         default -> var2.a(bau, BlockLog$EnumAxis.baz);
      };
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(baK).yP();
      switch ((BlockLog$EnumAxis)var1.b(bau)) {
         case baw:
            var2 |= 4;
            break;
         case bay:
            var2 |= 8;
            break;
         case baz:
            var2 |= 12;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baK, bau);
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Item.I(this), 1, var1.b(baK).yP());
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(baK).yP();
   }
}
