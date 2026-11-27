package net.minecraft.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.bg;

public enum BlockSilverfish$EnumType implements bg {
   bdV(0, "stone"),
   bdW(1, "cobblestone", "cobble"),
   bdX(2, "stone_brick", "brick"),
   bdY(3, "mossy_brick", "mossybrick"),
   bdZ(4, "cracked_brick", "crackedbrick"),
   bea(5, "chiseled_brick", "chiseledbrick");

   private static final BlockSilverfish$EnumType[] beb = new BlockSilverfish$EnumType[values().length];
   private final int bec;
   private final String bed;
   private final String bee;

   BlockSilverfish$EnumType(int var3, String var4) {
      this(var3, var4, var4);
   }

   BlockSilverfish$EnumType(int var3, String var4, String var5) {
      this.bec = var3;
      this.bed = var4;
      this.bee = var5;
   }

   public int yP() {
      return this.bec;
   }

   @Override
   public String toString() {
      return this.bed;
   }

   public static BlockSilverfish$EnumType bl(int var0) {
      if (var0 < 0 || var0 >= beb.length) {
         var0 = 0;
      }

      return beb[var0];
   }

   @Override
   public String getName() {
      return this.bed;
   }

   public String yo() {
      return this.bee;
   }

   public abstract IBlockState zM();

   public static BlockSilverfish$EnumType x(IBlockState var0) {
      for (BlockSilverfish$EnumType var4 : values()) {
         if (var0 == var4.zM()) {
            return var4;
         }
      }

      return bdV;
   }

   static {
      for (BlockSilverfish$EnumType var3 : values()) {
         beb[var3.yP()] = var3;
      }
   }
}
