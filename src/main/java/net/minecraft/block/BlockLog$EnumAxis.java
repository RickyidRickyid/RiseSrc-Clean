package net.minecraft.block;

import net.minecraft.util.ap;
import net.minecraft.util.bg;

public enum BlockLog$EnumAxis implements bg {
   baw("x"),
   bax("y"),
   bay("z"),
   baz("none");

   private final String baA;

   private BlockLog$EnumAxis(String var3) {
      this.baA = var3;
   }

   @Override
   public String toString() {
      return this.baA;
   }

   public static BlockLog$EnumAxis a(ap var0) {
      switch (var0) {
         case dzX:
            return baw;
         case dzY:
            return bax;
         case dzZ:
            return bay;
         default:
            return baz;
      }
   }

   @Override
   public String getName() {
      return this.baA;
   }
}
