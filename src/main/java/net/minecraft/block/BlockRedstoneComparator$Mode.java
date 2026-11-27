package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockRedstoneComparator$Mode implements bg {
   bda("compare"),
   bdb("subtract");

   private final String bdc;

   private BlockRedstoneComparator$Mode(String var3) {
      this.bdc = var3;
   }

   @Override
   public String toString() {
      return this.bdc;
   }

   @Override
   public String getName() {
      return this.bdc;
   }
}
