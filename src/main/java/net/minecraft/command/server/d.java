package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;

public class d extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "ban";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.ban.usage";
   }

   @Override
   public boolean a(aw var1) {
      return MinecraftServer.age().amq().anc().ano() && super.a(var1);
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length >= 1 && var2[0].length() > 0) {
         MinecraftServer var3 = MinecraftServer.age();
         GameProfile var4 = var3.amE().fH(var2[0]);
         if (var4 == null) {
            throw new net.minecraft.command.n("commands.ban.failed", var2[0]);
         } else {
            String var5 = null;
            if (var2.length >= 2) {
               var5 = a(var1, var2, 1).asc();
            }

            UserListBansEntry var6 = new UserListBansEntry(var4, null, var1.yH(), null, var5);
            var3.amq().anc().a(var6);
            net.minecraft.entity.player.e var7 = var3.amq().fJ(var2[0]);
            if (var7 != null) {
               var7.cMn.eT("You are banned from this server.");
            }

            a(var1, this, "commands.ban.success", new Object[]{var2[0]});
         }
      } else {
         throw new bo("commands.ban.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length >= 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }
}
