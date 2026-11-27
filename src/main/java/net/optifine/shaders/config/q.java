package net.optifine.shaders.config;

import java.util.HashMap;
import java.util.Map;

public class q implements net.optifine.expr.q {
   private final Map<String, b> eKV = new HashMap<>();

   public q(o[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         o var3 = var1[var2];
         if (var3 instanceof t var4) {
            b var5 = new b(var4);
            this.eKV.put(var3.getName(), var5);
         }
      }
   }

   @Override
   public net.optifine.expr.l id(String var1) {
      return this.eKV.get(var1);
   }
}
