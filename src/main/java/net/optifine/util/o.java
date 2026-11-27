package net.optifine.util;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class o {
   private static final Deque<q<Object>> eQi = new ArrayDeque<>();

   public static Iterator<Object> X(List var0) {
      synchronized (eQi) {
         Object var2 = eQi.pollFirst();
         if (var2 == null) {
            var2 = new p();
         }

         ((q)var2).Y(var0);
         return (Iterator<Object>)var2;
      }
   }

   static void a(q<Object> var0) {
      synchronized (eQi) {
         if (eQi.size() <= 1000) {
            var0.Y(null);
            eQi.addLast(var0);
         }
      }
   }

   static {
      for (int var0 = 0; var0 < 1000; var0++) {
         p var1 = new p();
         eQi.add(var1);
      }
   }
}
