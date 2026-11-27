package net.minecraft.command.server;

import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bn;
import net.minecraft.command.bo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.bb;
import org.apache.commons.lang3.exception.ExceptionUtils;

public class n extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "tellraw";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.tellraw.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.tellraw.usage");
      } else {
         net.minecraft.entity.player.e var3 = a(var1, var2[0]);
         String var4 = c(var2, 1);

         try {
            ba var5 = bb.gk(var4);
            var3.a(net.minecraft.util.m.a(var1, var5, var3));
         } catch (JsonParseException var7) {
            Throwable var6 = ExceptionUtils.getRootCause(var7);
            throw new bn("commands.tellraw.jsonException", var6 == null ? "" : var6.getMessage());
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().SM()) : null;
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
