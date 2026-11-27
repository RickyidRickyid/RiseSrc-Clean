package hackclient.rise;

public class akh {
   public static String b(long var0, boolean var2) {
      if (var0 <= 0L) {
         return var2 ? "0.0s" : "0s";
      } else {
         String var3;
         if (var0 < 60000L) {
            var3 = var2 ? String.format("%.1fs", (double)var0 / 1000.0) : var0 / 1000L + "s";
         } else if (var0 < 3600000L) {
            var3 = var0 / 60000L + "m, " + var0 % 60000L / 1000L + "s";
         } else if (var0 < 86400000L) {
            var3 = var0 / 3600000L + "h, " + var0 % 3600000L / 60000L + "m, " + var0 % 60000L / 1000L + "s";
         } else {
            var3 = var0 / 86400000L + "d, " + var0 % 86400000L / 3600000L + "h, " + var0 % 3600000L / 60000L + "m, " + var0 % 60000L / 1000L + "s";
         }

         return var3;
      }
   }
}
