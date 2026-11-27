package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockStone$EnumType;

class e implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockStone$EnumType.bo(var1.yP()).yo();
   }
}
