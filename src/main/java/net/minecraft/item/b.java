package net.minecraft.item;

import net.minecraft.block.material.MapColor;

public enum b implements net.minecraft.util.bg {
   cXS(0, 15, "white", "white", MapColor.bhi, net.minecraft.util.an.dzq),
   cXT(1, 14, "orange", "orange", MapColor.bhp, net.minecraft.util.an.dzh),
   cXU(2, 13, "magenta", "magenta", MapColor.bhq, net.minecraft.util.an.dzm),
   cXV(3, 12, "light_blue", "lightBlue", MapColor.bhr, net.minecraft.util.an.dzk),
   cXW(4, 11, "yellow", "yellow", MapColor.bhs, net.minecraft.util.an.dzp),
   cXX(5, 10, "lime", "lime", MapColor.bht, net.minecraft.util.an.dzl),
   cXY(6, 9, "pink", "pink", MapColor.bhu, net.minecraft.util.an.dzo),
   cXZ(7, 8, "gray", "gray", MapColor.bhv, net.minecraft.util.an.dzj),
   cYa(8, 7, "silver", "silver", MapColor.bhw, net.minecraft.util.an.dzi),
   cYb(9, 6, "cyan", "cyan", MapColor.bhx, net.minecraft.util.an.dze),
   cYc(10, 5, "purple", "purple", MapColor.bhy, net.minecraft.util.an.dzg),
   cYd(11, 4, "blue", "blue", MapColor.bhz, net.minecraft.util.an.dzc),
   cYe(12, 3, "brown", "brown", MapColor.bhA, net.minecraft.util.an.dzh),
   cYf(13, 2, "green", "green", MapColor.bhB, net.minecraft.util.an.dzd),
   cYg(14, 1, "red", "red", MapColor.bhC, net.minecraft.util.an.dzf),
   cYh(15, 0, "black", "black", MapColor.bhD, net.minecraft.util.an.dzb);

   private static final b[] cYi = new b[values().length];
   private static final b[] cYj = new b[values().length];
   private final int cYk;
   private final int cYl;
   private final String cYm;
   private final String cYn;
   private final MapColor cYo;
   private final net.minecraft.util.an cYp;

   private b(int var3, int var4, String var5, String var6, MapColor var7, net.minecraft.util.an var8) {
      this.cYk = var3;
      this.cYl = var4;
      this.cYm = var5;
      this.cYn = var6;
      this.cYo = var7;
      this.cYp = var8;
   }

   public int yP() {
      return this.cYk;
   }

   public int aea() {
      return this.cYl;
   }

   public String yo() {
      return this.cYn;
   }

   public MapColor lQ() {
      return this.cYo;
   }

   public static b fR(int var0) {
      if (var0 < 0 || var0 >= cYj.length) {
         var0 = 0;
      }

      return cYj[var0];
   }

   public static b fS(int var0) {
      if (var0 < 0 || var0 >= cYi.length) {
         var0 = 0;
      }

      return cYi[var0];
   }

   @Override
   public String toString() {
      return this.cYn;
   }

   @Override
   public String getName() {
      return this.cYm;
   }

   static {
      for (b var3 : values()) {
         cYi[var3.yP()] = var3;
         cYj[var3.aea()] = var3;
      }
   }
}
