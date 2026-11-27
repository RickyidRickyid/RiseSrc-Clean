package net.minecraft.block;

import com.google.common.base.Predicate;

class BlockRailDetector$1 implements Predicate<BlockRailBase$EnumRailDirection> {
   public boolean b(BlockRailBase$EnumRailDirection var1) {
      return var1 != BlockRailBase$EnumRailDirection.bcx
         && var1 != BlockRailBase$EnumRailDirection.bcw
         && var1 != BlockRailBase$EnumRailDirection.bcu
         && var1 != BlockRailBase$EnumRailDirection.bcv;
   }
}
