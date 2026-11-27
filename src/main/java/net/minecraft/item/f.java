package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;

class f implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockFlower$EnumFlowerType.a(BlockFlower$EnumFlowerColor.aYv, var1.yP()).yo();
   }
}
