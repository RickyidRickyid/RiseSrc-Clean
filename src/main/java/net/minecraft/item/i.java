package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockStoneBrick$EnumType;

class i implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockStoneBrick$EnumType.bp(var1.yP()).yo();
   }
}
