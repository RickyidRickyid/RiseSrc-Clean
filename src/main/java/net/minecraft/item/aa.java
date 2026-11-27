package net.minecraft.item;

import net.minecraft.init.Items;

public enum aa {
   cZb("leather", 5, new int[]{1, 3, 2, 1}, 15),
   cZc("chainmail", 15, new int[]{2, 5, 4, 1}, 12),
   cZd("iron", 15, new int[]{2, 6, 5, 2}, 9),
   cZe("gold", 7, new int[]{2, 5, 3, 1}, 25),
   cZf("diamond", 33, new int[]{3, 8, 6, 3}, 10);

   private final String cZg;
   private final int cZh;
   private final int[] cZi;
   private final int cZj;

   private aa(String var3, int var4, int[] var5, int var6) {
      this.cZg = var3;
      this.cZh = var4;
      this.cZi = var5;
      this.cZj = var6;
   }

   public int fX(int var1) {
      return y.cYU[var1] * this.cZh;
   }

   public int fY(int var1) {
      return this.cZi[var1];
   }

   public int aew() {
      return this.cZj;
   }

   public Item aex() {
      return this == cZb ? Items.cTZ : (this == cZc ? Items.cSD : (this == cZe ? Items.cSE : (this == cZd ? Items.cSD : (this == cZf ? Items.cSC : null))));
   }

   public String getName() {
      return this.cZg;
   }
}
