package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockPistonExtension$EnumPistonType implements bg {
   bba("normal"),
   bbb("sticky");

   private final String bbc;

   private BlockPistonExtension$EnumPistonType(String var3) {
      this.bbc = var3;
   }

   @Override
   public String toString() {
      return this.bbc;
   }

   @Override
   public String getName() {
      return this.bbc;
   }
}
