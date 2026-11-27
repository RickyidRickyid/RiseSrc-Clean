package net.minecraft.util;

public class bq<V> {
   private transient br<V>[] dBV = new br[4096];
   private transient int dBW;
   private int dBX;
   private int dBY = 3072;
   private final float dBZ = 0.75F;
   private transient volatile int dCa;

   public bq() {
      this.dBX = this.dBV.length - 1;
   }

   static int A(long var0) {
      return (int)(var0 ^ var0 >>> 27);
   }

   private static int hL(int var0) {
      var0 = var0 ^ var0 >>> 20 ^ var0 >>> 12;
      return var0 ^ var0 >>> 7 ^ var0 >>> 4;
   }

   private static int aG(int var0, int var1) {
      return var0 & var1;
   }

   public int atZ() {
      return this.dBW;
   }

   public V B(long var1) {
      int var3 = A(var1);

      for (br var4 = this.dBV[aG(var3, this.dBX)]; var4 != null; var4 = var4.dCc) {
         if (var4.dCb == var1) {
            return var4.aUW;
         }
      }

      return null;
   }

   public boolean C(long var1) {
      return this.D(var1) != null;
   }

   final br<V> D(long var1) {
      int var3 = A(var1);

      for (br var4 = this.dBV[aG(var3, this.dBX)]; var4 != null; var4 = var4.dCc) {
         if (var4.dCb == var1) {
            return var4;
         }
      }

      return null;
   }

   public void a(long var1, V var3) {
      int var4 = A(var1);
      int var5 = aG(var4, this.dBX);

      for (br var6 = this.dBV[var5]; var6 != null; var6 = var6.dCc) {
         if (var6.dCb == var1) {
            var6.aUW = (V)var3;
            return;
         }
      }

      this.dCa++;
      this.a(var4, var1, (V)var3, var5);
   }

   private void hM(int var1) {
      br[] var2 = this.dBV;
      int var3 = var2.length;
      if (var3 == 1073741824) {
         this.dBY = Integer.MAX_VALUE;
      } else {
         br[] var4 = new br[var1];
         this.a(var4);
         this.dBV = var4;
         this.dBX = this.dBV.length - 1;
         float var5 = (float)var1;
         this.getClass();
         this.dBY = (int)(var5 * 0.75F);
      }
   }

   private void a(br<V>[] var1) {
      br[] var2 = this.dBV;
      int var3 = var1.length;

      for (int var4 = 0; var4 < var2.length; var4++) {
         br var5 = var2[var4];
         if (var5 != null) {
            var2[var4] = null;

            while (true) {
               br var6 = var5.dCc;
               int var7 = aG(var5.dCd, var3 - 1);
               var5.dCc = var1[var7];
               var1[var7] = var5;
               var5 = var6;
               if (var6 == null) {
                  break;
               }
            }
         }
      }
   }

   public V E(long var1) {
      br var3 = this.F(var1);
      return var3 == null ? null : var3.aUW;
   }

   final br<V> F(long var1) {
      int var3 = A(var1);
      int var4 = aG(var3, this.dBX);
      br var5 = this.dBV[var4];
      br var6 = var5;

      while (var6 != null) {
         br var7 = var6.dCc;
         if (var6.dCb == var1) {
            this.dCa++;
            this.dBW--;
            if (var5 == var6) {
               this.dBV[var4] = var7;
            } else {
               var5.dCc = var7;
            }

            return var6;
         }

         var5 = var6;
         var6 = var7;
      }

      return var6;
   }

   private void a(int var1, long var2, V var4, int var5) {
      br var6 = this.dBV[var5];
      this.dBV[var5] = new br<>(var1, var2, (V)var4, var6);
      if (this.dBW++ >= this.dBY) {
         this.hM(2 * this.dBV.length);
      }
   }

   public double aua() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.dBV.length; var2++) {
         if (this.dBV[var2] != null) {
            var1++;
         }
      }

      return 1.0 * (double)var1 / (double)this.dBW;
   }
}
