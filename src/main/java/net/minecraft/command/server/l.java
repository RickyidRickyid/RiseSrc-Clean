package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;

public class l extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "list";
   }

   @Override
   public int SE() {
      return 0;
   }

   @Override
   public String c(aw var1) {
      return "commands.players.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      int var3 = MinecraftServer.age().alQ();
      var1.a(new net.minecraft.util.t("commands.players.list", var3, MinecraftServer.age().getMaxPlayers()));
      var1.a(new net.minecraft.util.s(MinecraftServer.age().amq().cm(var2.length > 0 && "uuids".equalsIgnoreCase(var2[0]))));
      var1.a(net.minecraft.command.ad.crH, var3);
   }
}
