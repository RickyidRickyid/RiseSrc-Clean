package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class q extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "pardon";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.unban.usage";
   }

   @Override
   public boolean a(aw var1) {
      return MinecraftServer.age().amq().anc().ano() && super.a(var1);
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length == 1 && var2[0].length() > 0) {
         MinecraftServer var3 = MinecraftServer.age();
         GameProfile var4 = var3.amq().anc().fL(var2[0]);
         if (var4 == null) {
            throw new net.minecraft.command.n("commands.unban.failed", var2[0]);
         } else {
            var3.amq().anc().s(var4);
            a(var1, this, "commands.unban.success", new Object[]{var2[0]});
         }
      } else {
         throw new bo("commands.unban.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().amq().anc().anp()) : null;
   }
}
