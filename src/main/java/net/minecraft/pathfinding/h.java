package net.minecraft.pathfinding;

import net.minecraft.util.bt;

public class h {
   public final int djA;
   public final int djB;
   public final int djC;
   private final int djD;
   int Hq = -1;
   float djE;
   float djF;
   float djG;
   h djH;
   public boolean djI;

   public h(int var1, int var2, int var3) {
      this.djA = var1;
      this.djB = var2;
      this.djC = var3;
      this.djD = y(var1, var2, var3);
   }

   public static int y(int var0, int var1, int var2) {
      return var1 & 0xFF | (var0 & 32767) << 8 | (var2 & 32767) << 24 | (var0 < 0 ? Integer.MIN_VALUE : 0) | (var2 < 0 ? 32768 : 0);
   }

   public float b(h var1) {
      float var2 = (float)(var1.djA - this.djA);
      float var3 = (float)(var1.djB - this.djB);
      float var4 = (float)(var1.djC - this.djC);
      return bt.bK(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public float c(h var1) {
      float var2 = (float)(var1.djA - this.djA);
      float var3 = (float)(var1.djB - this.djB);
      float var4 = (float)(var1.djC - this.djC);
      return var2 * var2 + var3 * var3 + var4 * var4;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof h var2) ? false : this.djD == var2.djD && this.djA == var2.djA && this.djB == var2.djB && this.djC == var2.djC;
   }

   @Override
   public int hashCode() {
      return this.djD;
   }

   public boolean ajG() {
      return this.Hq >= 0;
   }

   @Override
   public String toString() {
      return this.djA + ", " + this.djB + ", " + this.djC;
   }
}
