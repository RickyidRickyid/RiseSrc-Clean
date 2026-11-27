package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;

public class o extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "op";
   }

   @Override
   public int SE() {
      return 3;
   }

   @Override
   public String c(aw var1) {
      return "commands.op.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length == 1 && var2[0].length() > 0) {
         MinecraftServer var3 = MinecraftServer.age();
         GameProfile var4 = var3.amE().fH(var2[0]);
         if (var4 == null) {
            throw new net.minecraft.command.n("commands.op.failed", var2[0]);
         } else {
            var3.amq().h(var4);
            a(var1, this, "commands.op.success", new Object[]{var2[0]});
         }
      } else {
         throw new bo("commands.op.usage");
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         String var4 = var2[var2.length - 1];
         ArrayList var5 = Lists.newArrayList();

         for (GameProfile var9 : MinecraftServer.age().alR()) {
            if (!MinecraftServer.age().amq().k(var9) && N(var4, var9.getName())) {
               var5.add(var9.getName());
            }
         }

         return var5;
      } else {
         return null;
      }
   }
}
