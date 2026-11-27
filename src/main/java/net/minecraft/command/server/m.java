package net.minecraft.command.server;

import java.util.Arrays;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.ay;
import net.minecraft.command.bo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.an;
import net.minecraft.util.ba;

public class m extends net.minecraft.command.a {
   @Override
   public List<String> SF() {
      return Arrays.asList("w", "msg");
   }

   @Override
   public String SJ() {
      return "tell";
   }

   @Override
   public int SE() {
      return 0;
   }

   @Override
   public String c(aw var1) {
      return "commands.message.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.message.usage");
      } else {
         net.minecraft.entity.player.e var3 = a(var1, var2[0]);
         if (var3 == var1) {
            throw new ay("commands.message.sameTarget");
         } else {
            ba var4 = b(var1, var2, 1, !(var1 instanceof EntityPlayer));
            net.minecraft.util.t var5 = new net.minecraft.util.t("commands.message.display.incoming", var1.yJ(), var4.arX());
            net.minecraft.util.t var6 = new net.minecraft.util.t("commands.message.display.outgoing", var3.yJ(), var4.arX());
            var5.asb().b(an.dzi).g(true);
            var6.asb().b(an.dzi).g(true);
            var3.a(var5);
            var1.a(var6);
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return a(var2, MinecraftServer.age().SM());
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
