package net.minecraft.server.management;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.e;
import net.minecraft.nbt.n;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.h;
import net.minecraft.network.r;
import net.minecraft.network.play.server.ae;
import net.minecraft.network.play.server.ag;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.bi;
import net.minecraft.network.play.server.bj;
import net.minecraft.network.play.server.bl;
import net.minecraft.network.play.server.br;
import net.minecraft.network.play.server.bs;
import net.minecraft.network.play.server.bu;
import net.minecraft.network.play.server.by;
import net.minecraft.network.play.server.bz;
import net.minecraft.network.play.server.f;
import net.minecraft.network.play.server.k;
import net.minecraft.potion.d;
import net.minecraft.scoreboard.g;
import net.minecraft.scoreboard.l;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.o;
import net.minecraft.util.an;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.util.t;
import net.minecraft.world.World;
import net.minecraft.world.ai;
import net.minecraft.world.ao;
import net.minecraft.world.border.c;
import net.minecraft.world.demo.a;
import net.minecraft.world.storage.b;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ServerConfigurationManager {
   public static final File dpU = new File("banned-players.json");
   public static final File dpV = new File("banned-ips.json");
   public static final File dpW = new File("ops.json");
   public static final File dpX = new File("whitelist.json");
   private static final Logger dpY = LogManager.getLogger();
   private static final SimpleDateFormat dpZ = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
   private final MinecraftServer dqa;
   private final List<e> dqb = Lists.newArrayList();
   private final Map<UUID, e> dqc = Maps.newHashMap();
   private final UserListBans dqd = new UserListBans(dpU);
   private final BanList dqe = new BanList(dpV);
   private final UserListOps dqf = new UserListOps(dpW);
   private final UserListWhitelist dqg = new UserListWhitelist(dpX);
   private final Map<UUID, o> dqh = Maps.newHashMap();
   private b dqi;
   private boolean dqj;
   protected int ddU;
   private int dqk;
   private ao bIG;
   private boolean dql;
   private int dqm;

   public ServerConfigurationManager(MinecraftServer var1) {
      this.dqa = var1;
      this.dqd.cp(false);
      this.dqe.cp(false);
      this.ddU = 8;
   }

   public void a(r var1, e var2) {
      GameProfile var3 = var2.IQ();
      PlayerProfileCache var4 = this.dqa.amE();
      GameProfile var5 = var4.k(var3.getId());
      String var6 = var5 == null ? var3.getName() : var5.getName();
      var4.f(var3);
      n var7 = this.p(var2);
      var2.b(this.dqa.ha(var2.cwk));
      var2.cMp.e((ai)var2.bes);
      String var8 = "local";
      if (var1.afN() != null) {
         var8 = var1.afN().toString();
      }

      dpY.info(var2.yH() + "[" + var8 + "] logged in with entity id " + var2.getEntityId() + " at (" + var2.gW + ", " + var2.gX + ", " + var2.gY + ")");
      ai var9 = this.dqa.ha(var2.cwk);
      net.minecraft.world.storage.o var10 = var9.awt();
      net.minecraft.util.b var11 = var9.awq();
      this.a(var2, null, var9);
      h var12 = new h(this.dqa, var1, var2);
      var12.B(
         new net.minecraft.network.play.server.b(
            var2.getEntityId(),
            var2.cMp.IR(),
            var10.aAh(),
            var9.dGB.getDimensionId(),
            var9.agY(),
            this.getMaxPlayers(),
            var10.axo(),
            var9.SU().gy("reducedDebugInfo")
         )
      );
      var12.B(new bs("MC|Brand", new ak(Unpooled.buffer()).eV(this.amL().alS())));
      var12.B(new bu(var10.agY(), var10.isDifficultyLocked()));
      var12.B(new f(var11));
      var12.B(new bl(var2.cLJ));
      var12.B(new k(var2.cLn.cMU));
      var2.adh().aqq();
      var2.adh().v(var2);
      this.a((net.minecraft.scoreboard.k)var9.Tp(), var2);
      this.dqa.amG();
      t var13;
      if (!var2.yH().equalsIgnoreCase(var6)) {
         var13 = new t("multiplayer.player.joined.renamed", var2.yJ(), var6);
      } else {
         var13 = new t("multiplayer.player.joined", var2.yJ());
      }

      var13.asb().b(an.dzp);
      this.m(var13);
      this.q(var2);
      var12.f(var2.gW, var2.gX, var2.gY, var2.pn, var2.po);
      this.b(var2, var9);
      if (this.dqa.amd().length() > 0) {
         var2.P(this.dqa.amd(), this.dqa.ame());
      }

      for (d var15 : var2.Wx()) {
         var12.B(new ae(var2.getEntityId(), var15));
      }

      var2.acU();
      if (var7 != null && var7.C("Riding", 10)) {
         Entity var16 = net.minecraft.entity.n.a(var7.eQ("Riding"), var9);
         if (var16 != null) {
            var16.cvb = true;
            var9.H(var16);
            var2.E(var16);
            var16.cvb = false;
         }
      }
   }

   protected void a(net.minecraft.scoreboard.k var1, e var2) {
      HashSet var3 = Sets.newHashSet();

      for (net.minecraft.scoreboard.h var5 : var1.alq()) {
         var2.cMn.B(new br(var5, 0));
      }

      for (int var8 = 0; var8 < 19; var8++) {
         g var9 = var1.gY(var8);
         if (var9 != null && !var3.contains(var9)) {
            for (Packet var7 : var1.g(var9)) {
               var2.cMn.B(var7);
            }

            var3.add(var9);
         }
      }
   }

   public void a(ai[] var1) {
      this.dqi = var1[0].aws().aAk();
      var1[0].Th().a(new ServerConfigurationManager$1(this));
   }

   public void a(e var1, ai var2) {
      ai var3 = var1.add();
      if (var2 != null) {
         var2.axh().m(var1);
      }

      var3.axh().k(var1);
      var3.dHr.I((int)var1.gW >> 4, (int)var1.gY >> 4);
   }

   public int ana() {
      return PlayerManager.he(this.anl());
   }

   public n p(e var1) {
      n var2 = this.dqa.dnW[0].awt().aAd();
      n var3;
      if (var1.yH().equals(this.dqa.alW()) && var2 != null) {
         var1.a(var2);
         var3 = var2;
         dpY.debug("loading single player");
      } else {
         var3 = this.dqi.P(var1);
      }

      return var3;
   }

   protected void j(e var1) {
      this.dqi.O(var1);
      o var2 = this.dqh.get(var1.UX());
      if (var2 != null) {
         var2.aqo();
      }
   }

   public void q(e var1) {
      this.dqb.add(var1);
      this.dqc.put(var1.UX(), var1);
      this.H(new bi(bj.dhO, var1));
      ai var2 = this.dqa.ha(var1.cwk);
      var2.H(var1);
      this.a(var1, null);

      for (int var3 = 0; var3 < this.dqb.size(); var3++) {
         e var4 = this.dqb.get(var3);
         var1.cMn.B(new bi(bj.dhO, var4));
      }
   }

   public void r(e var1) {
      var1.add().axh().n(var1);
   }

   public void s(e var1) {
      var1.a(net.minecraft.stats.n.dsW);
      this.j(var1);
      ai var2 = var1.add();
      if (var1.cva != null) {
         var2.aA(var1.cva);
         dpY.debug("removing player mount");
      }

      var2.I(var1);
      var2.axh().m(var1);
      this.dqb.remove(var1);
      UUID var3 = var1.UX();
      e var4 = this.dqc.get(var3);
      if (var4 == var1) {
         this.dqc.remove(var3);
         this.dqh.remove(var3);
      }

      this.H(new bi(bj.dhS, var1));
   }

   public String a(SocketAddress var1, GameProfile var2) {
      if (this.dqd.o(var2)) {
         UserListBansEntry var5 = this.dqd.r(var2);
         String var6 = "You are banned from this server!\nReason: " + var5.amQ();
         if (var5.amP() != null) {
            var6 = var6 + "\nYour ban will be removed on " + dpZ.format(var5.amP());
         }

         return var6;
      } else if (!this.j(var2)) {
         return "You are not white-listed on this server!";
      } else if (this.dqe.b(var1)) {
         IPBanEntry var3 = this.dqe.c(var1);
         String var4 = "Your IP address is banned from this server!\nReason: " + var3.amQ();
         if (var3.amP() != null) {
            var4 = var4 + "\nYour ban will be removed on " + dpZ.format(var3.amP());
         }

         return var4;
      } else {
         return this.dqb.size() >= this.ddU && !this.n(var2) ? "The server is full!" : null;
      }
   }

   public e g(GameProfile var1) {
      UUID var2 = EntityPlayer.e(var1);
      ArrayList var3 = Lists.newArrayList();

      for (int var4 = 0; var4 < this.dqb.size(); var4++) {
         e var5 = this.dqb.get(var4);
         if (var5.UX().equals(var2)) {
            var3.add(var5);
         }
      }

      e var7 = this.dqc.get(var1.getId());
      if (var7 != null && !var3.contains(var7)) {
         var3.add(var7);
      }

      for (e var6 : var3) {
         var6.cMn.eT("You logged in from another location");
      }

      Object var9;
      if (this.dqa.BF()) {
         var9 = new a(this.dqa.ha(0));
      } else {
         var9 = new ItemInWorldManager(this.dqa.ha(0));
      }

      return new e(this.dqa, this.dqa.ha(0), var1, (ItemInWorldManager)var9);
   }

   public e a(e var1, int var2, boolean var3) {
      var1.add().axg().c(var1);
      var1.add().axg().al(var1);
      var1.add().axh().m(var1);
      this.dqb.remove(var1);
      this.dqa.ha(var1.cwk).aA(var1);
      net.minecraft.util.b var4 = var1.acG();
      boolean var5 = var1.acH();
      var1.cwk = var2;
      Object var6;
      if (this.dqa.BF()) {
         var6 = new a(this.dqa.ha(var1.cwk));
      } else {
         var6 = new ItemInWorldManager(this.dqa.ha(var1.cwk));
      }

      e var7 = new e(this.dqa, this.dqa.ha(var1.cwk), var1.IQ(), (ItemInWorldManager)var6);
      var7.cMn = var1.cMn;
      var7.b(var1, var3);
      var7.eu(var1.getEntityId());
      var7.ab(var1);
      ai var8 = this.dqa.ha(var1.cwk);
      this.a(var7, var1, var8);
      if (var4 != null) {
         net.minecraft.util.b var9 = EntityPlayer.c(this.dqa.ha(var1.cwk), var4, var5);
         if (var9 != null) {
            var7.b((double)((float)var9.xf() + 0.5F), (double)((float)var9.xg() + 0.1F), (double)((float)var9.xj() + 0.5F), 0.0F, 0.0F);
            var7.a(var4, var5);
         } else {
            var7.cMn.B(new av(0, 0.0F));
         }
      }

      var8.dHr.I((int)var7.gW >> 4, (int)var7.gY >> 4);

      while (!var8.a(var7, var7.Ve()).isEmpty() && var7.gX < 256.0) {
         var7.setPosition(var7.gW, var7.gX + 1.0, var7.gY);
      }

      var7.cMn.B(new net.minecraft.network.play.server.h(var7.cwk, var7.bes.agY(), var7.bes.awt().axo(), var7.cMp.IR()));
      net.minecraft.util.b var10 = var8.awq();
      var7.cMn.f(var7.gW, var7.gX, var7.gY, var7.pn, var7.po);
      var7.cMn.B(new f(var10));
      var7.cMn.B(new ag(var7.cLM, var7.cLL, var7.cLK));
      this.b(var7, var8);
      var8.axh().k(var7);
      var8.H(var7);
      this.dqb.add(var7);
      this.dqc.put(var7.UX(), var7);
      var7.acU();
      var7.aY(var7.getHealth());
      return var7;
   }

   public void a(e var1, int var2) {
      int var3 = var1.cwk;
      ai var4 = this.dqa.ha(var1.cwk);
      var1.cwk = var2;
      ai var5 = this.dqa.ha(var1.cwk);
      var1.cMn.B(new net.minecraft.network.play.server.h(var1.cwk, var1.bes.agY(), var1.bes.awt().axo(), var1.cMp.IR()));
      var4.aA(var1);
      var1.cvw = false;
      this.a(var1, var3, var4, var5);
      this.a(var1, var4);
      var1.cMn.f(var1.gW, var1.gX, var1.gY, var1.pn, var1.po);
      var1.cMp.e(var5);
      this.b(var1, var5);
      this.t(var1);

      for (d var7 : var1.Wx()) {
         var1.cMn.B(new ae(var1.getEntityId(), var7));
      }
   }

   public void a(Entity var1, int var2, ai var3, ai var4) {
      double var5 = var1.gW;
      double var7 = var1.gY;
      double var9 = 8.0;
      float var11 = var1.pn;
      var3.dGJ.fb("moving");
      if (var1.cwk == -1) {
         var5 = bt.aj(var5 / 8.0, var4.Th().axY() + 16.0, var4.Th().aya() - 16.0);
         var7 = bt.aj(var7 / 8.0, var4.Th().axZ() + 16.0, var4.Th().ayb() - 16.0);
         var1.b(var5, var1.gX, var7, var1.pn, var1.po);
         if (var1.UE()) {
            var3.d(var1, false);
         }
      } else if (var1.cwk == 0) {
         var5 = bt.aj(var5 * 8.0, var4.Th().axY() + 16.0, var4.Th().aya() - 16.0);
         var7 = bt.aj(var7 * 8.0, var4.Th().axZ() + 16.0, var4.Th().ayb() - 16.0);
         var1.b(var5, var1.gX, var7, var1.pn, var1.po);
         if (var1.UE()) {
            var3.d(var1, false);
         }
      } else {
         net.minecraft.util.b var12;
         if (var2 == 1) {
            var12 = var4.awq();
         } else {
            var12 = var4.awM();
         }

         var5 = (double)var12.xf();
         var1.gX = (double)var12.xg();
         var7 = (double)var12.xj();
         var1.b(var5, var1.gX, var7, 90.0F, 0.0F);
         if (var1.UE()) {
            var3.d(var1, false);
         }
      }

      var3.dGJ.akh();
      if (var2 != 1) {
         var3.dGJ.fb("placing");
         var5 = (double)bt.F((int)var5, -29999872, 29999872);
         var7 = (double)bt.F((int)var7, -29999872, 29999872);
         if (var1.UE()) {
            var1.b(var5, var1.gX, var7, var1.pn, var1.po);
            var4.axi().g(var1, var11);
            var4.H(var1);
            var4.d(var1, false);
         }

         var3.dGJ.akh();
      }

      var1.b(var4);
   }

   public void amO() {
      if (++this.dqm > 600) {
         this.H(new bi(bj.dhQ, this.dqb));
         this.dqm = 0;
      }
   }

   public void H(Packet var1) {
      for (int var2 = 0; var2 < this.dqb.size(); var2++) {
         this.dqb.get(var2).cMn.B(var1);
      }
   }

   public void a(Packet var1, int var2) {
      for (int var3 = 0; var3 < this.dqb.size(); var3++) {
         e var4 = this.dqb.get(var3);
         if (var4.cwk == var2) {
            var4.cMn.B(var1);
         }
      }
   }

   public void a(EntityPlayer var1, ba var2) {
      l var3 = var1.Wi();
      if (var3 != null) {
         for (String var5 : var3.ald()) {
            e var6 = this.fJ(var5);
            if (var6 != null && var6 != var1) {
               var6.a(var2);
            }
         }
      }
   }

   public void b(EntityPlayer var1, ba var2) {
      l var3 = var1.Wi();
      if (var3 == null) {
         this.m(var2);
      } else {
         for (int var4 = 0; var4 < this.dqb.size(); var4++) {
            e var5 = this.dqb.get(var4);
            if (var5.Wi() != var3) {
               var5.a(var2);
            }
         }
      }
   }

   public String cm(boolean var1) {
      String var2 = "";
      ArrayList var3 = Lists.newArrayList(this.dqb);

      for (int var4 = 0; var4 < var3.size(); var4++) {
         if (var4 > 0) {
            var2 = var2 + ", ";
         }

         var2 = var2 + ((e)var3.get(var4)).yH();
         if (var1) {
            var2 = var2 + " (" + ((e)var3.get(var4)).UX().toString() + ")";
         }
      }

      return var2;
   }

   public String[] SM() {
      String[] var1 = new String[this.dqb.size()];

      for (int var2 = 0; var2 < this.dqb.size(); var2++) {
         var1[var2] = this.dqb.get(var2).yH();
      }

      return var1;
   }

   public GameProfile[] anb() {
      GameProfile[] var1 = new GameProfile[this.dqb.size()];

      for (int var2 = 0; var2 < this.dqb.size(); var2++) {
         var1[var2] = this.dqb.get(var2).IQ();
      }

      return var1;
   }

   public UserListBans anc() {
      return this.dqd;
   }

   public BanList and() {
      return this.dqe;
   }

   public void h(GameProfile var1) {
      this.dqf.a(new UserListOpsEntry(var1, this.dqa.alD(), this.dqf.q(var1)));
   }

   public void i(GameProfile var1) {
      this.dqf.s(var1);
   }

   public boolean j(GameProfile var1) {
      return !this.dqj || this.dqf.u(var1) || this.dqg.u(var1);
   }

   public boolean k(GameProfile var1) {
      return this.dqf.u(var1) || this.dqa.alX() && this.dqa.dnW[0].awt().axp() && this.dqa.alW().equalsIgnoreCase(var1.getName()) || this.dql;
   }

   public e fJ(String var1) {
      for (e var3 : this.dqb) {
         if (var3.yH().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public void a(double var1, double var3, double var5, double var7, int var9, Packet var10) {
      this.a(null, var1, var3, var5, var7, var9, var10);
   }

   public void a(EntityPlayer var1, double var2, double var4, double var6, double var8, int var10, Packet var11) {
      for (int var12 = 0; var12 < this.dqb.size(); var12++) {
         e var13 = this.dqb.get(var12);
         if (var13 != var1 && var13.cwk == var10) {
            double var14 = var2 - var13.gW;
            double var16 = var4 - var13.gX;
            double var18 = var6 - var13.gY;
            if (var14 * var14 + var16 * var16 + var18 * var18 < var8 * var8) {
               var13.cMn.B(var11);
            }
         }
      }
   }

   public void ane() {
      for (int var1 = 0; var1 < this.dqb.size(); var1++) {
         this.j(this.dqb.get(var1));
      }
   }

   public void l(GameProfile var1) {
      this.dqg.a(new UserListWhitelistEntry(var1));
   }

   public void m(GameProfile var1) {
      this.dqg.s(var1);
   }

   public UserListWhitelist anf() {
      return this.dqg;
   }

   public String[] ang() {
      return this.dqg.anp();
   }

   public UserListOps anh() {
      return this.dqf;
   }

   public String[] ani() {
      return this.dqf.anp();
   }

   public void anj() {
   }

   public void b(e var1, ai var2) {
      c var3 = this.dqa.dnW[0].Th();
      var1.cMn.B(new by(var3, bz.diO));
      var1.cMn.B(new net.minecraft.network.play.server.d(var2.getTotalWorldTime(), var2.getWorldTime(), var2.SU().gy("doDaylightCycle")));
      if (var2.aww()) {
         var1.cMn.B(new av(1, 0.0F));
         var1.cMn.B(new av(7, var2.ca(1.0F)));
         var1.cMn.B(new av(8, var2.bY(1.0F)));
      }
   }

   public void t(e var1) {
      var1.d(var1.cLp);
      var1.adc();
      var1.cMn.B(new k(var1.cLn.cMU));
   }

   public int alQ() {
      return this.dqb.size();
   }

   public int getMaxPlayers() {
      return this.ddU;
   }

   public String[] ank() {
      return this.dqa.dnW[0].aws().aAk().ank();
   }

   public void cn(boolean var1) {
      this.dqj = var1;
   }

   public List<e> fK(String var1) {
      ArrayList var2 = Lists.newArrayList();

      for (e var4 : this.dqb) {
         if (var4.ade().equals(var1)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public int anl() {
      return this.dqk;
   }

   public MinecraftServer amL() {
      return this.dqa;
   }

   public n amK() {
      return null;
   }

   public void a(ao var1) {
      this.bIG = var1;
   }

   private void a(e var1, e var2, World var3) {
      if (var2 != null) {
         var1.cMp.a(var2.cMp.IR());
      } else if (this.bIG != null) {
         var1.cMp.a(this.bIG);
      }

      var1.cMp.b(var3.awt().IR());
   }

   public void co(boolean var1) {
      this.dql = var1;
   }

   public void anm() {
      for (int var1 = 0; var1 < this.dqb.size(); var1++) {
         this.dqb.get(var1).cMn.eT("Server closed");
      }
   }

   public void b(ba var1, boolean var2) {
      this.dqa.a(var1);
      byte var3 = (byte)(var2 ? 1 : 0);
      this.H(new net.minecraft.network.play.server.c(var1, var3));
   }

   public void m(ba var1) {
      this.b(var1, true);
   }

   public o H(EntityPlayer var1) {
      UUID var2 = var1.UX();
      o var3 = var2 == null ? null : this.dqh.get(var2);
      if (var3 == null) {
         File var4 = new File(this.dqa.ha(0).aws().aAl(), "stats");
         File var5 = new File(var4, var2.toString() + ".json");
         if (!var5.exists()) {
            File var6 = new File(var4, var1.yH() + ".json");
            if (var6.exists() && var6.isFile()) {
               var6.renameTo(var5);
            }
         }

         var3 = new o(this.dqa, var5);
         var3.aqn();
         this.dqh.put(var2, var3);
      }

      return var3;
   }

   public void hg(int var1) {
      this.dqk = var1;
      if (this.dqa.dnW != null) {
         for (ai var5 : this.dqa.dnW) {
            if (var5 != null) {
               var5.axh().hd(var1);
            }
         }
      }
   }

   public List<e> ann() {
      return this.dqb;
   }

   public e m(UUID var1) {
      return this.dqc.get(var1);
   }

   public boolean n(GameProfile var1) {
      return false;
   }
}
