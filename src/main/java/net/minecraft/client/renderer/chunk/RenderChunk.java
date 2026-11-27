package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.j;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderGlobal$ContainerLocalRenderInformation;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.a;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.optifine.p;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.shaders.z;

public class RenderChunk {
   private final World bWL;
   private final RenderGlobal bWM;
   public static int bWN;
   private b aes;
   public CompiledChunk bVR = CompiledChunk.bWC;
   private final ReentrantLock bWO = new ReentrantLock();
   private final ReentrantLock bWP = new ReentrantLock();
   private ChunkCompileTaskGenerator bWQ = null;
   private final Set<d> bWR = Sets.newHashSet();
   private final int bWS;
   private final FloatBuffer bWT = GLAllocation.cG(16);
   private final VertexBuffer[] bWU = new VertexBuffer[av.values().length];
   public AxisAlignedBB jK;
   private int bWV = -1;
   private boolean bTu = true;
   private final EnumMap<ao, b> bWW = null;
   private final b[] bWX = new b[ao.dzT.length];
   public static final av[] bWY = av.values();
   private final av[] bWZ = new av[1];
   private final boolean bXa = a.anP();
   private final boolean bXb = !g.eqy.aEm();
   private boolean bHK = false;
   public int bXc;
   public int bXd;
   private final RenderChunk[] bXe = new RenderChunk[6];
   private boolean bXf = false;
   private net.minecraft.world.chunk.a bXg;
   private final RenderChunk[] bXh = new RenderChunk[ao.dzT.length];
   private final RenderChunk[] bXi = new RenderChunk[ao.dzT.length];
   private boolean bXj = false;
   private final RenderGlobal$ContainerLocalRenderInformation bXk = new RenderGlobal$ContainerLocalRenderInformation(this, null, 0);
   public net.optifine.render.a bXl;

   public RenderChunk(World var1, RenderGlobal var2, b var3, int var4) {
      this.bWL = var1;
      this.bWM = var2;
      this.bWS = var4;
      if (!var3.equals(this.yY())) {
         this.S(var3);
      }

      if (OpenGlHelper.Lh()) {
         for (int var5 = 0; var5 < av.values().length; var5++) {
            this.bWU[var5] = new VertexBuffer(DefaultVertexFormats.ceT);
         }
      }
   }

   public boolean dt(int var1) {
      if (this.bWV == var1) {
         return false;
      } else {
         this.bWV = var1;
         return true;
      }
   }

   public VertexBuffer du(int var1) {
      return this.bWU[var1];
   }

   public void S(b var1) {
      this.NL();
      this.aes = var1;
      byte var2 = 8;
      this.bXc = var1.xf() >> 8 << 8;
      this.bXd = var1.xj() >> 8 << 8;
      this.jK = new AxisAlignedBB(var1, var1.C(16, 16, 16));
      this.NJ();

      for (int var3 = 0; var3 < this.bWX.length; var3++) {
         this.bWX[var3] = null;
      }

      this.bXf = false;
      this.bXj = false;

      for (int var5 = 0; var5 < this.bXh.length; var5++) {
         RenderChunk var4 = this.bXh[var5];
         if (var4 != null) {
            var4.bXj = false;
         }
      }

      this.bXg = null;
      this.bXl = null;
   }

   public void a(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = var4.Nr();
      if (var5.NE() != null && !var5.f(av.dBo)) {
         WorldRenderer var6 = var4.Ns().b(av.dBo);
         this.a(var6, this.aes);
         var6.a(var5.NE());
         this.a(av.dBo, var1, var2, var3, var6, var5);
      }
   }

