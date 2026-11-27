package net.minecraft.util;

import java.util.Collections;
import java.util.Iterator;

class j<T> implements Iterable<T[]> {
   private final Class<T> dxu;
   private final Iterable<? extends T>[] dxv;

   j(Class<T> var1, Iterable<? extends T>[] var2) {
      this.dxu = var1;
      this.dxv = var2;
   }

   @Override
   public Iterator<T[]> iterator() {
      return (Iterator<T[]>)(this.dxv.length <= 0 ? Collections.singletonList(h.a(this.dxu, 0)).iterator() : new k<T>(this.dxu, this.dxv));
   }
}
