package net.minecraft.util;

import hackclient.rise.agm;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class ct {
   private static final Pattern dDx = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

   public static String hU(int var0) {
      int var1 = var0 / 20;
      int var2 = var1 / 60;
      var1 %= 60;
      return var1 < 10 ? var2 + ":0" + var1 : var2 + ":" + var1;
   }

   public static String gu(String var0) {
      return dDx.matcher(var0).replaceAll("");
   }

   public static boolean cX(String var0) {
      return StringUtils.isEmpty(var0);
   }

   public static String b(agm var0, String var1, double var2) {
      double var4 = 0.0;
      int var6 = 0;
      StringBuilder var7 = new StringBuilder();

      while (var4 < var2 && var6 < var1.length()) {
         String var8 = String.valueOf(var1.charAt(var6));
         var4 += (double)var0.bQ(var8);
         var6++;
         var7.append(var8);
      }

      return var7.toString();
   }
}
