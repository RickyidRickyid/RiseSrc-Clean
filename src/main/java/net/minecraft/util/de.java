package net.minecraft.util;

import java.util.Collection;
import java.util.Random;

public class de {
   public static int f(Collection<? extends df> var0) {
      int var1 = 0;

      for (df var3 : var0) {
         var1 += var3.dEh;
      }

      return var1;
   }

   public static <T extends df> T a(Random var0, Collection<T> var1, int var2) {
      if (var2 <= 0) {
         throw new IllegalArgumentException();
      } else {
         int var3 = var0.nextInt(var2);
         return a(var1, var3);
      }
   }

   public static <T extends df> T a(Collection<T> var0, int var1) {
      for (df var3 : var0) {
         var1 -= var3.dEh;
         if (var1 < 0) {
            return (T)var3;
         }
      }

      return null;
   }

   public static <T extends df> T a(Random var0, Collection<T> var1) {
      return a(var0, var1, f(var1));
   }
}
