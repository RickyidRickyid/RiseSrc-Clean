package net.minecraft.util;

import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

public class cg<T> implements bd<T> {
   private final IdentityHashMap<T, Integer> dCR = new IdentityHashMap<>(512);
   private final List<T> dCS = Lists.newArrayList();

   public void a(T var1, int var2) {
      this.dCR.put((T)var1, var2);

      while (this.dCS.size() <= var2) {
         this.dCS.add(null);
      }

      this.dCS.set(var2, (T)var1);
   }

   public int x(T var1) {
      Integer var2 = this.dCR.get(var1);
      return var2 == null ? -1 : var2;
   }

   public final T hS(int var1) {
      return var1 >= 0 && var1 < this.dCS.size() ? this.dCS.get(var1) : null;
   }

   @Override
   public Iterator<T> iterator() {
      return Iterators.filter(this.dCS.iterator(), Predicates.notNull());
   }
}
