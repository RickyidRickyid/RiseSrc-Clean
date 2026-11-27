package net.minecraft.block;

import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.bg;

public enum BlockLever$EnumOrientation implements bg {
   bag(0, "down_x", ao.dzG),
   bah(1, "east", ao.dzL),
   bai(2, "west", ao.dzK),
   baj(3, "south", ao.dzJ),
   bak(4, "north", ao.dzI),
   bal(5, "up_z", ao.dzH),
   bam(6, "up_x", ao.dzH),
   ban(7, "down_z", ao.dzG);

   private static final BlockLever$EnumOrientation[] bao = new BlockLever$EnumOrientation[values().length];
   private final int bap;
   private final String baq;
   private final ao bar;

   private BlockLever$EnumOrientation(int var3, String var4, ao var5) {
      this.bap = var3;
      this.baq = var4;
      this.bar = var5;
   }

   public int yP() {
      return this.bap;
   }

   public ao zj() {
      return this.bar;
   }

   @Override
   public String toString() {
      return this.baq;
   }

   public static BlockLever$EnumOrientation ba(int var0) {
      if (var0 < 0 || var0 >= bao.length) {
         var0 = 0;
      }

      return bao[var0];
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BlockLever$EnumOrientation a(ao var0, ao var1) {
      switch (var0) {
         case dzG:
            switch (BlockLever$1.baf[var1.atx().ordinal()]) {
               case 1:
                  return bag;
               case 2:
                  return ban;
               default:
                  throw new IllegalArgumentException("Invalid entityFacing " + var1 + " for facing " + var0);
            }
         case dzH:
            switch (BlockLever$1.baf[var1.atx().ordinal()]) {
               case 1:
                  return bam;
               case 2:
                  return bal;
               default:
                  throw new IllegalArgumentException("Invalid entityFacing " + var1 + " for facing " + var0);
            }
         case dzI:
            return bak;
         case dzJ:
            return baj;
         case dzK:
            return bai;
         case dzL:
            return bah;
         default:
            throw new IllegalArgumentException("Invalid facing: " + var0);
      }
   }

   @Override
   public String getName() {
      return this.baq;
   }

   static {
      for (BlockLever$EnumOrientation var3 : values()) {
         bao[var3.yP()] = var3;
      }
   }
}
