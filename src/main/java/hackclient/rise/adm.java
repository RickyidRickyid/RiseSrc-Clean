package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class adm implements adk {
   adm() {
   }

   @Override
   public List<adi> b(adj var1) {
      String[] var2 = var1.rV();
      if (var2.length == 0) {
         return Collections.emptyList();
      } else {
         String var3 = CommandPalette.aQ(var1.rU());
         String var4 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
         String var5 = var4 == null ? "" : var4.trim().toLowerCase(Locale.ROOT).replace(" ", "");
         ArrayList<gj> var6 = new ArrayList<>();

         for (gj var8 : a.a.g().eh()) {
            if (var8 != null && (var5.isEmpty() || this.b(var8, var5) > 1)) {
               var6.add(var8);
            }
         }

         var6.sort((var3x, var4x) -> {
            int var5x = this.b(var3x, var5);
            int var6x = this.b(var4x, var5);
            if (var5x != var6x) {
               return Integer.compare(var6x, var5x);
            } else {
               long var7 = this.a(var3, 0, var3x);
               long var9x = this.a(var3, 0, var4x);
               return var7 != var9x ? Long.compare(var9x, var7) : var3x.getName().compareToIgnoreCase(var4x.getName());
            }
         });
         ArrayList var11 = new ArrayList();

         for (gj var9 : var6) {
            String var10 = var9.getName().replace(" ", "");
            var11.add(new adi(var9.getName(), "Module", ".toggle <module>", var10, 0, false));
         }

         return var11;
      }
   }

   private int b(gj var1, String var2) {
      if (var2 != null && !var2.isEmpty()) {
         int var3 = 1;
         var3 = Math.max(var3, this.s(var1.getName(), var2));
         String[] var4 = var1.getAliases();
         if (var4 != null) {
            for (String var8 : var4) {
               var3 = Math.max(var3, this.s(var8, var2));
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   private int s(String var1, String var2) {
      if (var1 == null) {
         return 1;
      } else {
         String var3 = var1.toLowerCase(Locale.ROOT).replace(" ", "");
         if (var3.equals(var2)) {
            return 4;
         } else if (var3.startsWith(var2)) {
            return 3;
         } else {
            return var3.contains(var2) ? 2 : 1;
         }
      }
   }

   private long a(String var1, int var2, gj var3) {
      long var4 = 0L;
      String[] var6 = var3.getAliases();
      if (var6 != null) {
         for (String var10 : var6) {
            if (var10 != null) {
               String var11 = var10.replace(" ", "");
               if (!var11.isEmpty()) {
                  var4 = Math.max(var4, CommandPalette.b(var1, var2, var11));
               }
            }
         }
      }

      String var12 = var3.getName();
      if (var12 != null) {
         String var13 = var12.replace(" ", "");
         if (!var13.isEmpty()) {
            var4 = Math.max(var4, CommandPalette.b(var1, var2, var13));
         }
      }

      return var4;
   }
}
