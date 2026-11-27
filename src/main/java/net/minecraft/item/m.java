package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockRedSandstone$EnumType;

class m implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockRedSandstone$EnumType.bh(var1.yP()).yo();
   }
}
