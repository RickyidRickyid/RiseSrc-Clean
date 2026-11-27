package hackclient.rise;

import java.util.Locale;

final class adb {
   final String aEy;
   private final String[] aEz;
   final String aEA;
   private final String aEB;
   final String aEC;
   final String aED;
   double aEE;

   adb(Command var1) {
      this.aEz = var1.getExpressions();
      this.aEy = this.aEz.length == 0 ? "" : this.aEz[0];
      this.aEA = aho.cf(var1.getDescription());
      this.aEB = this.aEA.toLowerCase(Locale.ROOT);
      this.aEC = aV(var1.getDescription());
      this.aED = c(this.aEz);
   }

   double aU(String var1) {
      if (var1.isEmpty()) {
         return 1.0;
      } else {
         double var2 = 0.0;
         String var4 = this.aEy.toLowerCase(Locale.ROOT);
         if (var4.startsWith(var1)) {
            var2 += 6.0;
         } else if (var4.contains(var1)) {
            var2 += Math.max(0.0, 4.0 - (double)var4.indexOf(var1) * 0.1);
         }

         for (int var5 = 1; var5 < this.aEz.length; var5++) {
            String var6 = this.aEz[var5].toLowerCase(Locale.ROOT);
            if (var6.startsWith(var1)) {
               var2 += 3.0;
            } else if (var6.contains(var1)) {
               var2 += Math.max(0.0, 2.0 - (double)var6.indexOf(var1) * 0.05);
            }
         }

         if (this.aEB.contains(var1)) {
            var2++;
         }

         return var2;
      }
   }

   private static String aV(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.endsWith(".description") ? var0.replace(".description", ".usage") : var0 + ".usage";
         String var2 = aho.cf(var1);
         return var1.equals(var2) ? null : var2;
      }
   }

   private static String c(String[] var0) {
      if (var0.length <= 1) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 1; var2 < Math.min(var0.length, 4); var2++) {
            if (var1.length() > 0) {
               var1.append(", ");
            }

            var1.append(var0[var2]);
         }

         return var1.toString();
      }
   }
}
