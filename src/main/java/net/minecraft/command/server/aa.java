package net.minecraft.command.server;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bt;

public class aa extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "tp";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.tp.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.tp.usage");
      } else {
         byte var3 = 0;
         Object var4;
         if (var2.length != 2 && var2.length != 4 && var2.length != 6) {
            var4 = b(var1);
         } else {
            var4 = b(var1, var2[0]);
            var3 = 1;
         }

         if (var2.length != 1 && var2.length != 2) {
            if (var2.length < var3 + 3) {
               throw new bo("commands.tp.usage");
            }

            if (((Entity)var4).bes != null) {
               int var14 = var3 + 1;
               net.minecraft.command.b var6 = a(((Entity)var4).gW, var2[var3], true);
               net.minecraft.command.b var7 = a(((Entity)var4).gX, var2[var14++], 0, 0, false);
               net.minecraft.command.b var8 = a(((Entity)var4).gY, var2[var14++], true);
               net.minecraft.command.b var9 = a((double)((Entity)var4).pn, var2.length > var14 ? var2[var14++] : "~", false);
               net.minecraft.command.b var10 = a((double)((Entity)var4).po, var2.length > var14 ? var2[var14] : "~", false);
               if (var4 instanceof net.minecraft.entity.player.e) {
                  EnumSet var17 = EnumSet.noneOf(net.minecraft.network.play.server.j.class);
                  if (var6.SI()) {
                     var17.add(net.minecraft.network.play.server.j.dfD);
                  }

                  if (var7.SI()) {
                     var17.add(net.minecraft.network.play.server.j.dfE);
                  }

                  if (var8.SI()) {
                     var17.add(net.minecraft.network.play.server.j.dfF);
                  }

                  if (var10.SI()) {
                     var17.add(net.minecraft.network.play.server.j.dfH);
                  }

                  if (var9.SI()) {
                     var17.add(net.minecraft.network.play.server.j.dfG);
                  }

                  float var18 = (float)var9.SH();
                  if (!var9.SI()) {
                     var18 = bt.bN(var18);
                  }

                  float var13 = (float)var10.SH();
                  if (!var10.SI()) {
                     var13 = bt.bN(var13);
                  }

                  if (var13 > 90.0F || var13 < -90.0F) {
                     var13 = bt.bN(180.0F - var13);
                     var18 = bt.bN(var18 + 180.0F);
                  }

                  ((Entity)var4).E(null);
                  ((net.minecraft.entity.player.e)var4).cMn.a(var6.SH(), var7.SH(), var8.SH(), var18, var13, var17);
                  ((Entity)var4).aR(var18);
               } else {
                  float var11 = (float)bt.aM(var9.SG());
                  float var12 = (float)bt.aM(var10.SG());
                  if (var12 > 90.0F || var12 < -90.0F) {
                     var12 = bt.bN(180.0F - var12);
                     var11 = bt.bN(var11 + 180.0F);
                  }

                  ((Entity)var4).b(var6.SG(), var7.SG(), var8.SG(), var11, var12);
                  ((Entity)var4).aR(var11);
               }

               a(var1, this, "commands.tp.success.coordinates", new Object[]{((Entity)var4).yH(), var6.SG(), var7.SG(), var8.SG()});
            }
         } else {
            Entity var5 = b(var1, var2[var2.length - 1]);
            if (var5.bes != ((Entity)var4).bes) {
               throw new net.minecraft.command.n("commands.tp.notSameDimension");
            }

            ((Entity)var4).E(null);
            if (var4 instanceof net.minecraft.entity.player.e) {
               ((net.minecraft.entity.player.e)var4).cMn.f(var5.gW, var5.gX, var5.gY, var5.pn, var5.po);
            } else {
               ((Entity)var4).b(var5.gW, var5.gX, var5.gY, var5.pn, var5.po);
            }

            a(var1, this, "commands.tp.success", new Object[]{((Entity)var4).yH(), var5.yH()});
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length != 1 && var2.length != 2 ? null : a(var2, MinecraftServer.age().SM());
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var2 == 0;
   }
}
