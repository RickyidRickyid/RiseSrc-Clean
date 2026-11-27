package hackclient.rise;

import com.alan.clients.script.ScriptManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class adg implements adk {
   private static final String[] aEL = new String[]{"load", "reload", "unload", "disablesecurity", "enablesecurity", "download", "install", "folder"};

   adg() {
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
            ArrayList<adi> var17 = new ArrayList<>();

            for (String var21 : aEL) {
               String var22 = var21.toLowerCase(Locale.ROOT);
               if (var16.isEmpty() || var22.startsWith(var16)) {
                  var17.add(new adi(var21, "Script action", "load/reload/unload/disablesecurity/enablesecurity/download/install/folder", var21, 0, true));
               }
            }

            var17.sort((var2x, var3x) -> {
               String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
               String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
               int var6x = var4x.equals(var16) ? 2 : (var4x.startsWith(var16) ? 1 : 0);
               int var7x = var5x.equals(var16) ? 2 : (var5x.startsWith(var16) ? 1 : 0);
               if (var6x != var7x) {
                  return Integer.compare(var7x, var6x);
               } else {
                  long var8x = CommandPalette.b(var3, 0, var4x);
                  long var10 = CommandPalette.b(var3, 0, var5x);
                  return var8x != var10 ? Long.compare(var10, var8x) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
               }
            });
            return var17;
         } else {
            String var4 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            if (!var4.equals("load") && !var4.equals("unload") && !var4.equals("download") && !var4.equals("install")) {
               return Collections.emptyList();
            } else {
               String var5 = var2[1] == null ? "" : var2[1].toLowerCase(Locale.ROOT);
               ArrayList<adi> var6 = new ArrayList<>();

               try {
                  File var7 = ScriptManager.SCRIPT_DIRECTORY;
                  if (var7.exists()) {
                     File[] var8 = var7.listFiles((var0, var1x) -> var1x != null && var1x.toLowerCase(Locale.ENGLISH).endsWith(".js"));
                     if (var8 != null) {
                        for (File var12 : var8) {
                           String var13 = var12.getName().replace(".js", "");
                           String var14 = var13.toLowerCase(Locale.ROOT);
                           if (var5.isEmpty() || var14.startsWith(var5)) {
                              var6.add(new adi(var13, "Script", ".script " + var4 + " " + var13, var13, 1, false));
                           }
                        }
                     }
                  }
               } catch (Throwable var15) {
               }

               var6.sort((var2x, var3x) -> {
                  String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                  String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                  boolean var6x = !var5.isEmpty() && var4x.equals(var5);
                  boolean var7x = !var5.isEmpty() && var5x.equals(var5);
                  if (var6x != var7x) {
                     return var6x ? -1 : 1;
                  } else {
                     long var8x = CommandPalette.b(var3, 1, var4x);
                     long var10 = CommandPalette.b(var3, 1, var5x);
                     return var8x != var10 ? Long.compare(var10, var8x) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
                  }
               });
               return var6;
            }
         }
      }
   }
}
