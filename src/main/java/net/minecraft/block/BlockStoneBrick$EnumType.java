package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockStoneBrick$EnumType implements bg {
   bfn(0, "stonebrick", "default"),
   bfo(1, "mossy_stonebrick", "mossy"),
   bfp(2, "cracked_stonebrick", "cracked"),
   bfq(3, "chiseled_stonebrick", "chiseled");

   private static final BlockStoneBrick$EnumType[] bfr = new BlockStoneBrick$EnumType[values().length];
   private final int bfs;
   private final String bft;
   private final String bfu;

   private BlockStoneBrick$EnumType(int var3, String var4, String var5) {
      this.bfs = var3;
      this.bft = var4;
      this.bfu = var5;
   }

   public int yP() {
      return this.bfs;
   }

   @Override
   public String toString() {
      return this.bft;
   }

   public static BlockStoneBrick$EnumType bp(int var0) {
      if (var0 < 0 || var0 >= bfr.length) {
         var0 = 0;
      }

      return bfr[var0];
   }

   @Override
   public String getName() {
      return this.bft;
   }

   public String yo() {
      return this.bfu;
   }

   static {
      for (BlockStoneBrick$EnumType var3 : values()) {
         bfr[var3.yP()] = var3;
      }
   }
}
