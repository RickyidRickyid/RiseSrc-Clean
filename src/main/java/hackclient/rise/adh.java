package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class adh implements adk {
   private static final String[] aEM = new String[]{"clientid", "clientsecret"};

   adh() {
   }

   @Override
   public List<adi> b(adj var1) {
      String[] var2 = var1.rV();
      if (var2.length == 0) {
         return Collections.emptyList();
      } else {
         String var3 = CommandPalette.aQ(var1.rU());
         if (var2.length != 1) {
            return Collections.emptyList();
         } else {
            String var4 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            ArrayList<adi> var5 = new ArrayList<>();

            for (String var9 : aEM) {
               String var10 = var9.toLowerCase(Locale.ROOT);
               if (var4.isEmpty() || var10.startsWith(var4)) {
                  var5.add(new adi(var9, "Spotify setting", ".spotify clientid / .spotify clientsecret", var9, 0, true));
               }
            }

            var5.sort((var2x, var3x) -> {
               String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
               String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
               int var6 = var4x.equals(var4) ? 2 : (var4x.startsWith(var4) ? 1 : 0);
               int var7 = var5x.equals(var4) ? 2 : (var5x.startsWith(var4) ? 1 : 0);
               if (var6 != var7) {
                  return Integer.compare(var7, var6);
               } else {
                  long var8 = CommandPalette.b(var3, 0, var4x);
                  long var10x = CommandPalette.b(var3, 0, var5x);
                  return var8 != var10x ? Long.compare(var10x, var8) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
               }
            });
            return var5;
         }
      }
   }
}
