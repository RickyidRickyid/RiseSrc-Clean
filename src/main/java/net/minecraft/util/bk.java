package net.minecraft.util;

class bk<V> {
   final int dBM;
   V dBN;
   bk<V> dBO;
   final int dBP;

   bk(int var1, int var2, V var3, bk<V> var4) {
      this.dBN = (V)var3;
      this.dBO = var4;
      this.dBM = var2;
      this.dBP = var1;
   }

   public final int atX() {
      return this.dBM;
   }

   public final V atY() {
      return this.dBN;
   }

   @Override
   public final boolean equals(Object var1) {
      if (!(var1 instanceof bk var2)) {
         return false;
      } else {
         Integer var3 = this.atX();
         Integer var4 = var2.atX();
         if (var3 == var4 || var3 != null && var3.equals(var4)) {
            Object var5 = this.atY();
            Object var6 = var2.atY();
            return var5 == var6 || var5 != null && var5.equals(var6);
         } else {
            return false;
         }
      }
   }

   @Override
   public final int hashCode() {
      return bj.hD(this.dBM);
   }

   @Override
   public final String toString() {
      return this.atX() + "=" + this.atY();
   }
}
