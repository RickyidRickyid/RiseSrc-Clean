package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockSandStone$EnumType;

class u implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockSandStone$EnumType.bk(var1.yP()).yo();
   }
}
