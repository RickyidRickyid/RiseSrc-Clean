package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockQuartz$EnumType implements bg {
   bcc(0, "default", "default"),
   bcd(1, "chiseled", "chiseled"),
   bce(2, "lines_y", "lines"),
   bcf(3, "lines_x", "lines"),
   bcg(4, "lines_z", "lines");

   private static final BlockQuartz$EnumType[] bch = new BlockQuartz$EnumType[values().length];
   private final int bci;
   private final String bcj;
   private final String bck;

   private BlockQuartz$EnumType(int var3, String var4, String var5) {
      this.bci = var3;
      this.bcj = var4;
      this.bck = var5;
   }

   public int yP() {
      return this.bci;
   }

   @Override
   public String toString() {
      return this.bck;
   }

   public static BlockQuartz$EnumType bf(int var0) {
      if (var0 < 0 || var0 >= bch.length) {
         var0 = 0;
      }

      return bch[var0];
   }

   @Override
   public String getName() {
      return this.bcj;
   }

   static {
      for (BlockQuartz$EnumType var3 : values()) {
         bch[var3.yP()] = var3;
      }
   }
}