   public void b(float var1, float var2, float var3, ChunkCompileTaskGenerator var4) {
      CompiledChunk var5 = new CompiledChunk();
      boolean var6 = true;
      b var7 = new b(this.aes);
      b var8 = var7.C(15, 15, 15);
      var4.Nu().lock();

      try {
         if (var4.Np() != ChunkCompileTaskGenerator$Status.bVU) {
            return;
         }

         var4.a(var5);
      } finally {
         var4.Nu().unlock();
      }

      VisGraph var9 = new VisGraph();
      HashSet var10 = Sets.newHashSet();
      if (!this.V(var7)) {
         bWN++;
         net.optifine.override.a var11 = this.T(var7);
         var11.aDZ();
         boolean[] var12 = new boolean[bWY.length];
         BlockRendererDispatcher var13 = net.minecraft.client.d.BL().Cq();
         boolean var14 = g.erz.aEm();
         boolean var15 = g.esE.aEm();

         for (Object var17 : net.optifine.d.c(var7, var8)) {
            net.optifine.d var18 = (net.optifine.d)var17;
            IBlockState var19 = var11.L(var18);
            Block var20 = var19.dg();
            if (var20.xX()) {
               var9.W(var18);
            }

            if (l.K(var19)) {
               d var21 = var11.K(new b(var18));
               TileEntitySpecialRenderer var22 = TileEntityRendererDispatcher.cet.b(var21);
               if (var21 != null && var22 != null) {
                  var5.a(var21);
                  if (var22.Pq()) {
                     var10.add(var21);
                  }
               }
            }

            av[] var41;
            if (var14) {
               var41 = bWY;
            } else {
               var41 = this.bWZ;
               var41[0] = var20.ya();
            }

            for (int var42 = 0; var42 < var41.length; var42++) {
               av var23 = var41[var42];
               if (var14) {
                  boolean var24 = g.b(var20, g.erz, var23);
                  if (!var24) {
                     continue;
                  }
               }

               if (var15) {
                  g.a(g.esE, var23);
               }

               var23 = this.a(var19, var23);
               int var44 = var23.ordinal();
               if (var20.xT() != -1) {
                  WorldRenderer var25 = var4.Ns().di(var44);
                  var25.d(var23);
                  net.optifine.render.g var26 = var25.b(var19, var18);
                  var26.a(var4.Ns());
                  if (!var5.h(var23)) {
                     var5.g(var23);
                     this.a(var25, var7);
                  }

                  var12[var44] |= var13.a(var19, var18, var11, var25);
                  if (var26.aES()) {
                     this.a(var4.Ns(), var5, var12);
                     var26.cQ(false);
                  }
               }
            }

            if (var15) {
               g.a(g.esE, null);
            }
         }

         for (av var39 : bWY) {
            if (var12[var39.ordinal()]) {
               var5.e(var39);
            }

            if (var5.h(var39)) {
               if (a.aps()) {
                  z.j(var4.Ns().b(var39));
               }

               WorldRenderer var40 = var4.Ns().b(var39);
               this.a(var39, var1, var2, var3, var40, var5);
               if (var40.bTH != null) {
                  var5.a(var39, (BitSet)var40.bTH.clone());
               }
            } else {
               var5.a(var39, null);
            }
         }

         var11.aEa();
      }

      var5.a(var9.NT());
      this.bWO.lock();

      try {
         HashSet var34 = Sets.newHashSet(var10);
         HashSet var35 = Sets.newHashSet(this.bWR);
         var34.removeAll(this.bWR);
         var35.removeAll(var10);
         this.bWR.clear();
         this.bWR.addAll(var10);
         this.bWM.a(var35, var34);
      } finally {
         this.bWO.unlock();
      }
   }

   protected void NF() {
      this.bWO.lock();

      try {
         if (this.bWQ != null && this.bWQ.Np() != ChunkCompileTaskGenerator$Status.bVW) {
            this.bWQ.Nt();
            this.bWQ = null;
         }
      } finally {
         this.bWO.unlock();
      }
   }

   public ReentrantLock NG() {
      return this.bWO;
   }

   public ChunkCompileTaskGenerator NH() {
      this.bWO.lock();

      ChunkCompileTaskGenerator var1;
      try {
         this.NF();
         this.bWQ = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator$Type.bVY);
         var1 = this.bWQ;
      } finally {
         this.bWO.unlock();
      }

