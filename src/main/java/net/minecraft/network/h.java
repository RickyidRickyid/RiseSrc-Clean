package net.minecraft.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.util.concurrent.Futures;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.f;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.cr;
import net.minecraft.network.play.server.az;
import net.minecraft.network.play.server.bc;
import net.minecraft.network.play.server.bm;
import net.minecraft.network.play.server.bt;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ba;
import net.minecraft.util.bi;
import net.minecraft.util.bj;
import net.minecraft.util.cl;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h implements net.minecraft.network.play.b, bi {
   private static final Logger dcj = LogManager.getLogger();
   public final r dck;
   private final MinecraftServer dcl;
   public net.minecraft.entity.player.e dcm;
   private int dcn;
   private int dco;
   private int dcp;
   private boolean dcq;
   private int dcr;
   private long dcs;
   private long dct;
   private int dcu;
   private int dcv;
   private final bj<Short> dcw = new bj<>();
   private double Rp;
   private double dcx;
   private double Rq;
   private boolean dcy = true;

   public h(MinecraftServer var1, r var2, net.minecraft.entity.player.e var3) {
      this.dcl = var1;
      this.dck = var2;
      var2.b(this);
      this.dcm = var3;
      var3.cMn = this;
   }

   @Override
   public void jR() {
      this.dcq = false;
      this.dcn++;
      this.dcl.dnR.fb("keepAlive");
      if ((long)this.dcn - this.dct > 40L) {
         this.dct = (long)this.dcn;
         this.dcs = this.afK();
         this.dcr = (int)this.dcs;
         this.B(new net.minecraft.network.play.server.a(this.dcr));
      }

      this.dcl.dnR.akh();
      if (this.dcu > 0) {
         this.dcu--;
      }

      if (this.dcv > 0) {
         this.dcv--;
      }

      if (this.dcm.adj() > 0L && this.dcl.amA() > 0 && MinecraftServer.amz() - this.dcm.adj() > (long)(this.dcl.amA() * 1000 * 60)) {
         this.eT("You have been idle for too long!");
      }
   }

   public r dt() {
      return this.dck;
   }

   public void eT(String var1) {
      net.minecraft.util.s var2 = new net.minecraft.util.s(var1);
      this.dck.a(new bt(var2), new i(this, var2));
      this.dck.afU();
      Futures.getUnchecked(this.dcl.f(new j(this)));
   }

   @Override
   public void a(net.minecraft.network.play.client.p var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.b(var1.getStrafeSpeed(), var1.getForwardSpeed(), var1.isJumping(), var1.isSneaking());
   }

   private boolean b(net.minecraft.network.play.client.e var1) {
      return !Doubles.isFinite(var1.agE())
         || !Doubles.isFinite(var1.agF())
         || !Doubles.isFinite(var1.agG())
         || !Floats.isFinite(var1.getPitch())
         || !Floats.isFinite(var1.getYaw());
   }

   @Override
   public void c(net.minecraft.network.play.client.e var1) {
      al.a(var1, this, this.dcm.add());
      if (this.b(var1)) {
         this.eT("Invalid move packet received");
      } else {
         net.minecraft.world.ai var2 = this.dcl.ha(this.dcm.cwk);
         this.dcq = true;
         if (!this.dcm.cMF) {
            double var3 = this.dcm.gW;
            double var5 = this.dcm.gX;
            double var7 = this.dcm.gY;
            double var9 = 0.0;
            double var11 = var1.agE() - this.Rp;
            double var13 = var1.agF() - this.dcx;
            double var15 = var1.agG() - this.Rq;
            if (var1.isMoving()) {
               var9 = var11 * var11 + var13 * var13 + var15 * var15;
               if (!this.dcy && var9 < 0.25) {
                  this.dcy = true;
               }
            }

            if (this.dcy) {
               this.dco = this.dcn;
               if (this.dcm.cva != null) {
                  float var41 = this.dcm.pn;
                  float var18 = this.dcm.po;
                  this.dcm.cva.UH();
                  double var42 = this.dcm.gW;
                  double var43 = this.dcm.gX;
                  double var44 = this.dcm.gY;
                  if (var1.agH()) {
                     var41 = var1.getYaw();
                     var18 = var1.getPitch();
                  }

                  this.dcm.aO = var1.isOnGround();
                  this.dcm.acV();
                  this.dcm.a(var42, var43, var44, var41, var18);
                  if (this.dcm.cva != null) {
                     this.dcm.cva.UH();
                  }

                  this.dcl.amq().r(this.dcm);
                  if (this.dcm.cva != null) {
                     if (var9 > 4.0) {
                        Entity var45 = this.dcm.cva;
                        this.dcm.cMn.B(new net.minecraft.network.play.server.z(var45));
                        this.f(this.dcm.gW, this.dcm.gX, this.dcm.gY, this.dcm.pn, this.dcm.po);
                     }

                     this.dcm.cva.cwg = true;
                  }

                  if (this.dcy) {
                     this.Rp = this.dcm.gW;
                     this.dcx = this.dcm.gX;
                     this.Rq = this.dcm.gY;
                  }

                  var2.aB(this.dcm);
                  return;
               }

               if (this.dcm.WS()) {
                  this.dcm.acV();
                  this.dcm.a(this.Rp, this.dcx, this.Rq, this.dcm.pn, this.dcm.po);
                  var2.aB(this.dcm);
                  return;
               }

               double var17 = this.dcm.gX;
               this.Rp = this.dcm.gW;
               this.dcx = this.dcm.gX;
               this.Rq = this.dcm.gY;
               double var19 = this.dcm.gW;
               double var21 = this.dcm.gX;
               double var23 = this.dcm.gY;
               float var25 = this.dcm.pn;
               float var26 = this.dcm.po;
               if (var1.isMoving() && var1.agF() == -999.0) {
                  var1.bP(false);
               }

               if (var1.isMoving()) {
                  var19 = var1.agE();
                  var21 = var1.agF();
                  var23 = var1.agG();
                  if (Math.abs(var1.agE()) > 3.0E7 || Math.abs(var1.agG()) > 3.0E7) {
                     this.eT("Illegal position");
                     return;
                  }
               }

               if (var1.agH()) {
                  var25 = var1.getYaw();
                  var26 = var1.getPitch();
               }

               this.dcm.acV();
               this.dcm.a(this.Rp, this.dcx, this.Rq, var25, var26);
               if (!this.dcy) {
                  return;
               }

               double var27 = var19 - this.dcm.gW;
               double var29 = var21 - this.dcm.gX;
               double var31 = var23 - this.dcm.gY;
               double var33 = this.dcm.uf * this.dcm.uf + this.dcm.ug * this.dcm.ug + this.dcm.uh * this.dcm.uh;
               double var35 = var27 * var27 + var29 * var29 + var31 * var31;
               if (var35 - var33 > 100.0 && (!this.dcl.alX() || !this.dcl.alW().equals(this.dcm.yH()))) {
                  dcj.warn(this.dcm.yH() + " moved too quickly! " + var27 + "," + var29 + "," + var31 + " (" + var27 + ", " + var29 + ", " + var31 + ")");
                  this.f(this.Rp, this.dcx, this.Rq, this.dcm.pn, this.dcm.po);
                  return;
               }

               float var37 = 0.0625F;
               boolean var38 = var2.a(this.dcm, this.dcm.Ve().ah(0.0625, 0.0625, 0.0625)).isEmpty();
               if (this.dcm.aO && !var1.isOnGround() && var29 > 0.0) {
                  this.dcm.jump();
               }

               this.dcm.A(var27, var29, var31);
               this.dcm.aO = var1.isOnGround();
               var27 = var19 - this.dcm.gW;
               var29 = var21 - this.dcm.gX;
               if (var29 > -0.5 || var29 < 0.5) {
                  var29 = 0.0;
               }

               var31 = var23 - this.dcm.gY;
               var35 = var27 * var27 + var29 * var29 + var31 * var31;
               boolean var39 = false;
               if (var35 > 0.0625 && !this.dcm.WS() && !this.dcm.cMp.amT()) {
                  var39 = true;
                  dcj.warn(this.dcm.yH() + " moved wrongly!");
               }

               this.dcm.a(var19, var21, var23, var25, var26);
               this.dcm.V(this.dcm.gW - var3, this.dcm.gX - var5, this.dcm.gY - var7);
               if (!this.dcm.cvK) {
                  boolean var40 = var2.a(this.dcm, this.dcm.Ve().ah(0.0625, 0.0625, 0.0625)).isEmpty();
                  if (var38 && (var39 || !var40) && !this.dcm.WS()) {
                     this.f(this.Rp, this.dcx, this.Rq, var25, var26);
                     return;
                  }
               }

               AxisAlignedBB var50 = this.dcm.Ve().af(0.0625, 0.0625, 0.0625).ae(0.0, -0.55, 0.0);
               if (this.dcl.aml() || this.dcm.cLJ.cNb || var2.t(var50)) {
                  this.dcp = 0;
               } else if (var29 >= -0.03125) {
                  this.dcp++;
                  if (this.dcp > 80) {
                     dcj.warn(this.dcm.yH() + " was kicked for floating too long!");
                     this.eT("Flying is not enabled on this server");
                     return;
                  }
               }

               this.dcm.aO = var1.isOnGround();
               this.dcl.amq().r(this.dcm);
               this.dcm.c(this.dcm.gX - var17, var1.isOnGround());
            } else if (this.dcn - this.dco > 20) {
               this.f(this.Rp, this.dcx, this.Rq, this.dcm.pn, this.dcm.po);
            }
         }
      }
   }

   public void f(double var1, double var3, double var5, float var7, float var8) {
      this.a(var1, var3, var5, var7, var8, Collections.emptySet());
   }

   public void a(double var1, double var3, double var5, float var7, float var8, Set<net.minecraft.network.play.server.j> var9) {
      this.dcy = false;
      this.Rp = var1;
      this.dcx = var3;
      this.Rq = var5;
      if (var9.contains(net.minecraft.network.play.server.j.dfD)) {
         this.Rp = this.Rp + this.dcm.gW;
      }

      if (var9.contains(net.minecraft.network.play.server.j.dfE)) {
         this.dcx = this.dcx + this.dcm.gX;
      }

      if (var9.contains(net.minecraft.network.play.server.j.dfF)) {
         this.Rq = this.Rq + this.dcm.gY;
      }

      float var10 = var7;
      float var11 = var8;
      if (var9.contains(net.minecraft.network.play.server.j.dfG)) {
         var10 = var7 + this.dcm.pn;
      }

      if (var9.contains(net.minecraft.network.play.server.j.dfH)) {
         var11 = var8 + this.dcm.po;
      }

      this.dcm.a(this.Rp, this.dcx, this.Rq, var10, var11);
      this.dcm.cMn.B(new net.minecraft.network.play.server.i(var1, var3, var5, var7, var8, var9));
   }

   @Override
   public void a(net.minecraft.network.play.client.i var1) {
      al.a(var1, this, this.dcm.add());
      net.minecraft.world.ai var2 = this.dcl.ha(this.dcm.cwk);
      net.minecraft.util.b var3 = var1.yY();
      this.dcm.adg();
      switch (var1.agI()) {
         case det:
            if (!this.dcm.DL()) {
               this.dcm.W(false);
            }

            return;
         case des:
            if (!this.dcm.DL()) {
               this.dcm.W(true);
            }

            return;
         case deu:
            this.dcm.acu();
            return;
         case dep:
         case deq:
         case der:
            double var4 = this.dcm.gW - ((double)var3.xf() + 0.5);
            double var6 = this.dcm.gX - ((double)var3.xg() + 0.5) + 1.5;
            double var8 = this.dcm.gY - ((double)var3.xj() + 0.5);
            double var10 = var4 * var4 + var6 * var6 + var8 * var8;
            if (var10 > 36.0) {
               return;
            } else if (var3.xg() >= this.dcl.amo()) {
               return;
            } else {
               if (var1.agI() == net.minecraft.network.play.client.j.dep) {
                  if (!this.dcl.b(var2, var3, this.dcm) && var2.Th().bm(var3)) {
                     this.dcm.cMp.h(var3, var1.zj());
                  } else {
                     this.dcm.cMn.B(new net.minecraft.network.play.server.an(var2, var3));
                  }
               } else {
                  if (var1.agI() == net.minecraft.network.play.client.j.der) {
                     this.dcm.cMp.am(var3);
                  } else if (var1.agI() == net.minecraft.network.play.client.j.deq) {
                     this.dcm.cMp.amV();
                  }

                  if (var2.L(var3).dg().xO() != Material.bhM) {
                     this.dcm.cMn.B(new net.minecraft.network.play.server.an(var2, var3));
                  }
               }

               return;
            }
         default:
            throw new IllegalArgumentException("Invalid player action");
      }
   }

   @Override
   public void b(net.minecraft.network.play.client.k var1) {
      al.a(var1, this, this.dcm.add());
      net.minecraft.world.ai var2 = this.dcl.ha(this.dcm.cwk);
      ItemStack var3 = this.dcm.cLn.adq();
      boolean var4 = false;
      net.minecraft.util.b var5 = var1.yY();
      net.minecraft.util.ao var6 = net.minecraft.util.ao.hy(var1.getPlacedBlockDirection());
      this.dcm.adg();
      if (var1.getPlacedBlockDirection() == 255) {
         if (var3 == null) {
            return;
         }

         this.dcm.cMp.b(this.dcm, var2, var3);
      } else if (var5.xg() < this.dcl.amo() - 1 || var6 != net.minecraft.util.ao.dzH && var5.xg() < this.dcl.amo()) {
         if (this.dcy
            && this.dcm.O((double)var5.xf() + 0.5, (double)var5.xg() + 0.5, (double)var5.xj() + 0.5) < 64.0
            && !this.dcl.b(var2, var5, this.dcm)
            && var2.Th().bm(var5)) {
            this.dcm.cMp.a(this.dcm, var2, var3, var5, var6, var1.agK(), var1.agL(), var1.agM());
         }

         var4 = true;
      } else {
         net.minecraft.util.t var7 = new net.minecraft.util.t("build.tooHigh", this.dcl.amo());
         var7.asb().b(net.minecraft.util.an.dzn);
         this.dcm.cMn.B(new net.minecraft.network.play.server.c(var7));
         var4 = true;
      }

      if (var4) {
         this.dcm.cMn.B(new net.minecraft.network.play.server.an(var2, var5));
         this.dcm.cMn.B(new net.minecraft.network.play.server.an(var2, var5.x(var6)));
      }

      var3 = this.dcm.cLn.adq();
      if (var3 != null && var3.dap == 0) {
         this.dcm.cLn.cMS[this.dcm.cLn.cMU] = null;
         var3 = null;
      }

      if (var3 == null || var3.aeT() == 0) {
         this.dcm.cME = true;
         this.dcm.cLn.cMS[this.dcm.cLn.cMU] = ItemStack.aK(this.dcm.cLn.cMS[this.dcm.cLn.cMU]);
         net.minecraft.inventory.ak var9 = this.dcm.cLq.b(this.dcm.cLn, this.dcm.cLn.cMU);
         this.dcm.cLq.adO();
         this.dcm.cME = false;
         if (!ItemStack.d(this.dcm.cLn.adq(), var1.lN())) {
            this.B(new az(this.dcm.cLq.cWb, var9.cXA, this.dcm.cLn.adq()));
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.ac var1) {
      al.a(var1, this, this.dcm.add());
      if (this.dcm.DL()) {
         Entity var2 = null;

         for (net.minecraft.world.ai var6 : this.dcl.dnW) {
            if (var6 != null) {
               var2 = var1.a(var6);
               if (var2 != null) {
                  break;
               }
            }
         }

         if (var2 != null) {
            this.dcm.at(this.dcm);
            this.dcm.E(null);
            if (var2.bes != this.dcm.bes) {
               net.minecraft.world.ai var7 = this.dcm.add();
               net.minecraft.world.ai var8 = (net.minecraft.world.ai)var2.bes;
               this.dcm.cwk = var2.cwk;
               this.B(new net.minecraft.network.play.server.h(this.dcm.cwk, var7.agY(), var7.awt().axo(), this.dcm.cMp.IR()));
               var7.aA(this.dcm);
               this.dcm.cvw = false;
               this.dcm.b(var2.gW, var2.gX, var2.gY, var2.pn, var2.po);
               if (this.dcm.UE()) {
                  var7.d(this.dcm, false);
                  var8.H(this.dcm);
                  var8.d(this.dcm, false);
               }

               this.dcm.b(var8);
               this.dcl.amq().a(this.dcm, var7);
               this.dcm.S(var2.gW, var2.gX, var2.gY);
               this.dcm.cMp.e(var8);
               this.dcl.amq().b(this.dcm, var8);
               this.dcl.amq().t(this.dcm);
            } else {
               this.dcm.S(var2.gW, var2.gX, var2.gY);
            }
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.ad var1) {
   }

   @Override
   public void f(ba var1) {
      dcj.info(this.dcm.yH() + " lost connection: " + var1);
      this.dcl.amG();
      net.minecraft.util.t var2 = new net.minecraft.util.t("multiplayer.player.left", this.dcm.yJ());
      var2.asb().b(net.minecraft.util.an.dzp);
      this.dcl.amq().m(var2);
      this.dcm.adb();
      this.dcl.amq().s(this.dcm);
      if (this.dcl.alX() && this.dcm.yH().equals(this.dcl.alW())) {
         dcj.info("Stopping singleplayer server as player logged out");
         this.dcl.alI();
      }
   }

   public void B(Packet var1) {
      if (var1 instanceof net.minecraft.network.play.server.c var2) {
         net.minecraft.entity.player.c var3 = this.dcm.adf();
         if (var3 == net.minecraft.entity.player.c.cLZ) {
            return;
         }

         if (var3 == net.minecraft.entity.player.c.cLY && !var2.isChat()) {
            return;
         }
      }

      try {
         this.dck.B(var1);
      } catch (Throwable var5) {
         net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var5, "Sending packet");
         net.minecraft.crash.i var4 = var6.eb("Packet being sent");
         var4.a("Packet class", new k(this, var1));
         throw new cl(var6);
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.l var1) {
      al.a(var1, this, this.dcm.add());
      if (var1.getSlotId() >= 0 && var1.getSlotId() < net.minecraft.entity.player.g.ads()) {
         this.dcm.cLn.cMU = var1.getSlotId();
         this.dcm.adg();
      } else {
         dcj.warn(this.dcm.yH() + " tried to set an invalid carried item");
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.b var1) {
      al.a(var1, this, this.dcm.add());
      if (this.dcm.adf() == net.minecraft.entity.player.c.cLZ) {
         net.minecraft.util.t var2 = new net.minecraft.util.t("chat.cannotSend");
         var2.asb().b(net.minecraft.util.an.dzn);
         this.B(new net.minecraft.network.play.server.c(var2));
      } else {
         this.dcm.adg();
         String var4 = var1.getMessage();
         var4 = StringUtils.normalizeSpace(var4);

         for (int var3 = 0; var3 < var4.length(); var3++) {
            if (!net.minecraft.util.l.o(var4.charAt(var3))) {
               this.eT("Illegal characters in chat");
               return;
            }
         }

         if (var4.startsWith("/")) {
            this.eU(var4);
         } else {
            net.minecraft.util.t var6 = new net.minecraft.util.t("chat.type.text", this.dcm.yJ(), var4);
            this.dcl.amq().b(var6, false);
         }

         this.dcu += 20;
         if (this.dcu > 200 && !this.dcl.amq().k(this.dcm.IQ())) {
            this.eT("disconnect.spam");
         }
      }
   }

   private void eU(String var1) {
      this.dcl.alU().i(this.dcm, var1);
   }

   @Override
   public void a(net.minecraft.network.play.client.m var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      this.dcm.swingItem();
   }

   @Override
   public void a(net.minecraft.network.play.client.n var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      switch (var1.agN()) {
         case deF:
            this.dcm.setSneaking(true);
            break;
         case deG:
            this.dcm.setSneaking(false);
            break;
         case deI:
            this.dcm.setSprinting(true);
            break;
         case deJ:
            this.dcm.setSprinting(false);
            break;
         case deH:
            this.dcm.a(false, true, true);
            this.dcy = false;
            break;
         case deK:
            if (this.dcm.cva instanceof f) {
               ((f)this.dcm.cva).fx(var1.getAuxData());
            }
            break;
         case deL:
            if (this.dcm.cva instanceof f) {
               ((f)this.dcm.cva).A(this.dcm);
            }
            break;
         default:
            throw new IllegalArgumentException("Invalid client command!");
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.c var1) {
      al.a(var1, this, this.dcm.add());
      net.minecraft.world.ai var2 = this.dcl.ha(this.dcm.cwk);
      Entity var3 = var1.j(var2);
      this.dcm.adg();
      if (var3 != null) {
         boolean var4 = this.dcm.aj(var3);
         double var5 = 36.0;
         if (!var4) {
            var5 = 9.0;
         }

         if (this.dcm.U(var3) < var5) {
            if (var1.agC() == net.minecraft.network.play.client.d.dej) {
               this.dcm.ar(var3);
            } else if (var1.agC() == net.minecraft.network.play.client.d.del) {
               var3.a(this.dcm, var1.la());
            } else if (var1.agC() == net.minecraft.network.play.client.d.dek) {
               if (var3 instanceof net.minecraft.entity.item.i
                  || var3 instanceof net.minecraft.entity.item.w
                  || var3 instanceof net.minecraft.entity.projectile.a
                  || var3 == this.dcm) {
                  this.eT("Attempting to attack an invalid entity");
                  this.dcl.fC("Player " + this.dcm.yH() + " tried to attack an invalid entity");
                  return;
               }

               this.dcm.as(var3);
            }
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.z var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      net.minecraft.network.play.client.aa var2 = var1.agT();
      switch (var2) {
         case dff:
            if (this.dcm.cMF) {
               this.dcm = this.dcl.amq().a(this.dcm, 0, true);
            } else if (this.dcm.add().awt().aAh()) {
               if (this.dcl.alX() && this.dcm.yH().equals(this.dcl.alW())) {
                  this.dcm.cMn.eT("You have died. Game over, man, it's game over!");
                  this.dcl.amc();
               } else {
                  UserListBansEntry var3 = new UserListBansEntry(this.dcm.IQ(), null, "(You just lost the game)", null, "Death in Hardcore");
                  this.dcl.amq().anc().a(var3);
                  this.dcm.cMn.eT("You have died. Game over, man, it's game over!");
               }
            } else {
               if (this.dcm.getHealth() > 0.0F) {
                  return;
               }

               this.dcm = this.dcl.amq().a(this.dcm, 0, false);
            }
            break;
         case dfg:
            this.dcm.adh().u(this.dcm);
            break;
         case dfh:
            this.dcm.a(net.minecraft.stats.b.drU);
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.q var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.ada();
   }

   @Override
   public void a(net.minecraft.network.play.client.r var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      if (this.dcm.cLq.cWb == var1.getWindowId() && this.dcm.cLq.F(this.dcm)) {
         if (this.dcm.DL()) {
            ArrayList var2 = Lists.newArrayList();

            for (int var3 = 0; var3 < this.dcm.cLq.cWa.size(); var3++) {
               var2.add(this.dcm.cLq.cWa.get(var3).lN());
            }

            this.dcm.a(this.dcm.cLq, var2);
         } else {
            ItemStack var5 = this.dcm.cLq.a(var1.getSlotId(), var1.getUsedButton(), var1.getMode(), this.dcm);
            if (ItemStack.d(var1.agP(), var5)) {
               this.dcm.cMn.B(new bc(var1.getWindowId(), var1.getActionNumber(), true));
               this.dcm.cME = true;
               this.dcm.cLq.adO();
               this.dcm.acZ();
               this.dcm.cME = false;
            } else {
               this.dcw.c(this.dcm.cLq.cWb, var1.getActionNumber());
               this.dcm.cMn.B(new bc(var1.getWindowId(), var1.getActionNumber(), false));
               this.dcm.cLq.c(this.dcm, false);
               ArrayList var6 = Lists.newArrayList();

               for (int var4 = 0; var4 < this.dcm.cLq.cWa.size(); var4++) {
                  var6.add(this.dcm.cLq.cWa.get(var4).lN());
               }

               this.dcm.a(this.dcm.cLq, var6);
            }
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.u var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      if (this.dcm.cLq.cWb == var1.getWindowId() && this.dcm.cLq.F(this.dcm) && !this.dcm.DL()) {
         this.dcm.cLq.c(this.dcm, var1.getButton());
         this.dcm.cLq.adO();
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.t var1) {
      al.a(var1, this, this.dcm.add());
      if (this.dcm.cMp.amT()) {
         boolean var2 = var1.getSlotId() < 0;
         ItemStack var3 = var1.lN();
         if (var3 != null && var3.aeV() && var3.aeW().C("BlockEntityTag", 10)) {
            net.minecraft.nbt.n var4 = var3.aeW().eQ("BlockEntityTag");
            if (var4.eG("x") && var4.eG("y") && var4.eG("z")) {
               net.minecraft.util.b var5 = new net.minecraft.util.b(var4.eJ("x"), var4.eJ("y"), var4.eJ("z"));
               net.minecraft.tileentity.d var6 = this.dcm.bes.K(var5);
               if (var6 != null) {
                  net.minecraft.nbt.n var7 = new net.minecraft.nbt.n();
                  var6.b(var7);
                  var7.eS("x");
                  var7.eS("y");
                  var7.eS("z");
                  var3.a("BlockEntityTag", var7);
               }
            }
         }

         boolean var8 = var1.getSlotId() >= 1 && var1.getSlotId() < 36 + net.minecraft.entity.player.g.ads();
         boolean var9 = var3 == null || var3.bP() != null;
         boolean var10 = var3 == null || var3.yP() >= 0 && var3.dap <= 64 && var3.dap > 0;
         if (var8 && var9 && var10) {
            this.dcm.cLp.i(var1.getSlotId(), var3);
            this.dcm.cLp.c(this.dcm, true);
         } else if (var2 && var9 && var10 && this.dcv < 200) {
            this.dcv += 20;
            net.minecraft.entity.item.i var11 = this.dcm.d(var3, true);
            if (var11 != null) {
               var11.YV();
            }
         }
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.s var1) {
      al.a(var1, this, this.dcm.add());
      Short var2 = this.dcw.hE(this.dcm.cLq.cWb);
      if (var2 != null && var1.getUid() == var2 && this.dcm.cLq.cWb == var1.getWindowId() && !this.dcm.cLq.F(this.dcm) && !this.dcm.DL()) {
         this.dcm.cLq.c(this.dcm, true);
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.v var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.adg();
      net.minecraft.world.ai var2 = this.dcl.ha(this.dcm.cwk);
      net.minecraft.util.b var3 = var1.yY();
      if (var2.aJ(var3)) {
         if (!(var2.K(var3) instanceof net.minecraft.tileentity.ag var5)) {
            return;
         }

         if (!var5.arA() || var5.arB() != this.dcm) {
            this.dcl.fC("Player " + this.dcm.yH() + " just tried to change non-editable sign");
            return;
         }

         ba[] var6 = var1.agQ();

         for (int var7 = 0; var7 < var6.length; var7++) {
            var5.dwN[var7] = new net.minecraft.util.s(net.minecraft.util.an.gg(var6[var7].asc()));
         }

         var5.Mi();
         var2.P(var3);
      }
   }

   @Override
   public void a(net.minecraft.network.play.client.a var1) {
      if (var1.getKey() == this.dcr) {
         int var2 = (int)(this.afK() - this.dcs);
         this.dcm.aW = (this.dcm.aW * 3 + var2) / 4;
      }
   }

   private long afK() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public void a(net.minecraft.network.play.client.w var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.cLJ.cNa = var1.isFlying() && this.dcm.cLJ.cNb;
   }

   @Override
   public void a(net.minecraft.network.play.client.x var1) {
      al.a(var1, this, this.dcm.add());
      ArrayList var2 = Lists.newArrayList();
      var2.addAll(this.dcl.b(this.dcm, var1.getMessage(), var1.agR()));
      this.dcm.cMn.B(new bm(var2.toArray(new String[0])));
   }

   @Override
   public void b(net.minecraft.network.play.client.y var1) {
      al.a(var1, this, this.dcm.add());
      this.dcm.a(var1);
   }

   @Override
   public void a(net.minecraft.network.play.client.ab var1) {
      al.a(var1, this, this.dcm.add());
      if ("MC|BEdit".equals(var1.getChannelName())) {
         ak var44 = new ak(Unpooled.wrappedBuffer(var1.agV()));

         try {
            ItemStack var49 = var44.agm();
            if (var49 == null) {
               return;
            }

            if (!cr.v(var49.aeW())) {
               throw new IOException("Invalid book tag!");
            }

            ItemStack var52 = this.dcm.cLn.adq();
            if (var52 == null) {
               return;
            }

            if (var49.bP() == Items.cVg && var49.bP() == var52.bP()) {
               var52.a("pages", var49.aeW().D("pages", 8));
            }
         } catch (Exception var36) {
            dcj.error("Couldn't handle book info", (Throwable)var36);
            return;
         } finally {
            var44.release();
         }
      } else if ("MC|BSign".equals(var1.getChannelName())) {
         ak var43 = new ak(Unpooled.wrappedBuffer(var1.agV()));

         try {
            ItemStack var48 = var43.agm();
            if (var48 == null) {
               return;
            }

            if (!net.minecraft.item.as.r(var48.aeW())) {
               throw new IOException("Invalid book tag!");
            }

            ItemStack var51 = this.dcm.cLn.adq();
            if (var51 == null) {
               return;
            }

            if (var48.bP() == Items.cVh && var51.bP() == Items.cVg) {
               var51.a("author", new net.minecraft.nbt.z(this.dcm.yH()));
               var51.a("title", new net.minecraft.nbt.z(var48.aeW().eN("title")));
               var51.a("pages", var48.aeW().D("pages", 8));
               var51.r(Items.cVh);
            }
         } catch (Exception var38) {
            dcj.error("Couldn't sign book", (Throwable)var38);
            return;
         } finally {
            var43.release();
         }
      } else {
         if ("MC|TrSel".equals(var1.getChannelName())) {
            try {
               int var2 = var1.agV().readInt();
               net.minecraft.inventory.b var3 = this.dcm.cLq;
               if (var3 instanceof net.minecraft.inventory.s) {
                  ((net.minecraft.inventory.s)var3).fP(var2);
               }
            } catch (Exception var35) {
               dcj.error("Couldn't select trade", (Throwable)var35);
            }
         } else if ("MC|AdvCdm".equals(var1.getChannelName())) {
            if (!this.dcl.amm()) {
               this.dcm.a(new net.minecraft.util.t("advMode.notEnabled"));
            } else if (this.dcm.c(2, "") && this.dcm.cLJ.cNc) {
               ak var40 = var1.agV();

               try {
                  byte var45 = var40.readByte();
                  net.minecraft.command.server.e var4 = null;
                  if (var45 == 0) {
                     net.minecraft.tileentity.d var5 = this.dcm.bes.K(new net.minecraft.util.b(var40.readInt(), var40.readInt(), var40.readInt()));
                     if (var5 instanceof net.minecraft.tileentity.o) {
                        var4 = ((net.minecraft.tileentity.o)var5).Xa();
                     }
                  } else if (var45 == 1) {
                     Entity var53 = this.dcm.bes.cn(var40.readInt());
                     if (var53 instanceof net.minecraft.entity.t) {
                        var4 = ((net.minecraft.entity.t)var53).Xa();
                     }
                  }

                  String var54 = var40.gs(var40.readableBytes());
                  boolean var6 = var40.readBoolean();
                  if (var4 != null) {
                     var4.dZ(var54);
                     var4.aB(var6);
                     if (!var6) {
                        var4.h(null);
                     }

                     var4.Tl();
                     this.dcm.a(new net.minecraft.util.t("advMode.setCommand.success", var54));
                  }
               } catch (Exception var33) {
                  dcj.error("Couldn't set command block", (Throwable)var33);
               } finally {
                  var40.release();
               }
            } else {
               this.dcm.a(new net.minecraft.util.t("advMode.notAllowed"));
            }
         } else if ("MC|Beacon".equals(var1.getChannelName())) {
            if (this.dcm.cLq instanceof net.minecraft.inventory.c) {
               try {
                  ak var41 = var1.agV();
                  int var46 = var41.readInt();
                  int var50 = var41.readInt();
                  net.minecraft.inventory.c var55 = (net.minecraft.inventory.c)this.dcm.cLq;
                  net.minecraft.inventory.ak var56 = var55.fM(0);
                  if (var56.Hv()) {
                     var56.cf(1);
                     net.minecraft.inventory.ab var7 = var55.adQ();
                     var7.M(1, var46);
                     var7.M(2, var50);
                     var7.Mi();
                  }
               } catch (Exception var32) {
                  dcj.error("Couldn't set beacon", (Throwable)var32);
               }
            }
         } else if ("MC|ItemName".equals(var1.getChannelName()) && this.dcm.cLq instanceof net.minecraft.inventory.v var42) {
            if (var1.agV() != null && var1.agV().readableBytes() >= 1) {
               String var47 = net.minecraft.util.l.gb(var1.agV().gs(32767));
               if (var47.length() <= 30) {
                  var42.eu(var47);
               }
            } else {
               var42.eu("");
            }
         }
      }
   }
}
