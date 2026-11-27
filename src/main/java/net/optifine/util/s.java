package net.optifine.util;

import java.util.Arrays;
import java.util.HashSet;

public class s {
   public static void a(net.minecraft.client.settings.d[] var0, net.minecraft.client.settings.d[] var1) {
      HashSet var2 = new HashSet();

      for (int var3 = 0; var3 < var1.length; var3++) {
         net.minecraft.client.settings.d var4 = var1[var3];
         var2.add(var4.cO());
      }

      HashSet var7 = new HashSet<>(Arrays.asList(var0));
      Arrays.asList(var1).forEach(var7::remove);

      for (net.minecraft.client.settings.d var5 : var7) {
         Integer var6 = var5.cO();
         if (var2.contains(var6)) {
            var5.eb(0);
         }
      }
   }
}
