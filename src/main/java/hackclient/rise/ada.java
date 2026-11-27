package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class ada implements adk {
   private static final String[] aEx = new String[]{"save", "load", "list", "folder", "create"};

   ada() {
   }

   @Override
   public void a(adj var1) {
      try {
         a.a.p().update();
      } catch (Throwable var2) {
      }
   }

   @Override
   public List<adi> b(adj var1) {
      String[] var2 = var1.rV();
      if (var2.length == 0) {
         return Collections.emptyList();
      } else {
         String var3 = CommandPalette.aQ(var1.rU());
         if (var2.length == 1) {
            String var12 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            ArrayList<adi> var13 = new ArrayList<>();

            for (String var17 : aEx) {
               String var18 = var17.toLowerCase(Locale.ROOT);
               if (var12.isEmpty() || var18.startsWith(var12)) {
                  boolean var11 = var18.equals("save") || var18.equals("load") || var18.equals("create");
                  var13.add(new adi(var17, "Config subcommand", ".config " + String.join("/", aEx), var17, 0, var11));
               }
            }

            var13.sort((var2x, var3x) -> {
               String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
               String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
               int var6x = var4x.equals(var12) ? 2 : (var4x.startsWith(var12) ? 1 : 0);
               int var7 = var5x.equals(var12) ? 2 : (var5x.startsWith(var12) ? 1 : 0);
               if (var6x != var7) {
                  return Integer.compare(var7, var6x);
               } else {
                  long var8x = CommandPalette.b(var3, 0, var4x);
                  long var10x = CommandPalette.b(var3, 0, var5x);
                  return var8x != var10x ? Long.compare(var10x, var8x) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
               }
            });
            return var13;
         } else {
            String var4 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            if (!var4.equals("load") && !var4.equals("save") && !var4.equals("create")) {
               return Collections.emptyList();
            } else {
               String var5 = var2[1] == null ? "" : var2[1].toLowerCase(Locale.ROOT);
               ArrayList<adi> var6 = new ArrayList<>();

               for (agg var8 : a.a.p()) {
                  String var9 = var8.tt().getName().replace(".json", "");
                  String var10 = var9.toLowerCase(Locale.ROOT);
                  if (var5.isEmpty() || var10.startsWith(var5)) {
                     var6.add(new adi(var9, "Config", ".config " + var4 + " " + var9, var9, 1, false));
                  }
               }

               if (!var6.isEmpty()) {
                  var6.sort((var2x, var3x) -> {
                     String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                     String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                     boolean var6x = !var5.isEmpty() && var4x.equals(var5);
                     boolean var7 = !var5.isEmpty() && var5x.equals(var5);
                     if (var6x != var7) {
                        return var6x ? -1 : 1;
                     } else {
                        long var8x = CommandPalette.b(var3, 1, var4x);
                        long var10x = CommandPalette.b(var3, 1, var5x);
                        return var8x != var10x ? Long.compare(var10x, var8x) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
                     }
                  });
               }

               return var6;
            }
         }
      }
   }
}
