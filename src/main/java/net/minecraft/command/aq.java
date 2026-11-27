package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bt;

public class aq extends a {
   @Override
   public String SJ() {
      return "worldborder";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.worldborder.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.worldborder.usage");
      } else {
         net.minecraft.world.border.c var3 = this.Th();
         if (var2[0].equals("set")) {
            if (var2.length != 2 && var2.length != 3) {
               throw new bo("commands.worldborder.set.usage");
            }

            double var4 = var3.getTargetSize();
            double var6 = a(var2[1], 1.0, 6.0E7);
            long var8 = var2.length > 2 ? a(var2[2], 0L, 9223372036854775L) * 1000L : 0L;
            if (var8 > 0L) {
               var3.a(var4, var6, var8);
               if (var4 > var6) {
                  a(
                     var1,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", var6), String.format("%.1f", var4), Long.toString(var8 / 1000L)}
                  );
               } else {
                  a(
                     var1,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", var6), String.format("%.1f", var4), Long.toString(var8 / 1000L)}
                  );
               }
            } else {
               var3.aQ(var6);
               a(var1, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", var6), String.format("%.1f", var4)});
            }
         } else if (var2[0].equals("add")) {
            if (var2.length != 2 && var2.length != 3) {
               throw new bo("commands.worldborder.add.usage");
            }

            double var10 = var3.ayc();
            double var18 = var10 + a(var2[1], -var10, 6.0E7 - var10);
            long var21 = var3.getTimeUntilTarget() + (var2.length > 2 ? a(var2[2], 0L, 9223372036854775L) * 1000L : 0L);
            if (var21 > 0L) {
               var3.a(var10, var18, var21);
               if (var10 > var18) {
                  a(
                     var1,
                     this,
                     "commands.worldborder.setSlowly.shrink.success",
                     new Object[]{String.format("%.1f", var18), String.format("%.1f", var10), Long.toString(var21 / 1000L)}
                  );
               } else {
                  a(
                     var1,
                     this,
                     "commands.worldborder.setSlowly.grow.success",
                     new Object[]{String.format("%.1f", var18), String.format("%.1f", var10), Long.toString(var21 / 1000L)}
                  );
               }
            } else {
               var3.aQ(var18);
               a(var1, this, "commands.worldborder.set.success", new Object[]{String.format("%.1f", var18), String.format("%.1f", var10)});
            }
         } else if (var2[0].equals("center")) {
            if (var2.length != 3) {
               throw new bo("commands.worldborder.center.usage");
            }

            net.minecraft.util.b var11 = var1.yY();
            double var5 = b((double)var11.xf() + 0.5, var2[1], true);
            double var7 = b((double)var11.xj() + 0.5, var2[2], true);
            var3.D(var5, var7);
            a(var1, this, "commands.worldborder.center.success", new Object[]{var5, var7});
         } else if (var2[0].equals("damage")) {
            if (var2.length < 2) {
               throw new bo("commands.worldborder.damage.usage");
            }

            if (var2[1].equals("buffer")) {
               if (var2.length != 3) {
                  throw new bo("commands.worldborder.damage.buffer.usage");
               }

               double var12 = a(var2[2], 0.0);
               double var19 = var3.aye();
               var3.aR(var12);
               a(var1, this, "commands.worldborder.damage.buffer.success", new Object[]{String.format("%.1f", var12), String.format("%.1f", var19)});
            } else if (var2[1].equals("amount")) {
               if (var2.length != 3) {
                  throw new bo("commands.worldborder.damage.amount.usage");
               }

               double var13 = a(var2[2], 0.0);
               double var20 = var3.ayf();
               var3.aS(var13);
               a(var1, this, "commands.worldborder.damage.amount.success", new Object[]{String.format("%.2f", var13), String.format("%.2f", var20)});
            }
         } else if (var2[0].equals("warning")) {
            if (var2.length < 2) {
               throw new bo("commands.worldborder.warning.usage");
            }

            int var14 = x(var2[2], 0);
            if (var2[1].equals("time")) {
               if (var2.length != 3) {
                  throw new bo("commands.worldborder.warning.time.usage");
               }

               int var16 = var3.getWarningTime();
               var3.iq(var14);
               a(var1, this, "commands.worldborder.warning.time.success", new Object[]{var14, var16});
            } else if (var2[1].equals("distance")) {
               if (var2.length != 3) {
                  throw new bo("commands.worldborder.warning.distance.usage");
               }

               int var17 = var3.getWarningDistance();
               var3.ir(var14);
               a(var1, this, "commands.worldborder.warning.distance.success", new Object[]{var14, var17});
            }
         } else {
            if (!var2[0].equals("get")) {
               throw new bo("commands.worldborder.usage");
            }

            double var15 = var3.ayc();
            var1.a(ad.crH, bt.aI(var15 + 0.5));
            var1.a(new net.minecraft.util.t("commands.worldborder.get.success", String.format("%.0f", var15)));
         }
      }
   }

   protected net.minecraft.world.border.c Th() {
      return MinecraftServer.age().dnW[0].Th();
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, new String[]{"set", "center", "damage", "warning", "add", "get"})
         : (
            var2.length == 2 && var2[0].equals("damage")
               ? a(var2, new String[]{"buffer", "amount"})
               : (
                  var2.length >= 2 && var2.length <= 3 && var2[0].equals("center")
                     ? b(var2, 1, var3)
                     : (var2.length == 2 && var2[0].equals("warning") ? a(var2, new String[]{"time", "distance"}) : null)
               )
         );
   }
}
