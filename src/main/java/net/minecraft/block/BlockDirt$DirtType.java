package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.bg;

public enum BlockDirt$DirtType implements bg {
   aXc(0, "dirt", "default", MapColor.bhk),
   aXd(1, "coarse_dirt", "coarse", MapColor.bhk),
   aXe(2, "podzol", MapColor.bhI);

   private static final BlockDirt$DirtType[] aXf = new BlockDirt$DirtType[values().length];
   private final int aXg;
   private final String aXh;
   private final String aXi;
   private final MapColor aXj;

   private BlockDirt$DirtType(int var3, String var4, MapColor var5) {
      this(var3, var4, var4, var5);
   }

   private BlockDirt$DirtType(int var3, String var4, String var5, MapColor var6) {
      this.aXg = var3;
      this.aXh = var4;
      this.aXi = var5;
      this.aXj = var6;
   }

   public int yP() {
      return this.aXg;
   }

   public String yo() {
      return this.aXi;
   }

   public MapColor yQ() {
      return this.aXj;
   }

   @Override
   public String toString() {
      return this.aXh;
   }

   public static BlockDirt$DirtType aP(int var0) {
      if (var0 < 0 || var0 >= aXf.length) {
         var0 = 0;
      }

      return aXf[var0];
   }

   @Override
   public String getName() {
      return this.aXh;
   }

   static {
      for (BlockDirt$DirtType var3 : values()) {
         aXf[var3.yP()] = var3;
      }
   }
}
