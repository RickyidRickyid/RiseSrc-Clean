package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ar extends a {
   @Override
   public String SJ() {
      return "xp";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.xp.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length <= 0) {
         throw new bo("commands.xp.usage");
      } else {
         String var3 = var2[0];
         boolean var4 = var3.endsWith("l") || var3.endsWith("L");
         if (var4 && var3.length() > 1) {
            var3 = var3.substring(0, var3.length() - 1);
         }

         int var5 = dP(var3);
         boolean var6 = var5 < 0;
         if (var6) {
            var5 *= -1;
         }

         net.minecraft.entity.player.e var7 = var2.length > 1 ? a(var1, var2[1]) : b(var1);
         if (var4) {
            var1.a(ad.crH, var7.cLK);
            if (var6) {
               var7.fG(-var5);
               a(var1, this, "commands.xp.success.negative.levels", new Object[]{var5, var7.yH()});
            } else {
               var7.fG(var5);
               a(var1, this, "commands.xp.success.levels", new Object[]{var5, var7.yH()});
            }
         } else {
            var1.a(ad.crH, var7.cLL);
            if (var6) {
               throw new n("commands.xp.failure.widthdrawXp");
            }

            var7.fE(var5);
            a(var1, this, "commands.xp.success", new Object[]{var5, var7.yH()});
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 2 ? a(var2, this.SM()) : null;
   }

   protected String[] SM() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 1;
   }
}
