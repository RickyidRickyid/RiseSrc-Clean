package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class al extends a {
   @Override
   public String SJ() {
      return "time";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.time.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length > 1) {
         if (var2[0].equals("set")) {
            int var6;
            if (var2[1].equals("day")) {
               var6 = 1000;
            } else if (var2[1].equals("night")) {
               var6 = 13000;
            } else {
               var6 = x(var2[1], 0);
            }

            this.a(var1, var6);
            a(var1, this, "commands.time.set", new Object[]{var6});
            return;
         }

         if (var2[0].equals("add")) {
            int var5 = x(var2[1], 0);
            this.b(var1, var5);
            a(var1, this, "commands.time.added", new Object[]{var5});
            return;
         }

         if (var2[0].equals("query")) {
            if (var2[1].equals("daytime")) {
               int var4 = (int)(var1.SQ().getWorldTime() % 2147483647L);
               var1.a(ad.crH, var4);
               a(var1, this, "commands.time.query", new Object[]{var4});
               return;
            }

            if (var2[1].equals("gametime")) {
               int var3 = (int)(var1.SQ().getTotalWorldTime() % 2147483647L);
               var1.a(ad.crH, var3);
               a(var1, this, "commands.time.query", new Object[]{var3});
               return;
            }
         }
      }

      throw new bo("commands.time.usage");
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, new String[]{"set", "add", "query"})
         : (
            var2.length == 2 && var2[0].equals("set")
               ? a(var2, new String[]{"day", "night"})
               : (var2.length == 2 && var2[0].equals("query") ? a(var2, new String[]{"daytime", "gametime"}) : null)
         );
   }

   protected void a(aw var1, int var2) {
      for (int var3 = 0; var3 < MinecraftServer.age().dnW.length; var3++) {
         MinecraftServer.age().dnW[var3].o((long)var2);
      }
   }

   protected void b(aw var1, int var2) {
      for (int var3 = 0; var3 < MinecraftServer.age().dnW.length; var3++) {
         net.minecraft.world.ai var4 = MinecraftServer.age().dnW[var3];
         var4.o(var4.getWorldTime() + (long)var2);
      }
   }
}
