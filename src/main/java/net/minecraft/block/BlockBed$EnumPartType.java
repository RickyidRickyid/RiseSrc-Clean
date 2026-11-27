package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockBed$EnumPartType implements bg {
   aWC("head"),
   aWD("foot");

   private final String aWE;

   private BlockBed$EnumPartType(String var3) {
      this.aWE = var3;
   }

   @Override
   public String toString() {
      return this.aWE;
   }

   @Override
   public String getName() {
      return this.aWE;
   }
}
