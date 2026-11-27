package net.optifine.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;

public class k {
   private static final Map<Class, Integer> eQd = new HashMap<>();
   private static final Map<String, Integer> eQe = new HashMap<>();
   private static final Map<String, Class> eQf = new HashMap<>();

   public static int aN(Entity var0) {
      return var0 == null ? -1 : s(var0.getClass());
   }

   public static int s(Class var0) {
      Integer var1 = eQd.get(var0);
      return var1 == null ? -1 : var1;
   }

   public static int kc(String var0) {
      Integer var1 = eQe.get(var0);
      return var1 == null ? -1 : var1;
   }

   public static Class kd(String var0) {
      return eQf.get(var0);
   }

   static {
      for (int var0 = 0; var0 < 1000; var0++) {
         Class var1 = net.minecraft.entity.n.eE(var0);
         if (var1 != null) {
            String var2 = net.minecraft.entity.n.eF(var0);
            if (var2 != null) {
               if (eQd.containsKey(var1)) {
                  net.minecraft.src.a.warn("Duplicate entity class: " + var1 + ", id1: " + eQd.get(var1) + ", id2: " + var0);
               }

               if (eQe.containsKey(var2)) {
                  net.minecraft.src.a.warn("Duplicate entity name: " + var2 + ", id1: " + eQe.get(var2) + ", id2: " + var0);
               }

               if (eQf.containsKey(var2)) {
                  net.minecraft.src.a.warn("Duplicate entity name: " + var2 + ", class1: " + eQf.get(var2) + ", class2: " + var1);
               }

               eQd.put(var1, var0);
               eQe.put(var2, var0);
               eQf.put(var2, var1);
            }
         }
      }
   }
}