      return var1;
   }

   public ChunkCompileTaskGenerator NI() {
      this.bWO.lock();

      Object var3;
      try {
         if (this.bWQ == null || this.bWQ.Np() != ChunkCompileTaskGenerator$Status.bVT) {
            if (this.bWQ != null && this.bWQ.Np() != ChunkCompileTaskGenerator$Status.bVW) {
               this.bWQ.Nt();
               this.bWQ = null;
            }

            this.bWQ = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator$Type.bVZ);
            this.bWQ.a(this.bVR);
            return this.bWQ;
         }

         Object var2 = null;
         var3 = var2;
      } finally {
         this.bWO.unlock();
      }

      return (ChunkCompileTaskGenerator)var3;
   }

   private void a(WorldRenderer var1, b var2) {
      var1.a(7, DefaultVertexFormats.ceT);
      if (a.apS()) {
         byte var3 = 8;
         int var4 = var2.xf() >> 8 << 8;
         int var5 = var2.xg() >> 8 << 8;
         int var6 = var2.xj() >> 8 << 8;
         var4 = this.bXc;
         var6 = this.bXd;
         var1.I((double)(-var4), (double)(-var5), (double)(-var6));
      } else {
         var1.I((double)(-var2.xf()), (double)(-var2.xg()), (double)(-var2.xj()));
      }
   }

   private void a(av var1, float var2, float var3, float var4, WorldRenderer var5, CompiledChunk var6) {
      if (var1 == av.dBo && !var6.f(var1)) {
         var5.l(var2, var3, var4);
         var6.b(var5.Mg());
      }

      var5.Ml();
   }

   private void NJ() {
      GlStateManager.KH();
      GlStateManager.KG();
      float var1 = 1.000001F;
      GlStateManager.j(-8.0F, -8.0F, -8.0F);
      GlStateManager.i(1.000001F, 1.000001F, 1.000001F);
      GlStateManager.j(8.0F, 8.0F, 8.0F);
      GlStateManager.a(2982, this.bWT);
      GlStateManager.KI();
   }

   public void NK() {
      GlStateManager.a(this.bWT);
   }

   public CompiledChunk Nr() {
      return this.bVR;
   }

   public void a(CompiledChunk var1) {
      this.bWP.lock();

      try {
         this.bVR = var1;
      } finally {
         this.bWP.unlock();
      }
   }

   public void NL() {
      this.NF();
      this.bVR = CompiledChunk.bWC;
   }

   public void Me() {
      this.NL();

      for (int var1 = 0; var1 < av.values().length; var1++) {
         if (this.bWU[var1] != null) {
            this.bWU[var1].Pw();
         }
      }
   }

   public b yY() {
      return this.aes;
   }

   public void aq(boolean var1) {
      this.bTu = var1;
      if (var1) {
         if (this.NN()) {
            this.bHK = true;
         }
      } else {
         this.bHK = false;
      }
   }

   public boolean NM() {
      return this.bTu;
   }

   public b m(ao var1) {
      return this.n(var1);
   }

   public b n(ao var1) {
      int var2 = var1.PK();
      b var3 = this.bWX[var2];
      if (var3 == null) {
         var3 = this.yY().d(var1, 16);
         this.bWX[var2] = var3;
      }

      return var3;
   }

   private boolean NN() {
      return this.bWL instanceof j var1 ? var1.IG() : false;
   }

   public boolean IG() {
      return this.bHK;
   }

   protected RegionRenderCache a(World var1, b var2, b var3, int var4) {
      return new RegionRenderCache(var1, var2, var3, var4);
   }

   private av a(IBlockState var1, av var2) {
      if (p.bd()) {
         av var3 = p.H(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (!this.bXb) {
         return var2;
      } else {
         if (this.bXa) {
            if (var2 == av.dBn) {
               Block var4 = var1.dg();
               if (var4 instanceof BlockRedstoneWire) {
                  return var2;
               }

               if (var4 instanceof BlockCactus) {
                  return var2;
               }

               return av.dBm;
            }
         } else if (var2 == av.dBm) {
            return av.dBn;
         }

         return var2;
      }
   }

   private void a(RegionRenderCacheBuilder var1, CompiledChunk var2, boolean[] var3) {
      this.a(av.dBn, var1, var2, var3);
      this.a(av.dBm, var1, var2, var3);
      this.a(av.dBo, var1, var2, var3);
   }

   private void a(av var1, RegionRenderCacheBuilder var2, CompiledChunk var3, boolean[] var4) {
      WorldRenderer var5 = var2.b(var1);
      if (var5.Mt()) {
         var3.g(var1);
         var4[var1.ordinal()] = true;
      }
   }

   private net.optifine.override.a T(b var1) {
      b var2 = var1.C(-1, -1, -1);
      b var3 = var1.C(16, 16, 16);
      RegionRenderCache var4 = this.a(this.bWL, var2, var3, 1);
      if (g.etH.aEm()) {
         g.g(g.etH, this.bWL, var1, var4);
      }

      return new net.optifine.override.a(var4, var2, var3, 1);
   }

   public RenderChunk a(ViewFrustum var1, ao var2) {
      if (!this.bXf) {
         for (int var3 = 0; var3 < ao.dzT.length; var3++) {
            ao var4 = ao.dzT[var3];
            b var5 = this.m(var4);
            this.bXe[var3] = var1.R(var5);
         }

         this.bXf = true;
      }

      return this.bXe[var2.ordinal()];
   }

   public net.minecraft.world.chunk.a NO() {
      return this.U(this.aes);
   }

   private net.minecraft.world.chunk.a U(b var1) {
      net.minecraft.world.chunk.a var2 = this.bXg;
      if (var2 != null && var2.isLoaded()) {
         return var2;
      } else {
         var2 = this.bWL.aK(var1);
         this.bXg = var2;
         return var2;
      }
   }

   public boolean NP() {
      return this.V(this.aes);
   }

   private boolean V(b var1) {
      int var2 = var1.xg();
      int var3 = var2 + 15;
      return this.U(var1).aY(var2, var3);
   }

   public void a(ao var1, RenderChunk var2) {
      this.bXh[var1.ordinal()] = var2;
      this.bXi[var1.ordinal()] = var2;
   }

   public RenderChunk o(ao var1) {
      if (!this.bXj) {
         this.NR();
      }

      return this.bXi[var1.ordinal()];
   }

   public RenderGlobal$ContainerLocalRenderInformation NQ() {
      return this.bXk;
   }

   private void NR() {
      int var1 = this.yY().xf();
      int var2 = this.yY().xj();
      int var3 = ao.dzI.ordinal();
      int var4 = ao.dzJ.ordinal();
      int var5 = ao.dzK.ordinal();
      int var6 = ao.dzL.ordinal();
      this.bXi[var3] = this.bXh[var3].yY().xj() == var2 - 16 ? this.bXh[var3] : null;
      this.bXi[var4] = this.bXh[var4].yY().xj() == var2 + 16 ? this.bXh[var4] : null;
      this.bXi[var5] = this.bXh[var5].yY().xf() == var1 - 16 ? this.bXh[var5] : null;
      this.bXi[var6] = this.bXh[var6].yY().xf() == var1 + 16 ? this.bXh[var6] : null;
      this.bXj = true;
   }

   public boolean a(ICamera var1, int var2) {
      return this.NS().b(var1, var2) || var1.k(this.jK);
   }

   public net.optifine.render.a NS() {
      if (this.bXl == null) {
         b var1 = this.yY();
         int var2 = var1.xf();
         int var3 = var1.xg();
         int var4 = var1.xj();
         byte var5 = 5;
         int var6 = var2 >> 5 << 5;
         int var7 = var3 >> 5 << 5;
         int var8 = var4 >> 5 << 5;
         if (var6 != var2 || var7 != var3 || var8 != var4) {
            net.optifine.render.a var9 = this.bWM.R(new b(var6, var7, var8)).NS();
            if (var9 != null && var9.dwX == (double)var6 && var9.dwY == (double)var7 && var9.dwZ == (double)var8) {
               this.bXl = var9;
            }
         }

         if (this.bXl == null) {
            byte var10 = 32;
            this.bXl = new net.optifine.render.a((double)var6, (double)var7, (double)var8, (double)(var6 + 32), (double)(var7 + 32), (double)(var8 + 32));
         }
      }

      return this.bXl;
   }

   @Override
   public String toString() {
      return "pos: " + this.yY() + ", frameIndex: " + this.bWV;
   }
}
