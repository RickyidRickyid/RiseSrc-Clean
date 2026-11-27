package net.minecraft.util;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class h {
   public static <T> Iterable<T[]> a(Class<T> var0, Iterable<? extends Iterable<? extends T>> var1) {
      return new j<>(var0, b(Iterable.class, var1));
   }

   public static <T> Iterable<List<T>> a(Iterable<? extends Iterable<? extends T>> var0) {
      return b(a(Object.class, var0));
   }

   private static <T> Iterable<List<T>> b(Iterable<Object[]> var0) {
      return Iterables.transform(var0, new i());
   }

   private static <T> T[] b(Class<? super T> var0, Iterable<? extends T> var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Object var4 : var1) {
         var2.add(var4);
      }

      return (T[])var2.toArray(a(var0, var2.size()));
   }

   static <T> T[] a(Class<? super T> var0, int var1) {
      return (T[])((Object[])Array.newInstance(var0, var1));
   }
}
