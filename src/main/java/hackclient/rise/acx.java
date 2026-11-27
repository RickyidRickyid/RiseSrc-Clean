package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

final class acx implements adk {
   acx() {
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
      if (var1.rV().length != 0 && var1.rV().length <= 1) {
         String var2 = CommandPalette.aQ(var1.rU());
         String var3 = var1.rV()[0].toLowerCase(Locale.ROOT);
         var var4 = a.a.t().aP();
         var var5 = new ArrayList<acy>();
         var var6 = new HashSet();

         for (p var8 : var4) {
            if (var8 != null && this.b(var8, var3)) {
               String var9 = this.b(var8);
               if (var9 != null) {
                  var9 = var9.replace(" ", "");
                  String var10 = var9.toLowerCase(Locale.ROOT);
                  if (var6.add(var10)) {
                     String var11 = this.c(var8);
                     String var12 = this.d(var8);
                     var5.add(new acy(var8, var9, var11, var12));
                  }
               }
            }
         }

         var5.sort((var3x, var4x) -> {
            int var5x = this.a(var3x.rQ(), var3);
            int var6x = this.a(var4x.rQ(), var3);
            if (var5x != var6x) {
               return Integer.compare(var6x, var5x);
            } else {
               long var7 = this.a(var2, 0, var3x.rQ(), var3x.rR());
               long var9x = this.a(var2, 0, var4x.rQ(), var4x.rR());
               if (var7 != var9x) {
                  return Long.compare(var9x, var7);
               } else {
                  String var11x = var3x.rR().toLowerCase(Locale.ROOT);
                  String var12x = var4x.rR().toLowerCase(Locale.ROOT);
                  if (var11x.length() != var12x.length()) {
                     return Integer.compare(var11x.length(), var12x.length());
                  } else {
                     String var13x = var3x.rQ().getName() == null ? var3x.rR() : var3x.rQ().getName();
                     String var14x = var4x.rQ().getName() == null ? var4x.rR() : var4x.rQ().getName();
                     return var13x.compareToIgnoreCase(var14x);
                  }
               }
            }
         });
         var var13 = new ArrayList();

         for (int var14 = 0; var14 < Math.min(80, var5.size()); var14++) {
            acy var16 = (acy)var5.get(var14);
            String var17 = var16.rQ().getName() == null ? var16.rR() : var16.rQ().getName();
            var13.add(new adi(var17, var16.rS(), var16.rT(), var16.rR(), 0, true));
         }

         return var13;
      } else {
         return Collections.emptyList();
      }
   }

   private int a(p var1, String var2) {
      if (var2 == null) {
         var2 = "";
      }

      String var3 = var2.trim().toLowerCase(Locale.ROOT).replace(" ", "");
      if (var3.isEmpty()) {
         return 0;
      } else {
         int var4 = 1;
         var4 = Math.max(var4, this.s(var1.getName(), var3));
         String[] var5 = var1.getAliases();
         if (var5 != null) {
            for (String var9 : var5) {
               var4 = Math.max(var4, this.s(var9, var3));
            }
         }

         return var4;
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

   private long a(String var1, int var2, p var3, String var4) {
      long var5 = 0L;
      if (var4 != null) {
         var5 = Math.max(var5, CommandPalette.b(var1, var2, var4));
      }

      String[] var7 = var3.getAliases();
      if (var7 != null) {
         for (String var11 : var7) {
            if (var11 != null) {
               String var12 = var11.replace(" ", "");
               if (!var12.isEmpty()) {
                  var5 = Math.max(var5, CommandPalette.b(var1, var2, var12));
               }
            }
         }
      }

      String var13 = var3.getName();
      if (var13 != null) {
         String var14 = var13.replace(" ", "");
         if (!var14.isEmpty()) {
            var5 = Math.max(var5, CommandPalette.b(var1, var2, var14));
         }
      }

      return var5;
   }

   private boolean b(p var1, String var2) {
      if (var2.isEmpty()) {
         return true;
      } else {
         String var3 = var1.getName() == null ? "" : var1.getName().toLowerCase(Locale.ROOT);
         if (var3.contains(var2)) {
            return true;
         } else {
            String[] var4 = var1.getAliases();
            if (var4 != null) {
               for (String var8 : var4) {
                  if (var8 != null && var8.toLowerCase(Locale.ROOT).contains(var2)) {
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   private String b(p var1) {
      String[] var2 = var1.getAliases();
      if (var2 != null && var2.length != 0) {
         String var3 = null;

         for (String var7 : var2) {
            if (var7 != null && !var7.trim().isEmpty()) {
               if (!var7.contains(" ")) {
                  var3 = var7;
                  break;
               }

               if (var3 == null) {
                  var3 = var7;
               }
            }
         }

         return var3 != null ? var3 : var1.getName();
      } else {
         return var1.getName();
      }
   }

   private String c(p var1) {
      if (var1 instanceof gj var2) {
         String var3 = aho.cf(var2.getModuleInfo().category().getName());
         return var3 + " • Module";
      } else {
         return var1 instanceof agg ? "Config" : "Bindable";
      }
   }

   private String d(p var1) {
      int var2 = var1.getKey();
      return var2 == 0 ? aho.cf("ui.command.palette.bind.meta.unbound") : String.format(aho.cf("ui.command.palette.bind.meta.bound"), BindCommand.b(var2));
   }
}
