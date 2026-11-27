package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockSandStone$EnumType implements bg {
   bdJ(0, "sandstone", "default"),
   bdK(1, "chiseled_sandstone", "chiseled"),
   bdL(2, "smooth_sandstone", "smooth");

   private static final BlockSandStone$EnumType[] bdM = new BlockSandStone$EnumType[values().length];
   private final int bdN;
   private final String bdO;
   private final String bdP;

   private BlockSandStone$EnumType(int var3, String var4, String var5) {
      this.bdN = var3;
      this.bdO = var4;
      this.bdP = var5;
   }

   public int yP() {
      return this.bdN;
   }

   @Override
   public String toString() {
      return this.bdO;
   }

   public static BlockSandStone$EnumType bk(int var0) {
      if (var0 < 0 || var0 >= bdM.length) {
         var0 = 0;
      }

      return bdM[var0];
   }

   @Override
   public String getName() {
      return this.bdO;
   }

   public String yo() {
      return this.bdP;
   }

   static {
      for (BlockSandStone$EnumType var3 : values()) {
         bdM[var3.yP()] = var3;
      }
   }
}
