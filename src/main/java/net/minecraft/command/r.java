package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class r extends a {
   @Override
   public String SJ() {
      return "gamemode";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.gamemode.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length <= 0) {
         throw new bo("commands.gamemode.usage");
      } else {
         net.minecraft.world.ao var3 = this.h(var1, var2[0]);
         net.minecraft.entity.player.e var4 = var2.length >= 2 ? a(var1, var2[1]) : b(var1);
         var4.a(var3);
         var4.cvA = 0.0F;
         if (var1.SQ().SU().gy("sendCommandFeedback")) {
            var4.a(new net.minecraft.util.t("gameMode.changed"));
         }

         net.minecraft.util.t var5 = new net.minecraft.util.t("gameMode." + var3.getName());
         if (var4 != var1) {
            a(var1, this, 1, "commands.gamemode.success.other", new Object[]{var4.yH(), var5});
         } else {
            a(var1, this, 1, "commands.gamemode.success.self", new Object[]{var5});
         }
      }
   }

   protected net.minecraft.world.ao h(aw var1, String var2) {
      return var2.equalsIgnoreCase(net.minecraft.world.ao.dHN.getName()) || var2.equalsIgnoreCase("s")
         ? net.minecraft.world.ao.dHN
         : (
            var2.equalsIgnoreCase(net.minecraft.world.ao.dHO.getName()) || var2.equalsIgnoreCase("c")
               ? net.minecraft.world.ao.dHO
               : (
                  var2.equalsIgnoreCase(net.minecraft.world.ao.dHP.getName()) || var2.equalsIgnoreCase("a")
                     ? net.minecraft.world.ao.dHP
                     : (
                        !var2.equalsIgnoreCase(net.minecraft.world.ao.dHQ.getName()) && !var2.equalsIgnoreCase("sp")
                           ? net.minecraft.world.an.ih(h(var2, 0, net.minecraft.world.ao.values().length - 2))
                           : net.minecraft.world.ao.dHQ
                     )
               )
         );
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, new String[]{"survival", "creative", "adventure", "spectator"}) : (var2.length == 2 ? a(var2, this.ST()) : null);
   }

   protected String[] ST() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 1;
   }
}
