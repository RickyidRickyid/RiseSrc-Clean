package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;

public class k extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "banlist";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public boolean a(aw var1) {
      return (MinecraftServer.age().amq().and().ano() || MinecraftServer.age().amq().anc().ano()) && super.a(var1);
   }

   @Override
   public String c(aw var1) {
      return "commands.banlist.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length >= 1 && var2[0].equalsIgnoreCase("ips")) {
         var1.a(new net.minecraft.util.t("commands.banlist.ips", MinecraftServer.age().amq().and().anp().length));
         var1.a(new net.minecraft.util.s(b(MinecraftServer.age().amq().and().anp())));
      } else {
         var1.a(new net.minecraft.util.t("commands.banlist.players", MinecraftServer.age().amq().anc().anp().length));
         var1.a(new net.minecraft.util.s(b(MinecraftServer.age().amq().anc().anp())));
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, new String[]{"players", "ips"}) : null;
   }
}
