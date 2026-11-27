package net.minecraft.command;

import net.minecraft.server.MinecraftServer;

public class i extends r {
   @Override
   public String SJ() {
      return "defaultgamemode";
   }

   @Override
   public String c(aw var1) {
      return "commands.defaultgamemode.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length <= 0) {
         throw new bo("commands.defaultgamemode.usage");
      } else {
         net.minecraft.world.ao var3 = this.h(var1, var2[0]);
         this.a(var3);
         a(var1, this, "commands.defaultgamemode.success", new Object[]{new net.minecraft.util.t("gameMode." + var3.getName())});
      }
   }

   protected void a(net.minecraft.world.ao var1) {
      MinecraftServer var2 = MinecraftServer.age();
      var2.a(var1);
      if (var2.amx()) {
         for (net.minecraft.entity.player.e var4 : MinecraftServer.age().amq().ann()) {
            var4.a(var1);
            var4.cvA = 0.0F;
         }
      }
   }
}
