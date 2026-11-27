package net.minecraft.block;

import com.google.common.base.Predicate;

class BlockNewLeaf$1 implements Predicate<BlockPlanks$EnumType> {
   public boolean a(BlockPlanks$EnumType var1) {
      return var1.yP() >= 4;
   }
}
