package net.minecraft.command;

import java.util.List;
import net.minecraft.util.Vec3;

public class y extends a {
   @Override
   public String SJ() {
      return "particle";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.particle.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 8) {
         throw new bo("commands.particle.usage");
      } else {
         boolean var3 = false;
         net.minecraft.util.as var4 = null;

         for (net.minecraft.util.as var8 : net.minecraft.util.as.values()) {
            if (var8.atN()) {
               if (var2[0].startsWith(var8.atJ())) {
                  var3 = true;
                  var4 = var8;
                  break;
               }
            } else if (var2[0].equals(var8.atJ())) {
               var3 = true;
               var4 = var8;
               break;
            }
         }

         if (!var3) {
            throw new n("commands.particle.notFound", var2[0]);
         } else {
            String var30 = var2[0];
            Vec3 var31 = var1.SP();
            double var32 = (double)((float)b(var31.dDW, var2[1], true));
            double var9 = (double)((float)b(var31.dDX, var2[2], true));
            double var11 = (double)((float)b(var31.dDY, var2[3], true));
            double var13 = (double)((float)dR(var2[4]));
            double var15 = (double)((float)dR(var2[5]));
            double var17 = (double)((float)dR(var2[6]));
            double var19 = (double)((float)dR(var2[7]));
            int var21 = 0;
            if (var2.length > 8) {
               var21 = x(var2[8], 0);
            }

            boolean var22 = var2.length > 9 && "force".equals(var2[9]);
            if (var1.SQ() instanceof net.minecraft.world.ai var24) {
               int[] var25 = new int[var4.atL()];
               if (var4.atN()) {
                  String[] var26 = var2[0].split("_", 3);

                  for (int var27 = 1; var27 < var26.length; var27++) {
                     try {
                        var25[var27 - 1] = Integer.parseInt(var26[var27]);
                     } catch (NumberFormatException var29) {
                        throw new n("commands.particle.notFound", var2[0]);
                     }
                  }
               }

               var24.a(var4, var22, var32, var9, var11, var21, var13, var15, var17, var19, var25);
               a(var1, this, "commands.particle.success", new Object[]{var30, Math.max(var21, 1)});
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, net.minecraft.util.as.atI())
         : (var2.length > 1 && var2.length <= 4 ? a(var2, 1, var3) : (var2.length == 10 ? a(var2, new String[]{"normal", "force"}) : null));
   }
}
