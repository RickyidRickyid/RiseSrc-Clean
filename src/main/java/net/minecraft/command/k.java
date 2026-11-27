package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.server.MinecraftServer;

public class k extends a {
   @Override
   public String SJ() {
      return "effect";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.effect.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 2) {
         throw new bo("commands.effect.usage");
      } else {
         EntityLivingBase var3 = a(var1, var2[0], EntityLivingBase.class);
         if (var2[1].equals("clear")) {
            if (var3.Wx().isEmpty()) {
               throw new n("commands.effect.failure.notActive.all", var3.yH());
            }

            var3.Ww();
            a(var1, this, "commands.effect.success.removed.all", new Object[]{var3.yH()});
         } else {
            int var4;
            try {
               var4 = x(var2[1], 1);
            } catch (ax var11) {
               net.minecraft.potion.a var6 = net.minecraft.potion.a.eZ(var2[1]);
               if (var6 == null) {
                  throw var11;
               }

               var4 = var6.dkr;
            }

            int var5 = 600;
            int var12 = 30;
            int var7 = 0;
            if (var4 < 0 || var4 >= net.minecraft.potion.a.djJ.length || net.minecraft.potion.a.djJ[var4] == null) {
               throw new ax("commands.effect.notFound", var4);
            }

            net.minecraft.potion.a var8 = net.minecraft.potion.a.djJ[var4];
            if (var2.length >= 3) {
               var12 = h(var2[2], 0, 1000000);
               if (var8.ajI()) {
                  var5 = var12;
               } else {
                  var5 = var12 * 20;
               }
            } else if (var8.ajI()) {
               var5 = 1;
            }

            if (var2.length >= 4) {
               var7 = h(var2[3], 0, 255);
            }

            boolean var9 = var2.length < 5 || !"true".equalsIgnoreCase(var2[4]);
            if (var12 > 0) {
               net.minecraft.potion.d var10 = new net.minecraft.potion.d(var4, var5, var7, false, var9);
               var3.b(var10);
               a(var1, this, "commands.effect.success", new Object[]{new net.minecraft.util.t(var10.ajV()), var4, var7, var3.yH(), var12});
            } else {
               if (!var3.isPotionActive(var4)) {
                  throw new n("commands.effect.failure.notActive", new net.minecraft.util.t(var8.getName()), var3.yH());
               }

               var3.eL(var4);
               a(var1, this, "commands.effect.success.removed", new Object[]{new net.minecraft.util.t(var8.getName()), var3.yH()});
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, this.SM())
         : (var2.length == 2 ? a(var2, net.minecraft.potion.a.ajH()) : (var2.length == 5 ? a(var2, new String[]{"true", "false"}) : null));
   }

   protected String[] SM() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
