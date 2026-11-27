package net.optifine.shaders.uniform;

import java.util.HashMap;
import java.util.Map;
import net.optifine.shaders.w;

public class c implements net.optifine.expr.q {
   private final Map<String, net.optifine.expr.l> eMg = new HashMap<>();

   public c(Map<String, net.optifine.expr.l> var1) {
      this.aJr();

      for (String var3 : var1.keySet()) {
         net.optifine.expr.l var4 = (net.optifine.expr.l)var1.get(var3);
         this.a(var3, var4);
      }
   }

   private void aJr() {
      e[] var1 = e.values();

      for (int var2 = 0; var2 < var1.length; var2++) {
         e var3 = var1[var2];
         this.a(this.eMg, var3);
      }

      d[] var8 = d.values();

      for (int var9 = 0; var9 < var8.length; var9++) {
         d var4 = var8[var9];
         this.eMg.put(var4.getName(), var4);
      }

      for (net.minecraft.world.biome.j var11 : net.minecraft.world.biome.j.dJu.values()) {
         String var5 = var11.dKn.trim();
         var5 = "BIOME_" + var5.toUpperCase().replace(' ', '_');
         int var6 = var11.dKE;
         net.optifine.expr.a var7 = new net.optifine.expr.a((float)var6);
         this.a(var5, var7);
      }
   }

   private void a(Map<String, net.optifine.expr.l> var1, e var2) {
      String[] var3 = var2.aJu();
      if (var3 == null) {
         var1.put(var2.getName(), new f(var2));
      } else {
         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            String[] var6 = var2.aJv();
            if (var6 == null) {
               var1.put(var2.getName() + "." + var5, new f(var2, var4));
            } else {
               for (int var7 = 0; var7 < var6.length; var7++) {
                  String var8 = var6[var7];
                  var1.put(var2.getName() + "." + var5 + "." + var8, new f(var2, var4, var7));
               }
            }
         }
      }
   }

   public boolean a(String var1, net.optifine.expr.l var2) {
      if (this.eMg.containsKey(var1)) {
         w.iJ("Expression already defined: " + var1);
         return false;
      } else {
         this.eMg.put(var1, var2);
         return true;
      }
   }

   @Override
   public net.optifine.expr.l id(String var1) {
      return this.eMg.get(var1);
   }

   public boolean jR(String var1) {
      return this.eMg.containsKey(var1);
   }
}
