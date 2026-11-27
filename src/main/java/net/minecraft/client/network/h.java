package net.minecraft.client.network;

import com.google.common.collect.Maps;
import com.google.common.util.concurrent.Futures;
import com.mojang.authlib.GameProfile;
import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import hackclient.rise.DisablerModule;
import hackclient.rise.Disabler_Mode_kp;
import hackclient.rise.Event_fe;
import hackclient.rise.aeb;
import hackclient.rise.aft;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.client.audio.GuardianSound;
import net.minecraft.client.gui.aq;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.bx;
import net.minecraft.client.gui.ca;
import net.minecraft.client.gui.ct;
import net.minecraft.client.gui.cw;
import net.minecraft.client.particle.bc;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai;
import net.minecraft.entity.item.v;
import net.minecraft.entity.item.w;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.al;
import net.minecraft.network.play.client.ab;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.ac;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.ae;
import net.minecraft.network.play.server.af;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.aj;
import net.minecraft.network.play.server.am;
import net.minecraft.network.play.server.ap;
import net.minecraft.network.play.server.ar;
import net.minecraft.network.play.server.at;
import net.minecraft.network.play.server.au;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.aw;
import net.minecraft.network.play.server.ax;
import net.minecraft.network.play.server.ay;
import net.minecraft.network.play.server.az;
import net.minecraft.network.play.server.bb;
import net.minecraft.network.play.server.bd;
import net.minecraft.network.play.server.be;
import net.minecraft.network.play.server.bf;
import net.minecraft.network.play.server.bg;
import net.minecraft.network.play.server.bh;
import net.minecraft.network.play.server.bi;
import net.minecraft.network.play.server.bj;
import net.minecraft.network.play.server.bk;
import net.minecraft.network.play.server.bl;
import net.minecraft.network.play.server.bm;
import net.minecraft.network.play.server.bn;
import net.minecraft.network.play.server.bq;
import net.minecraft.network.play.server.br;
import net.minecraft.network.play.server.bs;
import net.minecraft.network.play.server.bu;
import net.minecraft.network.play.server.bv;
import net.minecraft.network.play.server.by;
import net.minecraft.network.play.server.cb;
import net.minecraft.network.play.server.cc;
import net.minecraft.network.play.server.cd;
import net.minecraft.network.play.server.ce;
import net.minecraft.network.play.server.cf;
import net.minecraft.network.play.server.z;
import net.minecraft.tileentity.x;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.world.ag;
import net.minecraft.world.an;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h implements Cloneable, net.minecraft.network.play.a {
   private static final Logger bIi = LogManager.getLogger();
   final net.minecraft.network.r bIj;
   private final GameProfile bIk;
   private final bp bIl;
   net.minecraft.client.d bIm;
   private net.minecraft.client.multiplayer.j bIn;
   public boolean bIo;
   private final Map<UUID, o> bIp = Maps.newHashMap();
   public int bIq = 20;
   private boolean bIr = false;
   private final Random bIs = new Random();
   private final DisablerModule bIt = hackclient.rise.a.a.g().c(DisablerModule.class);

   public h(net.minecraft.client.d var1, bp var2, net.minecraft.network.r var3, GameProfile var4) {
      this.bIm = var1;
      this.bIl = var2;
      this.bIj = var3;
      this.bIk = var4;
   }

   public h IO() {
      try {
         return (h)super.clone();
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public void hK() {
      this.bIn = null;
   }

   @Override
   public void a(net.minecraft.network.play.server.b var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bjS = new net.minecraft.client.multiplayer.d(this.bIm, this);
      this.bIn = new net.minecraft.client.multiplayer.j(
         this, new an(0L, var1.IR(), false, var1.isHardcoreMode(), var1.agZ()), var1.getDimension(), var1.agY(), this.bIm.bkU
      );
      this.bIm.aLB.cll = var1.agY();
      this.bIm.a(this.bIn);
      this.bIm.bki.cwk = var1.getDimension();
      this.bIm.a(new net.minecraft.client.gui.r(this));
      this.bIm.bki.eu(var1.getEntityId());
      this.bIq = var1.getMaxPlayers();
      this.bIm.bki.bL(var1.isReducedDebugInfo());
      this.bIm.bjS.a(var1.IR());
      this.bIm.aLB.Rx();

      try {
         String var2 = null;

         try {
            net.minecraft.client.multiplayer.f var3 = this.bIm.BQ();
            if (var3 != null && var3.bHf != null) {
               var2 = var3.bHf;
            }
         } catch (Throwable var6) {
         }

         if (var2 == null) {
            try {
               SocketAddress var9 = this.bIj.afN();
               if (var9 != null) {
                  String var4 = var9.toString();
                  if (var4 != null) {
                     var4 = var4.trim();
                     if (var4.startsWith("/")) {
                        var4 = var4.substring(1);
                     }

                     var2 = var4;
                  }
               }
            } catch (Throwable var5) {
            }
         }

         aft.ts().bB(var2);
      } catch (Throwable var7) {
      }

      if (this.bIt.isEnabled() && this.bIt.wt.xq()) {
         Disabler_Mode_kp var8 = (Disabler_Mode_kp)this.bIt.wt.xw();
         if (var8.zv.xq()) {
            return;
         }
      }

      this.bIj.B(new ab("MC|Brand", new ak(Unpooled.buffer()).eV(net.minecraft.client.b.AZ())));
   }

   @Override
   public void a(net.minecraft.network.play.server.p var1) {
      al.a(var1, this, this.bIm);
      double var2 = (double)var1.xf() / 32.0;
      double var4 = (double)var1.xg() / 32.0;
      double var6 = (double)var1.xj() / 32.0;
      Object var8 = null;
      if (var1.ahs() == 10) {
         var8 = net.minecraft.entity.item.k.a(this.bIn, var2, var4, var6, net.minecraft.entity.item.m.fh(var1.aht()));
      } else if (var1.ahs() == 90) {
         Entity var9 = this.bIn.cn(var1.aht());
         if (var9 instanceof EntityPlayer) {
            var8 = new net.minecraft.entity.projectile.d(this.bIn, var2, var4, var6, (EntityPlayer)var9);
         }

         var1.gz(0);
      } else if (var1.ahs() == 60) {
         var8 = new net.minecraft.entity.projectile.a(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 61) {
         var8 = new net.minecraft.entity.projectile.h(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 71) {
         var8 = new net.minecraft.entity.item.j(this.bIn, new net.minecraft.util.b(bt.aI(var2), bt.aI(var4), bt.aI(var6)), ao.hz(var1.aht()));
         var1.gz(0);
      } else if (var1.ahs() == 77) {
         var8 = new net.minecraft.entity.m(this.bIn, new net.minecraft.util.b(bt.aI(var2), bt.aI(var4), bt.aI(var6)));
         var1.gz(0);
      } else if (var1.ahs() == 65) {
         var8 = new net.minecraft.entity.item.e(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 72) {
         var8 = new net.minecraft.entity.item.d(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 76) {
         var8 = new net.minecraft.entity.item.h(this.bIn, var2, var4, var6, null);
      } else if (var1.ahs() == 63) {
         var8 = new net.minecraft.entity.projectile.e(
            this.bIn, var2, var4, var6, (double)var1.ahn() / 8000.0, (double)var1.aho() / 8000.0, (double)var1.ahp() / 8000.0
         );
         var1.gz(0);
      } else if (var1.ahs() == 64) {
         var8 = new net.minecraft.entity.projectile.g(
            this.bIn, var2, var4, var6, (double)var1.ahn() / 8000.0, (double)var1.aho() / 8000.0, (double)var1.ahp() / 8000.0
         );
         var1.gz(0);
      } else if (var1.ahs() == 66) {
         var8 = new net.minecraft.entity.projectile.j(
            this.bIn, var2, var4, var6, (double)var1.ahn() / 8000.0, (double)var1.aho() / 8000.0, (double)var1.ahp() / 8000.0
         );
         var1.gz(0);
      } else if (var1.ahs() == 62) {
         var8 = new net.minecraft.entity.projectile.b(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 73) {
         var8 = new net.minecraft.entity.projectile.f(this.bIn, var2, var4, var6, var1.aht());
         var1.gz(0);
      } else if (var1.ahs() == 75) {
         var8 = new net.minecraft.entity.item.f(this.bIn, var2, var4, var6);
         var1.gz(0);
      } else if (var1.ahs() == 1) {
         var8 = new net.minecraft.entity.item.b(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 50) {
         var8 = new v(this.bIn, var2, var4, var6, null);
      } else if (var1.ahs() == 78) {
         var8 = new net.minecraft.entity.item.a(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 51) {
         var8 = new net.minecraft.entity.item.c(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 2) {
         var8 = new net.minecraft.entity.item.i(this.bIn, var2, var4, var6);
      } else if (var1.ahs() == 70) {
         var8 = new net.minecraft.entity.item.g(this.bIn, var2, var4, var6, Block.aL(var1.aht() & 65535));
         var1.gz(0);
      }

      if (var8 != null) {
         ((Entity)var8).ao = var1.xf();
         ((Entity)var8).ap = var1.xg();
         ((Entity)var8).aq = var1.xj();
         ((Entity)var8).po = (float)(var1.ahq() * 360) / 256.0F;
         ((Entity)var8).pn = (float)(var1.ahr() * 360) / 256.0F;
         Entity[] var12 = ((Entity)var8).UQ();
         if (var12 != null) {
            int var10 = var1.getEntityID() - ((Entity)var8).getEntityId();

            for (int var11 = 0; var11 < var12.length; var11++) {
               var12[var11].eu(var12[var11].getEntityId() + var10);
            }
         }

         ((Entity)var8).eu(var1.getEntityID());
         this.bIn.a(var1.getEntityID(), (Entity)var8);
         if (var1.aht() > 0) {
            if (var1.ahs() == 60) {
               Entity var13 = this.bIn.cn(var1.aht());
               if (var13 instanceof EntityLivingBase && var8 instanceof net.minecraft.entity.projectile.a) {
                  ((net.minecraft.entity.projectile.a)var8).cNo = var13;
               }
            }

            ((Entity)var8).R((double)var1.ahn() / 8000.0, (double)var1.aho() / 8000.0, (double)var1.ahp() / 8000.0);
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.s var1) {
      al.a(var1, this, this.bIm);
      w var2 = new w(this.bIn, (double)var1.xf() / 32.0, (double)var1.xg() / 32.0, (double)var1.xj() / 32.0, var1.getXPValue());
      var2.ao = var1.xf();
      var2.ap = var1.xg();
      var2.aq = var1.xj();
      var2.pn = 0.0F;
      var2.po = 0.0F;
      var2.eu(var1.getEntityID());
      this.bIn.a(var1.getEntityID(), var2);
   }

   @Override
   public void a(aw var1) {
      al.a(var1, this, this.bIm);
      double var2 = (double)var1.aij() / 32.0;
      double var4 = (double)var1.aik() / 32.0;
      double var6 = (double)var1.ail() / 32.0;
      net.minecraft.entity.effect.a var8 = null;
      if (var1.aim() == 1) {
         var8 = new net.minecraft.entity.effect.a(this.bIn, var2, var4, var6);
      }

      if (var8 != null) {
         var8.ao = var1.aij();
         var8.ap = var1.aik();
         var8.aq = var1.ail();
         var8.pn = 0.0F;
         var8.po = 0.0F;
         var8.eu(var1.aii());
         this.bIn.az(var8);
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.r var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.entity.item.t var2 = new net.minecraft.entity.item.t(this.bIn, var1.yY(), var1.zj(), var1.getTitle());
      this.bIn.a(var1.getEntityID(), var2);
   }

   @Override
   public void a(net.minecraft.network.play.server.t var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityID());
      if (var2 != null) {
         var2.R((double)var1.ahz() / 8000.0, (double)var1.ahA() / 8000.0, (double)var1.ahB() / 8000.0);
      }
   }

   @Override
   public void a(ad var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityId());
      if (var2 != null && var1.ahJ() != null) {
         var2.Ub().B(var1.ahJ());
      }
   }

   @Override
   public void b(net.minecraft.network.play.server.n var1) {
      al.a(var1, this, this.bIm);
      double var2 = (double)var1.xf() / 32.0;
      double var4 = (double)var1.xg() / 32.0;
      double var6 = (double)var1.xj() / 32.0;
      float var8 = (float)(var1.ahj() * 360) / 256.0F;
      float var9 = (float)(var1.ahk() * 360) / 256.0F;
      net.minecraft.client.entity.b var10 = new net.minecraft.client.entity.b(this.bIm.bkd, this.d(var1.ahi()).IQ());
      var10.aTq = var10.cvC = (double)(var10.ao = var1.xf());
      var10.aTr = var10.cvD = (double)(var10.ap = var1.xg());
      var10.aTs = var10.cvE = (double)(var10.aq = var1.xj());
      int var11 = var1.ahl();
      hackclient.rise.a.a.n().H().b(var10);
      if (var11 == 0) {
         var10.cLn.cMS[var10.cLn.cMU] = null;
      } else {
         var10.cLn.cMS[var10.cLn.cMU] = new ItemStack(Item.fT(var11), 1, 0);
      }

      var10.a(var2, var4, var6, var8, var9);
      this.bIn.a(var1.getEntityID(), var10);
      List var12 = var1.ahh();
      if (var12 != null) {
         var10.Ub().B(var12);
      }
   }

   @Override
   public void a(z var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityId());
      if (var2 != null) {
         var2.ao = var1.xf();
         var2.ap = var1.xg();
         var2.aq = var1.xj();
         double var3 = (double)var2.ao / 32.0;
         double var5 = (double)var2.ap / 32.0;
         double var7 = (double)var2.aq / 32.0;
         float var9 = (float)(var1.ahj() * 360) / 256.0F;
         float var10 = (float)(var1.ahk() * 360) / 256.0F;
         if (Math.abs(var2.gW - var3) < 0.03125 && Math.abs(var2.gX - var5) < 0.015625 && Math.abs(var2.gY - var7) < 0.03125) {
            var2.a(var2.gW, var2.gX, var2.gY, var9, var10, 3, true);
         } else {
            var2.a(var3, var5, var7, var9, var10, 3, true);
         }

         var2.aO = var1.ahH();
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.k var1) {
      al.a(var1, this, this.bIm);
      if (var1.getHeldItemHotbarIndex() >= 0 && var1.getHeldItemHotbarIndex() < net.minecraft.entity.player.g.ads()) {
         this.bIm.bki.cLn.cMU = var1.getHeldItemHotbarIndex();
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.v var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = var1.l(this.bIn);
      if (var2 != null) {
         var2.ao = var2.ao + var1.ahD();
         var2.ap = var2.ap + var1.ahE();
         var2.aq = var2.aq + var1.ahF();
         double var3 = (double)var2.ao / 32.0;
         double var5 = (double)var2.ap / 32.0;
         double var7 = (double)var2.aq / 32.0;
         float var9 = var1.ahG() ? (float)(var1.ahj() * 360) / 256.0F : var2.pn;
         float var10 = var1.ahG() ? (float)(var1.ahk() * 360) / 256.0F : var2.po;
         var2.a(var3, var5, var7, var9, var10, 3, false);
         var2.aO = var1.ahH();
      }
   }

   @Override
   public void a(aa var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = var1.l(this.bIn);
      if (var2 != null) {
         float var3 = (float)(var1.ahj() * 360) / 256.0F;
         var2.aR(var3);
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.u var1) {
      al.a(var1, this, this.bIm);

      for (int var2 = 0; var2 < var1.ahC().length; var2++) {
         this.bIn.co(var1.ahC()[var2]);
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.i var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      double var3 = var1.getX();
      double var5 = var1.getY();
      double var7 = var1.getZ();
      float var9 = var1.getYaw();
      float var10 = var1.getPitch();
      Event_fe var11 = new Event_fe(
         new net.minecraft.network.play.client.h(var2.gW, var2.gX, var2.gY, var2.pn, var2.po, false), var3, var5, var7, var9, var10, var1.ahd()
      );
      hackclient.rise.a.a.e().d(var11);
      if (!var11.isCancelled()) {
         var3 = var11.getPosX();
         var5 = var11.getPosY();
         var7 = var11.getPosZ();
         var9 = var11.getYaw();
         var10 = var11.getPitch();
         if (var1.ahd().contains(net.minecraft.network.play.server.j.dfD)) {
            var3 += var2.gW;
         } else {
            var2.uf = 0.0;
         }

         if (var1.ahd().contains(net.minecraft.network.play.server.j.dfE)) {
            var5 += var2.gX;
         } else {
            var2.ug = 0.0;
         }

         if (var1.ahd().contains(net.minecraft.network.play.server.j.dfF)) {
            var7 += var2.gY;
         } else {
            var2.uh = 0.0;
         }

         if (var1.ahd().contains(net.minecraft.network.play.server.j.dfH)) {
            var10 += var2.po;
         }

         if (var1.ahd().contains(net.minecraft.network.play.server.j.dfG)) {
            var9 += var2.pn;
         }

         var2.a(var3, var5, var7, var9, var10);
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
            UserConnection var12 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var13 = PacketWrapper.create(ServerboundPackets1_9.ACCEPT_TELEPORTATION, var12);
            var13.write(Types.VAR_INT, var1.dfC);
            var13.sendToServer(Protocol1_9To1_8.class);
         }

         this.bIj.B(new net.minecraft.network.play.client.h(var3, var5, var7, var9, var10, false));
         if (!this.bIo) {
            this.bIm.bki.aTq = this.bIm.bki.gW;
            this.bIm.bki.aTr = this.bIm.bki.gX;
            this.bIm.bki.aTs = this.bIm.bki.gY;
            this.bIo = true;
            this.bIm.a(null);
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.al var1) {
      al.a(var1, this, this.bIm);

      for (am var5 : var1.ahU()) {
         this.bIn.a(var5.AN(), var5.zG());
      }
   }

   @Override
   public void a(aj var1) {
      al.a(var1, this, this.bIm);
      if (var1.ahT()) {
         if (var1.ahS() == 0) {
            this.bIn.b(var1.getChunkX(), var1.getChunkZ(), false);
            return;
         }

         this.bIn.b(var1.getChunkX(), var1.getChunkZ(), true);
      }

      this.bIn.d(var1.getChunkX() << 4, 0, var1.getChunkZ() << 4, (var1.getChunkX() << 4) + 15, 256, (var1.getChunkZ() << 4) + 15);
      net.minecraft.world.chunk.a var2 = this.bIn.aN(var1.getChunkX(), var1.getChunkZ());
      var2.a(var1.ahR(), var1.ahS(), var1.ahT());
      this.bIn.f(var1.getChunkX() << 4, 0, var1.getChunkZ() << 4, (var1.getChunkX() << 4) + 15, 256, (var1.getChunkZ() << 4) + 15);
      if (!var1.ahT() || !(this.bIn.dGB instanceof ag)) {
         var2.ayq();
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.an var1) {
      al.a(var1, this, this.bIm);
      this.bIn.a(var1.ahW(), var1.zG());
   }

   @Override
   public void a(net.minecraft.network.play.server.bt var1) {
      this.bIj.i(var1.aiY());
   }

   @Override
   public void f(ba var1) {
      this.bIm.a(null);
      if (this.bIl != null) {
         if (this.bIl instanceof ca) {
            this.bIm.a(new net.minecraft.realms.a(((ca)this.bIl).Gt(), "disconnect.lost", var1).getProxy());
         } else {
            this.bIm.a(new net.minecraft.client.gui.q(this.bIl, "disconnect.lost", var1));
         }
      } else {
         this.bIm.a(new net.minecraft.client.gui.q(new aq(new aeb()), "disconnect.lost", var1));
      }
   }

   public void u(Packet var1) {
      this.bIj.B(var1);
   }

   public void v(Packet var1) {
      this.bIj.E(var1);
   }

   public void w(Packet var1) {
      this.bIj.C(var1);
   }

   public void x(Packet var1) {
      this.bIj.D(var1);
   }

   @Override
   public void a(net.minecraft.network.play.server.o var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.ahm());
      Object var3 = (EntityLivingBase)this.bIn.cn(var1.getEntityID());
      if (var3 == null) {
         var3 = this.bIm.bki;
      }

      if (var2 != null) {
         if (var2 instanceof w) {
            this.bIn.a(var2, "random.orb", 0.2F, ((this.bIs.nextFloat() - this.bIs.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         } else {
            this.bIn.a(var2, "random.pop", 0.2F, ((this.bIs.nextFloat() - this.bIs.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         }

         this.bIm.bkl.a(new bc(this.bIn, var2, (Entity)var3, 0.5F));
         this.bIn.co(var1.ahm());
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.c var1) {
      al.a(var1, this, this.bIm);
      if (var1.aha() == 2) {
         this.bIm.bky.a(var1.Ey(), false);
      } else {
         this.bIm.bky.Fk().c(var1.Ey());
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.m var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityID());
      if (var2 != null) {
         if (var1.getAnimationType() == 0) {
            EntityLivingBase var3 = (EntityLivingBase)var2;
            var3.swingItem();
         } else if (var1.getAnimationType() == 1) {
            var2.UM();
         } else if (var1.getAnimationType() == 2) {
            EntityPlayer var4 = (EntityPlayer)var2;
            var4.a(false, false, false);
         } else if (var1.getAnimationType() == 4) {
            this.bIm.bkl.a(var2, as.dAv);
         } else if (var1.getAnimationType() == 5) {
            this.bIm.bkl.a(var2, as.dAw);
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.l var1) {
      al.a(var1, this, this.bIm);
      var1.k(this.bIn).aj(var1.ahg());
   }

   @Override
   public void a(net.minecraft.network.play.server.q var1) {
      al.a(var1, this, this.bIm);
      double var2 = (double)var1.xf() / 32.0;
      double var4 = (double)var1.xg() / 32.0;
      double var6 = (double)var1.xj() / 32.0;
      float var8 = (float)(var1.ahj() * 360) / 256.0F;
      float var9 = (float)(var1.ahk() * 360) / 256.0F;
      EntityLivingBase var10 = (EntityLivingBase)net.minecraft.entity.n.a(var1.getEntityType(), this.bIm.bkd);
      var10.ao = var1.xf();
      var10.ap = var1.xg();
      var10.aq = var1.xj();
      var10.cxY = var10.pp = (float)(var1.ahy() * 360) / 256.0F;
      Entity[] var11 = var10.UQ();
      if (var11 != null) {
         int var12 = var1.getEntityID() - var10.getEntityId();

         for (Entity var16 : var11) {
            var16.eu(var16.getEntityId() + var12);
         }
      }

      var10.eu(var1.getEntityID());
      var10.a(var2, var4, var6, var8, var9);
      var10.uf = (double)((float)var1.ahv() / 8000.0F);
      var10.ug = (double)((float)var1.ahw() / 8000.0F);
      var10.uh = (double)((float)var1.ahx() / 8000.0F);
      this.bIn.a(var1.getEntityID(), var10);
      List var17 = var1.ahu();
      if (var17 != null) {
         var10.Ub().B(var17);
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.d var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bkd.I(var1.getTotalWorldTime());
      this.bIm.bkd.o(var1.getWorldTime());
   }

   @Override
   public void a(net.minecraft.network.play.server.f var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bki.a(var1.ahb(), true);
      this.bIm.bkd.awt().bx(var1.ahb());
   }

   @Override
   public void a(ac var1) {
      al.a(var1, this, this.bIm);
      Object var2 = this.bIn.cn(var1.getEntityId());
      Entity var3 = this.bIn.cn(var1.getVehicleEntityId());
      if (var1.getLeash() == 0) {
         boolean var4 = false;
         if (var1.getEntityId() == this.bIm.bki.getEntityId()) {
            var2 = this.bIm.bki;
            if (var3 instanceof net.minecraft.entity.item.b) {
               ((net.minecraft.entity.item.b)var3).aV(false);
            }

            var4 = ((Entity)var2).cva == null && var3 != null;
         } else if (var3 instanceof net.minecraft.entity.item.b) {
            ((net.minecraft.entity.item.b)var3).aV(true);
         }

         if (var2 == null) {
            return;
         }

         ((Entity)var2).E(var3);
         if (var4) {
            net.minecraft.client.settings.a var5 = this.bIm.aLB;
            this.bIm.bky.g(I18n.b("mount.onboard", net.minecraft.client.settings.a.dY(var5.ckP.cO())), false);
         }
      } else if (var1.getLeash() == 1 && var2 instanceof net.minecraft.entity.p) {
         if (var3 != null) {
            ((net.minecraft.entity.p)var2).a(var3, false);
         } else {
            ((net.minecraft.entity.p)var2).h(false, false);
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.ab var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = var1.l(this.bIn);
      if (var2 != null) {
         if (var1.getOpCode() == 21) {
            this.bIm.Cj().a(new GuardianSound((net.minecraft.entity.monster.r)var2));
         } else {
            var2.a(var1.getOpCode());
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.g var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bki.Q(var1.getHealth());
      this.bIm.bki.acK().hB(var1.getFoodLevel());
      this.bIm.bki.acK().bJ(var1.getSaturationLevel());
   }

   @Override
   public void a(net.minecraft.network.play.server.ag var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bki.a(var1.ahM(), var1.getTotalExperience(), var1.getLevel());
   }

   @Override
   public void a(net.minecraft.network.play.server.h var1) {
      al.a(var1, this, this.bIm);
      if (var1.ahc() != this.bIm.bki.cwk) {
         this.bIo = false;
         net.minecraft.scoreboard.i var2 = this.bIn.Tp();
         this.bIn = new net.minecraft.client.multiplayer.j(
            this, new an(0L, var1.IR(), false, this.bIm.bkd.awt().aAh(), var1.agZ()), var1.ahc(), var1.agY(), this.bIm.bkU
         );
         this.bIn.b(var2);
         this.bIm.a(this.bIn);
         this.bIm.bki.cwk = var1.ahc();
         this.bIm.a(new net.minecraft.client.gui.r(this));
      }

      this.bIm.bx(var1.ahc());
      this.bIm.bjS.a(var1.IR());
   }

   @Override
   public void a(ar var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.world.h var2 = new net.minecraft.world.h(this.bIm.bkd, null, var1.getX(), var1.getY(), var1.getZ(), var1.getStrength(), var1.aib());
      var2.ct(true);
      this.bIm.bki.uf = this.bIm.bki.uf + (double)var1.ahY();
      this.bIm.bki.ug = this.bIm.bki.ug + (double)var1.ahZ();
      this.bIm.bki.uh = this.bIm.bki.uh + (double)var1.aia();
      if (var1.ahY() != 0.0F && var1.ahZ() != 0.0F && var1.aia() != 0.0F) {
         this.bIm.bki.ae = 0;
      }
   }

   @Override
   public void a(ax var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      if ("minecraft:container".equals(var1.getGuiId())) {
         var2.a(new net.minecraft.inventory.ad(var1.ain(), var1.getSlotCount()));
         var2.cLq.cWb = var1.getWindowId();
      } else if ("minecraft:villager".equals(var1.getGuiId())) {
         var2.a(new ai(var2, var1.ain()));
         var2.cLq.cWb = var1.getWindowId();
      } else if ("EntityHorse".equals(var1.getGuiId())) {
         Entity var3 = this.bIn.cn(var1.getEntityId());
         if (var3 instanceof net.minecraft.entity.passive.f) {
            var2.a((net.minecraft.entity.passive.f)var3, new net.minecraft.inventory.a(var1.ain(), var1.getSlotCount()));
            var2.cLq.cWb = var1.getWindowId();
         }
      } else if (!var1.hasSlots()) {
         var2.a(new net.minecraft.client.player.inventory.b(var1.getGuiId(), var1.ain()));
         var2.cLq.cWb = var1.getWindowId();
      } else {
         net.minecraft.client.player.inventory.a var4 = new net.minecraft.client.player.inventory.a(var1.getGuiId(), var1.ain(), var1.getSlotCount());
         var2.a((net.minecraft.inventory.ab)var4);
         var2.cLq.cWb = var1.getWindowId();
      }
   }

   @Override
   public void a(az var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      if (var1.aio() == -1) {
         var2.cLn.e(var1.aiq());
      } else {
         boolean var3 = false;
         if (this.bIm.bkp instanceof net.minecraft.client.gui.inventory.j var4) {
            var3 = var4.Ht() != net.minecraft.creativetab.a.ctg.TA();
         }

         if (var1.aio() == 0 && var1.aip() >= 36 && var1.aip() < 45) {
            ItemStack var7 = var2.cLp.fM(var1.aip()).lN();
            if (var1.aiq() != null && (var7 == null || var7.dap < var1.aiq().dap)) {
               var1.aiq().das = 5;
            }

            try {
               var1.aiq().daq = var2.cLn.cMS[var1.aip() - 36].daq;
               var2.cLp.i(var1.aip(), var1.aiq());
            } catch (Exception var6) {
               var2.cLp.i(var1.aip(), var1.aiq());
            }
         } else if (var1.aio() == var2.cLq.cWb && (var1.aio() != 0 || !var3)) {
            var2.cLq.i(var1.aip(), var1.aiq());
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.bc var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.inventory.b var2 = null;
      net.minecraft.client.entity.c var3 = this.bIm.bki;
      if (var1.getWindowId() == 0) {
         var2 = var3.cLp;
      } else if (var1.getWindowId() == var3.cLq.cWb) {
         var2 = var3.cLq;
      }

      if (var2 != null && !var1.aiv()) {
         this.u(new net.minecraft.network.play.client.s(var1.getWindowId(), var1.getActionNumber(), true));
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         this.u(new net.minecraft.network.play.client.s(var1.getWindowId(), (short)0, false));
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.ba var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      if (var1.air() == 0) {
         var2.cLp.a(var1.ais());
      } else if (var1.air() == var2.cLq.cWb) {
         var2.cLq.a(var1.ais());
      }
   }

   @Override
   public void a(bg var1) {
      al.a(var1, this, this.bIm);
      Object var2 = this.bIn.K(var1.aix());
      if (!(var2 instanceof net.minecraft.tileentity.ag)) {
         var2 = new net.minecraft.tileentity.ag();
         ((net.minecraft.tileentity.d)var2).n(this.bIn);
         ((net.minecraft.tileentity.d)var2).ap(var1.aix());
      }

      this.bIm.bki.a((net.minecraft.tileentity.ag)var2);
   }

   @Override
   public void a(bd var1) {
      al.a(var1, this, this.bIm);
      boolean var2 = false;
      if (this.bIm.bkd.aJ(var1.AN()) && this.bIm.bkd.K(var1.AN()) instanceof net.minecraft.tileentity.ag var4) {
         if (var4.arA()) {
            System.arraycopy(var1.agQ(), 0, var4.dwN, 0, 4);
            var4.Mi();
         }

         var2 = true;
      }

      if (!var2 && this.bIm.bki != null) {
         this.bIm.bki.a(new net.minecraft.util.s("Unable to locate sign at " + var1.AN().xf() + ", " + var1.AN().xg() + ", " + var1.AN().xj()));
      }
   }

   @Override
   public void a(bf var1) {
      al.a(var1, this, this.bIm);
      if (this.bIm.bkd.aJ(var1.AN())) {
         net.minecraft.tileentity.d var2 = this.bIm.bkd.K(var1.AN());
         int var3 = var1.getTileEntityType();
         if (var3 == 1 && var2 instanceof net.minecraft.tileentity.ab
            || var3 == 2 && var2 instanceof net.minecraft.tileentity.o
            || var3 == 3 && var2 instanceof net.minecraft.tileentity.j
            || var3 == 4 && var2 instanceof net.minecraft.tileentity.aj
            || var3 == 5 && var2 instanceof x
            || var3 == 6 && var2 instanceof net.minecraft.tileentity.h) {
            var2.a(var1.aiw());
         }
      }
   }

   @Override
   public void a(bb var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      if (var2.cLq != null && var2.cLq.cWb == var1.getWindowId()) {
         var2.cLq.as(var1.ait(), var1.aiu());
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.e var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityID());
      if (var2 != null) {
         var2.c(var1.getEquipmentSlot(), var1.bO());
      }
   }

   @Override
   public void a(ay var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bki.Ed();
   }

   @Override
   public void a(net.minecraft.network.play.server.ao var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bkd.c(var1.ahW(), var1.ahX(), var1.getData1(), var1.getData2());
   }

   @Override
   public void a(ap var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bkd.b(var1.getBreakerId(), var1.yY(), var1.getProgress());
   }

   @Override
   public void a(net.minecraft.network.play.server.aq var1) {
      al.a(var1, this, this.bIm);

      for (int var2 = 0; var2 < var1.getChunkCount(); var2++) {
         int var3 = var1.gA(var2);
         int var4 = var1.gB(var2);
         this.bIn.b(var3, var4, true);
         this.bIn.d(var3 << 4, 0, var4 << 4, (var3 << 4) + 15, 256, (var4 << 4) + 15);
         net.minecraft.world.chunk.a var5 = this.bIn.aN(var3, var4);
         var5.a(var1.gC(var2), var1.gD(var2), true);
         this.bIn.f(var3 << 4, 0, var4 << 4, (var3 << 4) + 15, 256, (var4 << 4) + 15);
         if (!(this.bIn.dGB instanceof ag)) {
            var5.ayq();
         }
      }
   }

   @Override
   public void a(av var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      int var3 = var1.getGameState();
      float var4 = var1.aih();
      int var5 = bt.bL(var4 + 0.5F);
      if (var3 >= 0 && var3 < av.dhr.length && av.dhr[var3] != null) {
         var2.b(new net.minecraft.util.t(av.dhr[var3]));
      }

      if (var3 == 1) {
         this.bIn.awt().cH(true);
         this.bIn.cb(0.0F);
      } else if (var3 == 2) {
         this.bIn.awt().cH(false);
         this.bIn.cb(1.0F);
      } else if (var3 == 3) {
         this.bIm.bjS.a(net.minecraft.world.ao.ii(var5));
      } else if (var3 == 4) {
         this.bIm.a(new ct());
      } else if (var3 == 5) {
         net.minecraft.client.settings.a var6 = this.bIm.aLB;
         if (var4 == 0.0F) {
            this.bIm.a(new bx());
         } else if (var4 == 101.0F) {
            this.bIm
               .bky
               .Fk()
               .c(
                  new net.minecraft.util.t(
                     "demo.help.movement",
                     net.minecraft.client.settings.a.dY(var6.ckK.cO()),
                     net.minecraft.client.settings.a.dY(var6.ckL.cO()),
                     net.minecraft.client.settings.a.dY(var6.ckM.cO()),
                     net.minecraft.client.settings.a.dY(var6.ckN.cO())
                  )
               );
         } else if (var4 == 102.0F) {
            this.bIm.bky.Fk().c(new net.minecraft.util.t("demo.help.jump", net.minecraft.client.settings.a.dY(var6.ckO.cO())));
         } else if (var4 == 103.0F) {
            this.bIm.bky.Fk().c(new net.minecraft.util.t("demo.help.inventory", net.minecraft.client.settings.a.dY(var6.ckR.cO())));
         }
      } else if (var3 == 6) {
         this.bIn.a(var2.gW, var2.gX + (double)var2.getEyeHeight(), var2.gY, "random.successful_hit", 0.18F, 0.45F, false);
      } else if (var3 == 7) {
         this.bIn.cb(var4);
      } else if (var3 == 8) {
         this.bIn.bZ(var4);
      } else if (var3 == 10) {
         this.bIn.a(as.dBb, var2.gW, var2.gX, var2.gY, 0.0, 0.0, 0.0, new int[0]);
         this.bIn.a(var2.gW, var2.gX, var2.gY, "mob.guardian.curse", 1.0F, 1.0F, false);
      }
   }

   @Override
   public void a(be var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.world.storage.f var2 = bo.b(var1.getMapId(), this.bIm.bkd);
      var1.c(var2);
      this.bIm.bkr.Kb().a(var2);
   }

   @Override
   public void a(net.minecraft.network.play.server.as var1) {
      al.a(var1, this, this.bIm);
      if (var1.isSoundServerwide()) {
         this.bIm.bkd.d(var1.getSoundType(), var1.aic(), var1.getSoundData());
      } else {
         this.bIm.bkd.e(var1.getSoundType(), var1.aic(), var1.getSoundData());
      }
   }

   @Override
   public void a(bh var1) {
      al.a(var1, this, this.bIm);
      boolean var2 = false;

      for (Entry var4 : var1.aiy().entrySet()) {
         net.minecraft.stats.f var5 = (net.minecraft.stats.f)var4.getKey();
         int var6 = (Integer)var4.getValue();
         if (var5.aqa() && var6 > 0) {
            if (this.bIr && this.bIm.bki.Ej().c(var5) == 0) {
               net.minecraft.stats.a var7 = (net.minecraft.stats.a)var5;
               this.bIm.bkx.a(var7);
               if (var5 == net.minecraft.stats.b.drU) {
                  this.bIm.aLB.cku = false;
                  this.bIm.aLB.Rw();
               }
            }

            var2 = true;
         }

         this.bIm.bki.Ej().b(this.bIm.bki, var5, var6);
      }

      if (!this.bIr && !var2 && this.bIm.aLB.cku) {
         this.bIm.bkx.b(net.minecraft.stats.b.drU);
      }

      this.bIr = true;
      if (this.bIm.bkp instanceof cw) {
         ((cw)this.bIm.bkp).GZ();
      }
   }

   @Override
   public void a(ae var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityId());
      if (var2 instanceof EntityLivingBase) {
         net.minecraft.potion.d var3 = new net.minecraft.potion.d(var1.getEffectId(), var1.getDuration(), var1.getAmplifier(), false, var1.ahL());
         var3.bX(var1.ahK());
         ((EntityLivingBase)var2).b(var3);
      }
   }

   @Override
   public void a(bv var1) {
      al.a(var1, this, this.bIm);
   }

   @Override
   public void a(bu var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bkd.awt().c(var1.agY());
      this.bIm.bkd.awt().cK(var1.isDifficultyLocked());
   }

   @Override
   public void a(net.minecraft.network.play.server.bx var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = var1.l(this.bIn);
      if (var2 != null) {
         this.bIm.D(var2);
      }
   }

   @Override
   public void a(by var1) {
      al.a(var1, this, this.bIm);
      var1.a(this.bIn.Th());
   }

   @Override
   public void a(net.minecraft.network.play.server.ca var1) {
      al.a(var1, this, this.bIm);
      cb var2 = var1.ajb();
      String var3 = null;
      String var4 = null;
      String var5 = var1.ajc() != null ? var1.ajc().getFormattedText() : "";
      switch (var2) {
         case diW:
            var3 = var5;
            break;
         case diX:
            var4 = var5;
            break;
         case dja:
            this.bIm.bky.a("", "", -1, -1, -1);
            this.bIm.bky.Fg();
            return;
      }

      this.bIm.bky.a(var3, var4, var1.getFadeInTime(), var1.getDisplayTime(), var1.getFadeOutTime());
   }

   @Override
   public void a(cc var1) {
      if (!this.bIj.afO()) {
         this.bIj.gp(var1.ajf());
      }
   }

   @Override
   public void a(cd var1) {
      this.bIm.bky.Fo().e(var1.ajg().getFormattedText().length() == 0 ? null : var1.ajg());
      this.bIm.bky.Fo().d(var1.ajh().getFormattedText().length() == 0 ? null : var1.ajh());
   }

   @Override
   public void a(af var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityId());
      if (var2 instanceof EntityLivingBase) {
         ((EntityLivingBase)var2).eK(var1.getEffectId());
      }
   }

   @Override
   public void b(bi var1) {
      al.a(var1, this, this.bIm);

      for (bk var3 : var1.aiz()) {
         if (var1.aiA() == bj.dhS) {
            this.bIp.remove(var3.agw().getId());
         } else {
            o var4 = this.bIp.get(var3.agw().getId());
            if (var1.aiA() == bj.dhO) {
               var4 = new o(var3);
               this.bIp.put(var4.IQ().getId(), var4);
            }

            if (var4 != null) {
               switch (var1.aiA()) {
                  case dhO:
                     var4.a(var3.aiC());
                     var4.cp(var3.aG());
                     break;
                  case dhP:
                     var4.a(var3.aiC());
                     break;
                  case dhQ:
                     var4.cp(var3.aG());
                     break;
                  case dhR:
                     var4.g(var3.yJ());
               }
            }
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.a var1) {
      this.u(new net.minecraft.network.play.client.a(var1.agX()));
   }

   @Override
   public void a(bl var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.client.entity.c var2 = this.bIm.bki;
      var2.cLJ.cNa = var1.isFlying();
      var2.cLJ.cNc = var1.isCreativeMode();
      var2.cLJ.cMZ = var1.isInvulnerable();
      var2.cLJ.cNb = var1.isAllowFlying();
      var2.cLJ.bt(var1.getFlySpeed());
      var2.cLJ.bu(var1.getWalkSpeed());
   }

   @Override
   public void a(bm var1) {
      al.a(var1, this, this.bIm);
      String[] var2 = var1.aiD();
      if (this.bIm.bkp instanceof net.minecraft.client.gui.f var3) {
         var3.h(var2);
      }
   }

   @Override
   public void a(at var1) {
      al.a(var1, this, this.bIm);
      this.bIm.bkd.a(var1.getX(), var1.getY(), var1.getZ(), var1.getSoundName(), var1.getVolume(), var1.getPitch(), false);
   }

   @Override
   public void a(ce var1) {
      String var2 = var1.getURL();
      String var3 = var1.getHash();
      if (var2.startsWith("level://")) {
         String var4 = var2.substring("level://".length());
         File var5 = new File(this.bIm.bkD, "saves");
         File var6 = new File(var5, var4);
         if (var6.isFile()) {
            this.bIj.B(new net.minecraft.network.play.client.ad(var3, net.minecraft.network.play.client.ae.dfp));
            Futures.addCallback(this.bIm.Ce().f(var6), new i(this, var3));
         } else {
            this.bIj.B(new net.minecraft.network.play.client.ad(var3, net.minecraft.network.play.client.ae.dfo));
         }
      } else if (this.bIm.BQ() != null && this.bIm.BQ().Iq() == net.minecraft.client.multiplayer.g.bHq) {
         this.bIj.B(new net.minecraft.network.play.client.ad(var3, net.minecraft.network.play.client.ae.dfp));
         Futures.addCallback(this.bIm.Ce().L(var2, var3), new j(this, var3));
      } else if (this.bIm.BQ() != null && this.bIm.BQ().Iq() != net.minecraft.client.multiplayer.g.bHs) {
         this.bIj.B(new net.minecraft.network.play.client.ad(var3, net.minecraft.network.play.client.ae.dfn));
      } else {
         this.bIm.f(new k(this, var3, var2));
      }
   }

   @Override
   public void a(cf var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = var1.l(this.bIn);
      if (var2 != null) {
         var2.l(var1.aeW());
      }
   }

   @Override
   public void a(bs var1) {
      al.a(var1, this, this.bIm);
      if ("MC|TrList".equals(var1.getChannelName())) {
         ak var2 = var1.agV();

         try {
            int var3 = var2.readInt();
            bp var4 = this.bIm.bkp;
            if (var4 != null && var4 instanceof net.minecraft.client.gui.ao && var3 == this.bIm.bki.cLq.cWb) {
               net.minecraft.entity.ae var5 = ((net.minecraft.client.gui.ao)var4).Fx();
               net.minecraft.village.b var6 = net.minecraft.village.b.g(var2);
               var5.a(var6);
            }
         } catch (IOException var10) {
            bIi.error("Couldn't load trade info", (Throwable)var10);
         } finally {
            var2.release();
         }
      } else if ("MC|Brand".equals(var1.getChannelName())) {
         this.bIm.bki.cI(var1.agV().gs(32767));
      } else if ("MC|BOpen".equals(var1.getChannelName())) {
         ItemStack var12 = this.bIm.bki.acA();
         if (var12 != null && var12.bP() == Items.cVh) {
            this.bIm.a(new net.minecraft.client.gui.bs(this.bIm.bki, var12, false));
         }
      }
   }

   @Override
   public void a(bn var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.scoreboard.i var2 = this.bIn.Tp();
      if (var1.aiE() == 0) {
         net.minecraft.scoreboard.g var3 = var2.a(var1.getObjectiveName(), net.minecraft.scoreboard.b.dmG);
         var3.ap(var1.getObjectiveValue());
         var3.a(var1.aiF());
      } else {
         net.minecraft.scoreboard.g var4 = var2.fr(var1.getObjectiveName());
         if (var1.aiE() == 1) {
            var2.c(var4);
         } else if (var1.aiE() == 2) {
            var4.ap(var1.getObjectiveValue());
            var4.a(var1.aiF());
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.server.bo var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.scoreboard.i var2 = this.bIn.Tp();
      net.minecraft.scoreboard.g var3 = var2.fr(var1.getObjectiveName());
      if (var1.aiG() == net.minecraft.network.play.server.bp.dif) {
         net.minecraft.scoreboard.d var4 = var2.b(var1.getPlayerName(), var3);
         var4.gW(var1.getScoreValue());
      } else if (var1.aiG() == net.minecraft.network.play.server.bp.dig) {
         if (net.minecraft.util.ct.cX(var1.getObjectiveName())) {
            var2.c(var1.getPlayerName(), null);
         } else if (var3 != null) {
            var2.c(var1.getPlayerName(), var3);
         }
      }
   }

   @Override
   public void a(bq var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.scoreboard.i var2 = this.bIn.Tp();
      if (var1.getScoreName().length() == 0) {
         var2.a(var1.getPosition(), null);
      } else {
         net.minecraft.scoreboard.g var3 = var2.fr(var1.getScoreName());
         var2.a(var1.getPosition(), var3);
      }
   }

   @Override
   public void a(br var1) {
      al.a(var1, this, this.bIm);
      net.minecraft.scoreboard.i var2 = this.bIn.Tp();
      net.minecraft.scoreboard.h var3;
      if (var1.aiU() == 0) {
         var3 = var2.ft(var1.aiP());
      } else {
         var3 = var2.ea(var1.aiP());
      }

      if (var1.aiU() == 0 || var1.aiU() == 2) {
         var3.fo(var1.aiQ());
         var3.fp(var1.aiR());
         var3.fq(var1.aiS());
         var3.a(net.minecraft.util.an.hx(var1.aiW()));
         var3.gX(var1.aiV());
         net.minecraft.scoreboard.m var4 = net.minecraft.scoreboard.m.fy(var1.aiX());
         if (var4 != null) {
            var3.a(var4);
         }
      }

      if (var1.aiU() == 0 || var1.aiU() == 3) {
         for (String var5 : var1.aiT()) {
            var2.T(var5, var1.aiP());
         }
      }

      if (var1.aiU() == 4) {
         for (String var8 : var1.aiT()) {
            var2.a(var8, var3);
         }
      }

      if (var1.aiU() == 1) {
         var2.a(var3);
      }
   }

   @Override
   public void a(au var1) {
      al.a(var1, this, this.bIm);
      if (var1.getParticleCount() == 0) {
         double var2 = (double)(var1.getParticleSpeed() * var1.getXOffset());
         double var4 = (double)(var1.getParticleSpeed() * var1.getYOffset());
         double var6 = (double)(var1.getParticleSpeed() * var1.getZOffset());

         try {
            this.bIn.a(var1.aai(), var1.isLongDistance(), var1.aid(), var1.aie(), var1.aif(), var2, var4, var6, var1.aig());
         } catch (Throwable var17) {
            bIi.warn("Could not spawn particle effect " + var1.aai());
         }
      } else {
         for (int var18 = 0; var18 < var1.getParticleCount(); var18++) {
            double var3 = this.bIs.nextGaussian() * (double)var1.getXOffset();
            double var5 = this.bIs.nextGaussian() * (double)var1.getYOffset();
            double var7 = this.bIs.nextGaussian() * (double)var1.getZOffset();
            double var9 = this.bIs.nextGaussian() * (double)var1.getParticleSpeed();
            double var11 = this.bIs.nextGaussian() * (double)var1.getParticleSpeed();
            double var13 = this.bIs.nextGaussian() * (double)var1.getParticleSpeed();

            try {
               this.bIn.a(var1.aai(), var1.isLongDistance(), var1.aid() + var3, var1.aie() + var5, var1.aif() + var7, var9, var11, var13, var1.aig());
            } catch (Throwable var16) {
               bIi.warn("Could not spawn particle effect " + var1.aai());
               return;
            }
         }
      }
   }

   @Override
   public void a(ah var1) {
      al.a(var1, this, this.bIm);
      Entity var2 = this.bIn.cn(var1.getEntityId());
      if (var2 != null) {
         if (!(var2 instanceof EntityLivingBase)) {
            throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + var2 + ")");
         }

         net.minecraft.entity.ai.attributes.c var3 = ((EntityLivingBase)var2).WJ();

         for (net.minecraft.network.play.server.ai var5 : var1.ahN()) {
            net.minecraft.entity.ai.attributes.e var6 = var3.ei(var5.ahO());
            if (var6 == null) {
               var6 = var3.c(new net.minecraft.entity.ai.attributes.g(null, var5.ahO(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE));
            }

            var6.as(var5.ahP());
            var6.Ym();

            for (net.minecraft.entity.ai.attributes.a var8 : var5.ahQ()) {
               var6.c(var8);
            }
         }
      }
   }

   public net.minecraft.network.r dt() {
      return this.bIj;
   }

   public Collection<o> IP() {
      return this.bIp.values();
   }

   public o d(UUID var1) {
      return this.bIp.get(var1);
   }

   public o di(String var1) {
      for (o var3 : this.bIp.values()) {
         if (var3.IQ().getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public GameProfile IQ() {
      return this.bIk;
   }
}
