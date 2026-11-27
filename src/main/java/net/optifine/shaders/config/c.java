package net.optifine.shaders.config;

import java.util.Map;

public class c implements net.optifine.expr.q {
   private Map<String, String> eJq = null;

   public c(Map<String, String> var1) {
      this.eJq = var1;
   }

   @Override
   public net.optifine.expr.l id(String var1) {
      String var2 = "defined_";
      if (var1.startsWith("defined_")) {
         String var5 = var1.substring("defined_".length());
         return this.eJq.containsKey(var5) ? new net.optifine.expr.g(net.optifine.expr.k.emk, null) : new net.optifine.expr.g(net.optifine.expr.k.eml, null);
      } else {
         while (this.eJq.containsKey(var1)) {
            String var3 = this.eJq.get(var1);
            if (var3 == null || var3.equals(var1)) {
               break;
            }

            var1 = var3;
         }

         int var4 = net.minecraft.src.a.x(var1, Integer.MIN_VALUE);
         if (var4 == Integer.MIN_VALUE) {
            net.minecraft.src.a.warn("Unknown macro value: " + var1);
            return new net.optifine.expr.a(0.0F);
         } else {
            return new net.optifine.expr.a((float)var4);
         }
      }
   }
}
