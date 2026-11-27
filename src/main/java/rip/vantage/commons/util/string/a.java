package rip.vantage.commons.util.string;

import java.util.Arrays;

public class a {
   public static double aH(String var0, String var1) {
      int var2 = var0.length();
      int var3 = var1.length();
      int[][] var4 = new int[var2 + 1][var3 + 1];

      for (int var5 = 0; var5 <= var2; var5++) {
         for (int var6 = 0; var6 <= var3; var6++) {
            if (var5 == 0) {
               var4[var5][var6] = var6;
            } else if (var6 == 0) {
               var4[var5][var6] = var5;
            } else {
               var4[var5][var6] = w(
                  var4[var5 - 1][var6 - 1] + a(var0.charAt(var5 - 1), var1.charAt(var6 - 1)), var4[var5 - 1][var6] + 1, var4[var5][var6 - 1] + 1
               );
            }
         }
      }

      int var7 = Math.max(var2, var3);
      return 1.0 - (double)var4[var2][var3] / (double)var7;
   }

   private static int a(char var0, char var1) {
      return var0 == var1 ? 0 : 1;
   }

   private static int w(int... var0) {
      return Arrays.stream(var0).min().orElse(Integer.MAX_VALUE);
   }
}
