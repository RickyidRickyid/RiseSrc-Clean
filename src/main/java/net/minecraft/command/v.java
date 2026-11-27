package net.minecraft.command;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bt;

public class v extends a {
   @Override
   public String SJ() {
      return "help";
   }

   @Override
   public int SE() {
      return 0;
   }

   @Override
   public String c(aw var1) {
      return "commands.help.usage";
   }

   @Override
   public List<String> SF() {
      return Arrays.asList("?");
   }

   @Override
   public void a(aw var1, String[] var2) {
      List var3 = this.e(var1);
      byte var4 = 7;
      int var5 = (var3.size() - 1) / 7;
      int var6 = 0;

      try {
         var6 = var2.length == 0 ? 0 : h(var2[0], 1, var5 + 1) - 1;
      } catch (ax var12) {
         Map var8 = this.SW();
         au var9 = (au)var8.get(var2[0]);
         if (var9 != null) {
            throw new bo(var9.c(var1));
         }

         if (bt.w(var2[0], -1) != -1) {
            throw var12;
         }

         throw new x();
      }

      int var7 = Math.min((var6 + 1) * 7, var3.size());
      net.minecraft.util.t var14 = new net.minecraft.util.t("commands.help.header", var6 + 1, var5 + 1);
      var14.asb().b(net.minecraft.util.an.dzd);
      var1.a(var14);

      for (int var15 = var6 * 7; var15 < var7; var15++) {
         au var10 = (au)var3.get(var15);
         net.minecraft.util.t var11 = new net.minecraft.util.t(var10.c(var1));
         var11.asb().a(new net.minecraft.event.a(net.minecraft.event.b.cOc, "/" + var10.SJ() + " "));
         var1.a(var11);
      }

      if (var6 == 0 && var1 instanceof EntityPlayer) {
         net.minecraft.util.t var16 = new net.minecraft.util.t("commands.help.footer");
         var16.asb().b(net.minecraft.util.an.dzl);
         var1.a(var16);
      }
   }

   protected List<au> e(aw var1) {
      List var2 = MinecraftServer.age().alU().d(var1);
      Collections.sort(var2);
      return var2;
   }

   protected Map<String, au> SW() {
      return MinecraftServer.age().alU().SW();
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      if (var2.length == 1) {
         Set var4 = this.SW().keySet();
         return a(var2, var4.toArray(new String[var4.size()]));
      } else {
         return null;
      }
   }
}
