package net.optifine.player;

import java.util.HashMap;
import java.util.Map;
import net.optifine.http.l;

public class g {
   private static Map epr = null;
   private static final boolean eps = Boolean.getBoolean("player.models.reload");
   private static long ept = System.currentTimeMillis();

   public static void a(net.minecraft.client.model.f var0, net.minecraft.client.entity.a var1, float var2, float var3) {
      d var4 = i(var1);
      if (var4 != null) {
         var4.a(var0, var1, var2, var3);
      }
   }

   public static synchronized d i(net.minecraft.client.entity.a var0) {
      if (eps && System.currentTimeMillis() > ept + 5000L) {
         net.minecraft.client.entity.c var1 = net.minecraft.client.d.BL().bki;
         if (var1 != null) {
            a(var1.DT(), null);
            ept = System.currentTimeMillis();
         }
      }

      String var6 = var0.DT();
      if (var6 == null) {
         return null;
      } else {
         d var2 = (d)aEf().get(var6);
         if (var2 == null) {
            var2 = new d();
            aEf().put(var6, var2);
            f var3 = new f(var6);
            String var4 = l.aDS() + "/users/" + var6 + ".cfg";
            net.optifine.http.a var5 = new net.optifine.http.a(var4, var3);
            var5.start();
         }

         return var2;
      }
   }

   public static synchronized void a(String var0, d var1) {
      aEf().put(var0, var1);
   }

   private static Map aEf() {
      if (epr == null) {
         epr = new HashMap();
      }

      return epr;
   }
}
