package net.minecraft.util;

public class bj<V> {
   private transient bk<V>[] dBJ = new bk[16];
   private transient int anw;
   private int dBK = 12;
   private final float dBL = 0.75F;

   static int hD(int var0) {
      var0 = var0 ^ var0 >>> 20 ^ var0 >>> 12;
      return var0 ^ var0 >>> 7 ^ var0 >>> 4;
   }

   private static int aF(int var0, int var1) {
      return var0 & var1 - 1;
   }

   public V hE(int var1) {
      int var2 = hD(var1);

      for (bk var3 = this.dBJ[aF(var2, this.dBJ.length)]; var3 != null; var3 = var3.dBO) {
         if (var3.dBM == var1) {
            return var3.dBN;
         }
      }

      return null;
   }

   public boolean hF(int var1) {
      return this.hG(var1) != null;
   }

   final bk<V> hG(int var1) {
      int var2 = hD(var1);

      for (bk var3 = this.dBJ[aF(var2, this.dBJ.length)]; var3 != null; var3 = var3.dBO) {
         if (var3.dBM == var1) {
            return var3;
         }
      }

      return null;
   }

   public void c(int var1, V var2) {
      int var3 = hD(var1);
      int var4 = aF(var3, this.dBJ.length);

      for (bk var5 = this.dBJ[var4]; var5 != null; var5 = var5.dBO) {
         if (var5.dBM == var1) {
            var5.dBN = (V)var2;
            return;
         }
      }

      this.a(var3, var1, (V)var2, var4);
   }

   private void hH(int var1) {
      bk[] var2 = this.dBJ;
      int var3 = var2.length;
      if (var3 == 1073741824) {
         this.dBK = Integer.MAX_VALUE;
      } else {
         bk[] var4 = new bk[var1];
         this.a(var4);
         this.dBJ = var4;
         this.dBK = (int)((float)var1 * 0.75F);
      }
   }

   private void a(bk<V>[] var1) {
      bk[] var2 = this.dBJ;
      int var3 = var1.length;

      for (int var4 = 0; var4 < var2.length; var4++) {
         bk var5 = var2[var4];
         if (var5 != null) {
            var2[var4] = null;

            while (true) {
               bk var6 = var5.dBO;
               int var7 = aF(var5.dBP, var3);
               var5.dBO = var1[var7];
               var1[var7] = var5;
               var5 = var6;
               if (var6 == null) {
                  break;
               }
            }
         }
      }
   }

   public V hI(int var1) {
      bk var2 = this.hJ(var1);
      return var2 == null ? null : var2.dBN;
   }

   final bk<V> hJ(int var1) {
      int var2 = hD(var1);
      int var3 = aF(var2, this.dBJ.length);
      bk var4 = this.dBJ[var3];
      bk var5 = var4;

      while (var5 != null) {
         bk var6 = var5.dBO;
         if (var5.dBM == var1) {
            this.anw--;
            if (var4 == var5) {
               this.dBJ[var3] = var6;
            } else {
               var4.dBO = var6;
            }

            return var5;
         }

         var4 = var5;
         var5 = var6;
      }

      return var5;
   }

   public void DK() {
      bk[] var1 = this.dBJ;

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = null;
      }

      this.anw = 0;
   }

   private void a(int var1, int var2, V var3, int var4) {
      bk var5 = this.dBJ[var4];
      this.dBJ[var4] = new bk<>(var1, var2, (V)var3, var5);
      if (this.anw++ >= this.dBK) {
         this.hH(2 * this.dBJ.length);
      }
   }
}
