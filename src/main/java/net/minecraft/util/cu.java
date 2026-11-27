package net.minecraft.util;

import java.lang.reflect.Array;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class cu<T> {
   private final T[] dDy;
   private final Class<? extends T> dDz;
   private final ReadWriteLock dDA = new ReentrantReadWriteLock();
   private int dDB;
   private int dDC;

   public cu(Class<? extends T> var1, int var2) {
      this.dDz = var1;
      this.dDy = (T[])((Object[])Array.newInstance(var1, var2));
   }

   public T A(T var1) {
      this.dDA.writeLock().lock();
      this.dDy[this.dDC] = (T)var1;
      this.dDC = (this.dDC + 1) % this.auw();
      if (this.dDB < this.auw()) {
         this.dDB++;
      }

      this.dDA.writeLock().unlock();
      return (T)var1;
   }

   public int auw() {
      this.dDA.readLock().lock();
      int var1 = this.dDy.length;
      this.dDA.readLock().unlock();
      return var1;
   }

   public T[] auxx() {
      Object[] var1 = (Object[])Array.newInstance(this.dDz, this.dDB);
      this.dDA.readLock().lock();

      for (int var2 = 0; var2 < this.dDB; var2++) {
         int var3 = (this.dDC - this.dDB + var2) % this.auw();
         if (var3 < 0) {
            var3 += this.auw();
         }

         var1[var2] = this.dDy[var3];
      }

      this.dDA.readLock().unlock();
      return (T[])var1;
   }
}
