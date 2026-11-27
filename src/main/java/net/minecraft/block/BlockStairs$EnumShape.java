package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockStairs$EnumShape implements bg {
   beJ("straight"),
   beK("inner_left"),
   beL("inner_right"),
   beM("outer_left"),
   beN("outer_right");

   private final String beO;

   private BlockStairs$EnumShape(String var3) {
      this.beO = var3;
   }

   @Override
   public String toString() {
      return this.beO;
   }

   @Override
   public String getName() {
      return this.beO;
   }
}
