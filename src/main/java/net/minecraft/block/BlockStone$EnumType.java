package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockStone$EnumType implements bg {
   beV(0, MapColor.bhl, "stone"),
   beW(1, MapColor.bhk, "granite"),
   beX(2, MapColor.bhk, "smooth_granite", "graniteSmooth"),
   beY(3, MapColor.bho, "diorite"),
   beZ(4, MapColor.bho, "smooth_diorite", "dioriteSmooth"),
   bfa(5, MapColor.bhl, "andesite"),
   bfb(6, MapColor.bhl, "smooth_andesite", "andesiteSmooth");

   private static final BlockStone$EnumType[] bfc = new BlockStone$EnumType[values().length];
   private final int bfd;
   private final String bfe;
   private final String bff;
   private final MapColor bfg;

   private BlockStone$EnumType(int var3, MapColor var4, String var5) {
      this(var3, var4, var5, var5);
   }

   private BlockStone$EnumType(int var3, MapColor var4, String var5, String var6) {
      this.bfd = var3;
      this.bfe = var5;
      this.bff = var6;
      this.bfg = var4;
   }

   public int yP() {
      return this.bfd;
   }

   public MapColor zX() {
      return this.bfg;
   }

   @Override
   public String toString() {
      return this.bfe;
   }

   public static BlockStone$EnumType bo(int var0) {
      if (var0 < 0 || var0 >= bfc.length) {
         var0 = 0;
      }

      return bfc[var0];
   }

   @Override
   public String getName() {
      return this.bfe;
   }

   public String yo() {
      return this.bff;
   }

   static {
      for (BlockStone$EnumType var3 : values()) {
         bfc[var3.yP()] = var3;
      }
   }
}
