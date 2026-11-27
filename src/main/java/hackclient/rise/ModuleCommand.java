package hackclient.rise;

import java.util.Locale;

public final class ModuleCommand extends Command {
   public ModuleCommand() {
      super("command.module.description", "module", "modules");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length < 3) {
         this.error(".module <module> <setting> <value>  or  .module <module> <modeName>");
      } else {
         String var2 = var1[1];
         gj var3 = a.a.g().q(var2);
         if (var3 == null) {
            ChatUtil.b(aho.cf("command.bind.invalidmodule"));
         } else {
            String var4 = var1[2];
            Value var5 = this.a(var3, var4);
            if (var5 != null) {
               if (var1.length < 4) {
                  this.error(".module " + var2 + " " + var4 + " <value>");
               } else {
                  String var11 = a(var1, 3);

                  try {
                     this.a(var5, var11);
                     ChatUtil.b("Set " + var3.getName() + "." + var5.getName() + " to " + var11);
                  } catch (IllegalArgumentException var9) {
                     ChatUtil.b(var9.getMessage());
                  }
               }
            } else {
               BooleanModeValue var6 = this.a(var3);
               if (var6 == null) {
                  this.error(".module " + var2 + " <setting> <value>");
               } else {
                  String var7 = a(var1, 2);

                  try {
                     this.a(var6, var7);
                     ChatUtil.b("Set " + var3.getName() + " mode to " + var7);
                  } catch (IllegalArgumentException var10) {
                     ChatUtil.b(var10.getMessage());
                  }
               }
            }
         }
      }
   }

   private BooleanModeValue a(gj var1) {
      BooleanModeValue var2 = null;

      for (Value var4 : var1.getAllValues()) {
         if (var4 instanceof BooleanModeValue var5) {
            if ("mode".equalsIgnoreCase(var4.getName())) {
               return var5;
            }

            if (var2 == null) {
               var2 = var5;
            }
         }
      }

      return var2;
   }

   private Value<?> a(gj var1, String var2) {
      String var3 = var2.toLowerCase(Locale.ROOT);

      for (Value var5 : var1.getAllValues()) {
         if (var5.xp() == null || !var5.xp().getAsBoolean()) {
            String var6 = var5.getName();
            if (var6.equalsIgnoreCase(var2)) {
               return var5;
            }

            String var7 = var6.replace(" ", "").toLowerCase(Locale.ROOT);
            if (var7.equals(var3)) {
               return var5;
            }
         }
      }

      return null;
   }

   private void a(Value<?> var1, String var2) {
      if (var1 instanceof NumberValue var16) {
         try {
            double var18 = Double.parseDouble(var2);
            double var19 = var16.xz().doubleValue();
            double var21 = var16.xA().doubleValue();
            if (!(var18 < var19) && !(var18 > var21)) {
               var16.n(Double.valueOf(var18));
            } else {
               throw new IllegalArgumentException("Value out of range [" + var19 + ", " + var21 + "]");
            }
         } catch (NumberFormatException var13) {
            throw new IllegalArgumentException("Invalid number \"" + var2 + "\"");
         }
      } else if (var1 instanceof BooleanValue var15) {
         String var17 = var2.toLowerCase(Locale.ROOT);
         if (!var17.equals("true") && !var17.equals("1") && !var17.equals("on")) {
            if (!var17.equals("false") && !var17.equals("0") && !var17.equals("off")) {
               throw new IllegalArgumentException("Expected true/false for " + var1.getName());
            }

            var15.c(false);
         } else {
            var15.c(true);
         }
      } else if (!(var1 instanceof BooleanModeValue var3)) {
         if (var1 instanceof StringValue var14) {
            var14.n(var2);
         } else {
            var1.m(var2);
         }
      } else {
         String var4 = var2.toLowerCase(Locale.ROOT);
         String var5 = var4.replace(" ", "");
         aks var6 = null;
         aks var7 = null;

         for (aks var9 : var3.xH()) {
            String var10 = var9.getName();
            String var11 = var10.toLowerCase(Locale.ROOT);
            String var12 = var11.replace(" ", "");
            if (var11.equals(var4) || var12.equals(var5)) {
               var6 = var9;
               break;
            }

            if (var7 == null && (var11.startsWith(var4) || var12.startsWith(var5))) {
               var7 = var9;
            }
         }

         aks var20 = var6 != null ? var6 : var7;
         if (var20 == null) {
            throw new IllegalArgumentException("Unknown mode \"" + var2 + "\"");
         } else {
            var3.c(var20);
         }
      }
   }

   private static String a(String[] var0, int var1) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         StringBuilder var2 = new StringBuilder();

         for (int var3 = var1; var3 < var0.length; var3++) {
            String var4 = var0[var3];
            if (var4 != null) {
               var4 = var4.trim();
               if (!var4.isEmpty()) {
                  if (var2.length() > 0) {
                     var2.append(' ');
                  }

                  var2.append(var4);
               }
            }
         }

         return var2.toString();
      } else {
         return "";
      }
   }
}
