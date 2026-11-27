package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockNewLog extends BlockLog {
   public static final PropertyEnum<BlockPlanks$EnumType> baF = PropertyEnum.a("variant", BlockPlanks$EnumType.class, new BlockNewLog$1());

   public BlockNewLog() {
      this.h(this.aWe.AE().a(baF, BlockPlanks$EnumType.bbl).a(bau, BlockLog$EnumAxis.bax));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public MapColor b(IBlockState var1) {
      BlockPlanks$EnumType var2 = var1.b(baF);
      switch (BlockNewLog$2.baH[var1.b(bau).ordinal()]) {
         case 1:
         case 2:
         case 3:
         default:
            switch (BlockNewLog$2.baG[var2.ordinal()]) {
               case 1:
               default:
                  return MapColor.bhl;
               case 2:
                  return BlockPlanks$EnumType.bbm.zn();
            }
         case 4:
            return var2.zn();
      }
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbl.yP() - 4));
      var3.add(new ItemStack(var1, 1, BlockPlanks$EnumType.bbm.yP() - 4));
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz().a(baF, BlockPlanks$EnumType.bd((var1 & 3) + 4));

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
      var2 |= var1.b(baF).yP() - 4;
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
      return new BlockState(this, baF, bau);
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Item.I(this), 1, var1.b(baF).yP() - 4);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(baF).yP() - 4;
   }
}
