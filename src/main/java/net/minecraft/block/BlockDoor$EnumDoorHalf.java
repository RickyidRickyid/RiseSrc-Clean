package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockDoor$EnumDoorHalf implements bg {
   aXt,
   aXu;

   @Override
   public String toString() {
      return this.getName();
   }

   @Override
   public String getName() {
      return this == aXt ? "upper" : "lower";
   }
}
