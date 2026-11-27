package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockHugeMushroom$EnumType implements bg {
   aZA(1, "north_west"),
   aZB(2, "north"),
   aZC(3, "north_east"),
   aZD(4, "west"),
   aZE(5, "center"),
   aZF(6, "east"),
   aZG(7, "south_west"),
   aZH(8, "south"),
   aZI(9, "south_east"),
   aZJ(10, "stem"),
   aZK(0, "all_inside"),
   aZL(14, "all_outside"),
   aZM(15, "all_stem");

   private static final BlockHugeMushroom$EnumType[] aZN = new BlockHugeMushroom$EnumType[16];
   private final int aZO;
   private final String aZP;

   private BlockHugeMushroom$EnumType(int var3, String var4) {
      this.aZO = var3;
      this.aZP = var4;
   }

   public int yP() {
      return this.aZO;
   }

   @Override
   public String toString() {
      return this.aZP;
   }

   public static BlockHugeMushroom$EnumType aY(int var0) {
      if (var0 < 0 || var0 >= aZN.length) {
         var0 = 0;
      }

      BlockHugeMushroom$EnumType var1 = aZN[var0];
      return var1 == null ? aZN[0] : var1;
   }

   @Override
   public String getName() {
      return this.aZP;
   }

   static {
      for (BlockHugeMushroom$EnumType var3 : values()) {
         aZN[var3.yP()] = var3;
      }
   }
}
