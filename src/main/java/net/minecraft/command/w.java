package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;

public class w extends a {
   @Override
   public String SJ() {
      return "kill";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.kill.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length == 0) {
         net.minecraft.entity.player.e var3 = b(var1);
         var3.Ua();
         a(var1, this, "commands.kill.successful", new Object[]{var3.yJ()});
      } else {
         Entity var4 = b(var1, var2[0]);
         var4.Ua();
         a(var1, this, "commands.kill.successful", new Object[]{var4.yJ()});
      }
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }
}
