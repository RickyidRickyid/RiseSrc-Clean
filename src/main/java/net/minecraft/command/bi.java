package net.minecraft.command;

import com.google.common.base.Predicate;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;

class bi implements Predicate<Entity> {
   bi(Map var1) {
      this.csd = var1;
   }

   public boolean C(Entity var1) {
      net.minecraft.scoreboard.i var2 = MinecraftServer.age().ha(0).Tp();

      for (Entry var4 : this.csd.entrySet()) {
         String var5 = (String)var4.getKey();
         boolean var6 = false;
         if (var5.endsWith("_min") && var5.length() > 4) {
            var6 = true;
            var5 = var5.substring(0, var5.length() - 4);
         }

         net.minecraft.scoreboard.g var7 = var2.fr(var5);
         if (var7 == null) {
            return false;
         }

         String var8 = var1 instanceof net.minecraft.entity.player.e ? var1.yH() : var1.UX().toString();
         if (!var2.a(var8, var7)) {
            return false;
         }

         net.minecraft.scoreboard.d var9 = var2.b(var8, var7);
         int var10 = var9.akY();
         if (var10 < (Integer)var4.getValue() && var6) {
            return false;
         }

         if (var10 > (Integer)var4.getValue() && !var6) {
            return false;
         }
      }

      return true;
   }
}
