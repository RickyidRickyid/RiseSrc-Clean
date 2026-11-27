package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockSand$EnumType implements bg {
   bdA(0, "sand", "default", MapColor.bhc),
   bdB(1, "red_sand", "red", MapColor.bhp);

   private static final BlockSand$EnumType[] bdC = new BlockSand$EnumType[values().length];
   private final int bdD;
   private final String bdE;
   private final MapColor bdF;
   private final String bdG;

   private BlockSand$EnumType(int var3, String var4, String var5, MapColor var6) {
      this.bdD = var3;
      this.bdE = var4;
      this.bdF = var6;
      this.bdG = var5;
   }

   public int yP() {
      return this.bdD;
   }

   @Override
   public String toString() {
      return this.bdE;
   }

   public MapColor lQ() {
      return this.bdF;
   }

   public static BlockSand$EnumType bj(int var0) {
      if (var0 < 0 || var0 >= bdC.length) {
         var0 = 0;
      }

      return bdC[var0];
   }

   @Override
   public String getName() {
      return this.bdE;
   }

   public String yo() {
      return this.bdG;
   }

   static {
      for (BlockSand$EnumType var3 : values()) {
         bdC[var3.yP()] = var3;
      }
   }
}
