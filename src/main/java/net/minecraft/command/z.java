package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Vec3;

public class z extends a {
   @Override
   public String SJ() {
      return "playsound";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.playsound.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo(this.c(var1));
      } else {
         int var3 = 0;
         String var4 = var2[var3++];
         net.minecraft.entity.player.e var5 = a(var1, var2[var3++]);
         Vec3 var6 = var1.SP();
         double var7 = var6.dDW;
         if (var2.length > var3) {
            var7 = b(var7, var2[var3++], true);
         }

         double var9 = var6.dDX;
         if (var2.length > var3) {
            var9 = b(var9, var2[var3++], 0, 0, false);
         }

         double var11 = var6.dDY;
         if (var2.length > var3) {
            var11 = b(var11, var2[var3++], true);
         }

         double var13 = 1.0;
         if (var2.length > var3) {
            var13 = a(var2[var3++], 0.0, Float.MAX_VALUE);
         }

         double var15 = 1.0;
         if (var2.length > var3) {
            var15 = a(var2[var3++], 0.0, 2.0);
         }

         double var17 = 0.0;
         if (var2.length > var3) {
            var17 = a(var2[var3], 0.0, 1.0);
         }

         double var19 = var13 > 1.0 ? var13 * 16.0 : 16.0;
         double var21 = var5.getDistance(var7, var9, var11);
         if (var21 > var19) {
            if (var17 <= 0.0) {
               throw new n("commands.playsound.playerTooFar", var5.yH());
            }

            double var23 = var7 - var5.gW;
            double var25 = var9 - var5.gX;
            double var27 = var11 - var5.gY;
            double var29 = Math.sqrt(var23 * var23 + var25 * var25 + var27 * var27);
            if (var29 > 0.0) {
               var7 = var5.gW + var23 / var29 * 2.0;
               var9 = var5.gX + var25 / var29 * 2.0;
               var11 = var5.gY + var27 / var29 * 2.0;
            }

            var13 = var17;
         }

         var5.cMn.B(new net.minecraft.network.play.server.at(var4, var7, var9, var11, (float)var13, (float)var15));
         a(var1, this, "commands.playsound.success", new Object[]{var4, var5.yH()});
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 2 ? a(var2, MinecraftServer.age().SM()) : (var2.length > 2 && var2.length <= 5 ? a(var2, 2, var3) : null);
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 1;
   }
}
