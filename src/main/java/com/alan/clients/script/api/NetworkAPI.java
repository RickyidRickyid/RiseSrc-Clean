package com.alan.clients.script.api;

import hackclient.rise.ChatUtil;
import java.util.Arrays;
import javax.script.ScriptException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.play.b;
import net.minecraft.network.play.client.a;
import net.minecraft.network.play.client.ab;
import net.minecraft.network.play.client.ac;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.c;
import net.minecraft.network.play.client.e;
import net.minecraft.network.play.client.f;
import net.minecraft.network.play.client.g;
import net.minecraft.network.play.client.h;
import net.minecraft.network.play.client.i;
import net.minecraft.network.play.client.k;
import net.minecraft.network.play.client.l;
import net.minecraft.network.play.client.m;
import net.minecraft.network.play.client.n;
import net.minecraft.network.play.client.p;
import net.minecraft.network.play.client.q;
import net.minecraft.network.play.client.r;
import net.minecraft.network.play.client.s;
import net.minecraft.network.play.client.t;
import net.minecraft.network.play.client.u;
import net.minecraft.network.play.client.v;
import net.minecraft.network.play.client.w;
import net.minecraft.network.play.client.x;
import net.minecraft.network.play.client.y;
import net.minecraft.network.play.client.z;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.ae;
import net.minecraft.network.play.server.af;
import net.minecraft.network.play.server.ag;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.aj;
import net.minecraft.network.play.server.al;
import net.minecraft.network.play.server.an;
import net.minecraft.network.play.server.ao;
import net.minecraft.network.play.server.ap;
import net.minecraft.network.play.server.aq;
import net.minecraft.network.play.server.ar;
import net.minecraft.network.play.server.as;
import net.minecraft.network.play.server.at;
import net.minecraft.network.play.server.au;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.aw;
import net.minecraft.network.play.server.ax;
import net.minecraft.network.play.server.ay;
import net.minecraft.network.play.server.az;
import net.minecraft.network.play.server.ba;
import net.minecraft.network.play.server.bb;
import net.minecraft.network.play.server.bc;
import net.minecraft.network.play.server.bd;
import net.minecraft.network.play.server.be;
import net.minecraft.network.play.server.bf;
import net.minecraft.network.play.server.bg;
import net.minecraft.network.play.server.bh;
import net.minecraft.network.play.server.bi;
import net.minecraft.network.play.server.bl;
import net.minecraft.network.play.server.bm;
import net.minecraft.network.play.server.bn;
import net.minecraft.network.play.server.bo;
import net.minecraft.network.play.server.bq;
import net.minecraft.network.play.server.br;
import net.minecraft.network.play.server.bs;
import net.minecraft.network.play.server.bt;
import net.minecraft.network.play.server.bu;
import net.minecraft.network.play.server.bv;
import net.minecraft.network.play.server.bx;
import net.minecraft.network.play.server.by;
import net.minecraft.network.play.server.ca;
import net.minecraft.network.play.server.cc;
import net.minecraft.network.play.server.cd;
import net.minecraft.network.play.server.ce;
import net.minecraft.network.play.server.cf;
import net.minecraft.network.play.server.d;
import net.minecraft.network.play.server.o;

public class NetworkAPI extends API {
   public static final Class<Packet<b>>[] serverbound = new Class[]{
      a.class,
      net.minecraft.network.play.client.b.class,
      c.class,
      e.class,
      f.class,
      g.class,
      h.class,
      i.class,
      k.class,
      l.class,
      m.class,
      n.class,
      p.class,
      q.class,
      r.class,
      s.class,
      t.class,
      u.class,
      v.class,
      w.class,
      x.class,
      y.class,
      z.class,
      ab.class,
      ac.class,
      ad.class
   };
   public static final Class<Packet<net.minecraft.network.play.a>>[] clientbound = new Class[]{
      net.minecraft.network.play.server.a.class,
      net.minecraft.network.play.server.b.class,
      net.minecraft.network.play.server.c.class,
      d.class,
      net.minecraft.network.play.server.e.class,
      net.minecraft.network.play.server.f.class,
      net.minecraft.network.play.server.g.class,
      net.minecraft.network.play.server.h.class,
      net.minecraft.network.play.server.i.class,
      net.minecraft.network.play.server.k.class,
      net.minecraft.network.play.server.l.class,
      net.minecraft.network.play.server.m.class,
      net.minecraft.network.play.server.n.class,
      o.class,
      net.minecraft.network.play.server.p.class,
      net.minecraft.network.play.server.q.class,
      net.minecraft.network.play.server.r.class,
      net.minecraft.network.play.server.s.class,
      net.minecraft.network.play.server.t.class,
      net.minecraft.network.play.server.u.class,
      net.minecraft.network.play.server.v.class,
      net.minecraft.network.play.server.z.class,
      aa.class,
      net.minecraft.network.play.server.ab.class,
      net.minecraft.network.play.server.ac.class,
      net.minecraft.network.play.server.ad.class,
      ae.class,
      af.class,
      ag.class,
      ah.class,
      aj.class,
      al.class,
      an.class,
      ao.class,
      ap.class,
      aq.class,
      ar.class,
      as.class,
      at.class,
      au.class,
      av.class,
      aw.class,
      ax.class,
      ay.class,
      az.class,
      ba.class,
      bb.class,
      bc.class,
      bd.class,
      be.class,
      bf.class,
      bg.class,
      bh.class,
      bi.class,
      bl.class,
      bm.class,
      bn.class,
      bo.class,
      bq.class,
      br.class,
      bs.class,
      bt.class,
      bu.class,
      bv.class,
      bx.class,
      by.class,
      ca.class,
      cc.class,
      cd.class,
      ce.class,
      cf.class
   };

   private static Packet<?> instantiatePacket(EnumConnectionState var0, int var1, Object... var2) {
      try {
      try {
         Packet var3 = null;

         try {
            if (var0 == EnumConnectionState.dch) {
               var3 = (Packet)Arrays.stream(clientbound[var1].getConstructors())
                  .filter(var1x -> var1x.getParameterCount() == var2.length)
                  .findFirst()
                  .get()
                  .newInstance(var2);
            } else if (var0 == EnumConnectionState.dcg) {
               var3 = (Packet)Arrays.stream(serverbound[var1].getConstructors())
                  .filter(var1x -> var1x.getParameterCount() == var2.length)
                  .findFirst()
                  .get()
                  .newInstance(var2);
            }
         } catch (Exception var5) {
            ChatUtil.b("Failed to instantiate packet!");
            throw new ScriptException(var5);
         }

         return var3;
      } catch (Throwable var6) {
         throw var6;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void sendPacket(int var1, Object... var2) {
      Packet var3 = instantiatePacket(EnumConnectionState.dcg, var1, var2);
      MC.BG().u(var3);
   }

   public void receivePacket(int var1, Object... var2) {
      Packet var3 = instantiatePacket(EnumConnectionState.dch, var1, var2);
      MC.BG().w(var3);
   }

   public boolean isSingleplayer() {
      return MC.isSingleplayer();
   }

   public boolean isMultiplayer() {
      return !MC.isSingleplayer() && MC.BQ() != null;
   }

   public String getServerIP() {
      return MC.BQ() != null ? MC.BQ().bHf : null;
   }

   public String getServerName() {
      return MC.BQ() != null ? MC.BQ().fc : null;
   }

   public String getServerMOTD() {
      return MC.BQ() != null ? MC.BQ().bHh : null;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
