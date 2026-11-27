package net.minecraft.util;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

class k<T> extends UnmodifiableIterator<T[]> {
   private int Hq = -2;
   private final Iterable<? extends T>[] dxw;
   private final Iterator<? extends T>[] dxx;
   private final T[] dxy;

   k(Class<T> var1, Iterable<? extends T>[] var2) {
      this.dxw = var2;
      this.dxx = h.a(Iterator.class, this.dxw.length);

      for (int var3 = 0; var3 < this.dxw.length; var3++) {
         this.dxx[var3] = var2[var3].iterator();
      }

      this.dxy = (T[])h.a(var1, this.dxx.length);
   }

   private void arS() {
      this.Hq = -1;
      Arrays.fill(this.dxx, null);
      Arrays.fill(this.dxy, null);
   }

   public boolean hasNext() {
      if (this.Hq == -2) {
         this.Hq = 0;

         for (Iterator var4 : this.dxx) {
            if (!var4.hasNext()) {
               this.arS();
               break;
            }
         }

         return true;
      } else {
         if (this.Hq >= this.dxx.length) {
            for (this.Hq = this.dxx.length - 1; this.Hq >= 0; this.Hq--) {
               Iterator var1 = this.dxx[this.Hq];
               if (var1.hasNext()) {
                  break;
               }

               if (this.Hq == 0) {
                  this.arS();
                  break;
               }

               var1 = this.dxw[this.Hq].iterator();
               this.dxx[this.Hq] = var1;
               if (!var1.hasNext()) {
                  this.arS();
                  break;
               }
            }
         }

         return this.Hq >= 0;
      }
   }

   public T[] arT() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         while (this.Hq < this.dxx.length) {
            this.dxy[this.Hq] = (T)this.dxx[this.Hq].next();
            this.Hq++;
         }

         return (T[])((Object[])this.dxy.clone());
      }
   }
}
