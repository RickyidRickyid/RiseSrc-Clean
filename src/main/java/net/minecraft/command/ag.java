package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ag extends a {
   @Override
   public String SJ() {
      return "spawnpoint";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.spawnpoint.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length > 1 && var2.length < 4) {
         throw new bo("commands.spawnpoint.usage");
      } else {
         net.minecraft.entity.player.e var3 = var2.length > 0 ? a(var1, var2[0]) : b(var1);
         net.minecraft.util.b var4 = var2.length > 3 ? a(var1, var2, 1, true) : var3.yY();
         if (var3.bes != null) {
            var3.a(var4, true);
            a(var1, this, "commands.spawnpoint.success", new Object[]{var3.yH(), var4.xf(), var4.xg(), var4.xj()});
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().SM()) : (var2.length > 1 && var2.length <= 4 ? a(var2, 1, var3) : null);
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
