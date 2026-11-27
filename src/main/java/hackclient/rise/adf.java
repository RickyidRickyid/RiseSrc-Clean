package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class adf implements adk {
   adf() {
   }

   @Override
   public List<adi> b(adj var1) {
      String[] var2 = var1.rV();
      if (var2.length == 0) {
         return Collections.emptyList();
      } else {
         String var3 = CommandPalette.aQ(var1.rU());
         if (var2.length == 1) {
            String var16 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            String var17 = var16.trim().toLowerCase(Locale.ROOT).replace(" ", "");
            ArrayList<gj> var19 = new ArrayList<>();

            for (gj var25 : a.a.g().eh()) {
               if (var25 != null && (var17.isEmpty() || b(var25, var17) > 1)) {
                  var19.add(var25);
               }
            }

            var19.sort((var2x, var3x) -> {
               int var4x = b(var2x, var17);
               int var5x = b(var3x, var17);
               if (var4x != var5x) {
                  return Integer.compare(var5x, var4x);
               } else {
                  long var6x = a(var3, 0, var2x);
                  long var8x = a(var3, 0, var3x);
                  return var6x != var8x ? Long.compare(var8x, var6x) : var2x.getName().compareToIgnoreCase(var3x.getName());
               }
            });
            ArrayList var22 = new ArrayList();

            for (gj var29 : var19) {
               String var32 = var29.getName();
               String var36 = var32.replace(" ", "");
               var22.add(new adi(var32, aho.cf(var29.getModuleInfo().description()), var29.getModuleInfo().category().getName(), var36, 0, true));
            }

            return var22;
         } else {
            String var4 = var2[0];
            gj var5 = a.a.g().q(var4);
            if (var5 == null) {
               return Collections.emptyList();
            } else if (var2.length == 2) {
               String var18 = var2[1] == null ? "" : var2[1].toLowerCase(Locale.ROOT);
               ArrayList<adi> var20 = new ArrayList<>();

               for (Value var27 : var5.getAllValues()) {
                  if (var27.xp() == null || !var27.xp().getAsBoolean()) {
                     String var30 = var27.getName();
                     String var34 = var30.replace(" ", "");
                     String var38 = var34.toLowerCase(Locale.ROOT);
                     if (var18.isEmpty() || var38.startsWith(var18)) {
                        String var41;
                        boolean var44;
                        if (var27 instanceof NumberValue) {
                           var41 = "Number";
                           var44 = true;
                        } else if (var27 instanceof BooleanValue) {
                           var41 = "Boolean";
                           var44 = true;
                        } else if (var27 instanceof BooleanModeValue) {
                           var41 = "Mode";
                           var44 = true;
                        } else if (var27 instanceof StringValue) {
                           var41 = "String";
                           var44 = true;
                        } else {
                           var41 = "Value";
                           var44 = true;
                        }

                        var20.add(new adi(var30, var5.getName() + " setting", var41, var34, 1, var44));
                     }
                  }
               }

               BooleanModeValue var24 = a(var5);
               if (var24 != null) {
                  String var28 = var18;

                  for (aks var35 : var24.xH()) {
                     String var39 = var35.getName();
                     String var42 = var39.toLowerCase(Locale.ROOT);
                     if (var28.isEmpty() || var42.startsWith(var28)) {
                        String var45 = var39.replace(" ", "");
                        var20.add(new adi(var39, "Mode", "Mode for " + var5.getName(), var45, 1, false));
                     }
                  }
               }

               var20.sort((var2x, var3x) -> {
                  String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                  String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                  int var6x = var4x.equals(var18) ? 2 : (!var18.isEmpty() && var4x.startsWith(var18) ? 1 : 0);
                  int var7x = var5x.equals(var18) ? 2 : (!var18.isEmpty() && var5x.startsWith(var18) ? 1 : 0);
                  if (var6x != var7x) {
                     return Integer.compare(var7x, var6x);
                  } else {
                     long var8x = CommandPalette.b(var3, 1, var4x);
                     long var10x = CommandPalette.b(var3, 1, var5x);
                     return var8x != var10x ? Long.compare(var10x, var8x) : var2x.aEN.compareToIgnoreCase(var3x.aEN);
                  }
               });
               return var20;
            } else if (var2.length >= 3) {
               String var6 = var2[1];
               String var7 = var2[2] == null ? "" : var2[2].toLowerCase(Locale.ROOT);
               Value var8 = c(var5, var6);
               if (var8 == null) {
                  return Collections.emptyList();
               } else {
                  ArrayList<adi> var9 = new ArrayList<>();
                  if (var8 instanceof BooleanModeValue var10) {
                     for (aks var12 : var10.xH()) {
                        String var13 = var12.getName();
                        String var14 = var13.toLowerCase(Locale.ROOT);
                        if (var7.isEmpty() || var14.startsWith(var7)) {
                           String var15 = var13.replace(" ", "");
                           var9.add(new adi(var13, var5.getName() + " mode", "Modes", var15, 2, false));
                        }
                     }
                  } else if (var8 instanceof BooleanValue) {
                     for (String var43 : new String[]{"true", "false"}) {
                        if (var7.isEmpty() || var43.startsWith(var7)) {
                           var9.add(new adi(var43, var5.getName() + " flag", "Boolean", var43, 2, false));
                        }
                     }
                  }

                  var9.sort((var2x, var3x) -> {
                     String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                     String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                     int var6x = var4x.equals(var7) ? 2 : (!var7.isEmpty() && var4x.startsWith(var7) ? 1 : 0);
                     int var7x = var5x.equals(var7) ? 2 : (!var7.isEmpty() && var5x.startsWith(var7) ? 1 : 0);
                     if (var6x != var7x) {
                        return Integer.compare(var7x, var6x);
                     } else {
                        long var8x = CommandPalette.b(var3, 2, var4x);
                        long var10x = CommandPalette.b(var3, 2, var5x);
                        return var8x != var10x ? Long.compare(var10x, var8x) : var2x.aEN.compareToIgnoreCase(var3x.aEN);
                     }
                  });
                  return var9;
               }
            } else {
               return Collections.emptyList();
            }
         }
      }
   }

   private static int b(gj var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         int var2 = 1;
         var2 = Math.max(var2, s(var0.getName(), var1));
         String[] var3 = var0.getAliases();
         if (var3 != null) {
            for (String var7 : var3) {
               var2 = Math.max(var2, s(var7, var1));
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   private static int s(String var0, String var1) {
      if (var0 == null) {
         return 1;
      } else {
         String var2 = var0.toLowerCase(Locale.ROOT).replace(" ", "");
         if (var2.equals(var1)) {
            return 4;
         } else if (var2.startsWith(var1)) {
            return 3;
         } else {
            return var2.contains(var1) ? 2 : 1;
         }
      }
   }

   private static long a(String var0, int var1, gj var2) {
      long var3 = 0L;
      String[] var5 = var2.getAliases();
      if (var5 != null) {
         for (String var9 : var5) {
            if (var9 != null) {
               String var10 = var9.replace(" ", "");
               if (!var10.isEmpty()) {
                  var3 = Math.max(var3, CommandPalette.b(var0, var1, var10));
               }
            }
         }
      }

      String var11 = var2.getName();
      if (var11 != null) {
         String var12 = var11.replace(" ", "");
         if (!var12.isEmpty()) {
            var3 = Math.max(var3, CommandPalette.b(var0, var1, var12));
         }
      }

      return var3;
   }

   private static BooleanModeValue a(gj var0) {
      BooleanModeValue var1 = null;

      for (Value var3 : var0.getAllValues()) {
         if (var3 instanceof BooleanModeValue var4) {
            if ("mode".equalsIgnoreCase(var3.getName())) {
               return var4;
            }

            if (var1 == null) {
               var1 = var4;
            }
         }
      }

      return var1;
   }

   private static Value<?> c(gj var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);

      for (Value var4 : var0.getAllValues()) {
         if (var4.xp() == null || !var4.xp().getAsBoolean()) {
            String var5 = var4.getName();
            if (var5.equalsIgnoreCase(var1)) {
               return var4;
            }

            String var6 = var5.replace(" ", "").toLowerCase(Locale.ROOT);
            if (var6.equals(var2)) {
               return var4;
            }
         }
      }

      return null;
   }
}
