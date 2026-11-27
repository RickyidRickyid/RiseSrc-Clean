package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockDoublePlant$EnumBlockHalf implements bg {
   aXC,
   aXD;

   @Override
   public String toString() {
      return this.getName();
   }

   @Override
   public String getName() {
      return this == aXC ? "upper" : "lower";
   }
}
