package net.minecraft.client.multiplayer;

import com.google.common.collect.Sets;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.audio.MovingSoundMinecart;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.particle.aj;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.as;
import net.minecraft.util.s;
import net.minecraft.world.World;
import net.minecraft.world.ac;
import net.minecraft.world.an;
import net.minecraft.world.ao;
import net.minecraft.world.storage.o;

public class j extends World {
   private final net.minecraft.client.network.h bHE;
   private a bHF;
   final Set<Entity> bHG = Sets.newHashSet();
   final Set<Entity> bHH = Sets.newHashSet();
   final net.minecraft.client.d bHI = net.minecraft.client.d.BL();
   private final Set<net.minecraft.world.b> bHJ = Sets.newHashSet();
   private boolean bHK = false;
   private int bGU;

   public j(net.minecraft.client.network.h var1, an var2, int var3, net.minecraft.world.f var4, net.minecraft.profiler.d var5) {
      super(new net.minecraft.world.storage.m(), new o(var2, "MpServer"), ac.ig(var3), var5, true);
      this.bHE = var1;
      this.awt().c(var4);
      this.dGB.p(this);
      this.bd(new net.minecraft.util.b(8, 64, 8));
      this.dGD = this.Iz();
      this.dGH = new net.minecraft.world.storage.i();
      this.awj();
      this.awk();
      net.optifine.reflect.g.a(net.optifine.reflect.g.eui, this);
      if (this.bHI.bjS != null && this.bHI.bjS.getClass() == d.class) {
         this.bHI.bjS = new net.optifine.override.b(this.bHI, var1);
         net.optifine.ac.a((net.optifine.override.b)this.bHI.bjS);
      }
   }

   @Override
   public void tick() {
      super.tick();
      this.I(this.getTotalWorldTime() + 1L);
      if (this.SU().gy("doDaylightCycle")) {
         this.o(this.getWorldTime() + 1L);
      }

      this.dGJ.fb("reEntryProcessing");

      for (int var1 = 0; var1 < 10 && !this.bHH.isEmpty(); var1++) {
         Entity var2 = this.bHH.iterator().next();
         this.bHH.remove(var2);
         if (!this.dGi.contains(var2)) {
            this.H(var2);
         }
      }

      this.dGJ.fd("chunkCache");
      this.bHF.HW();
      this.dGJ.fd("blocks");
      this.IA();
      this.dGJ.akh();
   }

