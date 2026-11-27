package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;

class g implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return BlockFlower$EnumFlowerType.a(BlockFlower$EnumFlowerColor.aYw, var1.yP()).yo();
   }
}
