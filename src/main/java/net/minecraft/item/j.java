package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockWall$EnumType;

class j implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockWall$EnumType.bt(var1.yP()).yo();
   }
}
