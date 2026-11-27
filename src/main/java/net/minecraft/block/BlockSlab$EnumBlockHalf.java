package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockSlab$EnumBlockHalf implements bg {
   ben("top"),
   beo("bottom");

   private final String bep;

   private BlockSlab$EnumBlockHalf(String var3) {
      this.bep = var3;
   }

   @Override
   public String toString() {
      return this.bep;
   }

   @Override
   public String getName() {
      return this.bep;
   }
}
