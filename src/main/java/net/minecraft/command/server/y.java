package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;

public class y extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "stop";
   }

   @Override
   public String c(aw var1) {
      return "commands.stop.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (MinecraftServer.age().dnW != null) {
         a(var1, this, "commands.stop.start", new Object[0]);
      }

      MinecraftServer.age().alI();
   }
}
