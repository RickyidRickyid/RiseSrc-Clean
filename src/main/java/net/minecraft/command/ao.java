package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ao extends a {
   @Override
   public String SJ() {
      return "trigger";
   }

   @Override
   public int SE() {
      return 0;
   }

   @Override
   public String c(aw var1) {
      return "commands.trigger.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 3) {
         throw new bo("commands.trigger.usage");
      } else {
         if (!(var1 instanceof net.minecraft.entity.player.e var3xx) && !(var1.SR() instanceof net.minecraft.entity.player.e var3xx)) {
            throw new n("commands.trigger.invalidPlayer");
         }

         net.minecraft.scoreboard.i var8 = MinecraftServer.age().ha(0).Tp();
         net.minecraft.scoreboard.g var5 = var8.fr(var2[0]);
         if (var5 != null && var5.alb() == net.minecraft.scoreboard.b.dmH) {
            int var6 = dP(var2[2]);
            if (!var8.a(var3xx.yH(), var5)) {
               throw new n("commands.trigger.invalidObjective", var2[0]);
            } else {
               net.minecraft.scoreboard.d var7 = var8.b(var3xx.yH(), var5);
               if (var7.Jt()) {
                  throw new n("commands.trigger.disabled", var2[0]);
               } else {
                  if ("set".equals(var2[1])) {
                     var7.gW(var6);
                  } else {
                     if (!"add".equals(var2[1])) {
                        throw new n("commands.trigger.invalidMode", var2[1]);
                     }

                     var7.gU(var6);
                  }

                  var7.cb(true);
                  if (var3xx.cMp.amT()) {
                     a(var1, this, "commands.trigger.success", new Object[]{var2[0], var2[1], var2[2]});
                  }
               }
            }
         } else {
            throw new n("commands.trigger.invalidObjective", var2[0]);
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         net.minecraft.scoreboard.i var4 = MinecraftServer.age().ha(0).Tp();
         ArrayList var5 = Lists.newArrayList();

         for (net.minecraft.scoreboard.g var7 : var4.alm()) {
            if (var7.alb() == net.minecraft.scoreboard.b.dmH) {
               var5.add(var7.getName());
            }
         }

         return a(var2, var5.toArray(new String[var5.size()]));
      } else {
         return var2.length == 2 ? a(var2, new String[]{"add", "set"}) : null;
      }
   }
}
