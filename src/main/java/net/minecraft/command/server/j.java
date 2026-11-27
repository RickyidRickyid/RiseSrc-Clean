package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;

public class j extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "me";
   }

   @Override
   public int SE() {
      return 0;
   }

   @Override
   public String c(aw var1) {
      return "commands.me.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length <= 0) {
         throw new bo("commands.me.usage");
      } else {
         ba var3 = b(var1, var2, 0, !(var1 instanceof EntityPlayer));
         MinecraftServer.age().amq().m(new net.minecraft.util.t("chat.type.emote", var1.yJ(), var3));
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return a(var2, MinecraftServer.age().SM());
   }
}
