package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockRedSandstone$EnumType implements bg {
   bcP(0, "red_sandstone", "default"),
   bcQ(1, "chiseled_red_sandstone", "chiseled"),
   bcR(2, "smooth_red_sandstone", "smooth");

   private static final BlockRedSandstone$EnumType[] bcS = new BlockRedSandstone$EnumType[values().length];
   private final int bcT;
   private final String bcU;
   private final String bcV;

   private BlockRedSandstone$EnumType(int var3, String var4, String var5) {
      this.bcT = var3;
      this.bcU = var4;
      this.bcV = var5;
   }

   public int yP() {
      return this.bcT;
   }

   @Override
   public String toString() {
      return this.bcU;
   }

   public static BlockRedSandstone$EnumType bh(int var0) {
      if (var0 < 0 || var0 >= bcS.length) {
         var0 = 0;
      }

      return bcS[var0];
   }

   @Override
   public String getName() {
      return this.bcU;
   }

   public String yo() {
      return this.bcV;
   }

   static {
      for (BlockRedSandstone$EnumType var3 : values()) {
         bcS[var3.yP()] = var3;
      }
   }
}
