package net.optifine.util;

import java.util.HashMap;
import java.util.Map;

public class ao {
   private static final Map<String, Long> eSr = new HashMap<>();

   public static boolean f(String var0, long var1) {
      synchronized (eSr) {
         long var4 = System.currentTimeMillis();
         Long var6 = eSr.get(var0);
         if (var6 == null) {
            var6 = new Long(var4);
            eSr.put(var0, var6);
         }

         long var7 = var6;
         if (var4 < var7 + var1) {
            return false;
         } else {
            eSr.put(var0, new Long(var4));
            return true;
         }
      }
   }
}
