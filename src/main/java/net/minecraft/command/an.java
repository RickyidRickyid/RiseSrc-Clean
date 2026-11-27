package net.minecraft.command;

import net.minecraft.server.MinecraftServer;

public class an extends a {
   @Override
   public String SJ() {
      return "toggledownfall";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.downfall.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      this.Tg();
      a(var1, this, "commands.downfall.success", new Object[0]);
   }

   protected void Tg() {
      net.minecraft.world.storage.o var1 = MinecraftServer.age().dnW[0].awt();
      var1.cH(!var1.aww());
   }
}
