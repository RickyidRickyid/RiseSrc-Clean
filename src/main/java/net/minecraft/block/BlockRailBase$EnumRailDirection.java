package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockRailBase$EnumRailDirection implements bg {
   bco(0, "north_south"),
   bcp(1, "east_west"),
   bcq(2, "ascending_east"),
   bcr(3, "ascending_west"),
   bcs(4, "ascending_north"),
   bct(5, "ascending_south"),
   bcu(6, "south_east"),
   bcv(7, "south_west"),
   bcw(8, "north_west"),
   bcx(9, "north_east");

   private static final BlockRailBase$EnumRailDirection[] bcy = new BlockRailBase$EnumRailDirection[values().length];
   private final int bcz;
   private final String bcA;

   private BlockRailBase$EnumRailDirection(int var3, String var4) {
      this.bcz = var3;
      this.bcA = var4;
   }

   public int yP() {
      return this.bcz;
   }

   @Override
   public String toString() {
      return this.bcA;
   }

   public boolean zC() {
      return this == bcs || this == bcq || this == bct || this == bcr;
   }

   public static BlockRailBase$EnumRailDirection bg(int var0) {
      if (var0 < 0 || var0 >= bcy.length) {
         var0 = 0;
      }

      return bcy[var0];
   }

   @Override
   public String getName() {
      return this.bcA;
   }

   static {
      for (BlockRailBase$EnumRailDirection var3 : values()) {
         bcy[var3.yP()] = var3;
      }
   }
}
