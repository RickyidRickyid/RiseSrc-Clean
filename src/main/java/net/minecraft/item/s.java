package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockPlanks$EnumType;

class s implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockPlanks$EnumType.bd(var1.yP() + 4).yo();
   }
}
