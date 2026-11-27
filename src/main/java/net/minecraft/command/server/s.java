package net.minecraft.command.server;

import net.minecraft.command.aw;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ai;

public class s extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "save-all";
   }

   @Override
   public String c(aw var1) {
      return "commands.save.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      MinecraftServer var3 = MinecraftServer.age();
      var1.a(new net.minecraft.util.t("commands.save.start"));
      if (var3.amq() != null) {
         var3.amq().ane();
      }

      try {
         for (int var4 = 0; var4 < var3.dnW.length; var4++) {
            if (var3.dnW[var4] != null) {
               ai var5 = var3.dnW[var4];
               boolean var6 = var5.dHs;
               var5.dHs = false;
               var5.b(true, null);
               var5.dHs = var6;
            }
         }

         if (var2.length > 0 && "flush".equals(var2[0])) {
            var1.a(new net.minecraft.util.t("commands.save.flushStart"));

            for (int var8 = 0; var8 < var3.dnW.length; var8++) {
               if (var3.dnW[var8] != null) {
                  ai var9 = var3.dnW[var8];
                  boolean var10 = var9.dHs;
                  var9.dHs = false;
                  var9.axc();
                  var9.dHs = var10;
               }
            }

            var1.a(new net.minecraft.util.t("commands.save.flushEnd"));
         }
      } catch (net.minecraft.world.r var7) {
         a(var1, this, "commands.save.failed", new Object[]{var7.getMessage()});
         return;
      }

      a(var1, this, "commands.save.success", new Object[0]);
   }
}
