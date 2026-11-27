package net.optifine.entity.model;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class e {
   private static final Map<String, h> ejx = aCT();

   private static Map<String, h> aCT() {
      LinkedHashMap var0 = new LinkedHashMap();
      a(var0, new i());
      a(var0, new k());
      a(var0, new m());
      a(var0, new n());
      a(var0, new p());
      a(var0, new s());
      a(var0, new t());
      a(var0, new u());
      a(var0, new v());
      a(var0, new x());
      a(var0, new y());
      a(var0, new z());
      a(var0, new aa());
      a(var0, new ab());
      a(var0, new ae());
      a(var0, new af());
      a(var0, new ag());
      a(var0, new ah());
      a(var0, new ai());
      a(var0, new ak());
      a(var0, new aj());
      a(var0, new al());
      a(var0, new am());
      a(var0, new an());
      a(var0, new ao());
      a(var0, new aq());
      a(var0, new ar());
      a(var0, new au());
      a(var0, new av());
      a(var0, new aw());
      a(var0, new ax());
      a(var0, new ay());
      a(var0, new az());
      a(var0, new ba());
      a(var0, new bb());
      a(var0, new bc());
      a(var0, new bd());
      a(var0, new be());
      a(var0, new bf());
      a(var0, new as());
      a(var0, new j());
      a(var0, new o());
      a(var0, new q());
      a(var0, new r());
      a(var0, new w());
      a(var0, new ac());
      a(var0, new ad());
      a(var0, new at());
      return var0;
   }

   private static void a(Map<String, h> var0, h var1) {
      a(var0, var1, var1.getName());
      String[] var2 = var1.getAliases();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            a(var0, var1, var4);
         }
      }

      net.minecraft.client.model.d var8 = var1.aCZ();
      String[] var9 = var1.aDa();

      for (int var5 = 0; var5 < var9.length; var5++) {
         String var6 = var9[var5];
         net.minecraft.client.model.ag var7 = var1.a(var8, var6);
         if (var7 == null) {
            net.minecraft.src.a.warn("Model renderer not found, model: " + var1.getName() + ", name: " + var6);
         }
      }
   }

   private static void a(Map<String, h> var0, h var1, String var2) {
      if (var0.containsKey(var2)) {
         net.minecraft.src.a.warn("Model adapter already registered for id: " + var2 + ", class: " + var1.Ob().getName());
      }

      var0.put(var2, var1);
   }

   public static h hZ(String var0) {
      return ejx.get(var0);
   }

   public static String[] aCU() {
      Set var0 = ejx.keySet();
      return var0.toArray(new String[var0.size()]);
   }
}
