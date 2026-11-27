package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockStairs$EnumHalf implements bg {
   beF("top"),
   beG("bottom");

   private final String beH;

   private BlockStairs$EnumHalf(String var3) {
      this.beH = var3;
   }

   @Override
   public String toString() {
      return this.beH;
   }

   @Override
   public String getName() {
      return this.beH;
   }
}
