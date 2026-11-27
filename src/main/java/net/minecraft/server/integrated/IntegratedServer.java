package net.minecraft.server.integrated;

import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.d;
import net.minecraft.client.multiplayer.i;
import net.minecraft.command.bm;
import net.minecraft.crash.a;
import net.minecraft.nbt.n;
import net.minecraft.network.al;
import net.minecraft.network.play.server.av;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ac;
import net.minecraft.util.ay;
import net.minecraft.util.b;
import net.minecraft.util.cy;
import net.minecraft.world.World;
import net.minecraft.world.ab;
import net.minecraft.world.ai;
import net.minecraft.world.an;
import net.minecraft.world.ao;
import net.minecraft.world.ap;
import net.minecraft.world.e;
import net.minecraft.world.f;
import net.minecraft.world.storage.o;
import net.optifine.h;
import net.optifine.reflect.g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IntegratedServer extends MinecraftServer {
   private static final Logger doK = LogManager.getLogger();
   private final d doL;
   private final an doM;
   private boolean bkn;
   private boolean doN;
   private i doO;
   private long doP = 0L;
   public World doQ = null;
   public b doR = null;
   public e doS = null;

   public IntegratedServer(d var1) {
      super(var1.Cb(), new File(var1.bkD, dnL.getName()));
      this.doL = var1;
      this.doM = null;
   }

   public IntegratedServer(d var1, String var2, String var3, an var4) {
      super(new File(var1.bkD, "saves"), var1.Cb(), new File(var1.bkD, dnL.getName()));
      this.fD(var1.BX().bX());
      this.fE(var2);
      this.fF(var3);
      this.cf(var1.BF());
      this.cg(var4.axl());
      this.hb(256);
      this.a(new IntegratedPlayerList(this));
      this.doL = var1;
      this.doM = this.BF() ? net.minecraft.world.demo.b.dNu : var4;
      net.minecraft.world.storage.d var5 = this.amb().q(var2, false);
      o var6 = var5.aAj();
      if (var6 != null) {
         n var7 = var6.aAd();
         if (var7 != null && var7.eG("Dimension")) {
            int var8 = var7.eJ("Dimension");
            al.ddJ = var8;
            this.doL.bkq.bv(-1);
         }
      }
   }

   @Override
   protected bm aly() {
      return new IntegratedServerCommandManager();
   }

   @Override
   protected void a(String var1, String var2, long var3, ap var5, String var6) {
      this.fz(var1);
      boolean var7 = g.eqF.aEm();
      if (!var7) {
         this.dnW = new ai[3];
         this.dol = new long[this.dnW.length][100];
      }

      net.minecraft.world.storage.d var8 = this.amb().q(var1, true);
      this.a(this.alY(), var8);
      o var9 = var8.aAj();
      if (var9 == null) {
         var9 = new o(this.doM, var2);
      } else {
         var9.fF(var2);
      }

      if (var7) {
         ai var10 = this.BF() ? (ai)new net.minecraft.world.demo.b(this, var8, var9, 0, this.dnR).awa() : (ai)new ai(this, var8, var9, 0, this.dnR).awa();
         var10.a(this.doM);
         Integer[] var11 = (Integer[])g.g(g.eqH);
         Integer[] var12 = var11;
         int var13 = var11.length;

         for (int var14 = 0; var14 < var13; var14++) {
            int var15 = var12[var14];
            ai var16 = var15 == 0 ? var10 : (ai)new net.minecraft.world.al(this, var8, var15, var10, this.dnR).awa();
            var16.a(new ab(this, var16));
            if (!this.alX()) {
               var16.awt().a(this.IR());
            }

            if (g.eqY.aEm()) {
               g.a(g.eui, var16);
            }
         }

         this.amq().a(new ai[]{var10});
         if (var10.awt().agY() == null) {
            this.b(this.doL.aLB.cll);
         }
      } else {
         for (int var17 = 0; var17 < this.dnW.length; var17++) {
            byte var18 = 0;
            if (var17 == 1) {
               var18 = -1;
            }

            if (var17 == 2) {
               var18 = 1;
            }

            if (var17 == 0) {
               if (this.BF()) {
                  this.dnW[var17] = (ai)new net.minecraft.world.demo.b(this, var8, var9, var18, this.dnR).awa();
               } else {
                  this.dnW[var17] = (ai)new ai(this, var8, var9, var18, this.dnR).awa();
               }

               this.dnW[var17].a(this.doM);
            } else {
               this.dnW[var17] = (ai)new net.minecraft.world.al(this, var8, var18, this.dnW[0], this.dnR).awa();
            }

            this.dnW[var17].a(new ab(this, this.dnW[var17]));
         }

         this.amq().a(this.dnW);
         if (this.dnW[0].awt().agY() == null) {
            this.b(this.doL.aLB.cll);
         }
      }

      this.alB();
   }

   @Override
   protected boolean alz() {
      doK.info("Starting integrated minecraft server version 1.9");
      this.ch(true);
      this.ci(true);
      this.cj(true);
      this.ck(true);
      this.cl(true);
      doK.info("Generating keypair");
      this.a(ac.asI());
      if (g.erq.aEm()) {
         Object var1 = g.g(g.ers);
         if (!g.b(var1, g.erq, this)) {
            return false;
         }
      }

      this.a(this.alY(), this.alZ(), this.doM.awp(), this.doM.axo(), this.doM.alZ());
      this.fG(this.alW() + " - " + this.dnW[0].awt().alZ());
      if (g.err.aEm()) {
         Object var2 = g.g(g.ers);
         if (g.err.aEv() == boolean.class) {
            return g.b(var2, g.err, this);
         }

         g.a(var2, g.err, this);
      }

      return true;
   }

   @Override
   public void tick() {
      this.amO();
      boolean var1 = this.bkn;
      this.bkn = d.BL().BG() != null && d.BL().Ci();
      if (!var1 && this.bkn) {
         doK.info("Saving and pausing game...");
         this.amq().ane();
         this.ce(false);
      }

      if (this.bkn) {
         synchronized (this.doE) {
            while (!this.doE.isEmpty()) {
               cy.a(this.doE.poll(), doK);
            }
         }
      } else {
         super.tick();
         if (this.doL.aLB.bRR != this.amq().anl()) {
            doK.info("Changing view distance to {}, from {}", this.doL.aLB.bRR, this.amq().anl());
            this.amq().hg(this.doL.aLB.bRR);
         }

         if (this.doL.bkd != null) {
            o var9 = this.dnW[0].awt();
            o var3 = this.doL.bkd.awt();
            if (!var9.isDifficultyLocked() && var3.agY() != var9.agY()) {
               doK.info("Changing difficulty to {}, from {}", var3.agY(), var9.agY());
               this.b(var3.agY());
            } else if (var3.isDifficultyLocked() && !var9.isDifficultyLocked()) {
               doK.info("Locking difficulty to {}", var3.agY());

               for (ai var7 : this.dnW) {
                  if (var7 != null) {
                     var7.awt().cK(true);
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean alC() {
      return false;
   }

   @Override
   public ao IR() {
      return this.doM.IR();
   }

   @Override
   public f agY() {
      return this.doL.bkd == null ? this.doL.aLB.cll : this.doL.bkd.awt().agY();
   }

   @Override
   public boolean akG() {
      return this.doM.axm();
   }

   @Override
   public boolean alE() {
      return true;
   }

   @Override
   public boolean alF() {
      return true;
   }

   @Override
   public void ce(boolean var1) {
      if (var1) {
         int var2 = this.amu();
         int var3 = this.doL.aLB.clS;
         if ((long)var2 < this.doP + (long)var3) {
            return;
         }

         this.doP = (long)var2;
      }

      super.ce(var1);
   }

   @Override
   public File alK() {
      return this.doL.bkD;
   }

   @Override
   public boolean amf() {
      return false;
   }

   @Override
   public boolean amj() {
      return false;
   }

   @Override
   protected void e(a var1) {
      this.doL.a(var1);
   }

   @Override
   public a f(a var1) {
      var1 = super.f(var1);
      var1.Tv().a("Type", new IntegratedServer$1(this));
      var1.Tv().a("Is Modded", new IntegratedServer$2(this));
      return var1;
   }

   @Override
   public void b(f var1) {
      super.b(var1);
      if (this.doL.bkd != null) {
         this.doL.bkd.awt().c(var1);
      }
   }

   @Override
   public void a(net.minecraft.profiler.b var1) {
      super.a(var1);
      var1.c("snooper_partner", this.doL.BU().ake());
   }

   @Override
   public boolean BP() {
      return d.BL().BP();
   }

   @Override
   public String a(ao var1, boolean var2) {
      try {
         int var3 = -1;

         try {
            var3 = ay.atV();
         } catch (IOException var5) {
         }

         if (var3 <= 0) {
            var3 = 25564;
         }

         this.amr().a(null, var3);
         doK.info("Started on " + var3);
         this.doN = true;
         this.doO = new i(this.amn(), var3 + "");
         this.doO.start();
         this.amq().a(var1);
         this.amq().co(var2);
         return var3 + "";
      } catch (IOException var6) {
         return null;
      }
   }

   @Override
   public void stopServer() {
      super.stopServer();
      if (this.doO != null) {
         this.doO.interrupt();
         this.doO = null;
      }
   }

   @Override
   public void alI() {
      if (!g.etD.aEm() || this.alH()) {
         Futures.getUnchecked(this.f(new IntegratedServer$3(this)));
      }

      super.alI();
      if (this.doO != null) {
         this.doO.interrupt();
         this.doO = null;
      }
   }

   public void amM() {
      this.alJ();
   }

   public boolean amN() {
      return this.doN;
   }

   @Override
   public void a(ao var1) {
      this.amq().a(var1);
   }

   @Override
   public boolean amm() {
      return true;
   }

   @Override
   public int alD() {
      return 4;
   }

   private void amO() {
      for (ai var4 : this.dnW) {
         this.b(var4);
      }
   }

   public e ad(World var1, b var2) {
      this.doQ = var1;
      this.doR = var2;
      return this.doS;
   }

   private void b(ai var1) {
      if (!net.minecraft.src.a.aoO()) {
         this.d(var1);
      }

      if (!net.minecraft.src.a.aoG()) {
         this.c(var1);
      }

      if (net.minecraft.src.a.drz) {
         net.minecraft.src.a.drz = false;
         h.a(net.minecraft.src.a.apt(), var1);
      }

      if (this.doQ == var1 && this.doR != null) {
         this.doS = var1.bg(this.doR);
         this.doQ = null;
         this.doR = null;
      }
   }

   private void c(ai var1) {
      o var2 = var1.awt();
      if (var2.aww() || var2.awv()) {
         var2.iR(0);
         var2.cH(false);
         var1.cb(0.0F);
         var2.iQ(0);
         var2.cG(false);
         var1.bZ(0.0F);
         this.amq().H(new av(2, 0.0F));
         this.amq().H(new av(7, 0.0F));
         this.amq().H(new av(8, 0.0F));
      }
   }

   private void d(ai var1) {
      o var2 = var1.awt();
      if (var2.IR().axq() == 1) {
         long var3 = var1.getWorldTime();
         long var5 = var3 % 24000L;
         if (net.minecraft.src.a.aoN()) {
            if (var5 <= 1000L) {
               var1.o(var3 - var5 + 1001L);
            }

            if (var5 >= 11000L) {
               var1.o(var3 - var5 + 24001L);
            }
         }

         if (net.minecraft.src.a.aoP()) {
            if (var5 <= 14000L) {
               var1.o(var3 - var5 + 14001L);
            }

            if (var5 >= 22000L) {
               var1.o(var3 - var5 + 24000L + 14001L);
            }
         }
      }
   }
}
