package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockPlanks$EnumType implements bg {
   bbh(0, "oak", MapColor.bhn),
   bbi(1, "spruce", MapColor.bhI),
   bbj(2, "birch", MapColor.bhc),
   bbk(3, "jungle", MapColor.bhk),
   bbl(4, "acacia", MapColor.bhp),
   bbm(5, "dark_oak", "big_oak", MapColor.bhA);

   private static final BlockPlanks$EnumType[] bbn = new BlockPlanks$EnumType[values().length];
   private final int bbo;
   private final String bbp;
   private final String bbq;
   private final MapColor bbr;

   private BlockPlanks$EnumType(int var3, String var4, MapColor var5) {
      this(var3, var4, var4, var5);
   }

   private BlockPlanks$EnumType(int var3, String var4, String var5, MapColor var6) {
      this.bbo = var3;
      this.bbp = var4;
      this.bbq = var5;
      this.bbr = var6;
   }

   public int yP() {
      return this.bbo;
   }

   public MapColor zn() {
      return this.bbr;
   }

   @Override
   public String toString() {
      return this.bbp;
   }

   public static BlockPlanks$EnumType bd(int var0) {
      if (var0 < 0 || var0 >= bbn.length) {
         var0 = 0;
      }

      return bbn[var0];
   }

   @Override
   public String getName() {
      return this.bbp;
   }

   public String yo() {
      return this.bbq;
   }

   static {
      for (BlockPlanks$EnumType var3 : values()) {
         bbn[var3.yP()] = var3;
      }
   }
}
