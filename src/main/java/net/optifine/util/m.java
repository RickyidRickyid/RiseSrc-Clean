package net.optifine.util;

public class m {
   private int[] eQg = null;
   private int dii = 0;
   private int eQh = 0;

   public m(int var1) {
      this.eQg = new int[var1];
   }

   public void kv(int var1) {
      this.eQg[this.dii] = var1;
      this.dii++;
      if (this.eQh < this.dii) {
         this.eQh = this.dii;
      }
   }

   public void ca(int var1, int var2) {
      this.eQg[var1] = var2;
      if (this.eQh < var1) {
         this.eQh = var1;
      }
   }

   public void kw(int var1) {
      this.dii = var1;
   }

   public void t(int[] var1) {
      int var2 = var1.length;

      for (int var3 = 0; var3 < var2; var3++) {
         this.eQg[this.dii] = var1[var3];
         this.dii++;
      }

      if (this.eQh < this.dii) {
         this.eQh = this.dii;
      }
   }

   public int kx(int var1) {
      return this.eQg[var1];
   }

   public int[] aJQ() {
      return this.eQg;
   }

   public void clear() {
      this.dii = 0;
      this.eQh = 0;
   }

   public int aJR() {
      return this.eQh;
   }

   public int getPosition() {
      return this.dii;
   }
}
