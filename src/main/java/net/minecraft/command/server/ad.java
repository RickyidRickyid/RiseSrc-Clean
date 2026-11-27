package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class ad extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "whitelist";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.whitelist.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.whitelist.usage");
      } else {
         MinecraftServer var3 = MinecraftServer.age();
         if (var2[0].equals("on")) {
            var3.amq().cn(true);
            a(var1, this, "commands.whitelist.enabled", new Object[0]);
         } else if (var2[0].equals("off")) {
            var3.amq().cn(false);
            a(var1, this, "commands.whitelist.disabled", new Object[0]);
         } else if (var2[0].equals("list")) {
            var1.a(new net.minecraft.util.t("commands.whitelist.list", var3.amq().ang().length, var3.amq().ank().length));
            String[] var4 = var3.amq().ang();
            var1.a(new net.minecraft.util.s(b(var4)));
         } else if (var2[0].equals("add")) {
            if (var2.length < 2) {
               throw new bo("commands.whitelist.add.usage");
            }

            GameProfile var5 = var3.amE().fH(var2[1]);
            if (var5 == null) {
               throw new net.minecraft.command.n("commands.whitelist.add.failed", var2[1]);
            }

            var3.amq().l(var5);
            a(var1, this, "commands.whitelist.add.success", new Object[]{var2[1]});
         } else if (var2[0].equals("remove")) {
            if (var2.length < 2) {
               throw new bo("commands.whitelist.remove.usage");
            }

            GameProfile var6 = var3.amq().anf().fN(var2[1]);
            if (var6 == null) {
               throw new net.minecraft.command.n("commands.whitelist.remove.failed", var2[1]);
            }

            var3.amq().m(var6);
            a(var1, this, "commands.whitelist.remove.success", new Object[]{var2[1]});
         } else if (var2[0].equals("reload")) {
            var3.amq().anj();
            a(var1, this, "commands.whitelist.reloaded", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         return a(var2, new String[]{"on", "off", "list", "add", "remove", "reload"});
      } else {
         if (var2.length == 2) {
            if (var2[0].equals("remove")) {
               return a(var2, MinecraftServer.age().amq().ang());
            }

            if (var2[0].equals("add")) {
               return a(var2, MinecraftServer.age().amE().SX());
            }
         }

         return null;
      }
   }
}
