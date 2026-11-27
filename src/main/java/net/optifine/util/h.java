package net.optifine.util;

public class h {
   private final Object[] eQa;
   private int eQb = 0;

   public h(Object[] var1) {
      this.eQa = (Object[])var1.clone();
   }

   public h(Object var1, Object var2) {
      this(new Object[]{var1, var2});
   }

   public h(Object var1, Object var2, Object var3) {
      this(new Object[]{var1, var2, var3});
   }

   @Override
   public int hashCode() {
      if (this.eQb == 0) {
         this.eQb = 7;

         for (int var1 = 0; var1 < this.eQa.length; var1++) {
            Object var2 = this.eQa[var1];
            if (var2 != null) {
               this.eQb = 31 * this.eQb + var2.hashCode();
            }
         }
      }

      return this.eQb;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (!(var1 instanceof h var2)) {
         return false;
      } else {
         Object[] var3 = var2.aJN();
         if (var3.length != this.eQa.length) {
            return false;
         } else {
            for (int var4 = 0; var4 < this.eQa.length; var4++) {
               if (!d(this.eQa[var4], var3[var4])) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private static boolean d(Object var0, Object var1) {
      return var0 == var1 || var0 != null && var1 != null && var0.equals(var1);
   }

   private Object[] aJN() {
      return this.eQa;
   }

   public Object[] aJO() {
      return (Object[])this.eQa.clone();
   }

   @Override
   public String toString() {
      return "[" + net.minecraft.src.a.c(this.eQa) + "]";
   }
}
