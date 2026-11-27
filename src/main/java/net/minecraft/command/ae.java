package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ae extends a {
   @Override
   public String SJ() {
      return "kick";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.kick.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length > 0 && var2[0].length() > 1) {
         net.minecraft.entity.player.e var3 = MinecraftServer.age().amq().fJ(var2[0]);
         String var4 = "Kicked by an operator.";
         boolean var5 = false;
         if (var3 == null) {
            throw new ay();
         } else {
            if (var2.length >= 2) {
               var4 = a(var1, var2, 1).asc();
               var5 = true;
            }

            var3.cMn.eT(var4);
            if (var5) {
               a(var1, this, "commands.kick.success.reason", new Object[]{var3.yH(), var4});
            } else {
               a(var1, this, "commands.kick.success", new Object[]{var3.yH()});
            }
         }
      } else {
         throw new bo("commands.kick.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length >= 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }
}
