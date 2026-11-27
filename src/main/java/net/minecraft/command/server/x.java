package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class x extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "setworldspawn";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.setworldspawn.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      net.minecraft.util.b var3;
      if (var2.length == 0) {
         var3 = b(var1).yY();
      } else {
         if (var2.length != 3 || var1.SQ() == null) {
            throw new bo("commands.setworldspawn.usage");
         }

         var3 = a(var1, var2, 0, true);
      }

      var1.SQ().bd(var3);
      MinecraftServer.age().amq().H(new net.minecraft.network.play.server.f(var3));
      a(var1, this, "commands.setworldspawn.success", new Object[]{var3.xf(), var3.xg(), var3.xj()});
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3 ? a(var2, 0, var3) : null;
   }
}
