package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockStoneSlab$EnumType implements bg {
   bfy(0, MapColor.bhl, "stone"),
   bfz(1, MapColor.bhc, "sandstone", "sand"),
   bfA(2, MapColor.bhn, "wood_old", "wood"),
   bfB(3, MapColor.bhl, "cobblestone", "cobble"),
   bfC(4, MapColor.bhC, "brick"),
   bfD(5, MapColor.bhl, "stone_brick", "smoothStoneBrick"),
   bfE(6, MapColor.bhJ, "nether_brick", "netherBrick"),
   bfF(7, MapColor.bho, "quartz");

   private static final BlockStoneSlab$EnumType[] bfG = new BlockStoneSlab$EnumType[values().length];
   private final int bfH;
   private final MapColor bfI;
   private final String bfJ;
   private final String bfK;

   private BlockStoneSlab$EnumType(int var3, MapColor var4, String var5) {
      this(var3, var4, var5, var5);
   }

   private BlockStoneSlab$EnumType(int var3, MapColor var4, String var5, String var6) {
      this.bfH = var3;
      this.bfI = var4;
      this.bfJ = var5;
      this.bfK = var6;
   }

   public int yP() {
      return this.bfH;
   }

   public MapColor Aa() {
      return this.bfI;
   }

   @Override
   public String toString() {
      return this.bfJ;
   }

   public static BlockStoneSlab$EnumType bq(int var0) {
      if (var0 < 0 || var0 >= bfG.length) {
         var0 = 0;
      }

      return bfG[var0];
   }

   @Override
   public String getName() {
      return this.bfJ;
   }

   public String yo() {
      return this.bfK;
   }

   static {
      for (BlockStoneSlab$EnumType var3 : values()) {
         bfG[var3.yP()] = var3;
      }
   }
}
