package net.minecraft.util;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.List;

class z implements Iterable<S> {
   z(y var1, Class var2) {
      this.dyb = var1;
      this.dya = var2;
   }

   @Override
   public Iterator<S> iterator() {
      List var1 = (List)this.dyb.dxW.get(this.dyb.p(this.dya));
      if (var1 == null) {
         return Iterators.emptyIterator();
      } else {
         Iterator var2 = var1.iterator();
         return Iterators.filter(var2, this.dya);
      }
   }
}
