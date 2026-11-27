package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;

public class h extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "say";
   }

   @Override
   public int SE() {
      return 1;
   }

   @Override
   public String c(aw var1) {
      return "commands.say.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length > 0 && var2[0].length() > 0) {
         ba var3 = b(var1, var2, 0, true);
         MinecraftServer.age().amq().m(new net.minecraft.util.t("chat.type.announcement", var1.yJ(), var3));
      } else {
         throw new bo("commands.say.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length >= 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }
}