   public void d(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   protected net.minecraft.world.chunk.h Iz() {
      this.bHF = new a(this);
      return this.bHF;
   }

   @Override
   protected void IA() {
      super.IA();
      this.bHJ.retainAll(this.dGN);
      if (this.bHJ.size() == this.dGN.size()) {
         this.bHJ.clear();
      }

      int var1 = 0;

      for (net.minecraft.world.b var3 : this.dGN) {
         if (!this.bHJ.contains(var3)) {
            int var4 = var3.dFa * 16;
            int var5 = var3.dFb * 16;
            this.dGJ.fb("getChunk");
            net.minecraft.world.chunk.a var6 = this.aN(var3.dFa, var3.dFb);
            this.a(var4, var5, var6);
            this.dGJ.akh();
            this.bHJ.add(var3);
            if (++var1 >= 10) {
               return;
            }
         }
      }
   }

   public void b(int var1, int var2, boolean var3) {
      if (var3) {
         this.bHF.I(var1, var2);
      } else {
         this.bHF.H(var1, var2);
      }

      if (!var3) {
         this.f(var1 * 16, 0, var2 * 16, var1 * 16 + 15, 256, var2 * 16 + 15);
      }
   }

   public int Ia() {
      return ++this.bGU;
   }

   @Override
   public boolean H(Entity var1) {
      boolean var2 = super.H(var1);
      this.bHG.add(var1);
      if (!var2) {
         this.bHH.add(var1);
      } else if (var1 instanceof net.minecraft.entity.item.k) {
         this.bHI.Cj().a(new MovingSoundMinecart((net.minecraft.entity.item.k)var1));
      }

      return var2;
   }

   @Override
   public void I(Entity var1) {
      super.I(var1);
      this.bHG.remove(var1);
   }

   @Override
   protected void J(Entity var1) {
      super.J(var1);
      this.bHH.remove(var1);
   }

   @Override
   protected void K(Entity var1) {
      super.K(var1);
      boolean var2 = false;
      if (this.bHG.contains(var1)) {
         if (var1.UE()) {
            this.bHH.add(var1);
            var2 = true;
         } else {
            this.bHG.remove(var1);
         }
      }
   }

   public void a(int var1, Entity var2) {
      Entity var3 = this.cn(var1);
      if (var3 != null) {
         this.I(var3);
      }

      this.bHG.add(var2);
      var2.eu(var1);
      if (!this.H(var2)) {
         this.bHH.add(var2);
      }

      this.dGq.c(var1, var2);
   }

   @Override
   public Entity cn(int var1) {
      return (Entity)(var1 == this.bHI.bki.getEntityId() ? this.bHI.bki : super.cn(var1));
   }

   public Entity co(int var1) {
      Entity var2 = this.dGq.hI(var1);
      if (var2 != null) {
         this.bHG.remove(var2);
         this.I(var2);
      }

      return var2;
   }

   public boolean a(net.minecraft.util.b var1, IBlockState var2) {
      int var3 = var1.xf();
      int var4 = var1.xg();
      int var5 = var1.xj();
      this.d(var3, var4, var5, var3, var4, var5);
      return super.a(var1, var2, 3);
   }

   @Override
   public void IB() {
      this.bHE.dt().i(new s("Quitting"));
   }

   @Override
   protected void IC() {
   }

   @Override
   protected int ID() {
      return this.bHI.aLB.bRR;
   }

   public void q(int var1, int var2, int var3) {
      byte var4 = 16;
      Random var5 = new Random();
      ItemStack var6 = this.bHI.bki.VW();
      boolean var7 = this.bHI.bjS.Im() == ao.dHO && var6 != null && Block.f(var6.bP()) == Blocks.cRN;
      net.minecraft.util.g var8 = new net.minecraft.util.g();

      for (int var9 = 0; var9 < 1000; var9++) {
         int var10 = var1 + this.dGA.nextInt(16) - this.dGA.nextInt(16);
         int var11 = var2 + this.dGA.nextInt(16) - this.dGA.nextInt(16);
         int var12 = var3 + this.dGA.nextInt(16) - this.dGA.nextInt(16);
         var8.E(var10, var11, var12);
         IBlockState var13 = this.L(var8);
         var13.dg().c(this, var8, var13, var5);
         if (var7 && var13.dg() == Blocks.cRN) {
            this.a(as.dAV, (double)((float)var10 + 0.5F), (double)((float)var11 + 0.5F), (double)((float)var12 + 0.5F), 0.0, 0.0, 0.0, new int[0]);
         }
      }
   }

   public void IE() {
      this.dGi.removeAll(this.dGj);

      for (int var1 = 0; var1 < this.dGj.size(); var1++) {
         Entity var2 = this.dGj.get(var1);
         int var3 = var2.cwc;
         int var4 = var2.cwe;
         if (var2.cwb && this.e(var3, var4, true)) {
            this.aN(var3, var4).I(var2);
         }
      }

      for (int var5 = 0; var5 < this.dGj.size(); var5++) {
         this.K(this.dGj.get(var5));
      }

      this.dGj.clear();

      for (Entity var7 : this.dGi) {
         if (var7.cva != null) {
            if (!var7.cva.cvw && var7.cva.cuY == var7) {
               continue;
            }

            var7.cva.cuY = null;
            var7.cva = null;
         }

         if (var7.cvw) {
            int var8 = var7.cwc;
            int var9 = var7.cwe;
            if (var7.cwb && this.e(var8, var9, true)) {
               this.aN(var8, var9).I(var7);
            }

            this.dGi.remove(var7);
            this.K(var7);
         }
      }
   }

   @Override
   public net.minecraft.crash.i d(net.minecraft.crash.a var1) {
      net.minecraft.crash.i var2 = super.d(var1);
      var2.a("Forced entities", new k(this));
      var2.a("Retry entities", new l(this));
      var2.a("Server brand", new m(this));
      var2.a("Server type", new n(this));
      return var2;
   }

   public void a(net.minecraft.util.b var1, String var2, float var3, float var4, boolean var5) {
      this.a((double)var1.xf() + 0.5, (double)var1.xg() + 0.5, (double)var1.xj() + 0.5, var2, var3, var4, var5);
   }

   @Override
   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
      double var11 = this.bHI.Co().O(var1, var3, var5);
      PositionedSoundRecord var13 = new PositionedSoundRecord(new ResourceLocation(var7), var8, var9, (float)var1, (float)var3, (float)var5);
      if (var10 && var11 > 100.0) {
         double var14 = Math.sqrt(var11) / 40.0;
         this.bHI.Cj().a(var13, (int)(var14 * 20.0));
      } else {
         this.bHI.Cj().a(var13);
      }
   }

   @Override
   public void a(double var1, double var3, double var5, double var7, double var9, double var11, net.minecraft.nbt.n var13) {
      this.bHI.bkl.a(new aj(this, var1, var3, var5, var7, var9, var11, this.bHI.bkl, var13));
   }

   public void b(net.minecraft.scoreboard.i var1) {
      this.dGL = var1;
   }

   @Override
   public void o(long var1) {
      if (var1 < 0L) {
         var1 = -var1;
         this.SU().Y("doDaylightCycle", "false");
      } else {
         this.SU().Y("doDaylightCycle", "true");
      }

      super.o(var1);
   }

   @Override
   public int b(net.minecraft.util.b var1, int var2) {
      int var3 = super.b(var1, var2);
      if (net.minecraft.src.a.apM()) {
         var3 = net.optifine.ao.b(var1, var3);
      }

      return var3;
   }

   @Override
   public boolean a(net.minecraft.util.b var1, IBlockState var2, int var3) {
      this.bHK = this.IF();
      boolean var4 = super.a(var1, var2, var3);
      this.bHK = false;
      return var4;
   }

   private boolean IF() {
      return this.bHI.bjS instanceof net.optifine.override.b var1 ? var1.aEb() : false;
   }

   public boolean IG() {
      return this.bHK;
   }
}
