package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockDoor$EnumHingePosition implements bg {
   aXw,
   aXx;

   @Override
   public String toString() {
      return this.getName();
   }

   @Override
   public String getName() {
      return this == aXw ? "left" : "right";
   }
}
