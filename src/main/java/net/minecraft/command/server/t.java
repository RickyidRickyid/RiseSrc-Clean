package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ai;

public class t extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "save-off";
   }

   @Override
   public String c(aw var1) {
      return "commands.save-off.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      MinecraftServer var3 = MinecraftServer.age();
      boolean var4 = false;

      for (int var5 = 0; var5 < var3.dnW.length; var5++) {
         if (var3.dnW[var5] != null) {
            ai var6 = var3.dnW[var5];
            if (!var6.dHs) {
               var6.dHs = true;
               var4 = true;
            }
         }
      }

      if (var4) {
         a(var1, this, "commands.save.disabled", new Object[0]);
      } else {
         throw new net.minecraft.command.n("commands.save-off.alreadyOff");
      }
   }
}
