package net.minecraft.command;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;

public class bm extends u implements at {
   public bm() {
      this.b(new al());
      this.b(new r());
      this.b(new j());
      this.b(new i());
      this.b(new w());
      this.b(new an());
      this.b(new ap());
      this.b(new ar());
      this.b(new net.minecraft.command.server.aa());
      this.b(new t());
      this.b(new aa());
      this.b(new ak());
      this.b(new k());
      this.b(new l());
      this.b(new y());
      this.b(new net.minecraft.command.server.j());
      this.b(new ah());
      this.b(new v());
      this.b(new h());
      this.b(new net.minecraft.command.server.m());
      this.b(new net.minecraft.command.server.h());
      this.b(new ag());
      this.b(new net.minecraft.command.server.x());
      this.b(new s());
      this.b(new d());
      this.b(new net.minecraft.command.server.ab());
      this.b(new ai());
      this.b(new z());
      this.b(new net.minecraft.command.server.v());
      this.b(new o());
      this.b(new ao());
      this.b(new net.minecraft.command.server.a());
      this.b(new net.minecraft.command.server.z());
      this.b(new net.minecraft.command.server.w());
      this.b(new q());
      this.b(new e());
      this.b(new g());
      this.b(new c());
      this.b(new net.minecraft.command.server.ac());
      this.b(new net.minecraft.command.server.n());
      this.b(new aq());
      this.b(new am());
      this.b(new m());
      if (MinecraftServer.age().amf()) {
         this.b(new net.minecraft.command.server.o());
         this.b(new net.minecraft.command.server.i());
         this.b(new net.minecraft.command.server.y());
         this.b(new net.minecraft.command.server.s());
         this.b(new net.minecraft.command.server.t());
         this.b(new net.minecraft.command.server.u());
         this.b(new net.minecraft.command.server.c());
         this.b(new net.minecraft.command.server.p());
         this.b(new net.minecraft.command.server.d());
         this.b(new net.minecraft.command.server.k());
         this.b(new net.minecraft.command.server.q());
         this.b(new ae());
         this.b(new net.minecraft.command.server.l());
         this.b(new net.minecraft.command.server.ad());
         this.b(new af());
      } else {
         this.b(new net.minecraft.command.server.r());
      }

      a.a(this);
   }

   @Override
   public void a(aw var1, au var2, int var3, String var4, Object... var5) {
      boolean var6 = true;
      MinecraftServer var7 = MinecraftServer.age();
      if (!var1.SS()) {
         var6 = false;
      }

      net.minecraft.util.t var8 = new net.minecraft.util.t("chat.type.admin", var1.yH(), new net.minecraft.util.t(var4, var5));
      var8.asb().b(net.minecraft.util.an.dzi);
      var8.asb().g(true);
      if (var6) {
         for (EntityPlayer var10 : var7.amq().ann()) {
            if (var10 != var1 && var7.amq().k(var10.IQ()) && var2.a(var1)) {
               boolean var11 = var1 instanceof MinecraftServer && MinecraftServer.age().alF();
               boolean var12 = var1 instanceof net.minecraft.network.rcon.a && MinecraftServer.age().alE();
               if (var11 || var12 || !(var1 instanceof net.minecraft.network.rcon.a) && !(var1 instanceof MinecraftServer)) {
                  var10.a(var8);
               }
            }
         }
      }

      if (var1 != var7 && var7.dnW[0].SU().gy("logAdminCommands")) {
         var7.a(var8);
      }

      boolean var13 = var7.dnW[0].SU().gy("sendCommandFeedback");
      if (var1 instanceof net.minecraft.command.server.e) {
         var13 = ((net.minecraft.command.server.e)var1).Tn();
      }

      if ((var3 & 1) != 1 && var13 || var1 instanceof MinecraftServer) {
         var1.a(new net.minecraft.util.t(var4, var5));
      }
   }
}
