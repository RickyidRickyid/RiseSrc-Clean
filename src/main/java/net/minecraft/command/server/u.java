package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ai;

public class u extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "save-on";
   }

   @Override
   public String c(aw var1) {
      return "commands.save-on.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      MinecraftServer var3 = MinecraftServer.age();
      boolean var4 = false;

      for (int var5 = 0; var5 < var3.dnW.length; var5++) {
         if (var3.dnW[var5] != null) {
            ai var6 = var3.dnW[var5];
            if (var6.dHs) {
               var6.dHs = false;
               var4 = true;
            }
         }
      }

      if (var4) {
         a(var1, this, "commands.save.enabled", new Object[0]);
      } else {
         throw new net.minecraft.command.n("commands.save-on.alreadyOn");
      }
   }
}
