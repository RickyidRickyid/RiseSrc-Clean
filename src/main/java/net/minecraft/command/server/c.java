package net.minecraft.command.server;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.command.aw;
import net.minecraft.command.ay;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.IPBanEntry;
import net.minecraft.util.ba;

public class c extends net.minecraft.command.a {
   public static final Pattern csp = Pattern.compile(
      "^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$"
   );

   @Override
   public String SJ() {
      return "ban-ip";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public boolean a(aw var1) {
      return MinecraftServer.age().amq().and().ano() && super.a(var1);
   }

   @Override
   public String c(aw var1) {
      return "commands.banip.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length >= 1 && var2[0].length() > 1) {
         ba var3 = var2.length >= 2 ? a(var1, var2, 1) : null;
         Matcher var4 = csp.matcher(var2[0]);
         if (var4.matches()) {
            this.a(var1, var2[0], var3 == null ? null : var3.asc());
         } else {
            net.minecraft.entity.player.e var5 = MinecraftServer.age().amq().fJ(var2[0]);
            if (var5 == null) {
               throw new ay("commands.banip.invalid");
            }

            this.a(var1, var5.ade(), var3 == null ? null : var3.asc());
         }
      } else {
         throw new bo("commands.banip.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }

   protected void a(aw var1, String var2, String var3) {
      IPBanEntry var4 = new IPBanEntry(var2, null, var1.yH(), null, var3);
      MinecraftServer.age().amq().and().a(var4);
      List var5 = MinecraftServer.age().amq().fK(var2);
      String[] var6 = new String[var5.size()];
      int var7 = 0;

      for (net.minecraft.entity.player.e var9 : var5) {
         var9.cMn.eT("You have been IP banned.");
         var6[var7++] = var9.yH();
      }

      if (var5.isEmpty()) {
         a(var1, this, "commands.banip.success", new Object[]{var2});
      } else {
         a(var1, this, "commands.banip.success.players", new Object[]{var2, b(var6)});
      }
   }
}
