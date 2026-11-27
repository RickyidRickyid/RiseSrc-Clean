package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockSilverfish$EnumType;

class h implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockSilverfish$EnumType.bl(var1.yP()).yo();
   }
}
