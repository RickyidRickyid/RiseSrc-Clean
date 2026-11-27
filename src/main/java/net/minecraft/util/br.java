package net.minecraft.util;

class br<V> {
   final long dCb;
   V aUW;
   br<V> dCc;
   final int dCd;

   br(int var1, long var2, V var4, br<V> var5) {
      this.aUW = (V)var4;
      this.dCc = var5;
      this.dCb = var2;
      this.dCd = var1;
   }

   public final long aub() {
      return this.dCb;
   }

   public final V auc() {
      return this.aUW;
   }

   @Override
   public final boolean equals(Object var1) {
      if (!(var1 instanceof br var2)) {
         return false;
      } else {
         Long var3 = this.aub();
         Long var4 = var2.aub();
         if (var3 == var4 || var3 != null && var3.equals(var4)) {
            Object var5 = this.auc();
            Object var6 = var2.auc();
            return var5 == var6 || var5 != null && var5.equals(var6);
         } else {
            return false;
         }
      }
   }

   @Override
   public final int hashCode() {
      return bq.A(this.dCb);
   }

   @Override
   public final String toString() {
      return this.aub() + "=" + this.auc();
   }
}
