package net.minecraft.block;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import net.minecraft.util.bg;

public enum BlockFlower$EnumFlowerType implements bg {
   aYy(BlockFlower$EnumFlowerColor.aYv, 0, "dandelion"),
   aYz(BlockFlower$EnumFlowerColor.aYw, 0, "poppy"),
   aYA(BlockFlower$EnumFlowerColor.aYw, 1, "blue_orchid", "blueOrchid"),
   aYB(BlockFlower$EnumFlowerColor.aYw, 2, "allium"),
   aYC(BlockFlower$EnumFlowerColor.aYw, 3, "houstonia"),
   aYD(BlockFlower$EnumFlowerColor.aYw, 4, "red_tulip", "tulipRed"),
   aYE(BlockFlower$EnumFlowerColor.aYw, 5, "orange_tulip", "tulipOrange"),
   aYF(BlockFlower$EnumFlowerColor.aYw, 6, "white_tulip", "tulipWhite"),
   aYG(BlockFlower$EnumFlowerColor.aYw, 7, "pink_tulip", "tulipPink"),
   aYH(BlockFlower$EnumFlowerColor.aYw, 8, "oxeye_daisy", "oxeyeDaisy");

   private static final BlockFlower$EnumFlowerType[][] aYI = new BlockFlower$EnumFlowerType[BlockFlower$EnumFlowerColor.values().length][];
   private final BlockFlower$EnumFlowerColor aYJ;
   private final int aYK;
   private final String aYL;
   private final String aYM;

   private BlockFlower$EnumFlowerType(BlockFlower$EnumFlowerColor var3, int var4, String var5) {
      this(var3, var4, var5, var5);
   }

   private BlockFlower$EnumFlowerType(BlockFlower$EnumFlowerColor var3, int var4, String var5, String var6) {
      this.aYJ = var3;
      this.aYK = var4;
      this.aYL = var5;
      this.aYM = var6;
   }

   public BlockFlower$EnumFlowerColor zb() {
      return this.aYJ;
   }

   public int yV() {
      return this.aYK;
   }

   public static BlockFlower$EnumFlowerType a(BlockFlower$EnumFlowerColor var0, int var1) {
      BlockFlower$EnumFlowerType[] var2 = aYI[var0.ordinal()];
      if (var1 < 0 || var1 >= var2.length) {
         var1 = 0;
      }

      return var2[var1];
   }

   public static BlockFlower$EnumFlowerType[] a(BlockFlower$EnumFlowerColor var0) {
      return aYI[var0.ordinal()];
   }

   @Override
   public String toString() {
      return this.aYL;
   }

   @Override
   public String getName() {
      return this.aYL;
   }

   public String yo() {
      return this.aYM;
   }

   static {
      for (BlockFlower$EnumFlowerColor var3 : BlockFlower$EnumFlowerColor.values()) {
         Collection var4 = Collections2.filter(Lists.newArrayList(values()), new BlockFlower$EnumFlowerType$1(var3));
         aYI[var3.ordinal()] = var4.toArray(new BlockFlower$EnumFlowerType[0]);
      }
   }
}
