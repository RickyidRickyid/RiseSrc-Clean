package net.minecraft.item;

import com.google.common.base.Function;

class t implements Function<ItemStack, String> {
   public String ax(ItemStack var1) {
      return (var1.yP() & 1) == 1 ? "wet" : "dry";
   }
}
