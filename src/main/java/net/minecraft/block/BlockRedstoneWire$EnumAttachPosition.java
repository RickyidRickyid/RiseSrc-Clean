package net.minecraft.block;

import net.minecraft.util.bg;

enum BlockRedstoneWire$EnumAttachPosition implements bg {
   bds("up"),
   bdt("side"),
   bdu("none");

   private final String bdv;

   private BlockRedstoneWire$EnumAttachPosition(String var3) {
      this.bdv = var3;
   }

   @Override
   public String toString() {
      return this.getName();
   }

   @Override
   public String getName() {
      return this.bdv;
   }
}
