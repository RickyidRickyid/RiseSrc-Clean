package net.minecraft.server;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.Proxy;
import java.security.KeyPair;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.command.ad;
import net.minecraft.command.av;
import net.minecraft.command.aw;
import net.minecraft.command.bm;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.ab;
import net.minecraft.network.ao;
import net.minecraft.network.ar;
import net.minecraft.profiler.a;
import net.minecraft.profiler.b;
import net.minecraft.profiler.d;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.util.Vec3;
import net.minecraft.util.ba;
import net.minecraft.util.bh;
import net.minecraft.util.bi;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.minecraft.util.cy;
import net.minecraft.util.s;
import net.minecraft.world.World;
import net.minecraft.world.ai;
import net.minecraft.world.al;
import net.minecraft.world.an;
import net.minecraft.world.ap;
import net.minecraft.world.f;
import net.minecraft.world.r;
import net.minecraft.world.storage.c;
import net.minecraft.world.storage.o;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class MinecraftServer implements Runnable, aw, a, bh {
   static final Logger dnK = LogManager.getLogger();
   public static final File dnL = new File("usercache.json");
   private static MinecraftServer bHZ;
   private final c dnM;
   private final b dnN = new b("server", this, amz());
   private final File dnO;
   private final List<bi> dnP = Lists.newArrayList();
   protected final av dnQ;
   public final d dnR = new d();
   private final ab dnS;
   private final ao dnT = new ao();
   private final Random dnU = new Random();
   private final int dnV = -1;
   public ai[] dnW;
   ServerConfigurationManager dnX;
   private boolean dnY = true;
   private boolean dnZ;
   private int qJ;
   protected final Proxy doa;
   public String dob;
   public int doc;
   private boolean dod;
   private boolean doe;
   private boolean dof;
   private boolean dog;
   private boolean doh;
   private String bHA;
   private int doi;
   private int doj = 0;
   public final long[] dok = new long[100];
   public long[][] dol;
   private KeyPair dom;
   private String don;
   private String doo;
   private String dop;
   private boolean bkR;
   private boolean doq;
   private boolean dor;
   private String dos = "";
   private String dot = "";
   private boolean dou;
   private long dov;
   private String dow;
   private boolean dox;
   private boolean doy;
   private final YggdrasilAuthenticationService doz;
   private final MinecraftSessionService doA;
   private long doB = 0L;
   private final GameProfileRepository doC;
   private final PlayerProfileCache doD;
   protected final Queue<FutureTask<?>> doE = Queues.newArrayDeque();
   private Thread doF;
   private long doG = amz();

   public MinecraftServer(Proxy var1, File var2) {
      this.doa = var1;
      bHZ = this;
      this.dnO = null;
      this.dnS = null;
      this.doD = new PlayerProfileCache(this, var2);
      this.dnQ = null;
      this.dnM = null;
      this.doz = new YggdrasilAuthenticationService(var1, UUID.randomUUID().toString());
      this.doA = this.doz.createMinecraftSessionService();
      this.doC = this.doz.createProfileRepository();
   }

   public MinecraftServer(File var1, Proxy var2, File var3) {
      this.doa = var2;
      bHZ = this;
      this.dnO = var1;
      this.dnS = new ab(this);
      this.doD = new PlayerProfileCache(this, var3);
      this.dnQ = this.aly();
      this.dnM = new net.minecraft.world.chunk.storage.b(var1);
      this.doz = new YggdrasilAuthenticationService(var2, UUID.randomUUID().toString());
      this.doA = this.doz.createMinecraftSessionService();
      this.doC = this.doz.createProfileRepository();
   }

   protected bm aly() {
      return new bm();
   }

   protected abstract boolean alz();

   protected void fz(String var1) {
      if (this.amb().gI(var1)) {
         dnK.info("Converting map!");
         this.fA("menu.convertingLevel");
         this.amb().b(var1, new MinecraftServer$1(this));
      }
   }

   protected synchronized void fA(String var1) {
      this.dow = var1;
   }

   public synchronized String alA() {
      return this.dow;
   }

   protected void a(String var1, String var2, long var3, ap var5, String var6) {
      this.fz(var1);
      this.fA("menu.loadingLevel");
      this.dnW = new ai[3];
      this.dol = new long[this.dnW.length][100];
      net.minecraft.world.storage.d var7 = this.dnM.q(var1, true);
      this.a(this.alY(), var7);
      o var8 = var7.aAj();
      an var9;
      if (var8 == null) {
         if (this.BF()) {
            var9 = net.minecraft.world.demo.b.dNu;
         } else {
            var9 = new an(var3, this.IR(), this.alC(), this.akG(), var5);
            var9.gD(var6);
            if (this.doq) {
               var9.axj();
            }
         }

         var8 = new o(var9, var2);
      } else {
         var8.fF(var2);
         var9 = new an(var8);
      }

      for (int var10 = 0; var10 < this.dnW.length; var10++) {
         byte var11 = 0;
         if (var10 == 1) {
            var11 = -1;
         }

         if (var10 == 2) {
            var11 = 1;
         }

         if (var10 == 0) {
            if (this.BF()) {
               this.dnW[var10] = (ai)new net.minecraft.world.demo.b(this, var7, var8, var11, this.dnR).awa();
            } else {
               this.dnW[var10] = (ai)new ai(this, var7, var8, var11, this.dnR).awa();
            }

            this.dnW[var10].a(var9);
         } else {
            this.dnW[var10] = (ai)new al(this, var7, var11, this.dnW[0], this.dnR).awa();
         }

         this.dnW[var10].a(new net.minecraft.world.ab(this, this.dnW[var10]));
         if (!this.alX()) {
            this.dnW[var10].awt().a(this.IR());
         }
      }

      this.dnX.a(this.dnW);
      this.b(this.agY());
      this.alB();
   }

   protected void alB() {
      byte var1 = 16;
      byte var2 = 4;
      short var3 = 192;
      short var4 = 625;
      int var5 = 0;
      this.fA("menu.generatingTerrain");
      boolean var6 = false;
      dnK.info("Preparing start region for level 0");
      ai var7 = this.dnW[0];
      net.minecraft.util.b var8 = var7.awq();
      long var9 = amz();

      for (short var11 = -192; var11 <= 192 && this.alH(); var11 += 16) {
         for (short var12 = -192; var12 <= 192 && this.alH(); var12 += 16) {
            long var13 = amz();
            if (var13 - var9 > 1000L) {
               this.F("Preparing spawn area", var5 * 100 / 625);
               var9 = var13;
            }

            var5++;
            var7.dHr.I(var8.xf() + var11 >> 4, var8.xj() + var12 >> 4);
         }
      }

      this.alG();
   }

   protected void a(String var1, net.minecraft.world.storage.d var2) {
      File var3 = new File(var2.aAl(), "resources.zip");
      if (var3.isFile()) {
         this.U("level://" + var1 + "/" + var3.getName(), "");
      }
   }

   public abstract boolean alC();

   public abstract net.minecraft.world.ao IR();

   public abstract f agY();

   public abstract boolean akG();

   public abstract int alD();

   public abstract boolean alE();

   public abstract boolean alF();

   protected void F(String var1, int var2) {
      this.dob = var1;
      this.doc = var2;
      dnK.info(var1 + ": " + var2 + "%");
   }

   protected void alG() {
      this.dob = null;
      this.doc = 0;
   }

   protected void ce(boolean var1) {
      if (!this.dor) {
         for (ai var5 : this.dnW) {
            if (var5 != null) {
               if (!var1) {
                  dnK.info("Saving chunks for level '" + var5.awt().alZ() + "'/" + var5.dGB.getDimensionName());
               }

               try {
                  var5.b(true, null);
               } catch (r var7) {
                  dnK.warn(var7.getMessage());
               }
            }
         }
      }
   }

   public void stopServer() {
      if (!this.dor) {
         dnK.info("Stopping server");
         if (this.amr() != null) {
            this.amr().agc();
         }

         if (this.dnX != null) {
            dnK.info("Saving players");
            this.dnX.ane();
            this.dnX.anm();
         }

         if (this.dnW != null) {
            dnK.info("Saving worlds");
            this.ce(false);

            for (int var1 = 0; var1 < this.dnW.length; var1++) {
               ai var2 = this.dnW[var1];
               var2.bf();
            }
         }

         if (this.dnN.akc()) {
            this.dnN.akd();
         }
      }
   }

   public boolean alH() {
      return this.dnY;
   }

   public void alI() {
      this.dnY = false;
   }

   protected void alJ() {
      bHZ = this;
   }

   @Override
   public void run() {
      try {
         if (this.alz()) {
            this.doG = amz();
            long var1 = 0L;
            this.dnT.k(new s(this.bHA));
            this.dnT.a(new net.minecraft.network.ap("1.8.9", 47));
            this.a(this.dnT);

            while (this.dnY) {
               long var49 = amz();
               long var5 = var49 - this.doG;
               if (var5 > 2000L && this.doG - this.dov >= 15000L) {
                  dnK.warn("Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)", var5, var5 / 50L);
                  var5 = 2000L;
                  this.dov = this.doG;
               }

               if (var5 < 0L) {
                  dnK.warn("Time ran backwards! Did the system time change?");
                  var5 = 0L;
               }

               var1 += var5;
               this.doG = var49;
               if (this.dnW[0].awW()) {
                  this.tick();
                  var1 = 0L;
               } else {
                  while (var1 > 50L) {
                     var1 -= 50L;
                     this.tick();
                  }
               }

               Thread.sleep(Math.max(1L, 50L - var1));
               this.dou = true;
            }
         } else {
            this.e(null);
         }
      } catch (Throwable var46) {
         dnK.error("Encountered an unexpected exception", var46);
         Object var2 = null;
         if (var46 instanceof cl) {
            var2 = this.f(((cl)var46).aul());
         } else {
            var2 = this.f(new net.minecraft.crash.a("Exception in server tick loop", var46));
         }

         File var3 = new File(new File(this.alK(), "crash-reports"), "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-server.txt");
         if (((net.minecraft.crash.a)var2).g(var3)) {
            dnK.error("This crash report has been saved to: " + var3.getAbsolutePath());
         } else {
            dnK.error("We were unable to save this crash report to disk.");
         }

         this.e((net.minecraft.crash.a)var2);
      } finally {
         try {
            this.dnZ = true;
            this.stopServer();
         } catch (Throwable var44) {
            dnK.error("Exception stopping the server", var44);
         } finally {
            this.alL();
         }
      }
   }

   private void a(ao var1) {
      File var2 = this.fB("server-icon.png");
      if (var2.isFile()) {
         ByteBuf var3 = Unpooled.buffer();

         try {
            BufferedImage var4 = ImageIO.read(var2);
            Validate.validState(var4.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
            Validate.validState(var4.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
            ImageIO.write(var4, "PNG", new ByteBufOutputStream(var3));
            ByteBuf var5 = Base64.encode(var3);
            var1.eX("data:image/png;base64," + var5.toString(Charsets.UTF_8));
         } catch (Exception var9) {
            dnK.error("Couldn't load server icon", (Throwable)var9);
         } finally {
            var3.release();
         }
      }
   }

   public File alK() {
      return new File(".");
   }

   protected void e(net.minecraft.crash.a var1) {
   }

   protected void alL() {
   }

   public void tick() {
      long var1 = System.nanoTime();
      this.qJ++;
      if (this.dox) {
         this.dox = false;
         this.dnR.dlk = true;
         this.dnR.akg();
      }

      this.dnR.fb("root");
      this.alM();
      if (var1 - this.doB >= 5000000000L) {
         this.doB = var1;
         this.dnT.a(new ar(this.getMaxPlayers(), this.alQ()));
         GameProfile[] var3 = new GameProfile[Math.min(this.alQ(), 12)];
         int var4 = bt.b(this.dnU, 0, this.alQ() - var3.length);

         for (int var5 = 0; var5 < var3.length; var5++) {
            var3[var5] = this.dnX.ann().get(var4 + var5).IQ();
         }

         Collections.shuffle(Arrays.asList(var3));
         this.dnT.ago().a(var3);
      }

      if (this.qJ % 900 == 0) {
         this.dnR.fb("save");
         this.dnX.ane();
         this.ce(true);
         this.dnR.akh();
      }

      this.dnR.fb("tallying");
      this.dok[this.qJ % 100] = System.nanoTime() - var1;
      this.dnR.akh();
      this.dnR.fb("snooper");
      if (!this.dnN.akc() && this.qJ > 100) {
         this.dnN.ajX();
      }

      if (this.qJ % 6000 == 0) {
         this.dnN.aka();
      }

      this.dnR.akh();
      this.dnR.akh();
   }

   public void alM() {
      this.dnR.fb("jobs");
      synchronized (this.doE) {
         while (!this.doE.isEmpty()) {
            cy.a(this.doE.poll(), dnK);
         }
      }

      this.dnR.fd("levels");

      for (int var10 = 0; var10 < this.dnW.length; var10++) {
         long var2 = System.nanoTime();
         if (var10 == 0 || this.alN()) {
            ai var4 = this.dnW[var10];
            this.dnR.fb(var4.awt().alZ());
            if (this.qJ % 20 == 0) {
               this.dnR.fb("timeSync");
               this.dnX
                  .a(
                     new net.minecraft.network.play.server.d(var4.getTotalWorldTime(), var4.getWorldTime(), var4.SU().gy("doDaylightCycle")),
                     var4.dGB.getDimensionId()
                  );
               this.dnR.akh();
            }

            this.dnR.fb("tick");

            try {
               var4.tick();
            } catch (Throwable var8) {
               net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var8, "Exception ticking world");
               var4.d(var6);
               throw new cl(var6);
            }

            try {
               var4.awg();
            } catch (Throwable var7) {
               net.minecraft.crash.a var12 = net.minecraft.crash.a.a(var7, "Exception ticking world entities");
               var4.d(var12);
               throw new cl(var12);
            }

            this.dnR.akh();
            this.dnR.fb("tracker");
            var4.axg().Xb();
            this.dnR.akh();
            this.dnR.akh();
         }

         this.dol[var10][this.qJ % 100] = System.nanoTime() - var2;
      }

      this.dnR.fd("connection");
      this.amr().agd();
      this.dnR.fd("players");
      this.dnX.amO();
      this.dnR.fd("tickables");

      for (int var11 = 0; var11 < this.dnP.size(); var11++) {
         this.dnP.get(var11).jR();
      }

      this.dnR.akh();
   }

   public boolean alN() {
      return true;
   }

   public void alO() {
      this.doF = new Thread(this, "Server thread");
      this.doF.start();
   }

   public File fB(String var1) {
      return new File(this.alK(), var1);
   }

   public void fC(String var1) {
      dnK.warn(var1);
   }

   public ai ha(int var1) {
      return var1 == -1 ? this.dnW[1] : (var1 == 1 ? this.dnW[2] : this.dnW[0]);
   }

   public String alP() {
      return "1.8.9";
   }

   public int alQ() {
      return this.dnX.alQ();
   }

   public int getMaxPlayers() {
      return this.dnX.getMaxPlayers();
   }

   public String[] SM() {
      return this.dnX.SM();
   }

   public GameProfile[] alR() {
      return this.dnX.anb();
   }

   public String alS() {
      return "vanilla";
   }

   public net.minecraft.crash.a f(net.minecraft.crash.a var1) {
      var1.Tv().a("Profiler Position", new MinecraftServer$2(this));
      if (this.dnX != null) {
         var1.Tv().a("Player Count", new MinecraftServer$3(this));
      }

      return var1;
   }

   public List<String> b(aw var1, String var2, net.minecraft.util.b var3) {
      ArrayList var4 = Lists.newArrayList();
      if (var2.startsWith("/")) {
         var2 = var2.substring(1);
         boolean var12 = !var2.contains(" ");
         List var13 = this.dnQ.a(var1, var2, var3);
         if (var13 != null) {
            for (String var15 : var13) {
               if (var12) {
                  var4.add("/" + var15);
               } else {
                  var4.add(var15);
               }
            }
         }

         return var4;
      } else {
         String[] var5 = var2.split(" ", -1);
         String var6 = var5[var5.length - 1];

         for (String var10 : this.dnX.SM()) {
            if (net.minecraft.command.a.N(var6, var10)) {
               var4.add(var10);
            }
         }

         return var4;
      }
   }

   public static MinecraftServer age() {
      return bHZ;
   }

   public boolean alT() {
      return this.dnO != null;
   }

   @Override
   public String yH() {
      return "Server";
   }

   @Override
   public void a(ba var1) {
      dnK.info(var1.asc());
   }

   @Override
   public boolean c(int var1, String var2) {
      return true;
   }

   public av alU() {
      return this.dnQ;
   }

   public KeyPair alV() {
      return this.dom;
   }

   public String alW() {
      return this.don;
   }

   public void fD(String var1) {
      this.don = var1;
   }

   public boolean alX() {
      return this.don != null;
   }

   public String alY() {
      return this.doo;
   }

   public void fE(String var1) {
      this.doo = var1;
   }

   public void fF(String var1) {
      this.dop = var1;
   }

   public String alZ() {
      return this.dop;
   }

   public void a(KeyPair var1) {
      this.dom = var1;
   }

   public void b(f var1) {
      for (int var2 = 0; var2 < this.dnW.length; var2++) {
         ai var3 = this.dnW[var2];
         if (var3 != null) {
            if (var3.awt().aAh()) {
               var3.awt().c(f.dFk);
               var3.j(true, true);
            } else if (this.alX()) {
               var3.awt().c(var1);
               var3.j(var3.agY() != f.dFh, true);
            } else {
               var3.awt().c(var1);
               var3.j(this.ama(), this.doe);
            }
         }
      }
   }

   protected boolean ama() {
      return true;
   }

   public boolean BF() {
      return this.bkR;
   }

   public void cf(boolean var1) {
      this.bkR = var1;
   }

   public void cg(boolean var1) {
      this.doq = var1;
   }

   public c amb() {
      return this.dnM;
   }

   public void amc() {
      this.dor = true;
      this.amb().ayH();

      for (int var1 = 0; var1 < this.dnW.length; var1++) {
         ai var2 = this.dnW[var1];
         if (var2 != null) {
            var2.bf();
         }
      }

      this.amb().gO(this.dnW[0].aws().aAm());
      this.alI();
   }

   public String amd() {
      return this.dos;
   }

   public String ame() {
      return this.dot;
   }

   public void U(String var1, String var2) {
      this.dos = var1;
      this.dot = var2;
   }

   @Override
   public void a(b var1) {
      var1.c("whitelist_enabled", false);
      var1.c("whitelist_count", 0);
      if (this.dnX != null) {
         var1.c("players_current", this.alQ());
         var1.c("players_max", this.getMaxPlayers());
         var1.c("players_seen", this.dnX.ank().length);
      }

      var1.c("uses_auth", this.dod);
      var1.c("gui_state", this.amt() ? "enabled" : "disabled");
      var1.c("run_time", (amz() - var1.akf()) / 60L * 1000L);
      var1.c("avg_tick_ms", (int)(bt.a(this.dok) * 1.0E-6));
      int var2 = 0;
      if (this.dnW != null) {
         for (int var3 = 0; var3 < this.dnW.length; var3++) {
            if (this.dnW[var3] != null) {
               ai var4 = this.dnW[var3];
               o var5 = var4.awt();
               var1.c("world[" + var2 + "][dimension]", var4.dGB.getDimensionId());
               var1.c("world[" + var2 + "][mode]", var5.IR());
               var1.c("world[" + var2 + "][difficulty]", var4.agY());
               var1.c("world[" + var2 + "][hardcore]", var5.aAh());
               var1.c("world[" + var2 + "][generator_name]", var5.axo().axu());
               var1.c("world[" + var2 + "][generator_version]", var5.axo().axx());
               var1.c("world[" + var2 + "][height]", this.doi);
               var1.c("world[" + var2 + "][chunks_loaded]", var4.awr().HZ());
               var2++;
            }
         }
      }

      var1.c("worlds", var2);
   }

   @Override
   public void b(b var1) {
      var1.d("singleplayer", this.alX());
      var1.d("server_brand", this.alS());
      var1.d("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
      var1.d("dedicated", this.amf());
   }

   @Override
   public boolean BP() {
      return true;
   }

   public abstract boolean amf();

   public boolean amg() {
      return this.dod;
   }

   public void ch(boolean var1) {
      this.dod = var1;
   }

   public boolean amh() {
      return this.doe;
   }

   public void ci(boolean var1) {
      this.doe = var1;
   }

   public boolean ami() {
      return this.dof;
   }

   public abstract boolean amj();

   public void cj(boolean var1) {
      this.dof = var1;
   }

   public boolean amk() {
      return this.dog;
   }

   public void ck(boolean var1) {
      this.dog = var1;
   }

   public boolean aml() {
      return this.doh;
   }

   public void cl(boolean var1) {
      this.doh = var1;
   }

   public abstract boolean amm();

   public String amn() {
      return this.bHA;
   }

   public void fG(String var1) {
      this.bHA = var1;
   }

   public int amo() {
      return this.doi;
   }

   public void hb(int var1) {
      this.doi = var1;
   }

   public boolean amp() {
      return this.dnZ;
   }

   public ServerConfigurationManager amq() {
      return this.dnX;
   }

   public void a(ServerConfigurationManager var1) {
      this.dnX = var1;
   }

   public void a(net.minecraft.world.ao var1) {
      for (int var2 = 0; var2 < this.dnW.length; var2++) {
         age().dnW[var2].awt().a(var1);
      }
   }

   public ab amr() {
      return this.dnS;
   }

   public boolean ams() {
      return this.dou;
   }

   public boolean amt() {
      return false;
   }

   public abstract String a(net.minecraft.world.ao var1, boolean var2);

   public int amu() {
      return this.qJ;
   }

   public void amv() {
      this.dox = true;
   }

   public b BU() {
      return this.dnN;
   }

   @Override
   public net.minecraft.util.b yY() {
      return net.minecraft.util.b.dxd;
   }

   @Override
   public Vec3 SP() {
      return new Vec3(0.0, 0.0, 0.0);
   }

   @Override
   public World SQ() {
      return this.dnW[0];
   }

   @Override
   public Entity SR() {
      return null;
   }

   public int amw() {
      return 16;
   }

   public boolean b(World var1, net.minecraft.util.b var2, EntityPlayer var3) {
      return false;
   }

   public boolean amx() {
      return this.doy;
   }

   public Proxy amy() {
      return this.doa;
   }

   public static long amz() {
      return System.currentTimeMillis();
   }

   public int amA() {
      return this.doj;
   }

   public void hc(int var1) {
      this.doj = var1;
   }

   @Override
   public ba yJ() {
      return new s(this.yH());
   }

   public boolean amB() {
      return true;
   }

   public MinecraftSessionService amC() {
      return this.doA;
   }

   public GameProfileRepository amD() {
      return this.doC;
   }

   public PlayerProfileCache amE() {
      return this.doD;
   }

   public ao amF() {
      return this.dnT;
   }

   public void amG() {
      this.doB = 0L;
   }

   public Entity j(UUID var1) {
      for (ai var5 : this.dnW) {
         if (var5 != null) {
            Entity var6 = var5.j(var1);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   @Override
   public boolean SS() {
      return age().dnW[0].SU().gy("sendCommandFeedback");
   }

   @Override
   public void a(ad var1, int var2) {
   }

   public int amH() {
      return 29999984;
   }

   public <V> ListenableFuture<V> b(Callable<V> var1) {
      Validate.notNull(var1);
      if (!this.Cp() && !this.amp()) {
         ListenableFutureTask var2 = ListenableFutureTask.create(var1);
         synchronized (this.doE) {
            this.doE.add(var2);
            return var2;
         }
      } else {
         try {
            return Futures.immediateFuture(var1.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> f(Runnable var1) {
      Validate.notNull(var1);
      return this.b(Executors.callable(var1));
   }

   @Override
   public boolean Cp() {
      return Thread.currentThread() == this.doF;
   }

   public int amI() {
      return 256;
   }
}
