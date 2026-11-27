package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockStoneSlabNew$EnumType implements bg {
   bfO(0, "red_sandstone", BlockSand$EnumType.bdB.lQ());

   private static final BlockStoneSlabNew$EnumType[] bfP = new BlockStoneSlabNew$EnumType[values().length];
   private final int bfQ;
   private final String bfR;
   private final MapColor bfS;

   private BlockStoneSlabNew$EnumType(int var3, String var4, MapColor var5) {
      this.bfQ = var3;
      this.bfR = var4;
      this.bfS = var5;
   }

   public int yP() {
      return this.bfQ;
   }

   public MapColor Ac() {
      return this.bfS;
   }

   @Override
   public String toString() {
      return this.bfR;
   }

   public static BlockStoneSlabNew$EnumType br(int var0) {
      if (var0 < 0 || var0 >= bfP.length) {
         var0 = 0;
      }

      return bfP[var0];
   }

   @Override
   public String getName() {
      return this.bfR;
   }

   public String yo() {
      return this.bfR;
   }

   static {
      for (BlockStoneSlabNew$EnumType var3 : values()) {
         bfP[var3.yP()] = var3;
      }
   }
}
