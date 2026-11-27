package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;

class k implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockDoublePlant$EnumPlantType.aW(var1.yP()).yo();
   }
}
