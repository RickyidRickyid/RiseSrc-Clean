package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockTallGrass$EnumType implements bg {
   bfW(0, "dead_bush"),
   bfX(1, "tall_grass"),
   bfY(2, "fern");

   private static final BlockTallGrass$EnumType[] bfZ = new BlockTallGrass$EnumType[values().length];
   private final int bga;
   private final String bgb;

   private BlockTallGrass$EnumType(int var3, String var4) {
      this.bga = var3;
      this.bgb = var4;
   }

   public int yV() {
      return this.bga;
   }

   @Override
   public String toString() {
      return this.bgb;
   }

   public static BlockTallGrass$EnumType bs(int var0) {
      if (var0 < 0 || var0 >= bfZ.length) {
         var0 = 0;
      }

      return bfZ[var0];
   }

   @Override
   public String getName() {
      return this.bgb;
   }

   static {
      for (BlockTallGrass$EnumType var3 : values()) {
         bfZ[var3.yV()] = var3;
      }
   }
}
