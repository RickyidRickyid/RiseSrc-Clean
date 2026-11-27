package net.minecraft.creativetab;

import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

class f extends a {
   f(int var1, String var2) {
      super(var1, var2);
   }

   @Override
   public Item cE() {
      return Item.I(Blocks.cRX);
   }

   @Override
   public int TD() {
      return BlockDoublePlant$EnumPlantType.aXK.yV();
   }
}
