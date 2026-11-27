package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ao;

public class r extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "publish";
   }

   @Override
   public String c(aw var1) {
      return "commands.publish.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      String var3 = MinecraftServer.age().a(ao.dHN, false);
      if (var3 != null) {
         a(var1, this, "commands.publish.started", new Object[]{var3});
      } else {
         a(var1, this, "commands.publish.failed", new Object[0]);
      }
   }
}
