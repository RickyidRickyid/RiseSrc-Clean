package net.minecraft.command;

import net.minecraft.server.MinecraftServer;

public class af extends a {
   @Override
   public String SJ() {
      return "setidletimeout";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.setidletimeout.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length != 1) {
         throw new bo("commands.setidletimeout.usage");
      } else {
         int var3 = x(var2[0], 0);
         MinecraftServer.age().hc(var3);
         a(var1, this, "commands.setidletimeout.success", new Object[]{var3});
      }
   }
}
