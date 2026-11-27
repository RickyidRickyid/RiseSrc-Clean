package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;

public class ab extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "testfor";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.testfor.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.testfor.usage");
      } else {
         Entity var3 = b(var1, var2[0]);
         net.minecraft.nbt.n var4 = null;
         if (var2.length >= 2) {
            try {
               var4 = net.minecraft.nbt.b.eC(c(var2, 1));
            } catch (net.minecraft.nbt.i var6) {
               throw new net.minecraft.command.n("commands.testfor.tagError", var6.getMessage());
            }
         }

         if (var4 != null) {
            net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
            var3.b(var5);
            if (!net.minecraft.nbt.aa.a(var4, var5, true)) {
               throw new net.minecraft.command.n("commands.testfor.failure", var3.yH());
            }
         }

         a(var1, this, "commands.testfor.success", new Object[]{var3.yH()});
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
