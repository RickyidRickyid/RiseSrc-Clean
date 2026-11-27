package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockDoublePlant$EnumPlantType implements bg {
   aXF(0, "sunflower"),
   aXG(1, "syringa"),
   aXH(2, "double_grass", "grass"),
   aXI(3, "double_fern", "fern"),
   aXJ(4, "double_rose", "rose"),
   aXK(5, "paeonia");

   private static final BlockDoublePlant$EnumPlantType[] aXL = new BlockDoublePlant$EnumPlantType[values().length];
   private final int aXM;
   private final String aXN;
   private final String aXO;

   private BlockDoublePlant$EnumPlantType(int var3, String var4) {
      this(var3, var4, var4);
   }

   private BlockDoublePlant$EnumPlantType(int var3, String var4, String var5) {
      this.aXM = var3;
      this.aXN = var4;
      this.aXO = var5;
   }

   public int yV() {
      return this.aXM;
   }

   @Override
   public String toString() {
      return this.aXN;
   }

   public static BlockDoublePlant$EnumPlantType aW(int var0) {
      if (var0 < 0 || var0 >= aXL.length) {
         var0 = 0;
      }

      return aXL[var0];
   }

   @Override
   public String getName() {
      return this.aXN;
   }

   public String yo() {
      return this.aXO;
   }

   static {
      for (BlockDoublePlant$EnumPlantType var3 : values()) {
         aXL[var3.yV()] = var3;
      }
   }
}
