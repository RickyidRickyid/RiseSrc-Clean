package hackclient.rise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.entity.player.EntityPlayer;

final class adl implements adk {
   private static final String[] aEW = new String[]{"add", "remove"};

   adl() {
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

            for (String var17 : aEW) {
               String var18 = var17.toLowerCase(Locale.ROOT);
               if (var12.isEmpty() || var18.startsWith(var12)) {
                  var13.add(new adi(var17, "Target subcommand", ".target <add/remove> <player>", var17, 0, true));
               }
            }

            var13.sort((var2x, var3x) -> {
               String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
               String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
               int var6x = var4x.equals(var12) ? 2 : (var4x.startsWith(var12) ? 1 : 0);
               int var7x = var5x.equals(var12) ? 2 : (var5x.startsWith(var12) ? 1 : 0);
               if (var6x != var7x) {
                  return Integer.compare(var7x, var6x);
               } else {
                  long var8 = CommandPalette.b(var3, 0, var4x);
                  long var10x = CommandPalette.b(var3, 0, var5x);
                  return var8 != var10x ? Long.compare(var10x, var8) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
               }
            });
            return var13;
         } else {
            String var4 = var2[0] == null ? "" : var2[0].toLowerCase(Locale.ROOT);
            if (!var4.equals("add") && !var4.equals("remove")) {
               return Collections.emptyList();
            } else {
               String var5 = var2[1] == null ? "" : var2[1].toLowerCase(Locale.ROOT);
               ArrayList<adi> var6 = new ArrayList<>();
               net.minecraft.client.d var7 = net.minecraft.client.d.BL();
               if (var7.bkd == null) {
                  return Collections.emptyList();
               } else {
                  for (EntityPlayer var9 : var7.bkd.dGo) {
                     String var10 = var9.yH();
                     String var11 = var10.toLowerCase(Locale.ROOT);
                     if ((var5.isEmpty() || var11.startsWith(var5)) && (!var4.equals("remove") || bx.n(var10))) {
                        var6.add(new adi(var10, "Player", ".target <add/remove> <player>", var10, 1, false));
                     }
                  }

                  var6.sort((var2x, var3x) -> {
                     String var4x = var2x.aEQ.toLowerCase(Locale.ROOT);
                     String var5x = var3x.aEQ.toLowerCase(Locale.ROOT);
                     boolean var6x = !var5.isEmpty() && var4x.equals(var5);
                     boolean var7x = !var5.isEmpty() && var5x.equals(var5);
                     if (var6x != var7x) {
                        return var6x ? -1 : 1;
                     } else {
                        long var8 = CommandPalette.b(var3, 1, var4x);
                        long var10x = CommandPalette.b(var3, 1, var5x);
                        return var8 != var10x ? Long.compare(var10x, var8) : var2x.aEQ.compareToIgnoreCase(var3x.aEQ);
                     }
                  });
                  return var6;
               }
            }
         }
      }
   }
}
