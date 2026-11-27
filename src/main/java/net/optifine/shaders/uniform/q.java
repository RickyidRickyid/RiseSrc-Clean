package net.optifine.shaders.uniform;

import java.util.HashMap;
import java.util.Map;
import net.optifine.util.ai;

public class q {
   private static final Map<Integer, ai> eNX = new HashMap<>();
   private static final net.optifine.util.i eNY = new net.optifine.util.i(1);

   public static float b(int var0, float var1, float var2, float var3) {
      synchronized (eNX) {
         Integer var5 = var0;
         ai var6 = eNX.get(var5);
         if (var6 == null) {
            var6 = new ai(var1, var2, var3);
            eNX.put(var5, var6);
         }

         return var6.P(var1, var2, var3);
      }
   }

   public static int aJD() {
      synchronized (eNY) {
         return eNY.aJP();
      }
   }

   public static void aJE() {
      synchronized (eNX) {
         eNX.clear();
      }
   }
}
