package net.minecraft.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEventData;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.w;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.network.play.server.ar;
import net.minecraft.network.play.server.au;
import net.minecraft.network.play.server.av;
import net.minecraft.network.play.server.aw;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.as;
import net.minecraft.util.be;
import net.minecraft.util.bh;
import net.minecraft.util.cl;
import net.minecraft.util.de;
import net.minecraft.util.dg;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ai extends World implements bh {
   private static final Logger dHk = LogManager.getLogger();
   private final MinecraftServer dHl;
   private final w dHm;
   private final PlayerManager dHn;
   private final Set<s> dHo = Sets.newHashSet();
   private final TreeSet<s> dHp = new TreeSet<>();
   private final Map<UUID, Entity> dHq = Maps.newHashMap();
   public net.minecraft.world.gen.f dHr;
   public boolean dHs;
   private boolean dHt;
   private int dHu;
   private final u dHv;
   private final t dHw = new t();
   protected final net.minecraft.village.g dHx = new net.minecraft.village.g(this);
   private final ak[] dHy = new ak[]{new ak(), new ak()};
   private int dHz;
   private static final List<dg> dHA = Lists.newArrayList(
      new dg[]{
         new dg(Items.cSS, 0, 1, 3, 10),
         new dg(Item.I(Blocks.cOx), 0, 1, 3, 10),
         new dg(Item.I(Blocks.cOJ), 0, 1, 3, 10),
         new dg(Items.cSN, 0, 1, 1, 3),
         new dg(Items.cSJ, 0, 1, 1, 5),
         new dg(Items.cSM, 0, 1, 1, 3),
         new dg(Items.cSI, 0, 1, 1, 5),
         new dg(Items.cSy, 0, 2, 3, 5),
         new dg(Items.cTj, 0, 2, 3, 3),
         new dg(Item.I(Blocks.cOK), 0, 1, 3, 10)
      }
   );
   private final List<s> dHB = Lists.newArrayList();

   public ai(MinecraftServer var1, net.minecraft.world.storage.d var2, net.minecraft.world.storage.o var3, int var4, net.minecraft.profiler.d var5) {
      super(var2, var3, ac.ig(var4), var5, false);
      this.dHl = var1;
      this.dHm = new w(this);
      this.dHn = new PlayerManager(this);
      this.dGB.p(this);
      this.dGD = this.Iz();
      this.dHv = new u(this);
      this.awj();
      this.awk();
      this.Th().ip(var1.amH());
   }

   @Override
   public World awa() {
      this.dGH = new net.minecraft.world.storage.h(this.dGE);
      String var1 = net.minecraft.village.e.a(this.dGB);
      net.minecraft.village.e var2 = (net.minecraft.village.e)this.dGH.e(net.minecraft.village.e.class, var1);
      if (var2 == null) {
         this.dGI = new net.minecraft.village.e(this);
         this.dGH.b(var1, this.dGI);
      } else {
         this.dGI = var2;
         this.dGI.o(this);
      }

      this.dGL = new net.minecraft.scoreboard.k(this.dHl);
      net.minecraft.scoreboard.j var3 = (net.minecraft.scoreboard.j)this.dGH.e(net.minecraft.scoreboard.j.class, "scoreboard");
      if (var3 == null) {
         var3 = new net.minecraft.scoreboard.j();
         this.dGH.b("scoreboard", var3);
      }

      var3.c(this.dGL);
      ((net.minecraft.scoreboard.k)this.dGL).a(var3);
      this.Th().D(this.dGF.aAz(), this.dGF.aAA());
      this.Th().aS(this.dGF.aAF());
      this.Th().aR(this.dGF.aAE());
      this.Th().ir(this.dGF.aAG());
      this.Th().iq(this.dGF.aAH());
      if (this.dGF.aAC() > 0L) {
         this.Th().a(this.dGF.aAB(), this.dGF.aAD(), this.dGF.aAC());
      } else {
         this.Th().aQ(this.dGF.aAB());
      }

      return this;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.awt().aAh() && this.agY() != f.dFk) {
         this.awt().c(f.dFk);
      }

      this.dGB.awb().sM();
      if (this.awW()) {
         if (this.SU().gy("doDaylightCycle")) {
            long var1 = this.dGF.getWorldTime() + 24000L;
            this.dGF.o(var1 - var1 % 24000L);
         }

         this.awU();
      }

      this.dGJ.fb("mobSpawner");
      if (this.SU().gy("doMobSpawning") && this.dGF.axo() != ap.dHY) {
         this.dHw.a(this, this.dGP, this.dGQ, this.dGF.aAc() % 400L == 0L);
      }

      this.dGJ.fd("chunkSource");
      this.dGD.HW();
      int var3 = this.bR(1.0F);
      if (var3 != this.awB()) {
         this.ie(var3);
      }

      this.dGF.P(this.dGF.aAc() + 1L);
      if (this.SU().gy("doDaylightCycle")) {
         this.dGF.o(this.dGF.getWorldTime() + 1L);
      }

      this.dGJ.fd("tickPending");
      this.cu(false);
      this.dGJ.fd("tickBlocks");
      this.IA();
      this.dGJ.fd("chunkMap");
      this.dHn.amX();
      this.dGJ.fd("village");
      this.dGI.tick();
      this.dHx.tick();
      this.dGJ.fd("portalForcer");
      this.dHv.H(this.getTotalWorldTime());
      this.dGJ.akh();
      this.axe();
   }

   public net.minecraft.world.biome.m b(net.minecraft.entity.aa var1, net.minecraft.util.b var2) {
      List var3 = this.awr().a(var1, var2);
      return var3 != null && !var3.isEmpty() ? de.a(this.dGA, var3) : null;
   }

   public boolean a(net.minecraft.entity.aa var1, net.minecraft.world.biome.m var2, net.minecraft.util.b var3) {
      List var4 = this.awr().a(var1, var3);
      return var4 != null && !var4.isEmpty() && var4.contains(var2);
   }

   @Override
   public void awu() {
      this.dHt = false;
      if (!this.dGo.isEmpty()) {
         int var1 = 0;
         int var2 = 0;

         for (EntityPlayer var4 : this.dGo) {
            if (var4.DL()) {
               var1++;
            } else if (var4.WS()) {
               var2++;
            }
         }

         this.dHt = var2 > 0 && var2 >= this.dGo.size() - var1;
      }
   }

   protected void awU() {
      this.dHt = false;

      for (EntityPlayer var2 : this.dGo) {
         if (var2.WS()) {
            var2.a(false, false, true);
         }
      }

      this.awV();
   }

   private void awV() {
      this.dGF.iR(0);
      this.dGF.cH(false);
      this.dGF.iQ(0);
      this.dGF.cG(false);
   }

   public boolean awW() {
      if (this.dHt && !this.dGM) {
         for (EntityPlayer var2 : this.dGo) {
            if (var2.DL() || !var2.acE()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void awc() {
      if (this.dGF.aAa() <= 0) {
         this.dGF.iN(this.awn() + 1);
      }

      int var1 = this.dGF.azZ();
      int var2 = this.dGF.aAb();
      int var3 = 0;

      while (this.aH(new net.minecraft.util.b(var1, 0, var2)).xO() == Material.bhM) {
         var1 += this.dGA.nextInt(8) - this.dGA.nextInt(8);
         var2 += this.dGA.nextInt(8) - this.dGA.nextInt(8);
         if (++var3 == 10000) {
            break;
         }
      }

      this.dGF.iM(var1);
      this.dGF.iO(var2);
   }

   @Override
   protected void IA() {
      super.IA();
      if (this.dGF.axo() == ap.dHY) {
         for (b var2 : this.dGN) {
            this.aN(var2.dFa, var2.dFb).cz(false);
         }
      } else {
         int var20 = 0;
         int var21 = 0;

         for (b var4 : this.dGN) {
            int var5 = var4.dFa * 16;
            int var6 = var4.dFb * 16;
            this.dGJ.fb("getChunk");
            net.minecraft.world.chunk.a var7 = this.aN(var4.dFa, var4.dFb);
            this.a(var5, var6, var7);
            this.dGJ.fd("tickChunk");
            var7.cz(false);
            this.dGJ.fd("thunder");
            if (this.dGA.nextInt(100000) == 0 && this.aww() && this.awv()) {
               this.dGt = this.dGt * 3 + 1013904223;
               int var8 = this.dGt >> 2;
               net.minecraft.util.b var9 = this.bh(new net.minecraft.util.b(var5 + (var8 & 15), 0, var6 + (var8 >> 8 & 15)));
               if (this.be(var9)) {
                  this.az(new net.minecraft.entity.effect.a(this, (double)var9.xf(), (double)var9.xg(), (double)var9.xj()));
               }
            }

            this.dGJ.fd("iceandsnow");
            if (this.dGA.nextInt(16) == 0) {
               this.dGt = this.dGt * 3 + 1013904223;
               int var22 = this.dGt >> 2;
               net.minecraft.util.b var24 = this.aS(new net.minecraft.util.b(var5 + (var22 & 15), 0, var6 + (var22 >> 8 & 15)));
               net.minecraft.util.b var10 = var24.arK();
               if (this.aX(var10)) {
                  this.d(var10, Blocks.cQa.yz());
               }

               if (this.aww() && this.g(var24, true)) {
                  this.d(var24, Blocks.cPZ.yz());
               }

               if (this.aww() && this.aF(var10).axJ()) {
                  this.L(var10).dg().g(this, var10);
               }
            }

            this.dGJ.fd("tickBlocks");
            int var23 = this.SU().gz("randomTickSpeed");
            if (var23 > 0) {
               for (net.minecraft.world.chunk.storage.g var12 : var7.ayi()) {
                  if (var12 != null && var12.ayI()) {
                     for (int var13 = 0; var13 < var23; var13++) {
                        this.dGt = this.dGt * 3 + 1013904223;
                        int var14 = this.dGt >> 2;
                        int var15 = var14 & 15;
                        int var16 = var14 >> 8 & 15;
                        int var17 = var14 >> 16 & 15;
                        var21++;
                        IBlockState var18 = var12.V(var15, var17, var16);
                        Block var19 = var18.dg();
                        if (var19.xV()) {
                           var20++;
                           var19.a(this, new net.minecraft.util.b(var15 + var5, var17 + var12.ayJ(), var16 + var6), var18, this.dGA);
                        }
                     }
                  }
               }
            }

            this.dGJ.akh();
         }
      }
   }

   protected net.minecraft.util.b bh(net.minecraft.util.b var1) {
      net.minecraft.util.b var2 = this.aS(var1);
      AxisAlignedBB var3 = new AxisAlignedBB(var2, new net.minecraft.util.b(var2.xf(), this.getHeight(), var2.xj())).af(3.0, 3.0, 3.0);
      List var4 = this.a(EntityLivingBase.class, var3, new aj(this));
      return !var4.isEmpty() ? ((EntityLivingBase)var4.get(this.dGA.nextInt(var4.size()))).yY() : var2;
   }

   @Override
   public boolean e(net.minecraft.util.b var1, Block var2) {
      s var3 = new s(var1, var2);
      return this.dHB.contains(var3);
   }

   @Override
   public void a(net.minecraft.util.b var1, Block var2, int var3) {
      this.a(var1, var2, var3, 0);
   }

   @Override
   public void a(net.minecraft.util.b var1, Block var2, int var3, int var4) {
      s var5 = new s(var1, var2);
      byte var6 = 0;
      if (this.dGh && var2.xO() != Material.bhM) {
         if (var2.yv()) {
            var6 = 8;
            if (this.e(var5.dFS.C(-var6, -var6, -var6), var5.dFS.C(var6, var6, var6))) {
               IBlockState var7 = this.L(var5.dFS);
               if (var7.dg().xO() != Material.bhM && var7.dg() == var5.dg()) {
                  var7.dg().b(this, var5.dFS, var7, this.dGA);
               }
            }

            return;
         }

         var3 = 1;
      }

      if (this.e(var1.C(-var6, -var6, -var6), var1.C(var6, var6, var6))) {
         if (var2.xO() != Material.bhM) {
            var5.G((long)var3 + this.dGF.aAc());
            var5.ic(var4);
         }

         if (!this.dHo.contains(var5)) {
            this.dHo.add(var5);
            this.dHp.add(var5);
         }
      }
   }

   @Override
   public void b(net.minecraft.util.b var1, Block var2, int var3, int var4) {
      s var5 = new s(var1, var2);
      var5.ic(var4);
      if (var2.xO() != Material.bhM) {
         var5.G((long)var3 + this.dGF.aAc());
      }

      if (!this.dHo.contains(var5)) {
         this.dHo.add(var5);
         this.dHp.add(var5);
      }
   }

   @Override
   public void awg() {
      if (this.dGo.isEmpty()) {
         if (this.dHu++ >= 1200) {
            return;
         }
      } else {
         this.awX();
      }

      super.awg();
   }

   public void awX() {
      this.dHu = 0;
   }

   @Override
   public boolean cu(boolean var1) {
      if (this.dGF.axo() == ap.dHY) {
         return false;
      } else {
         int var2 = this.dHp.size();
         if (var2 != this.dHo.size()) {
            return false;
         } else {
            if (var2 > 1000) {
               var2 = 1000;
            }

            this.dGJ.fb("cleaning");

            for (int var3 = 0; var3 < var2; var3++) {
               s var4 = this.dHp.first();
               if (!var1 && var4.dFT > this.dGF.aAc()) {
                  break;
               }

               this.dHp.remove(var4);
               this.dHo.remove(var4);
               this.dHB.add(var4);
            }

            this.dGJ.akh();
            this.dGJ.fb("ticking");
            Iterator var11 = this.dHB.iterator();

            while (var11.hasNext()) {
               s var12 = (s)var11.next();
               var11.remove();
               boolean var5 = false;
               if (this.e(var12.dFS.C(0, 0, 0), var12.dFS.C(0, 0, 0))) {
                  IBlockState var6 = this.L(var12.dFS);
                  if (var6.dg().xO() != Material.bhM && Block.c(var6.dg(), var12.dg())) {
                     try {
                        var6.dg().b(this, var12.dFS, var6, this.dGA);
                     } catch (Throwable var10) {
                        net.minecraft.crash.a var8 = net.minecraft.crash.a.a(var10, "Exception while ticking a block");
                        net.minecraft.crash.i var9 = var8.eb("Block being ticked");
                        net.minecraft.crash.i.a(var9, var12.dFS, var6);
                        throw new cl(var8);
                     }
                  }
               } else {
                  this.a(var12.dFS, var12.dg(), 0);
               }
            }

            this.dGJ.akh();
            this.dHB.clear();
            return !this.dHp.isEmpty();
         }
      }
   }

   @Override
   public List<s> a(net.minecraft.world.chunk.a var1, boolean var2) {
      b var3 = var1.ayo();
      int var4 = (var3.dFa << 4) - 2;
      int var5 = var4 + 16 + 2;
      int var6 = (var3.dFb << 4) - 2;
      int var7 = var6 + 16 + 2;
      return this.b(new net.minecraft.world.gen.structure.w(var4, 0, var6, var5, 256, var7), var2);
   }

   @Override
   public List<s> b(net.minecraft.world.gen.structure.w var1, boolean var2) {
      ArrayList var3 = null;

      for (int var4 = 0; var4 < 2; var4++) {
         Iterator var5;
         if (var4 == 0) {
            var5 = this.dHp.iterator();
         } else {
            var5 = this.dHB.iterator();
         }

         while (var5.hasNext()) {
            s var6 = (s)var5.next();
            net.minecraft.util.b var7 = var6.dFS;
            if (var7.xf() >= var1.dTR && var7.xf() < var1.dTU && var7.xj() >= var1.dTT && var7.xj() < var1.dTW) {
               if (var2) {
                  this.dHo.remove(var6);
                  var5.remove();
               }

               if (var3 == null) {
                  var3 = Lists.newArrayList();
               }

               var3.add(var6);
            }
         }
      }

      return var3;
   }

   @Override
   public void d(Entity var1, boolean var2) {
      if (!this.awZ() && (var1 instanceof net.minecraft.entity.passive.b || var1 instanceof net.minecraft.entity.passive.ah)) {
         var1.Uf();
      }

      if (!this.awY() && var1 instanceof net.minecraft.entity.af) {
         var1.Uf();
      }

      super.d(var1, var2);
   }

   private boolean awY() {
      return this.dHl.ami();
   }

   private boolean awZ() {
      return this.dHl.amh();
   }

   @Override
   protected net.minecraft.world.chunk.h Iz() {
      net.minecraft.world.chunk.storage.h var1 = this.dGE.b(this.dGB);
      this.dHr = new net.minecraft.world.gen.f(this, var1, this.dGB.awH());
      return this.dHr;
   }

   public List<net.minecraft.tileentity.d> h(int var1, int var2, int var3, int var4, int var5, int var6) {
      ArrayList var7 = Lists.newArrayList();

      for (int var8 = 0; var8 < this.dGk.size(); var8++) {
         net.minecraft.tileentity.d var9 = this.dGk.get(var8);
         net.minecraft.util.b var10 = var9.AN();
         if (var10.xf() >= var1 && var10.xg() >= var2 && var10.xj() >= var3 && var10.xf() < var4 && var10.xg() < var5 && var10.xj() < var6) {
            var7.add(var9);
         }
      }

      return var7;
   }

   @Override
   public boolean a(EntityPlayer var1, net.minecraft.util.b var2) {
      return !this.dHl.b(this, var2, var1) && this.Th().bm(var2);
   }

   @Override
   public void a(an var1) {
      if (!this.dGF.oT()) {
         try {
            this.b(var1);
            if (this.dGF.axo() == ap.dHY) {
               this.axa();
            }

            super.a(var1);
         } catch (Throwable var6) {
            net.minecraft.crash.a var3 = net.minecraft.crash.a.a(var6, "Exception initializing level");

            try {
               this.d(var3);
            } catch (Throwable var5) {
            }

            throw new cl(var3);
         }

         this.dGF.cJ(true);
      }
   }

   private void axa() {
      this.dGF.cL(false);
      this.dGF.cI(true);
      this.dGF.cH(false);
      this.dGF.cG(false);
      this.dGF.iS(1000000000);
      this.dGF.o(6000L);
      this.dGF.a(ao.dHQ);
      this.dGF.cM(false);
      this.dGF.c(f.dFh);
      this.dGF.cK(true);
      this.SU().Y("doDaylightCycle", "false");
   }

   private void b(an var1) {
      if (!this.dGB.awJ()) {
         this.dGF.bx(net.minecraft.util.b.dxd.hq(this.dGB.awN()));
      } else if (this.dGF.axo() == ap.dHY) {
         this.dGF.bx(net.minecraft.util.b.dxd.arJ());
      } else {
         this.dGG = true;
         net.minecraft.world.biome.aj var2 = this.dGB.awb();
         List var3 = var2.axV();
         Random var4 = new Random(this.awp());
         net.minecraft.util.b var5 = var2.a(0, 0, 256, var3, var4);
         int var6 = 0;
         int var7 = this.dGB.awN();
         int var8 = 0;
         if (var5 != null) {
            var6 = var5.xf();
            var8 = var5.xj();
         } else {
            dHk.warn("Unable to find spawn biome");
         }

         int var9 = 0;

         while (!this.dGB.aQ(var6, var8)) {
            var6 += var4.nextInt(64) - var4.nextInt(64);
            var8 += var4.nextInt(64) - var4.nextInt(64);
            if (++var9 == 1000) {
               break;
            }
         }

         this.dGF.bx(new net.minecraft.util.b(var6, var7, var8));
         this.dGG = false;
         if (var1.axl()) {
            this.axb();
         }
      }
   }

   protected void axb() {
      net.minecraft.world.gen.feature.ap var1 = new net.minecraft.world.gen.feature.ap(dHA, 10);

      for (int var2 = 0; var2 < 10; var2++) {
         int var3 = this.dGF.azZ() + this.dGA.nextInt(6) - this.dGA.nextInt(6);
         int var4 = this.dGF.aAb() + this.dGA.nextInt(6) - this.dGA.nextInt(6);
         net.minecraft.util.b var5 = this.aT(new net.minecraft.util.b(var3, 0, var4)).arJ();
         if (var1.b(this, this.dGA, var5)) {
            break;
         }
      }
   }

   public net.minecraft.util.b awM() {
      return this.dGB.awM();
   }

   public void b(boolean var1, be var2) {
      if (this.dGD.HX()) {
         if (var2 != null) {
            var2.cy("Saving level");
         }

         this.axd();
         if (var2 != null) {
            var2.cA("Saving chunks");
         }

         this.dGD.a(var1, var2);

         for (net.minecraft.world.chunk.a var4 : Lists.newArrayList(this.dHr.ayR())) {
            if (var4 != null && !this.dHn.aD(var4.dMa, var4.dMb)) {
               this.dHr.bh(var4.dMa, var4.dMb);
            }
         }
      }
   }

   public void axc() {
      if (this.dGD.HX()) {
         this.dGD.HV();
      }
   }

   protected void axd() {
      this.awo();
      this.dGF.aU(this.Th().ayc());
      this.dGF.aX(this.Th().getCenterX());
      this.dGF.aW(this.Th().getCenterZ());
      this.dGF.aY(this.Th().aye());
      this.dGF.aZ(this.Th().ayf());
      this.dGF.iT(this.Th().getWarningDistance());
      this.dGF.iU(this.Th().getWarningTime());
      this.dGF.aV(this.Th().getTargetSize());
      this.dGF.Q(this.Th().getTimeUntilTarget());
      this.dGE.a(this.dGF, this.dHl.amq().amK());
      this.dGH.aAn();
   }

   @Override
   protected void J(Entity var1) {
      super.J(var1);
      this.dGq.c(var1.getEntityId(), var1);
      this.dHq.put(var1.UX(), var1);
      Entity[] var2 = var1.UQ();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            this.dGq.c(var2[var3].getEntityId(), var2[var3]);
         }
      }
   }

   @Override
   protected void K(Entity var1) {
      super.K(var1);
      this.dGq.hI(var1.getEntityId());
      this.dHq.remove(var1.UX());
      Entity[] var2 = var1.UQ();
      if (var2 != null) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            this.dGq.hI(var2[var3].getEntityId());
         }
      }
   }

   @Override
   public boolean az(Entity var1) {
      if (super.az(var1)) {
         this.dHl.amq().a(var1.gW, var1.gX, var1.gY, 512.0, this.dGB.getDimensionId(), new aw(var1));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(Entity var1, byte var2) {
      this.axg().b(var1, new net.minecraft.network.play.server.ab(var1, var2));
   }

   @Override
   public h a(Entity var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      h var11 = new h(this, var1, var2, var4, var6, var8, var9, var10);
      var11.avP();
      var11.ct(false);
      if (!var10) {
         var11.avS();
      }

      for (EntityPlayer var13 : this.dGo) {
         if (var13.O(var2, var4, var6) < 4096.0) {
            ((net.minecraft.entity.player.e)var13).cMn.B(new ar(var2, var4, var6, var8, var11.aib(), var11.avQ().get(var13)));
         }
      }

      return var11;
   }

   @Override
   public void c(net.minecraft.util.b var1, Block var2, int var3, int var4) {
      BlockEventData var5 = new BlockEventData(var1, var2, var3, var4);

      for (BlockEventData var7 : this.dHy[this.dHz]) {
         if (var7.equals(var5)) {
            return;
         }
      }

      this.dHy[this.dHz].add(var5);
   }

   private void axe() {
      while (!this.dHy[this.dHz].isEmpty()) {
         int var1 = this.dHz;
         this.dHz ^= 1;

         for (BlockEventData var3 : this.dHy[var1]) {
            if (this.a(var3)) {
               this.dHl
                  .amq()
                  .a(
                     (double)var3.yY().xf(),
                     (double)var3.yY().xg(),
                     (double)var3.yY().xj(),
                     64.0,
                     this.dGB.getDimensionId(),
                     new net.minecraft.network.play.server.ao(var3.yY(), var3.dg(), var3.yZ(), var3.za())
                  );
            }
         }

         this.dHy[var1].clear();
      }
   }

   private boolean a(BlockEventData var1) {
      IBlockState var2 = this.L(var1.yY());
      return var2.dg() == var1.dg() && var2.dg().a(this, var1.yY(), var2, var1.yZ(), var1.za());
   }

   public void bf() {
      this.dGE.bf();
   }

   @Override
   protected void IC() {
      boolean var1 = this.aww();
      super.IC();
      if (this.dGv != this.dGw) {
         this.dHl.amq().a(new av(7, this.dGw), this.dGB.getDimensionId());
      }

      if (this.dGx != this.dGy) {
         this.dHl.amq().a(new av(8, this.dGy), this.dGB.getDimensionId());
      }

      if (var1 != this.aww()) {
         if (var1) {
            this.dHl.amq().H(new av(2, 0.0F));
         } else {
            this.dHl.amq().H(new av(1, 0.0F));
         }

         this.dHl.amq().H(new av(7, this.dGw));
         this.dHl.amq().H(new av(8, this.dGy));
      }
   }

   @Override
   protected int ID() {
      return this.dHl.amq().anl();
   }

   public MinecraftServer axf() {
      return this.dHl;
   }

   public w axg() {
      return this.dHm;
   }

   public PlayerManager axh() {
      return this.dHn;
   }

   public u axi() {
      return this.dHv;
   }

   public void a(as var1, double var2, double var4, double var6, int var8, double var9, double var11, double var13, double var15, int... var17) {
      this.a(var1, false, var2, var4, var6, var8, var9, var11, var13, var15, var17);
   }

   public void a(as var1, boolean var2, double var3, double var5, double var7, int var9, double var10, double var12, double var14, double var16, int... var18) {
      au var19 = new au(var1, var2, (float)var3, (float)var5, (float)var7, (float)var10, (float)var12, (float)var14, (float)var16, var9, var18);

      for (int var20 = 0; var20 < this.dGo.size(); var20++) {
         net.minecraft.entity.player.e var21 = (net.minecraft.entity.player.e)this.dGo.get(var20);
         net.minecraft.util.b var22 = var21.yY();
         double var23 = var22.ao(var3, var5, var7);
         if (var23 <= 256.0 || var2 && var23 <= 65536.0) {
            var21.cMn.B(var19);
         }
      }
   }

   public Entity j(UUID var1) {
      return this.dHq.get(var1);
   }

   @Override
   public ListenableFuture<Object> f(Runnable var1) {
      return this.dHl.f(var1);
   }

   @Override
   public boolean Cp() {
      return this.dHl.Cp();
   }
}
