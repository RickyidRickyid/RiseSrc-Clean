package net.minecraft.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockRail extends BlockRailBase {
   public static final PropertyEnum<BlockRailBase$EnumRailDirection> bcm = PropertyEnum.c("shape", BlockRailBase$EnumRailDirection.class);

   protected BlockRail() {
      super(false);
      this.h(this.aWe.AE().a(bcm, BlockRailBase$EnumRailDirection.bco));
   }

   @Override
   protected void b(World var1, b var2, IBlockState var3, Block var4) {
      if (var4.yi() && new BlockRailBase$Rail(this, var1, var2, var3).zF() == 3) {
         this.b(var1, var2, var3, false);
      }
   }

   @Override
   public IProperty<BlockRailBase$EnumRailDirection> zB() {
      return bcm;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bcm, BlockRailBase$EnumRailDirection.bg(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bcm).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bcm);
   }
}
