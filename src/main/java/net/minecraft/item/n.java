package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockDirt$DirtType;

class n implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockDirt$DirtType.aP(var1.yP()).yo();
   }
}
