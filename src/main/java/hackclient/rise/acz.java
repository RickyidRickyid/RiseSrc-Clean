package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class acz implements adk {
   private static final String[] aEw = new String[]{"up", "down", "forward", "back", "left", "right"};

   acz() {
   }

   @Override
   public List<adi> b(adj var1) {
      String[] var2 = var1.rV();
      if (var2.length == 0) {
         return Collections.emptyList();
      } else {
         String var3 = CommandPalette.aQ(var1.rU());
         String var4 = var1.rU().toLowerCase(Locale.ROOT);
         if (!var4.equals("vclip") && !var4.equals("hclip")) {
            if (!var4.equals("clip")) {
               return Collections.emptyList();
            } else if (var2.length != 1) {
               return Collections.emptyList();
            } else {
               String var5 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
               ArrayList<adi> var6 = new ArrayList<>();

               for (String var10 : aEw) {
                  String var11 = var10.toLowerCase(Locale.ROOT);
                  if (var5.isEmpty() || var11.startsWith(var5)) {
                     var6.add(new adi(var10, "Clip direction", ".clip <up/down/forward/back/left/right> <amount>", var10, 0, true));
                  }
               }

               var6.sort((var2x, var3x) -> {
                  String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                  String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                  int var6x = var4x.equals(var5) ? 2 : (var4x.startsWith(var5) ? 1 : 0);
                  int var7 = var5x.equals(var5) ? 2 : (var5x.startsWith(var5) ? 1 : 0);
                  if (var6x != var7) {
                     return Integer.compare(var7, var6x);
                  } else {
                     long var8 = CommandPalette.b(var3, 0, var4x);
                     long var10x = CommandPalette.b(var3, 0, var5x);
                     return var8 != var10x ? Long.compare(var10x, var8) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
                  }
               });
               return var6;
            }
         } else {
            return Collections.emptyList();
         }
      }
   }
}
