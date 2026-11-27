package net.minecraft.command.server;

import java.util.List;
import java.util.regex.Matcher;
import net.minecraft.command.aw;
import net.minecraft.command.bn;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class p extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "pardon-ip";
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
      return "commands.unbanip.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length == 1 && var2[0].length() > 1) {
         Matcher var3 = c.csp.matcher(var2[0]);
         if (var3.matches()) {
            MinecraftServer.age().amq().and().s(var2[0]);
            a(var1, this, "commands.unbanip.success", new Object[]{var2[0]});
         } else {
            throw new bn("commands.unbanip.invalid");
         }
      } else {
         throw new bo("commands.unbanip.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().amq().and().anp()) : null;
   }
}
