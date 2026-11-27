package net.minecraft.command;

import java.util.List;
import java.util.Random;
import net.minecraft.server.MinecraftServer;

public class ap extends a {
   @Override
   public String SJ() {
      return "weather";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.weather.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length >= 1 && var2.length <= 2) {
         int var3 = (300 + new Random().nextInt(600)) * 20;
         if (var2.length >= 2) {
            var3 = h(var2[1], 1, 1000000) * 20;
         }

         net.minecraft.world.ai var4 = MinecraftServer.age().dnW[0];
         net.minecraft.world.storage.o var5 = var4.awt();
         if ("clear".equalsIgnoreCase(var2[0])) {
            var5.iS(var3);
            var5.iR(0);
            var5.iQ(0);
            var5.cH(false);
            var5.cG(false);
            a(var1, this, "commands.weather.clear", new Object[0]);
         } else if ("rain".equalsIgnoreCase(var2[0])) {
            var5.iS(0);
            var5.iR(var3);
            var5.iQ(var3);
            var5.cH(true);
            var5.cG(false);
            a(var1, this, "commands.weather.rain", new Object[0]);
         } else {
            if (!"thunder".equalsIgnoreCase(var2[0])) {
               throw new bo("commands.weather.usage");
            }

            var5.iS(0);
            var5.iR(var3);
            var5.iQ(var3);
            var5.cH(true);
            var5.cG(true);
            a(var1, this, "commands.weather.thunder", new Object[0]);
         }
      } else {
         throw new bo("commands.weather.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, new String[]{"clear", "rain", "thunder"}) : null;
   }
}
