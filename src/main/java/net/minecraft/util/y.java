package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class y<T> extends AbstractSet<T> {
   private static final Set<Class<?>> dxV = Collections.newSetFromMap(new ConcurrentHashMap<>());
   final Map<Class<?>, List<T>> dxW = Maps.newHashMap();
   private final Set<Class<?>> dxX = Sets.newIdentityHashSet();
   private final Class<T> dxY;
   private final List<T> dxZ = Lists.newArrayList();
   public boolean bWF;

   public y(Class<T> var1) {
      this.dxY = var1;
      this.dxX.add(var1);
      this.dxW.put(var1, this.dxZ);

      for (Class var3 : dxV) {
         this.o(var3);
      }

      this.bWF = this.dxZ.size() == 0;
   }

   protected void o(Class<?> var1) {
      dxV.add(var1);
      int var2 = this.dxZ.size();

      for (int var3 = 0; var3 < var2; var3++) {
         Object var4 = this.dxZ.get(var3);
         if (var1.isAssignableFrom(var4.getClass())) {
            this.a((T)var4, var1);
         }
      }

      this.dxX.add(var1);
   }

   protected Class<?> p(Class<?> var1) {
      if (this.dxY.isAssignableFrom(var1)) {
         if (!this.dxX.contains(var1)) {
            this.o(var1);
         }

         return var1;
      } else {
         throw new IllegalArgumentException("Don't know how to search for " + var1);
      }
   }

   @Override
   public boolean add(T var1) {
      for (Class var3 : this.dxX) {
         if (var3.isAssignableFrom(var1.getClass())) {
            this.a((T)var1, var3);
         }
      }

      this.bWF = this.dxZ.size() == 0;
      return true;
   }

   private void a(T var1, Class<?> var2) {
      List var3 = this.dxW.get(var2);
      if (var3 == null) {
         this.dxW.put(var2, Lists.newArrayList(new Object[]{var1}));
      } else {
         var3.add(var1);
      }

      this.bWF = this.dxZ.size() == 0;
   }

   @Override
   public boolean remove(Object var1) {
      Object var2 = var1;
      boolean var3 = false;

      for (Class var5 : this.dxX) {
         if (var5.isAssignableFrom(var2.getClass())) {
            List var6 = this.dxW.get(var5);
            if (var6 != null && var6.remove(var2)) {
               var3 = true;
            }
         }
      }

      this.bWF = this.dxZ.size() == 0;
      return var3;
   }

   @Override
   public boolean contains(Object var1) {
      return Iterators.contains(this.q(var1.getClass()).iterator(), var1);
   }

   public <S> Iterable<S> q(Class<S> var1) {
      return new z(this, var1);
   }

   @Override
   public Iterator<T> iterator() {
      return (Iterator<T>)(this.dxZ.isEmpty() ? Iterators.emptyIterator() : net.optifine.util.o.X(this.dxZ));
   }

   @Override
   public int size() {
      return this.dxZ.size();
   }

   @Override
   public boolean isEmpty() {
      return this.bWF;
   }
}
