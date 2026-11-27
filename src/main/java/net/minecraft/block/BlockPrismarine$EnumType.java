package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockPrismarine$EnumType implements bg {
   bbN(0, "prismarine", "rough"),
   bbO(1, "prismarine_bricks", "bricks"),
   bbP(2, "dark_prismarine", "dark");

   private static final BlockPrismarine$EnumType[] bbQ = new BlockPrismarine$EnumType[values().length];
   private final int bbR;
   private final String bbS;
   private final String bbT;

   private BlockPrismarine$EnumType(int var3, String var4, String var5) {
      this.bbR = var3;
      this.bbS = var4;
      this.bbT = var5;
   }

   public int yP() {
      return this.bbR;
   }

   @Override
   public String toString() {
      return this.bbS;
   }

   public static BlockPrismarine$EnumType be(int var0) {
      if (var0 < 0 || var0 >= bbQ.length) {
         var0 = 0;
      }

      return bbQ[var0];
   }

   @Override
   public String getName() {
      return this.bbS;
   }

   public String yo() {
      return this.bbT;
   }

   static {
      for (BlockPrismarine$EnumType var3 : values()) {
         bbQ[var3.yP()] = var3;
      }
   }
}
