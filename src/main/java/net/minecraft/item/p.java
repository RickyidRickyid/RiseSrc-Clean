package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockPlanks$EnumType;

class p implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockPlanks$EnumType.bd(var1.yP()).yo();
   }
}
