package net.minecraft.util;

public class ax {
   private final long[] dBv = new long[240];
   private int dBw;
   private int dBx;
   private int dBy;

   public void z(long var1) {
      this.dBv[this.dBy] = var1;
      this.dBy++;
      if (this.dBy == 240) {
         this.dBy = 0;
      }

      if (this.dBx < 240) {
         this.dBw = 0;
         this.dBx++;
      } else {
         this.dBw = this.hC(this.dBy + 1);
      }
   }

   public int c(long var1, int var3) {
      double var4 = (double)var1 / 1.6666666E7;
      return (int)(var4 * (double)var3);
   }

   public int atS() {
      return this.dBw;
   }

   public int atT() {
      return this.dBy;
   }

   public int hC(int var1) {
      return var1 % 240;
   }

   public long[] atU() {
      return this.dBv;
   }
}
