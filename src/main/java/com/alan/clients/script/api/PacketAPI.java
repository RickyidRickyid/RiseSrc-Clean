package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptEntity;
import com.alan.clients.script.api.wrapper.impl.ScriptItemStack;
import com.alan.clients.script.api.wrapper.impl.packet.ScriptPacket;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import hackclient.rise.a;
import hackclient.rise.ahu;
import hackclient.rise.bu;
import net.minecraft.client.d;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.c;
import net.minecraft.network.play.client.e;
import net.minecraft.network.play.client.f;
import net.minecraft.network.play.client.h;
import net.minecraft.network.play.client.i;
import net.minecraft.network.play.client.j;
import net.minecraft.network.play.client.k;
import net.minecraft.network.play.client.l;
import net.minecraft.network.play.client.m;
import net.minecraft.network.play.client.n;
import net.minecraft.network.play.client.o;
import net.minecraft.network.play.client.p;
import net.minecraft.network.play.client.q;
import net.minecraft.network.play.client.s;
import net.minecraft.network.play.client.u;
import net.minecraft.network.play.client.w;
import net.minecraft.network.play.client.x;
import net.minecraft.network.play.client.y;
import net.minecraft.network.play.client.z;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.b;

public class PacketAPI extends API {
   public void receivePacket(ScriptPacket<?> var1) {
      if (var1 != null && var1.getWrapped() != null) {
         ahu.q(var1.getWrapped());
      }
   }

   public void sendBlockPlacement(int var1, int var2, int var3, int var4, float var5, float var6, float var7) {
      b var10002 = new b(var1, var2, var3);
      bu var10004 = a.a.h().b(bu.class);
      ahu.m(new k(var10002, var4, bu.bO(), var5, var6, var7));
   }

   public void sendKeepAlive(int var1) {
      ahu.m(new net.minecraft.network.play.client.a(var1));
   }

   public void sendMessage(String var1) {
      ahu.m(new net.minecraft.network.play.client.b(var1));
   }

   public void sendUseEntity(ScriptEntity var1, String var2) {
      this.sendUseEntity(var1.getEntityId(), var2);
   }

   public void sendUseEntity(int var1, String var2) {
      ahu.m(new c(d.BL().bkd.cn(var1), net.minecraft.network.play.client.d.valueOf(var2)));
   }

   public void sendUseEntity(int var1, ScriptVector3d var2) {
      ahu.m(new c(d.BL().bkd.cn(var1), new Vec3(var2.getX(), var2.getY(), var2.getZ())));
   }

   public void sendUseEntity(ScriptEntity var1, ScriptVector3d var2) {
      this.sendUseEntity(var1.getEntityId(), var2);
   }

   public void sendPosition(boolean var1) {
      ahu.m(new e(var1));
   }

   public void sendPosition(double var1, double var3, double var5, boolean var7) {
      ahu.m(new f(var1, var3, var5, var7));
   }

   public void sendPosition(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      ahu.m(new h(var1, var3, var5, var7, var8, var9));
   }

   public void sendDigging(String var1, ScriptVector3d var2, String var3) {
      ahu.m(new i(j.valueOf(var1), new b(var2.getX(), var2.getY(), var2.getZ()), ao.valueOf(var3)));
   }

   public void sendPlacement() {
      bu var10002 = a.a.h().b(bu.class);
      ahu.m(new k(bu.bO()));
   }

   public void sendPlacement(ScriptVector3d var1, int var2, float var3, float var4, float var5) {
      b var10002 = new b(var1.getX(), var1.getY(), var1.getZ());
      bu var10004 = a.a.h().b(bu.class);
      ahu.m(new k(var10002, var2, bu.bO(), var3, var4, var5));
   }

   public void sendPlacement(ScriptVector3d var1, int var2, ScriptItemStack var3, float var4, float var5, float var6) {
      ahu.m(new k(new b(var1.getX(), var1.getY(), var1.getZ()), var2, var3.getWrapped(), var4, var5, var6));
   }

   public void sendChangeItem(int var1) {
      ahu.m(new l(var1));
   }

   public void sendAnimation(int var1, String var2) {
      ahu.m(new m());
   }

   public void sendEntityAction(int var1, String var2) {
      ahu.m(new n(d.BL().bkd.cn(var1), o.valueOf(var2)));
   }

   public void sendInput(float var1, float var2, boolean var3, boolean var4) {
      ahu.m(new p(var1, var2, var3, var4));
   }

   public void sendCloseWindow(int var1) {
      ahu.m(new q(var1));
   }

   public void sendCloseWindow() {
      ahu.m(new q(d.BL().bki.cLq.cWb));
   }

   public void sendEnchantItem(int var1, int var2) {
      ahu.m(new u(var1, var2));
   }

   public void sendEnchantItem(int var1) {
      ahu.m(new u(d.BL().bki.cLq.cWb, var1));
   }

   public void sendTransaction(int var1, short var2, boolean var3) {
      ahu.m(new s(var1, var2, var3));
   }

   public void sendAbilities() {
      ahu.m(new w(d.BL().bki.cLJ));
   }

   public void sendAbilities(boolean var1, boolean var2, boolean var3) {
      net.minecraft.entity.player.i var4 = new net.minecraft.entity.player.i();
      var4.cNa = var1;
      var4.cNb = var2;
      var4.cNc = var3;
      ahu.m(new w(var4));
   }

   public void sendTabComplete(String var1) {
      ahu.m(new x(var1));
   }

   public void sendTabComplete(String var1, ScriptVector3d var2) {
      ahu.m(new x(var1, new b(var2.getX(), var2.getY(), var2.getZ())));
   }

   public void sendStatus(String var1) {
      ahu.m(new z(aa.valueOf(var1)));
   }

   public void sendSettings() {
      ahu.m(new y());
   }
}
