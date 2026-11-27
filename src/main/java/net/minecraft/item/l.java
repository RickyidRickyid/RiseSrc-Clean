package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockPrismarine$EnumType;

class l implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockPrismarine$EnumType.be(var1.yP()).yo();
   }
}
