package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockWall$EnumType implements bg {
   bgN(0, "cobblestone", "normal"),
   bgO(1, "mossy_cobblestone", "mossy");

   private static final BlockWall$EnumType[] bgP = new BlockWall$EnumType[values().length];
   private final int bgQ;
   private final String bgR;
   private final String bgS;

   private BlockWall$EnumType(int var3, String var4, String var5) {
      this.bgQ = var3;
      this.bgR = var4;
      this.bgS = var5;
   }

   public int yP() {
      return this.bgQ;
   }

   @Override
   public String toString() {
      return this.bgR;
   }

   public static BlockWall$EnumType bt(int var0) {
      if (var0 < 0 || var0 >= bgP.length) {
         var0 = 0;
      }

      return bgP[var0];
   }

   @Override
   public String getName() {
      return this.bgR;
   }

   public String yo() {
      return this.bgS;
   }

   static {
      for (BlockWall$EnumType var3 : values()) {
         bgP[var3.yP()] = var3;
      }
   }
}
