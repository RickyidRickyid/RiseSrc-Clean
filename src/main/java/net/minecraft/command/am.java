package net.minecraft.command;

import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.network.play.server.ca;
import net.minecraft.network.play.server.cb;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class am extends a {
   private static final Logger crN = LogManager.getLogger();

   @Override
   public String SJ() {
      return "title";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.title.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.title.usage");
      } else {
         if (var2.length < 3) {
            if ("title".equals(var2[1]) || "subtitle".equals(var2[1])) {
               throw new bo("commands.title.usage.title");
            }

            if ("times".equals(var2[1])) {
               throw new bo("commands.title.usage.times");
            }
         }

         net.minecraft.entity.player.e var3 = a(var1, var2[0]);
         cb var4 = cb.eY(var2[1]);
         if (var4 == cb.diZ || var4 == cb.dja) {
            if (var2.length != 2) {
               throw new bo("commands.title.usage");
            }

            ca var11 = new ca(var4, null);
            var3.cMn.B(var11);
            a(var1, this, "commands.title.success", new Object[0]);
         } else if (var4 == cb.diY) {
            if (var2.length != 5) {
               throw new bo("commands.title.usage");
            }

            int var5 = dP(var2[2]);
            int var6 = dP(var2[3]);
            int var7 = dP(var2[4]);
            ca var8 = new ca(var5, var6, var7);
            var3.cMn.B(var8);
            a(var1, this, "commands.title.success", new Object[0]);
         } else {
            if (var2.length < 3) {
               throw new bo("commands.title.usage");
            }

            String var10 = c(var2, 2);

            net.minecraft.util.ba var12;
            try {
               var12 = net.minecraft.util.bb.gk(var10);
            } catch (JsonParseException var9) {
               Throwable var14 = ExceptionUtils.getRootCause(var9);
               throw new bn("commands.tellraw.jsonException", var14 == null ? "" : var14.getMessage());
            }

            ca var13 = new ca(var4, net.minecraft.util.m.a(var1, var12, var3));
            var3.cMn.B(var13);
            a(var1, this, "commands.title.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, MinecraftServer.age().SM()) : (var2.length == 2 ? a(var2, cb.ajd()) : null);
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
