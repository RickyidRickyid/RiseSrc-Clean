package net.minecraft.item;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;

public enum v {
   cYJ(0, 59, 2.0F, 0.0F, 15),
   cYK(1, 131, 4.0F, 1.0F, 5),
   cYL(2, 250, 6.0F, 2.0F, 14),
   cYM(3, 1561, 8.0F, 3.0F, 10),
   cYN(0, 32, 12.0F, 0.0F, 22);

   private final int cYO;
   private final int cYP;
   private final float cYQ;
   private final float cYR;
   private final int cYS;

   private v(int var3, int var4, float var5, float var6, int var7) {
      this.cYO = var3;
      this.cYP = var4;
      this.cYQ = var5;
      this.cYR = var6;
      this.cYS = var7;
   }

   public int aes() {
      return this.cYP;
   }

   public float aet() {
      return this.cYQ;
   }

   public float aeu() {
      return this.cYR;
   }

   public int aev() {
      return this.cYO;
   }

   public int aew() {
      return this.cYS;
   }

   public Item aex() {
      return this == cYJ
         ? Item.I(Blocks.cOx)
         : (this == cYK ? Item.I(Blocks.cOw) : (this == cYN ? Items.cSE : (this == cYL ? Items.cSD : (this == cYM ? Items.cSC : null))));
   }
}
