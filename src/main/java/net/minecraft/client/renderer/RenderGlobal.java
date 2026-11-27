package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import hackclient.rise.Event_ev;
import hackclient.rise.aeh;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.multiplayer.j;
import net.minecraft.client.particle.ae;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VboChunkFactory;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.a;
import net.minecraft.client.shader.e;
import net.minecraft.crash.i;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ar;
import net.minecraft.item.bz;
import net.minecraft.tileentity.m;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bq;
import net.minecraft.util.bt;
import net.minecraft.util.bu;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.util.dd;
import net.minecraft.util.y;
import net.minecraft.world.World;
import net.minecraft.world.ac;
import net.minecraft.world.l;
import net.minecraft.world.o;
import net.minecraft.world.chunk.h;
import net.optifine.au;
import net.optifine.bd;
import net.optifine.bi;
import net.optifine.s;
import net.optifine.render.c;
import net.optifine.render.g;
import net.optifine.shaders.ah;
import net.optifine.shaders.aj;
import net.optifine.shaders.al;
import net.optifine.util.ag;
import net.optifine.util.f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class RenderGlobal implements aeh, IResourceManagerReloadListener, o {
   private static final Logger bRe = LogManager.getLogger();
   private static final ResourceLocation bRf = new ResourceLocation("textures/environment/moon_phases.png");
   private static final ResourceLocation bRg = new ResourceLocation("textures/environment/sun.png");
   private static final ResourceLocation bRh = new ResourceLocation("textures/environment/clouds.png");
   private static final ResourceLocation bRi = new ResourceLocation("textures/environment/end_sky.png");
   private static final ResourceLocation bRj = new ResourceLocation("textures/misc/forcefield.png");
   public final d bRk;
   private final TextureManager bRl;
   private final RenderManager bRm;
   private j bkd;
   private Set<RenderChunk> bRn = Sets.newLinkedHashSet();
   private List<RenderGlobal$ContainerLocalRenderInformation> bRo = Lists.newArrayListWithCapacity(69696);
   private final Set<net.minecraft.tileentity.d> bRp = Sets.newHashSet();
   private ViewFrustum bRq;
   private int bRr = -1;
   private int bRs = -1;
   private int bRt = -1;
   private final VertexFormat bRu;
   private VertexBuffer bRv;
   private VertexBuffer bRw;
   private VertexBuffer bRx;
   private int bRy;
   public final Map<Integer, DestroyBlockProgress> bRz = Maps.newHashMap();
   private final Map<b, ISound> bRA = Maps.newHashMap();
   private final TextureAtlasSprite[] bRB = new TextureAtlasSprite[10];
   private a bRC;
   private net.minecraft.client.shader.d bRD;
   private double bRE = Double.MIN_VALUE;
   private double bRF = Double.MIN_VALUE;
   private double bRG = Double.MIN_VALUE;
   private int bRH = Integer.MIN_VALUE;
   private int bRI = Integer.MIN_VALUE;
   private int bRJ = Integer.MIN_VALUE;
   private double bRK = Double.MIN_VALUE;
   private double bRL = Double.MIN_VALUE;
   private double bRM = Double.MIN_VALUE;
   private double bRN = Double.MIN_VALUE;
   private double bRO = Double.MIN_VALUE;
   private final ChunkRenderDispatcher bRP = new ChunkRenderDispatcher();
   private ChunkRenderContainer bRQ;
   private int bRR = -1;
   private int bRS = 2;
   private int bRT;
   private int bRU;
   private int bRV;
   private boolean bRW = false;
   private ClippingHelper bRX;
   private final Vector4f[] bRY = new Vector4f[8];
   private final dd bRZ = new dd();
   private boolean bSa = false;
   IRenderChunkFactory bSb;
   private double bSc;
   private double bSd;
   private double bSe;
   public boolean bSf = true;
   private final net.optifine.render.d bSg;
   public Entity bSh;
   public Set bSi = new LinkedHashSet();
   public Set bSj = new LinkedHashSet();
   private final Deque bSk = new ArrayDeque();
   private List bSl = new ArrayList(1024);
   private List bSm = new ArrayList(1024);
   private final List bSn = new ArrayList(1024);
   private final List bSo = new ArrayList(1024);
   private final List bSp = new ArrayList(1024);
   private final List bSq = new ArrayList(1024);
   private final List bSr = new ArrayList(1024);
   private final List bSs = new ArrayList(1024);
   private int bSt = 0;
   private int bSu = 0;
   private static final Set bSv = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(ao.dzT)));
   private int bSw;
   private h bSx = null;
   private bq bSy = null;
   private int bSz = 0;
   private final g bSA = new g(Blocks.cOs.yz(), new b(0, 0, 0));
   public boolean bSB = false;
   public boolean bSC = false;
   private boolean bSD = false;
   private static int bSE = 0;
   private rip.vantage.commons.util.time.a bSF = new rip.vantage.commons.util.time.a();

   public RenderGlobal(d var1) {
      this.bSg = new net.optifine.render.d(var1);
      this.bRk = var1;
      this.bRm = var1.Cr();
      this.bRl = var1.Cc();
      this.bRl.a(bRj);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GlStateManager.ap(0);
      this.Ln();
      this.bSa = OpenGlHelper.Lh();
      if (this.bSa) {
         this.bRQ = new VboRenderList();
         this.bSb = new VboChunkFactory();
      } else {
         this.bRQ = new RenderList();
         this.bSb = new ListChunkFactory();
      }

      this.bRu = new VertexFormat();
      this.bRu.a(new VertexFormatElement(0, VertexFormatElement$EnumType.cfH, VertexFormatElement$EnumUsage.cfS, 3));
      this.Lt();
      this.Ls();
      this.Lr();
   }

   @Override
   public void a(IResourceManager var1) {
      this.Ln();
   }

   private void Ln() {
      TextureMap var1 = this.bRk.Cg();

      for (int var2 = 0; var2 < this.bRB.length; var2++) {
         this.bRB[var2] = var1.dt("minecraft:blocks/destroy_stage_" + var2);
      }
   }

   public void Lo() {
      if (OpenGlHelper.bQG) {
         if (e.Sj() == null) {
            e.Si();
         }

         ResourceLocation var1 = new ResourceLocation("shaders/post/entity_outline.json");

         try {
            this.bRD = new net.minecraft.client.shader.d(this.bRk.Cc(), this.bRk.Cd(), this.bRk.Bi(), var1);
            this.bRD.an(this.bRk.bjX, this.bRk.bjY);
            this.bRC = this.bRD.dF("final");
         } catch (IOException var3) {
            bRe.warn("Failed to load shader: " + var1, (Throwable)var3);
            this.bRD = null;
            this.bRC = null;
         } catch (JsonSyntaxException var4) {
            bRe.warn("Failed to load shader: " + var1, (Throwable)var4);
            this.bRD = null;
            this.bRC = null;
         }
      } else {
         this.bRD = null;
         this.bRC = null;
      }
   }

   public void Lp() {
      if (this.Lq()) {
         GlStateManager.uk();
         GlStateManager.h(770, 771, 0, 1);
         this.bRC.c(this.bRk.bjX, this.bRk.bjY, false);
         GlStateManager.ul();
      }
   }

   protected boolean Lq() {
      return !net.minecraft.src.a.apq()
         && !net.minecraft.src.a.aps()
         && !net.minecraft.src.a.aoU()
         && this.bRC != null
         && this.bRD != null
         && this.bRk.bki != null
         && this.bRk.bki.DL()
         && this.bRk.aLB.cld.RQ();
   }

   private void Lr() {
      Tessellator var1 = Tessellator.LU();
      WorldRenderer var2 = var1.LV();
      if (this.bRx != null) {
         this.bRx.Pw();
      }

      if (this.bRt >= 0) {
         GLAllocation.cD(this.bRt);
         this.bRt = -1;
      }

      if (this.bSa) {
         this.bRx = new VertexBuffer(this.bRu);
         this.a(var2, -16.0F, true);
         var2.Ml();
         var2.aX();
         this.bRx.a(var2.Mm());
      } else {
         this.bRt = GLAllocation.cC(1);
         GL11.glNewList(this.bRt, 4864);
         this.a(var2, -16.0F, true);
         var1.qu();
         GL11.glEndList();
      }
   }

   private void Ls() {
      Tessellator var1 = Tessellator.LU();
      WorldRenderer var2 = var1.LV();
      if (this.bRw != null) {
         this.bRw.Pw();
      }

      if (this.bRs >= 0) {
         GLAllocation.cD(this.bRs);
         this.bRs = -1;
      }

      if (this.bSa) {
         this.bRw = new VertexBuffer(this.bRu);
         this.a(var2, 16.0F, false);
         var2.Ml();
         var2.aX();
         this.bRw.a(var2.Mm());
      } else {
         this.bRs = GLAllocation.cC(1);
         GL11.glNewList(this.bRs, 4864);
         this.a(var2, 16.0F, false);
         var1.qu();
         GL11.glEndList();
      }
   }

   private void a(WorldRenderer var1, float var2, boolean var3) {
      byte var4 = 64;
      byte var5 = 6;
      var1.a(7, DefaultVertexFormats.cfc);
      int var6 = (this.bSt / 64 + 1) * 64 + 64;

      for (int var7 = -var6; var7 <= var6; var7 += 64) {
         for (int var8 = -var6; var8 <= var6; var8 += 64) {
            float var9 = (float)var7;
            float var10 = (float)(var7 + 64);
            if (var3) {
               var10 = (float)var7;
               var9 = (float)(var7 + 64);
            }

            var1.H((double)var9, (double)var2, (double)var8).Mj();
            var1.H((double)var10, (double)var2, (double)var8).Mj();
            var1.H((double)var10, (double)var2, (double)(var8 + 64)).Mj();
            var1.H((double)var9, (double)var2, (double)(var8 + 64)).Mj();
         }
      }
   }

   private void Lt() {
      Tessellator var1 = Tessellator.LU();
      WorldRenderer var2 = var1.LV();
      if (this.bRv != null) {
         this.bRv.Pw();
      }

      if (this.bRr >= 0) {
         GLAllocation.cD(this.bRr);
         this.bRr = -1;
      }

      if (this.bSa) {
         this.bRv = new VertexBuffer(this.bRu);
         this.a(var2);
         var2.Ml();
         var2.aX();
         this.bRv.a(var2.Mm());
      } else {
         this.bRr = GLAllocation.cC(1);
         GlStateManager.KH();
         GL11.glNewList(this.bRr, 4864);
         this.a(var2);
         var1.qu();
         GL11.glEndList();
         GlStateManager.KI();
      }
   }

   private void a(WorldRenderer var1) {
      Random var2 = new Random(10842L);
      var1.a(7, DefaultVertexFormats.cfc);

      for (int var3 = 0; var3 < 1500; var3++) {
         double var4 = (double)(var2.nextFloat() * 2.0F - 1.0F);
         double var6 = (double)(var2.nextFloat() * 2.0F - 1.0F);
         double var8 = (double)(var2.nextFloat() * 2.0F - 1.0F);
         double var10 = (double)(0.15F + var2.nextFloat() * 0.1F);
         double var12 = var4 * var4 + var6 * var6 + var8 * var8;
         if (var12 < 1.0 && var12 > 0.01) {
            var12 = 1.0 / Math.sqrt(var12);
            var4 *= var12;
            var6 *= var12;
            var8 *= var12;
            double var14 = var4 * 100.0;
            double var16 = var6 * 100.0;
            double var18 = var8 * 100.0;
            double var20 = Math.atan2(var4, var8);
            double var22 = Math.sin(var20);
            double var24 = Math.cos(var20);
            double var26 = Math.atan2(Math.sqrt(var4 * var4 + var8 * var8), var6);
            double var28 = Math.sin(var26);
            double var30 = Math.cos(var26);
            double var32 = var2.nextDouble() * Math.PI * 2.0;
            double var34 = Math.sin(var32);
            double var36 = Math.cos(var32);

            for (int var38 = 0; var38 < 4; var38++) {
               double var39 = 0.0;
               double var41 = (double)((var38 & 2) - 1) * var10;
               double var43 = (double)((var38 + 1 & 2) - 1) * var10;
               double var45 = 0.0;
               double var47 = var41 * var36 - var43 * var34;
               double var49 = var43 * var36 + var41 * var34;
               double var51 = var47 * var28 + 0.0 * var30;
               double var53 = 0.0 * var28 - var47 * var30;
               double var55 = var53 * var22 - var49 * var24;
               double var57 = var49 * var22 + var53 * var24;
               var1.H(var14 + var55, var16 + var51, var18 + var57).Mj();
            }
         }
      }
   }

   public void b(j var1) {
      if (this.bkd != null) {
         this.bkd.b(this);
      }

      this.bRE = Double.MIN_VALUE;
      this.bRF = Double.MIN_VALUE;
      this.bRG = Double.MIN_VALUE;
      this.bRH = Integer.MIN_VALUE;
      this.bRI = Integer.MIN_VALUE;
      this.bRJ = Integer.MIN_VALUE;
      this.bRm.e(var1);
      this.bkd = var1;
      if (net.minecraft.src.a.apM()) {
         net.optifine.ao.clear();
      }

      c.aX();
      this.bSx = null;
      this.bSy = null;
      this.bSA.c(null, null);
      ah.u(this.bkd);
      if (var1 != null) {
         var1.a(this);
         this.Lu();
      } else {
         this.bRn.clear();
         this.LN();
         if (this.bRq != null) {
            this.bRq.Me();
         }

         this.bRq = null;
      }
   }

   public void Lu() {
      if (this.bkd != null) {
         this.bSf = true;
         Blocks.cOL.Q(net.minecraft.src.a.aof());
         Blocks.cOM.Q(net.minecraft.src.a.aof());
         BlockModelRenderer.JB();
         if (net.minecraft.src.a.apM()) {
            net.optifine.ao.clear();
         }

         bi.jR();
         this.bRR = this.bRk.aLB.bRR;
         this.bSt = this.bRR * 16;
         this.bSu = this.bSt * this.bSt;
         boolean var1 = this.bSa;
         this.bSa = OpenGlHelper.Lh();
         if (var1 && !this.bSa) {
            this.bRQ = new RenderList();
            this.bSb = new ListChunkFactory();
         } else if (!var1 && this.bSa) {
            this.bRQ = new VboRenderList();
            this.bSb = new VboChunkFactory();
         }

         this.Lt();
         this.Ls();
         this.Lr();
         if (this.bRq != null) {
            this.bRq.Me();
         }

         this.Lv();
         synchronized (this.bRp) {
            this.bRp.clear();
         }

         this.bRq = new ViewFrustum(this.bkd, this.bRk.aLB.bRR, this, this.bSb);
         if (this.bkd != null) {
            Entity var5 = this.bRk.Co();
            if (var5 != null) {
               this.bRq.r(var5.gW, var5.gY);
            }
         }

         this.bRS = 2;
      }

      if (this.bRk.bki == null) {
         this.bSD = true;
      }
   }

   protected void Lv() {
      this.bRn.clear();
      this.bRP.Lv();
   }

   public void ab(int var1, int var2) {
      if (OpenGlHelper.bQG && this.bRD != null) {
         this.bRD.an(var1, var2);
      }
   }

   public void a(Entity var1, ICamera var2, float var3) {
      int var4 = 0;
      if (net.optifine.reflect.g.etG.aEm()) {
         var4 = net.optifine.reflect.g.c(net.optifine.reflect.g.etG);
      }

      if (this.bRS > 0) {
         if (var4 > 0) {
            return;
         }

         this.bRS--;
      } else {
         double var5 = var1.aTq + (var1.gW - var1.aTq) * (double)var3;
         double var7 = var1.aTr + (var1.gX - var1.aTr) * (double)var3;
         double var9 = var1.aTs + (var1.gY - var1.aTs) * (double)var3;
         this.bkd.dGJ.fb("prepare");
         TileEntityRendererDispatcher.cet.a(this.bkd, this.bRk.Cc(), this.bRk.fontRendererObj, this.bRk.Co(), var3);
         this.bRm.a(this.bkd, this.bRk.fontRendererObj, this.bRk.Co(), this.bRk.bkk, this.bRk.aLB, var3);
         bSE++;
         if (var4 == 0) {
            this.bRT = 0;
            this.bRU = 0;
            this.bRV = 0;
            this.bSw = 0;
         }

         Entity var11 = this.bRk.Co();
         double var12 = var11.cvC + (var11.gW - var11.cvC) * (double)var3;
         double var14 = var11.cvD + (var11.gX - var11.cvD) * (double)var3;
         double var16 = var11.cvE + (var11.gY - var11.cvE) * (double)var3;
         TileEntityRendererDispatcher.ceu = var12;
         TileEntityRendererDispatcher.cev = var14;
         TileEntityRendererDispatcher.cew = var16;
         this.bRm.K(var12, var14, var16);
         this.bRk.bkr.JW();
         this.bkd.dGJ.fd("global");
         ConcurrentLinkedQueue var18 = this.bkd.awm();
         if (var4 == 0) {
            this.bRT = var18.size();
         }

         if (net.minecraft.src.a.anV() && this.bRk.bkr.bNr) {
            GlStateManager.Ks();
         }

         boolean var19 = net.optifine.reflect.g.erQ.aEm();
         boolean var20 = net.optifine.reflect.g.esW.aEm();

         for (int var21 = 0; var21 < this.bkd.dGp.size(); var21++) {
            Entity var22 = this.bkd.dGp.get(var21);
            if (!var19 || net.optifine.reflect.g.b(var22, net.optifine.reflect.g.erQ, var4)) {
               this.bRU++;
               if (var22.Q(var5, var7, var9)) {
                  this.bRm.e(var22, var3);
               }
            }
         }

         if (this.Lq()) {
            GlStateManager.cJ(519);
            GlStateManager.Ks();
            this.bRC.Sb();
            this.bRC.aA(false);
            this.bkd.dGJ.fd("entityOutlines");
            RenderHelper.LR();
            this.bRm.av(true);

            for (Entity var39 : var18) {
               boolean var23 = this.bRk.Co() instanceof EntityLivingBase && ((EntityLivingBase)this.bRk.Co()).WS();
               AxisAlignedBB var24 = var39.Ve();
               if (var24 != null) {
                  double var25 = 0.1 + (double)var39.UJ();
                  var24 = var24.af(var25, var25, var25);
               }

               boolean var49 = var39.Q(var5, var7, var9)
                  && (var39.cwf || var24 != null && var2.k(var24) || var39.cuY == this.bRk.bki)
                  && var39 instanceof EntityPlayer;
               if ((var39 != this.bRk.Co() || this.bRk.aLB.cln != 0 || var23) && var49) {
                  this.bRm.e(var39, var3);
               }
            }

            this.bRm.av(false);
            RenderHelper.LS();
            GlStateManager.ao(false);
            this.bRD.aO(var3);
            GlStateManager.Kl();
            GlStateManager.ao(true);
            this.bRk.Bi().aA(false);
            GlStateManager.Kr();
            GlStateManager.uk();
            GlStateManager.Kn();
            GlStateManager.cJ(515);
            GlStateManager.Kq();
            GlStateManager.uf();
         }

         this.bkd.dGJ.fd("entities");
         boolean var38 = net.minecraft.src.a.aps();
         if (var38) {
            ah.aGL();
         }

         RenderItemFrame.Pp();
         boolean var40 = this.bRk.aLB.bab;
         this.bRk.aLB.bab = net.minecraft.src.a.aoi();

         label320:
         for (Object var45 : this.bSl) {
            try {
               RenderGlobal$ContainerLocalRenderInformation var50 = (RenderGlobal$ContainerLocalRenderInformation)var45;
               net.minecraft.world.chunk.a var26 = var50.bSK.NO();
               y var27 = var26.ayw()[var50.bSK.yY().xg() / 16];
               if (!var27.isEmpty()) {
                  Iterator var28 = var27.iterator();

                  while (true) {
                     Entity var29;
                     boolean var30;
                     while (true) {
                        while (true) {
                           if (!var28.hasNext()) {
                              continue label320;
                           }

                           try {
                              var29 = (Entity)var28.next();
                              break;
                           } catch (Exception var34) {
                           }
                        }

                        if (!var19 || net.optifine.reflect.g.b(var29, net.optifine.reflect.g.erQ, var4)) {
                           try {
                              var30 = this.bRm.a(var29, var2, var5, var7, var9) || var29.cuY == this.bRk.bki;
                              if (!var30) {
                                 break;
                              }

                              boolean var31 = this.bRk.Co() instanceof EntityLivingBase && ((EntityLivingBase)this.bRk.Co()).WS();
                              if ((var29 != this.bRk.Co() || this.bRk.aLB.cln != 0 || var31)
                                 && (var29.gX < 0.0 || var29.gX >= 256.0 || this.bkd.aJ(new b(var29)))) {
                                 this.bRU++;
                                 this.bSh = var29;
                                 if (var38) {
                                    ah.aL(var29);
                                 }

                                 this.bRm.e(var29, var3);
                                 this.bSh = null;
                                 break;
                              }
                           } catch (Exception var35) {
                           }
                        }
                     }

                     if (!var30
                        && var29 instanceof net.minecraft.entity.projectile.j
                        && (!var19 || net.optifine.reflect.g.b(var29, net.optifine.reflect.g.erQ, var4))) {
                        this.bSh = var29;
                        if (var38) {
                           ah.aL(var29);
                        }

                        this.bRk.Cr().f(var29, var3);
                        this.bSh = null;
                     }
                  }
               }
            } catch (Exception var36) {
               var36.printStackTrace();
            }
         }

         this.bRk.aLB.bab = var40;
         if (var38) {
            ah.aGO();
            ah.aGT();
         }

         this.bkd.dGJ.fd("blockentities");
         RenderHelper.LS();
         if (net.optifine.reflect.g.esV.aEm()) {
            TileEntityRendererDispatcher.cet.Pr();
         }

         TileEntitySignRenderer.Ps();

         for (Object var46 : this.bSm) {
            RenderGlobal$ContainerLocalRenderInformation var51 = (RenderGlobal$ContainerLocalRenderInformation)var46;
            List var54 = var51.bSK.Nr().ND();
            if (!var54.isEmpty()) {
               for (net.minecraft.tileentity.d var59 : var54) {
                  if (var20) {
                     if (!net.optifine.reflect.g.b(var59, net.optifine.reflect.g.esW, var4)) {
                        continue;
                     }

                     AxisAlignedBB var61 = (AxisAlignedBB)net.optifine.reflect.g.g(var59, net.optifine.reflect.g.esU);
                     if (var61 != null && !var2.k(var61)) {
                        continue;
                     }
                  }

                  if (var38) {
                     ah.i(var59);
                  }

                  TileEntityRendererDispatcher.cet.a(var59, var3, -1);
                  this.bSw++;
               }
            }
         }

         synchronized (this.bRp) {
            for (net.minecraft.tileentity.d var52 : this.bRp) {
               if (!var20 || net.optifine.reflect.g.b(var52, net.optifine.reflect.g.esW, var4)) {
                  if (var38) {
                     ah.i(var52);
                  }

                  TileEntityRendererDispatcher.cet.a(var52, var3, -1);
               }
            }
         }

         if (net.optifine.reflect.g.esV.aEm()) {
            TileEntityRendererDispatcher.cet.dN(var4);
         }

         this.bSB = true;
         this.LA();

         for (DestroyBlockProgress var48 : this.bRz.values()) {
            b var53 = var48.yY();
            net.minecraft.tileentity.d var55 = this.bkd.K(var53);
            if (var55 instanceof m var57) {
               if (var57.dvQ != null) {
                  var53 = var53.x(ao.dzK);
                  var55 = this.bkd.K(var53);
               } else if (var57.dvO != null) {
                  var53 = var53.x(ao.dzI);
                  var55 = this.bkd.K(var53);
               }
            }

            Block var58 = this.bkd.L(var53).dg();
            boolean var60;
            if (var20) {
               var60 = false;
               if (var55 != null
                  && net.optifine.reflect.g.b(var55, net.optifine.reflect.g.esW, var4)
                  && net.optifine.reflect.g.b(var55, net.optifine.reflect.g.esT)) {
                  AxisAlignedBB var62 = (AxisAlignedBB)net.optifine.reflect.g.g(var55, net.optifine.reflect.g.esU);
                  if (var62 != null) {
                     var60 = var2.k(var62);
                  }
               }
            } else {
               var60 = var55 != null
                  && (var58 instanceof BlockChest || var58 instanceof BlockEnderChest || var58 instanceof BlockSign || var58 instanceof BlockSkull);
            }

            if (var60) {
               if (var38) {
                  ah.i(var55);
               }

               TileEntityRendererDispatcher.cet.a(var55, var3, var48.JM());
            }
         }

         this.LB();
         this.bSB = false;
         if (var38) {
            ah.aGU();
         }

         bSE--;
         this.bRk.bkr.JV();
         this.bRk.bkU.akh();
      }
   }

   public String Lw() {
      int var1 = this.bRq.bTl.length;
      int var2 = 0;

      for (RenderGlobal$ContainerLocalRenderInformation var4 : this.bRo) {
         CompiledChunk var5 = var4.bSK.bVR;
         if (var5 != CompiledChunk.bWC && !var5.isEmpty()) {
            var2++;
         }
      }

      return String.format("C: %d/%d %sD: %d, %s", var2, var1, this.bRk.blp ? "(s) " : "", this.bRR, this.bRP.Ny());
   }

   public String Lx() {
      return "E: " + this.bRU + "/" + this.bRT + ", B: " + this.bRV + ", I: " + (this.bRT - this.bRV - this.bRU) + ", " + net.minecraft.src.a.any();
   }

   public void a(Entity var1, double var2, ICamera var4, int var5, boolean var6) {
      ICamera var7 = var4;
      if (this.bRk.aLB.bRR != this.bRR) {
         this.Lu();
      }

      this.bkd.dGJ.fb("camera");
      double var8 = var1.gW - this.bRE;
      double var10 = var1.gX - this.bRF;
      double var12 = var1.gY - this.bRG;
      if (this.bRH != var1.cwc || this.bRI != var1.cwd || this.bRJ != var1.cwe || var8 * var8 + var10 * var10 + var12 * var12 > 16.0) {
         this.bRE = var1.gW;
         this.bRF = var1.gX;
         this.bRG = var1.gY;
         this.bRH = var1.cwc;
         this.bRI = var1.cwd;
         this.bRJ = var1.cwe;
         this.bRq.r(var1.gW, var1.gY);
      }

      if (net.minecraft.src.a.apM()) {
         net.optifine.ao.a(this);
      }

      this.bkd.dGJ.fd("renderlistcamera");
      double var14 = var1.cvC + (var1.gW - var1.cvC) * var2;
      double var16 = var1.cvD + (var1.gX - var1.cvD) * var2;
      double var18 = var1.cvE + (var1.gY - var1.cvE) * var2;
      this.bRQ.C(var14, var16, var18);
      this.bkd.dGJ.fd("cull");
      au.egf.kw_if();
      this.bRk.bkU.fd("culling");
      b var20 = new b(var14, var16 + (double)var1.getEyeHeight(), var18);
      RenderChunk var21 = this.bRq.R(var20);
      new b(bt.aI(var14 / 16.0) * 16, bt.aI(var16 / 16.0) * 16, bt.aI(var18 / 16.0) * 16);
      this.bSf = this.bSf
         || !this.bRn.isEmpty()
         || var1.gW != this.bRK
         || var1.gX != this.bRL
         || var1.gY != this.bRM
         || (double)var1.po != this.bRN
         || (double)var1.pn != this.bRO;
      this.bRK = var1.gW;
      this.bRL = var1.gX;
      this.bRM = var1.gY;
      this.bRN = (double)var1.po;
      this.bRO = (double)var1.pn;
      boolean var22 = this.bRX != null;
      this.bRk.bkU.fd("update");
      this.bSF.aX();
      int var23 = this.LK();
      if (var23 != this.bSz) {
         this.bSz = var23;
         this.bSf = true;
      }

      int var24 = 256;
      if (!c.le()) {
         this.bSf = true;
      }

      if (!var22 && this.bSf && net.minecraft.src.a.BR()) {
         var24 = c.a(this.bkd, var1, this.bRR);
      }

      RenderChunk var25 = this.bRq.R(new b(var1.gW, var1.gX, var1.gY));
      if (ah.eBu) {
         this.bRo = this.bSq;
         this.bSl = this.bSr;
         this.bSm = this.bSs;
         if (!var22 && this.bSf) {
            this.LN();
            if (var25 != null && var25.yY().xg() > var24) {
               this.bSl.add(var25.NQ());
            }

            Iterator var26 = al.a(this.bkd, var2, var1, this.bRR, this.bRq);

            while (var26.hasNext()) {
               RenderChunk var27 = (RenderChunk)var26.next();
               if (var27 != null && var27.yY().xg() <= var24) {
                  RenderGlobal$ContainerLocalRenderInformation var28 = var27.NQ();
                  if (!var27.bVR.isEmpty() || var27.NM()) {
                     this.bRo.add(var28);
                  }

                  if (f.d(var27.NO())) {
                     this.bSl.add(var28);
                  }

                  if (var27.Nr().ND().size() > 0) {
                     this.bSm.add(var28);
                  }
               }
            }
         }
      } else {
         this.bRo = this.bSn;
         this.bSl = this.bSo;
         this.bSm = this.bSp;
      }

      if (!var22 && this.bSf && !ah.eBu) {
         this.bSf = false;
         this.LN();
         this.bSk.clear();
         Deque var42 = this.bSk;
         boolean var44 = this.bRk.blp;
         if (var21 != null && var21.yY().xg() <= var24) {
            boolean var47 = false;
            RenderGlobal$ContainerLocalRenderInformation var50 = new RenderGlobal$ContainerLocalRenderInformation(var21, null, 0);
            Set var53 = bSv;
            if (var53.size() == 1) {
               Vector3f var56 = this.b(var1, var2);
               ao var59 = ao.H(var56.x, var56.y, var56.z).ato();
               var53.remove(var59);
            }

            if (var53.isEmpty()) {
               var47 = true;
            }

            if (var47 && !var6) {
               this.bRo.add(var50);
            } else {
               if (var6 && this.bkd.L(var20).dg().xX()) {
                  var44 = false;
               }

               var21.dt(var5);
               var42.add(var50);
            }
         } else {
            int var46 = var20.xg() > 0 ? Math.min(var24, 248) : 8;
            if (var25 != null) {
               this.bSl.add(var25.NQ());
            }

            for (int var29 = -this.bRR; var29 <= this.bRR; var29++) {
               for (int var30 = -this.bRR; var30 <= this.bRR; var30++) {
                  RenderChunk var31 = this.bRq.R(new b((var29 << 4) + 8, var46, (var30 << 4) + 8));
                  if (var31 != null && var31.a(var7, var5)) {
                     var31.dt(var5);
                     RenderGlobal$ContainerLocalRenderInformation var32 = var31.NQ();
                     var32.a(null, 0);
                     var42.add(var32);
                  }
               }
            }
         }

         this.bRk.bkU.fb("iteration");
         boolean var48 = net.minecraft.src.a.anW();

         while (!var42.isEmpty()) {
            RenderGlobal$ContainerLocalRenderInformation var51 = (RenderGlobal$ContainerLocalRenderInformation)var42.poll();
            RenderChunk var54 = var51.bSK;
            ao var57 = var51.bar;
            CompiledChunk var60 = var54.bVR;
            if (!var60.isEmpty() || var54.NM()) {
               this.bRo.add(var51);
            }

            if (f.d(var54.NO())) {
               this.bSl.add(var51);
            }

            if (var60.ND().size() > 0) {
               this.bSm.add(var51);
            }

            boolean var33 = var44;
            int var34 = var24;

            for (ao var38 : var44 ? c.jB(var51.bSL) : ao.dzT) {
               if (!var33 || var57 == null || var60.b(var57.ato(), var38)) {
                  RenderChunk var39 = this.a(var20, var54, var38, var48, var34);
                  if (var39 != null && var39.dt(var5) && var39.a(var7, var5)) {
                     int var40 = var51.bSL | 1 << var38.ordinal();
                     RenderGlobal$ContainerLocalRenderInformation var41 = var39.NQ();
                     var41.a(var38, var40);
                     var42.add(var41);
                  }
               }
            }
         }

         this.bRk.bkU.akh();
      }

      this.bRk.bkU.fd("captureFrustum");
      if (this.bRW) {
         this.F(var14, var16, var18);
         this.bRW = false;
      }

      au.egf.wJ();
      if (ah.eBu) {
         ah.aHm();
      } else {
         this.bRk.bkU.fd("rebuildNear");
         this.bRP.NB();
         Set var43 = this.bRn;
         this.bRn = Sets.newLinkedHashSet();
         au.ege.kw_if();

         for (RenderGlobal$ContainerLocalRenderInformation var49 : this.bRo) {
            RenderChunk var52 = var49.bSK;
            if (var52.NM() || var43.contains(var52)) {
               this.bSf = true;
               b var55 = var52.yY();
               boolean var58 = var20.ao((double)(var55.xf() + 8), (double)(var55.xg() + 8), (double)(var55.xj() + 8)) < 768.0;
               if (!var58) {
                  this.bRn.add(var52);
               } else if (!var52.IG()) {
                  this.bSj.add(var52);
               } else {
                  this.bRk.bkU.fb("build near");
                  this.bRP.d(var52);
                  var52.aq(false);
                  this.bRk.bkU.akh();
               }
            }
         }

         au.ege.wJ();
         this.bRn.addAll(var43);
         this.bRk.bkU.akh();
      }
   }

   private boolean a(b var1, RenderChunk var2) {
      b var3 = var2.yY();
      return bt.hN(var1.xf() - var3.xf()) <= 16 && bt.hN(var1.xg() - var3.xg()) <= 16 && bt.hN(var1.xj() - var3.xj()) <= 16;
   }

   private Set<ao> O(b var1) {
      VisGraph var2 = new VisGraph();
      b var3 = new b(var1.xf() >> 4 << 4, var1.xg() >> 4 << 4, var1.xj() >> 4 << 4);
      net.minecraft.world.chunk.a var4 = this.bkd.aK(var3);

      for (net.minecraft.util.g var6 : b.c(var3, var3.C(15, 15, 15))) {
         if (var4.bp(var6).xX()) {
            var2.W(var6);
         }
      }

      return var2.Y(var1);
   }

   private RenderChunk a(b var1, RenderChunk var2, ao var3, boolean var4, int var5) {
      RenderChunk var6 = var2.o(var3);
      if (var6 == null) {
         return null;
      } else if (var6.yY().xg() > var5) {
         return null;
      } else {
         if (var4) {
            b var7 = var6.yY();
            int var8 = var1.xf() - var7.xf();
            int var9 = var1.xj() - var7.xj();
            int var10 = var8 * var8 + var9 * var9;
            if (var10 > this.bSu) {
               return null;
            }
         }

         return var6;
      }
   }

   private void F(double var1, double var3, double var5) {
      this.bRX = new ClippingHelperImpl();
      ((ClippingHelperImpl)this.bRX).init();
      bu var7 = new bu(this.bRX.bXx);
      var7.transpose();
      bu var8 = new bu(this.bRX.bXw);
      var8.transpose();
      bu var9 = new bu();
      bu.mul(var8, var7, var9);
      var9.invert();
      this.bRZ.dEe = var1;
      this.bRZ.dEf = var3;
      this.bRZ.dEg = var5;
      this.bRY[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
      this.bRY[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
      this.bRY[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
      this.bRY[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
      this.bRY[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
      this.bRY[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
      this.bRY[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.bRY[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int var10 = 0; var10 < 8; var10++) {
         bu.transform(var9, this.bRY[var10], this.bRY[var10]);
         this.bRY[var10].x = this.bRY[var10].x / this.bRY[var10].w;
         this.bRY[var10].y = this.bRY[var10].y / this.bRY[var10].w;
         this.bRY[var10].z = this.bRY[var10].z / this.bRY[var10].w;
         this.bRY[var10].w = 1.0F;
      }
   }

   protected Vector3f b(Entity var1, double var2) {
      float var4 = (float)((double)var1.cvj + (double)(var1.po - var1.cvj) * var2);
      float var5 = (float)((double)var1.cvh + (double)(var1.pn - var1.cvh) * var2);
      if (d.BL().aLB.cln == 2) {
         var4 += 180.0F;
      }

      float var6 = bt.bB(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = bt.bx(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -bt.bB(-var4 * (float) (Math.PI / 180.0));
      float var9 = bt.bx(-var4 * (float) (Math.PI / 180.0));
      return new Vector3f(var7 * var8, var9, var6 * var8);
   }

   public int a(av var1, double var2, int var4, Entity var5) {
      RenderHelper.LR();
      if (var1 == av.dBo && !ah.eBu) {
         double var6 = var5.gW - this.bSc;
         double var8 = var5.gX - this.bSd;
         double var10 = var5.gY - this.bSe;
         if (var6 * var6 + var8 * var8 + var10 * var10 > 1.0) {
            this.bSc = var5.gW;
            this.bSd = var5.gX;
            this.bSe = var5.gY;
            int var12 = 0;
            this.bSi.clear();

            for (RenderGlobal$ContainerLocalRenderInformation var14 : this.bRo) {
               if (var14.bSK.bVR.h(var1) && var12++ < 15) {
                  this.bSi.add(var14.bSK);
               }
            }
         }
      }

      int var16 = 0;
      boolean var7 = var1 == av.dBo;
      int var17 = var7 ? this.bRo.size() - 1 : 0;
      int var9 = var7 ? -1 : this.bRo.size();
      int var18 = var7 ? -1 : 1;

      for (int var11 = var17; var11 != var9; var11 += var18) {
         RenderChunk var20 = this.bRo.get(var11).bSK;
         if (!var20.Nr().f(var1)) {
            var16++;
            this.bRQ.a(var20, var1);
         }
      }

      if (var16 != 0) {
         if (net.minecraft.src.a.anV() && this.bRk.bkr.bNr) {
            GlStateManager.Ks();
         }

         boolean var19 = false;

         try {
            Class var21 = Class.forName("hackclient.rise.XRayModule");
            if ((Boolean)var21.getMethod("mW").invoke(null)) {
               float var22 = (Float)var21.getMethod("getWorldOpacity").invoke(null);
               if (var22 < 1.0F) {
                  GlStateManager.uk();
                  GlStateManager.h(1, 771, 1, 771);
                  GlStateManager.e(var22, var22, var22, 1.0F);
                  var19 = true;
               }
            }
         } catch (Exception var15) {
         }

         this.c(var1);
         if (var19) {
            GlStateManager.KJ();
            GlStateManager.ul();
         }
      }

      return var16;
   }

   private void c(av var1) {
      this.bRk.bkr.JW();
      if (OpenGlHelper.Lh()) {
         GL11.glEnableClientState(32884);
         OpenGlHelper.df(OpenGlHelper.bQg);
         GL11.glEnableClientState(32888);
         OpenGlHelper.df(OpenGlHelper.bQh);
         GL11.glEnableClientState(32888);
         OpenGlHelper.df(OpenGlHelper.bQg);
         GL11.glEnableClientState(32886);
      }

      if (net.minecraft.src.a.aps()) {
         aj.m(var1);
      }

      this.bRQ.a(var1);
      if (net.minecraft.src.a.aps()) {
         aj.n(var1);
      }

      if (OpenGlHelper.Lh()) {
         for (VertexFormatElement var3 : DefaultVertexFormats.ceT.Nb()) {
            VertexFormatElement$EnumUsage var4 = var3.PI();
            int var5 = var3.PK();
            switch (var4) {
               case cfS:
                  GL11.glDisableClientState(32884);
                  break;
               case cfV:
                  OpenGlHelper.df(OpenGlHelper.bQg + var5);
                  GL11.glDisableClientState(32888);
                  OpenGlHelper.df(OpenGlHelper.bQg);
                  break;
               case cfU:
                  GL11.glDisableClientState(32886);
                  GlStateManager.KJ();
            }
         }
      }

      this.bRk.bkr.JV();
   }

   private void a(Iterator<DestroyBlockProgress> var1) {
      while (var1.hasNext()) {
         DestroyBlockProgress var2 = (DestroyBlockProgress)var1.next();
         int var3 = var2.JN();
         if (this.bRy - var3 > 400) {
            var1.remove();
         }
      }
   }

   public void Ly() {
      if (net.minecraft.src.a.aps() && Keyboard.isKeyDown(61) && Keyboard.isKeyDown(19)) {
         ah.aGj();
         ah.aFL();
      }

      this.bRy++;
      if (this.bRy % 20 == 0) {
         this.a(this.bRz.values().iterator());
      }
   }

   private void Lz() {
      if (net.minecraft.src.a.aoH()) {
         GlStateManager.Ks();
         GlStateManager.Kk();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         RenderHelper.LR();
         GlStateManager.ao(false);
         this.bRl.a(bRi);
         Tessellator var1 = Tessellator.LU();
         WorldRenderer var2 = var1.LV();

         for (int var3 = 0; var3 < 6; var3++) {
            GlStateManager.KH();
            if (var3 == 1) {
               GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 2) {
               GlStateManager.d(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 3) {
               GlStateManager.d(180.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 4) {
               GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
            }

            if (var3 == 5) {
               GlStateManager.d(-90.0F, 0.0F, 0.0F, 1.0F);
            }

            var2.a(7, DefaultVertexFormats.cfg);
            int var4 = 40;
            int var5 = 40;
            int var6 = 40;
            if (net.minecraft.src.a.api()) {
               Vec3 var7 = new Vec3((double)var4 / 255.0, (double)var5 / 255.0, (double)var6 / 255.0);
               var7 = s.b(var7, this.bkd, this.bRk.Co(), 0.0F);
               var4 = (int)(var7.dDW * 255.0);
               var5 = (int)(var7.dDX * 255.0);
               var6 = (int)(var7.dDY * 255.0);
            }

            var2.H(-100.0, -100.0, -100.0).s(0.0, 0.0).s(var4, var5, var6, 255).Mj();
            var2.H(-100.0, -100.0, 100.0).s(0.0, 16.0).s(var4, var5, var6, 255).Mj();
            var2.H(100.0, -100.0, 100.0).s(16.0, 16.0).s(var4, var5, var6, 255).Mj();
            var2.H(100.0, -100.0, -100.0).s(16.0, 0.0).s(var4, var5, var6, 255).Mj();
            var1.qu();
            GlStateManager.KI();
         }

         GlStateManager.ao(true);
         GlStateManager.Kz();
         GlStateManager.uf();
         GlStateManager.ul();
      }
   }

   public void d(float var1, int var2) {
      if (net.optifine.reflect.g.etf.aEm()) {
         ac var3 = this.bRk.bkd.dGB;
         Object var4 = net.optifine.reflect.g.g(var3, net.optifine.reflect.g.etf);
         if (var4 != null) {
            net.optifine.reflect.g.a(var4, net.optifine.reflect.g.etq, var1, this.bkd, this.bRk);
            return;
         }
      }

      if (this.bRk.bkd.dGB.getDimensionId() == 1) {
         this.Lz();
      } else if (this.bRk.bkd.dGB.awI()) {
         GlStateManager.KA();
         boolean var20 = net.minecraft.src.a.aps();
         if (var20) {
            ah.KA();
         }

         Vec3 var21 = this.bkd.i(this.bRk.Co(), var1);
         var21 = s.a(var21, this.bRk.bkd, this.bRk.Co().gW, this.bRk.Co().gX + 1.0, this.bRk.Co().gY);
         if (var20) {
            ah.C(var21);
         }

         float var5 = (float)var21.dDW;
         float var6 = (float)var21.dDX;
         float var7 = (float)var21.dDY;
         if (var2 != 2) {
            float var8 = (var5 * 30.0F + var6 * 59.0F + var7 * 11.0F) / 100.0F;
            float var9 = (var5 * 30.0F + var6 * 70.0F) / 100.0F;
            float var10 = (var5 * 30.0F + var7 * 70.0F) / 100.0F;
            var5 = var8;
            var6 = var9;
            var7 = var10;
         }

         GlStateManager.k(var5, var6, var7);
         Tessellator var23 = Tessellator.LU();
         WorldRenderer var24 = var23.LV();
         GlStateManager.ao(false);
         GlStateManager.Kr();
         if (var20) {
            ah.Kr();
         }

         GlStateManager.k(var5, var6, var7);
         if (var20) {
            ah.aGF();
         }

         if (net.minecraft.src.a.aoH()) {
            if (this.bSa) {
               this.bRw.Pu();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.bRw.dO(7);
               this.bRw.Pv();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.cU(this.bRs);
            }
         }

         GlStateManager.Ks();
         if (var20) {
            ah.Ks();
         }

         GlStateManager.Kk();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         RenderHelper.LR();
         float[] var25 = this.bkd.dGB.A(this.bkd.bT(var1), var1);
         if (var25 != null && net.minecraft.src.a.aoI()) {
            GlStateManager.KA();
            if (var20) {
               ah.KA();
            }

            GlStateManager.cP(7425);
            GlStateManager.KH();
            GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(bt.bx(this.bkd.bU(var1)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
            float var11 = var25[0];
            float var12 = var25[1];
            float var13 = var25[2];
            if (var2 != 2) {
               float var14 = (var11 * 30.0F + var12 * 59.0F + var13 * 11.0F) / 100.0F;
               float var15 = (var11 * 30.0F + var12 * 70.0F) / 100.0F;
               float var16 = (var11 * 30.0F + var13 * 70.0F) / 100.0F;
               var11 = var14;
               var12 = var15;
               var13 = var16;
            }

            var24.a(6, DefaultVertexFormats.cfd);
            var24.H(0.0, 100.0, 0.0).g(var11, var12, var13, var25[3]).Mj();

            for (int var31 = 0; var31 <= 16; var31++) {
               float var34 = (float)var31 * (float) Math.PI * 2.0F / 16.0F;
               float var36 = bt.bx(var34);
               float var17 = bt.bB(var34);
               var24.H((double)(var36 * 120.0F), (double)(var17 * 120.0F), (double)(-var17 * 40.0F * var25[3])).g(var25[0], var25[1], var25[2], 0.0F).Mj();
            }

            var23.qu();
            GlStateManager.KI();
            GlStateManager.cP(7424);
         }

         GlStateManager.Kz();
         if (var20) {
            ah.Kz();
         }

         GlStateManager.h(770, 1, 1, 0);
         GlStateManager.KH();
         float var26 = 1.0F - this.bkd.ca(var1);
         GlStateManager.e(1.0F, 1.0F, 1.0F, var26);
         GlStateManager.d(-90.0F, 0.0F, 1.0F, 0.0F);
         net.optifine.al.a(this.bkd, this.bRl, var1);
         if (var20) {
            ah.aGs();
         }

         GlStateManager.d(this.bkd.bT(var1) * 360.0F, 1.0F, 0.0F, 0.0F);
         if (var20) {
            ah.aGt();
         }

         float var27 = 30.0F;
         if (net.minecraft.src.a.aoJ()) {
            this.bRl.a(bRg);
            var24.a(7, DefaultVertexFormats.cfe);
            var24.H((double)(-var27), 100.0, (double)(-var27)).s(0.0, 0.0).Mj();
            var24.H((double)var27, 100.0, (double)(-var27)).s(1.0, 0.0).Mj();
            var24.H((double)var27, 100.0, (double)var27).s(1.0, 1.0).Mj();
            var24.H((double)(-var27), 100.0, (double)var27).s(0.0, 1.0).Mj();
            var23.qu();
         }

         var27 = 20.0F;
         if (net.minecraft.src.a.aoK()) {
            this.bRl.a(bRf);
            int var29 = this.bkd.awe();
            int var32 = var29 % 4;
            int var35 = var29 / 4 % 2;
            float var37 = (float)var32 / 4.0F;
            float var39 = (float)var35 / 2.0F;
            float var18 = (float)(var32 + 1) / 4.0F;
            float var19 = (float)(var35 + 1) / 2.0F;
            var24.a(7, DefaultVertexFormats.cfe);
            var24.H((double)(-var27), -100.0, (double)var27).s((double)var18, (double)var19).Mj();
            var24.H((double)var27, -100.0, (double)var27).s((double)var37, (double)var19).Mj();
            var24.H((double)var27, -100.0, (double)(-var27)).s((double)var37, (double)var39).Mj();
            var24.H((double)(-var27), -100.0, (double)(-var27)).s((double)var18, (double)var39).Mj();
            var23.qu();
         }

         GlStateManager.KA();
         if (var20) {
            ah.KA();
         }

         float var30 = this.bkd.bX(var1) * var26;
         if (var30 > 0.0F && net.minecraft.src.a.aoM() && !net.optifine.al.r(this.bkd)) {
            GlStateManager.e(var30, var30, var30, var30);
            if (this.bSa) {
               this.bRv.Pu();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.bRv.dO(7);
               this.bRv.Pv();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.cU(this.bRr);
            }
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.ul();
         GlStateManager.uf();
         GlStateManager.Kr();
         if (var20) {
            ah.Kr();
         }

         GlStateManager.KI();
         GlStateManager.KA();
         if (var20) {
            ah.KA();
         }

         GlStateManager.k(0.0F, 0.0F, 0.0F);
         double var33 = this.bRk.bki.aQ(var1).dDX - this.bkd.awz();
         if (var33 < 0.0) {
            GlStateManager.KH();
            GlStateManager.j(0.0F, 12.0F, 0.0F);
            if (this.bSa) {
               this.bRx.Pu();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.bRx.dO(7);
               this.bRx.Pv();
               GL11.glDisableClientState(32884);
            } else {
               GlStateManager.cU(this.bRt);
            }

            GlStateManager.KI();
            float var38 = -((float)(var33 + 65.0));
            var24.a(7, DefaultVertexFormats.cfd);
            var24.H(-1.0, (double)var38, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, (double)var38, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, (double)var38, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, (double)var38, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, (double)var38, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, (double)var38, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, (double)var38, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, (double)var38, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var24.H(-1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, 1.0).s(0, 0, 0, 255).Mj();
            var24.H(1.0, -1.0, -1.0).s(0, 0, 0, 255).Mj();
            var23.qu();
         }

         if (this.bkd.dGB.awL()) {
            GlStateManager.k(var5 * 0.2F + 0.04F, var6 * 0.2F + 0.04F, var7 * 0.6F + 0.1F);
         } else {
            GlStateManager.k(var5, var6, var7);
         }

         if (this.bRk.aLB.bRR <= 4) {
            GlStateManager.k(this.bRk.bkr.bNa, this.bRk.bkr.bNb, this.bRk.bkr.bNc);
         }

         GlStateManager.KH();
         GlStateManager.j(0.0F, -((float)(var33 - 16.0)), 0.0F);
         if (net.minecraft.src.a.aoH()) {
            if (this.bSa) {
               this.bRx.Pu();
               GlStateManager.cT(32884);
               GlStateManager.j(3, 5126, 12, 0);
               this.bRx.dO(7);
               this.bRx.Pv();
               GlStateManager.cS(32884);
            } else {
               GlStateManager.cU(this.bRt);
            }
         }

         GlStateManager.KI();
         GlStateManager.Kz();
         if (var20) {
            ah.Kz();
         }

         GlStateManager.ao(true);
      }
   }

   public void e(float var1, int var2) {
      if (!net.minecraft.src.a.aod()) {
         if (net.optifine.reflect.g.ete.aEm()) {
            ac var3 = this.bRk.bkd.dGB;
            Object var4 = net.optifine.reflect.g.g(var3, net.optifine.reflect.g.ete);
            if (var4 != null) {
               net.optifine.reflect.g.a(var4, net.optifine.reflect.g.etq, var1, this.bkd, this.bRk);
               return;
            }
         }

         if (this.bRk.bkd.dGB.awI()) {
            if (net.minecraft.src.a.aps()) {
               ah.aGJ();
            }

            if (net.minecraft.src.a.aoc()) {
               this.f(var1, var2);
            } else {
               GlStateManager.Ku();
               float var26 = (float)(this.bRk.Co().cvD + (this.bRk.Co().gX - this.bRk.Co().cvD) * (double)var1);
               byte var27 = 32;
               byte var5 = 8;
               Tessellator var6 = Tessellator.LU();
               WorldRenderer var7 = var6.LV();
               this.bRl.a(bRh);
               GlStateManager.uk();
               GlStateManager.h(770, 771, 1, 0);
               Vec3 var8 = this.bkd.bV(var1);
               float var9 = (float)var8.dDW;
               float var10 = (float)var8.dDX;
               float var11 = (float)var8.dDY;
               this.bSg.a(false, this.bRy, var1, var8);
               if (this.bSg.aEw()) {
                  this.bSg.aEx();
                  if (var2 != 2) {
                     float var12 = (var9 * 30.0F + var10 * 59.0F + var11 * 11.0F) / 100.0F;
                     float var13 = (var9 * 30.0F + var10 * 70.0F) / 100.0F;
                     float var14 = (var9 * 30.0F + var11 * 70.0F) / 100.0F;
                     var9 = var12;
                     var10 = var13;
                     var11 = var14;
                  }

                  float var28 = 4.8828125E-4F;
                  double var29 = (double)((float)this.bRy + var1);
                  double var15 = this.bRk.Co().aTq + (this.bRk.Co().gW - this.bRk.Co().aTq) * (double)var1 + var29 * 0.03F;
                  double var17 = this.bRk.Co().aTs + (this.bRk.Co().gY - this.bRk.Co().aTs) * (double)var1;
                  int var19 = bt.aI(var15 / 2048.0);
                  int var20 = bt.aI(var17 / 2048.0);
                  var15 -= (double)(var19 * 2048);
                  var17 -= (double)(var20 * 2048);
                  float var21 = this.bkd.dGB.awK() - var26 + 0.33F;
                  var21 += this.bRk.aLB.clN * 128.0F;
                  float var22 = (float)(var15 * 4.8828125E-4);
                  float var23 = (float)(var17 * 4.8828125E-4);
                  var7.a(7, DefaultVertexFormats.cfg);

                  for (short var24 = -256; var24 < 256; var24 += 32) {
                     for (short var25 = -256; var25 < 256; var25 += 32) {
                        var7.H((double)(var24 + 0), (double)var21, (double)(var25 + 32))
                           .s((double)((float)(var24 + 0) * 4.8828125E-4F + var22), (double)((float)(var25 + 32) * 4.8828125E-4F + var23))
                           .g(var9, var10, var11, 0.8F)
                           .Mj();
                        var7.H((double)(var24 + 32), (double)var21, (double)(var25 + 32))
                           .s((double)((float)(var24 + 32) * 4.8828125E-4F + var22), (double)((float)(var25 + 32) * 4.8828125E-4F + var23))
                           .g(var9, var10, var11, 0.8F)
                           .Mj();
                        var7.H((double)(var24 + 32), (double)var21, (double)(var25 + 0))
                           .s((double)((float)(var24 + 32) * 4.8828125E-4F + var22), (double)((float)(var25 + 0) * 4.8828125E-4F + var23))
                           .g(var9, var10, var11, 0.8F)
                           .Mj();
                        var7.H((double)(var24 + 0), (double)var21, (double)(var25 + 0))
                           .s((double)((float)(var24 + 0) * 4.8828125E-4F + var22), (double)((float)(var25 + 0) * 4.8828125E-4F + var23))
                           .g(var9, var10, var11, 0.8F)
                           .Mj();
                     }
                  }

                  var6.qu();
                  this.bSg.aEy();
               }

               this.bSg.aEz();
               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.ul();
               GlStateManager.Kt();
            }

            if (net.minecraft.src.a.aps()) {
               ah.aGK();
            }
         }
      }
   }

   public boolean a(double var1, double var3, double var5, float var7) {
      return false;
   }

   private void f(float var1, int var2) {
      GlStateManager.Ku();
      float var3 = (float)(this.bRk.Co().cvD + (this.bRk.Co().gX - this.bRk.Co().cvD) * (double)var1);
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      float var6 = 12.0F;
      float var7 = 4.0F;
      double var8 = (double)((float)this.bRy + var1);
      double var10 = (this.bRk.Co().aTq + (this.bRk.Co().gW - this.bRk.Co().aTq) * (double)var1 + var8 * 0.03F) / 12.0;
      double var12 = (this.bRk.Co().aTs + (this.bRk.Co().gY - this.bRk.Co().aTs) * (double)var1) / 12.0 + 0.33F;
      float var14 = this.bkd.dGB.awK() - var3 + 0.33F;
      var14 += this.bRk.aLB.clN * 128.0F;
      int var15 = bt.aI(var10 / 2048.0);
      int var16 = bt.aI(var12 / 2048.0);
      var10 -= (double)(var15 * 2048);
      var12 -= (double)(var16 * 2048);
      this.bRl.a(bRh);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      Vec3 var17 = this.bkd.bV(var1);
      float var18 = (float)var17.dDW;
      float var19 = (float)var17.dDX;
      float var20 = (float)var17.dDY;
      this.bSg.a(true, this.bRy, var1, var17);
      if (var2 != 2) {
         float var21 = (var18 * 30.0F + var19 * 59.0F + var20 * 11.0F) / 100.0F;
         float var22 = (var18 * 30.0F + var19 * 70.0F) / 100.0F;
         float var23 = (var18 * 30.0F + var20 * 70.0F) / 100.0F;
         var18 = var21;
         var19 = var22;
         var20 = var23;
      }

      float var48 = var18 * 0.9F;
      float var49 = var19 * 0.9F;
      float var50 = var20 * 0.9F;
      float var24 = var18 * 0.7F;
      float var25 = var19 * 0.7F;
      float var26 = var20 * 0.7F;
      float var27 = var18 * 0.8F;
      float var28 = var19 * 0.8F;
      float var29 = var20 * 0.8F;
      float var30 = 0.00390625F;
      float var31 = (float)bt.aI(var10) * 0.00390625F;
      float var32 = (float)bt.aI(var12) * 0.00390625F;
      float var33 = (float)(var10 - (double)bt.aI(var10));
      float var34 = (float)(var12 - (double)bt.aI(var12));
      byte var35 = 8;
      byte var36 = 4;
      float var37 = 9.765625E-4F;
      GlStateManager.i(12.0F, 1.0F, 12.0F);

      for (int var38 = 0; var38 < 2; var38++) {
         if (var38 == 0) {
            GlStateManager.a(false, false, false, false);
         } else {
            switch (var2) {
               case 0:
                  GlStateManager.a(false, true, true, true);
                  break;
               case 1:
                  GlStateManager.a(true, false, false, true);
                  break;
               case 2:
                  GlStateManager.a(true, true, true, true);
            }
         }

         this.bSg.aEz();
      }

      if (this.bSg.aEw()) {
         this.bSg.aEx();

         for (int var51 = -3; var51 <= 4; var51++) {
            for (int var39 = -3; var39 <= 4; var39++) {
               var5.a(7, DefaultVertexFormats.cfj);
               float var40 = (float)(var51 * 8);
               float var41 = (float)(var39 * 8);
               float var42 = var40 - var33;
               float var43 = var41 - var34;
               if (var14 > -5.0F) {
                  var5.H((double)(var42 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + 8.0F))
                     .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                     .g(var24, var25, var26, 0.8F)
                     .n(0.0F, -1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 8.0F), (double)(var14 + 0.0F), (double)(var43 + 8.0F))
                     .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                     .g(var24, var25, var26, 0.8F)
                     .n(0.0F, -1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 8.0F), (double)(var14 + 0.0F), (double)(var43 + 0.0F))
                     .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                     .g(var24, var25, var26, 0.8F)
                     .n(0.0F, -1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + 0.0F))
                     .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                     .g(var24, var25, var26, 0.8F)
                     .n(0.0F, -1.0F, 0.0F)
                     .Mj();
               }

               if (var14 <= 5.0F) {
                  var5.H((double)(var42 + 0.0F), (double)(var14 + 4.0F - 9.765625E-4F), (double)(var43 + 8.0F))
                     .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                     .g(var18, var19, var20, 0.8F)
                     .n(0.0F, 1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 8.0F), (double)(var14 + 4.0F - 9.765625E-4F), (double)(var43 + 8.0F))
                     .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                     .g(var18, var19, var20, 0.8F)
                     .n(0.0F, 1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 8.0F), (double)(var14 + 4.0F - 9.765625E-4F), (double)(var43 + 0.0F))
                     .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                     .g(var18, var19, var20, 0.8F)
                     .n(0.0F, 1.0F, 0.0F)
                     .Mj();
                  var5.H((double)(var42 + 0.0F), (double)(var14 + 4.0F - 9.765625E-4F), (double)(var43 + 0.0F))
                     .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                     .g(var18, var19, var20, 0.8F)
                     .n(0.0F, 1.0F, 0.0F)
                     .Mj();
               }

               if (var51 > -1) {
                  for (int var44 = 0; var44 < 8; var44++) {
                     var5.H((double)(var42 + (float)var44 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + 8.0F))
                        .s((double)((var40 + (float)var44 + 0.5F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(-1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var44 + 0.0F), (double)(var14 + 4.0F), (double)(var43 + 8.0F))
                        .s((double)((var40 + (float)var44 + 0.5F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(-1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var44 + 0.0F), (double)(var14 + 4.0F), (double)(var43 + 0.0F))
                        .s((double)((var40 + (float)var44 + 0.5F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(-1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var44 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + 0.0F))
                        .s((double)((var40 + (float)var44 + 0.5F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(-1.0F, 0.0F, 0.0F)
                        .Mj();
                  }
               }

               if (var51 <= 1) {
                  for (int var52 = 0; var52 < 8; var52++) {
                     var5.H((double)(var42 + (float)var52 + 1.0F - 9.765625E-4F), (double)(var14 + 0.0F), (double)(var43 + 8.0F))
                        .s((double)((var40 + (float)var52 + 0.5F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var52 + 1.0F - 9.765625E-4F), (double)(var14 + 4.0F), (double)(var43 + 8.0F))
                        .s((double)((var40 + (float)var52 + 0.5F) * 0.00390625F + var31), (double)((var41 + 8.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var52 + 1.0F - 9.765625E-4F), (double)(var14 + 4.0F), (double)(var43 + 0.0F))
                        .s((double)((var40 + (float)var52 + 0.5F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(1.0F, 0.0F, 0.0F)
                        .Mj();
                     var5.H((double)(var42 + (float)var52 + 1.0F - 9.765625E-4F), (double)(var14 + 0.0F), (double)(var43 + 0.0F))
                        .s((double)((var40 + (float)var52 + 0.5F) * 0.00390625F + var31), (double)((var41 + 0.0F) * 0.00390625F + var32))
                        .g(var48, var49, var50, 0.8F)
                        .n(1.0F, 0.0F, 0.0F)
                        .Mj();
                  }
               }

               if (var39 > -1) {
                  for (int var53 = 0; var53 < 8; var53++) {
                     var5.H((double)(var42 + 0.0F), (double)(var14 + 4.0F), (double)(var43 + (float)var53 + 0.0F))
                        .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + (float)var53 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, -1.0F)
                        .Mj();
                     var5.H((double)(var42 + 8.0F), (double)(var14 + 4.0F), (double)(var43 + (float)var53 + 0.0F))
                        .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + (float)var53 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, -1.0F)
                        .Mj();
                     var5.H((double)(var42 + 8.0F), (double)(var14 + 0.0F), (double)(var43 + (float)var53 + 0.0F))
                        .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + (float)var53 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, -1.0F)
                        .Mj();
                     var5.H((double)(var42 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + (float)var53 + 0.0F))
                        .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + (float)var53 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, -1.0F)
                        .Mj();
                  }
               }

               if (var39 <= 1) {
                  for (int var54 = 0; var54 < 8; var54++) {
                     var5.H((double)(var42 + 0.0F), (double)(var14 + 4.0F), (double)(var43 + (float)var54 + 1.0F - 9.765625E-4F))
                        .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + (float)var54 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, 1.0F)
                        .Mj();
                     var5.H((double)(var42 + 8.0F), (double)(var14 + 4.0F), (double)(var43 + (float)var54 + 1.0F - 9.765625E-4F))
                        .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + (float)var54 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, 1.0F)
                        .Mj();
                     var5.H((double)(var42 + 8.0F), (double)(var14 + 0.0F), (double)(var43 + (float)var54 + 1.0F - 9.765625E-4F))
                        .s((double)((var40 + 8.0F) * 0.00390625F + var31), (double)((var41 + (float)var54 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, 1.0F)
                        .Mj();
                     var5.H((double)(var42 + 0.0F), (double)(var14 + 0.0F), (double)(var43 + (float)var54 + 1.0F - 9.765625E-4F))
                        .s((double)((var40 + 0.0F) * 0.00390625F + var31), (double)((var41 + (float)var54 + 0.5F) * 0.00390625F + var32))
                        .g(var27, var28, var29, 0.8F)
                        .n(0.0F, 0.0F, 1.0F)
                        .Mj();
                  }
               }

               var4.qu();
            }
         }

         this.bSg.aEy();
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.ul();
      GlStateManager.Kt();
   }

   public void s(long var1) {
      var1 = (long)((double)var1 + 1.0E8);
      this.bSf = this.bSf | this.bRP.t(var1);
      if (this.bSj.size() > 0) {
         Iterator var3 = this.bSj.iterator();

         while (var3.hasNext()) {
            RenderChunk var4 = (RenderChunk)var3.next();
            if (!this.bRP.c(var4)) {
               break;
            }

            var4.aq(false);
            var3.remove();
            this.bRn.remove(var4);
            this.bSi.remove(var4);
         }
      }

      if (this.bSi.size() > 0) {
         Iterator var13 = this.bSi.iterator();
         if (var13.hasNext()) {
            RenderChunk var15 = (RenderChunk)var13.next();
            if (this.bRP.e(var15)) {
               var13.remove();
            }
         }
      }

      double var14 = 0.0;
      int var5 = net.minecraft.src.a.anY();
      if (!this.bRn.isEmpty()) {
         Iterator var6 = this.bRn.iterator();

         while (var6.hasNext()) {
            RenderChunk var7 = (RenderChunk)var6.next();
            boolean var8 = var7.NP();
            boolean var9;
            if (var8) {
               var9 = this.bRP.d(var7);
            } else {
               var9 = this.bRP.c(var7);
            }

            if (!var9) {
               break;
            }

            var7.aq(false);
            var6.remove();
            if (!var8) {
               double var10 = 2.0 * ag.g(var7);
               var14 += var10;
               if (var14 > (double)var5) {
                  break;
               }
            }
         }
      }
   }

   public void d(Entity var1, float var2) {
      Tessellator var3 = Tessellator.LU();
      WorldRenderer var4 = var3.LV();
      net.minecraft.world.border.c var5 = this.bkd.Th();
      double var6 = (double)(this.bRk.aLB.bRR * 16);
      if (var1.gW >= var5.aya() - var6 || var1.gW <= var5.axY() + var6 || var1.gY >= var5.ayb() - var6 || var1.gY <= var5.axZ() + var6) {
         double var8 = 1.0 - var5.aE(var1) / var6;
         var8 = Math.pow(var8, 4.0);
         double var10 = var1.cvC + (var1.gW - var1.cvC) * (double)var2;
         double var12 = var1.cvD + (var1.gX - var1.cvD) * (double)var2;
         double var14 = var1.cvE + (var1.gY - var1.cvE) * (double)var2;
         GlStateManager.uk();
         GlStateManager.h(770, 1, 1, 0);
         this.bRl.a(bRj);
         GlStateManager.ao(false);
         GlStateManager.KH();
         int var16 = var5.axX().axq();
         float var17 = (float)(var16 >> 16 & 0xFF) / 255.0F;
         float var18 = (float)(var16 >> 8 & 0xFF) / 255.0F;
         float var19 = (float)(var16 & 0xFF) / 255.0F;
         GlStateManager.e(var17, var18, var19, (float)var8);
         GlStateManager.l(-3.0F, -3.0F);
         GlStateManager.Kv();
         GlStateManager.e(516, 0.1F);
         GlStateManager.uf();
         GlStateManager.Ku();
         float var20 = (float)(d.BV() % 3000L) / 3000.0F;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 128.0F;
         var4.a(7, DefaultVertexFormats.cfe);
         var4.I(-var10, -var12, -var14);
         double var24 = Math.max((double)bt.aI(var14 - var6), var5.axZ());
         double var26 = Math.min((double)bt.aL(var14 + var6), var5.ayb());
         if (var10 > var5.aya() - var6) {
            float var28 = 0.0F;

            for (double var29 = var24; var29 < var26; var28 += 0.5F) {
               double var31 = Math.min(1.0, var26 - var29);
               float var33 = (float)var31 * 0.5F;
               var4.H(var5.aya(), 256.0, var29).s((double)(var20 + var28), (double)(var20 + 0.0F)).Mj();
               var4.H(var5.aya(), 256.0, var29 + var31).s((double)(var20 + var33 + var28), (double)(var20 + 0.0F)).Mj();
               var4.H(var5.aya(), 0.0, var29 + var31).s((double)(var20 + var33 + var28), (double)(var20 + 128.0F)).Mj();
               var4.H(var5.aya(), 0.0, var29).s((double)(var20 + var28), (double)(var20 + 128.0F)).Mj();
               var29++;
            }
         }

         if (var10 < var5.axY() + var6) {
            float var37 = 0.0F;

            for (double var40 = var24; var40 < var26; var37 += 0.5F) {
               double var43 = Math.min(1.0, var26 - var40);
               float var46 = (float)var43 * 0.5F;
               var4.H(var5.axY(), 256.0, var40).s((double)(var20 + var37), (double)(var20 + 0.0F)).Mj();
               var4.H(var5.axY(), 256.0, var40 + var43).s((double)(var20 + var46 + var37), (double)(var20 + 0.0F)).Mj();
               var4.H(var5.axY(), 0.0, var40 + var43).s((double)(var20 + var46 + var37), (double)(var20 + 128.0F)).Mj();
               var4.H(var5.axY(), 0.0, var40).s((double)(var20 + var37), (double)(var20 + 128.0F)).Mj();
               var40++;
            }
         }

         var24 = Math.max((double)bt.aI(var10 - var6), var5.axY());
         var26 = Math.min((double)bt.aL(var10 + var6), var5.aya());
         if (var14 > var5.ayb() - var6) {
            float var38 = 0.0F;

            for (double var41 = var24; var41 < var26; var38 += 0.5F) {
               double var44 = Math.min(1.0, var26 - var41);
               float var47 = (float)var44 * 0.5F;
               var4.H(var41, 256.0, var5.ayb()).s((double)(var20 + var38), (double)(var20 + 0.0F)).Mj();
               var4.H(var41 + var44, 256.0, var5.ayb()).s((double)(var20 + var47 + var38), (double)(var20 + 0.0F)).Mj();
               var4.H(var41 + var44, 0.0, var5.ayb()).s((double)(var20 + var47 + var38), (double)(var20 + 128.0F)).Mj();
               var4.H(var41, 0.0, var5.ayb()).s((double)(var20 + var38), (double)(var20 + 128.0F)).Mj();
               var41++;
            }
         }

         if (var14 < var5.axZ() + var6) {
            float var39 = 0.0F;

            for (double var42 = var24; var42 < var26; var39 += 0.5F) {
               double var45 = Math.min(1.0, var26 - var42);
               float var48 = (float)var45 * 0.5F;
               var4.H(var42, 256.0, var5.axZ()).s((double)(var20 + var39), (double)(var20 + 0.0F)).Mj();
               var4.H(var42 + var45, 256.0, var5.axZ()).s((double)(var20 + var48 + var39), (double)(var20 + 0.0F)).Mj();
               var4.H(var42 + var45, 0.0, var5.axZ()).s((double)(var20 + var48 + var39), (double)(var20 + 128.0F)).Mj();
               var4.H(var42, 0.0, var5.axZ()).s((double)(var20 + var39), (double)(var20 + 128.0F)).Mj();
               var42++;
            }
         }

         var3.qu();
         var4.I(0.0, 0.0, 0.0);
         GlStateManager.Kt();
         GlStateManager.Kk();
         GlStateManager.l(0.0F, 0.0F);
         GlStateManager.Kw();
         GlStateManager.uf();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.ul();
         GlStateManager.KI();
         GlStateManager.ao(true);
      }
   }

   private void LA() {
      GlStateManager.h(774, 768, 1, 0);
      GlStateManager.uk();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 0.5F);
      GlStateManager.l(-1.0F, -10.0F);
      GlStateManager.Kv();
      GlStateManager.e(516, 0.1F);
      GlStateManager.uf();
      GlStateManager.KH();
      if (net.minecraft.src.a.aps()) {
         aj.aHM();
      }
   }

   private void LB() {
      GlStateManager.Kk();
      GlStateManager.l(0.0F, 0.0F);
      GlStateManager.Kw();
      GlStateManager.uf();
      GlStateManager.ao(true);
      GlStateManager.KI();
      if (net.minecraft.src.a.aps()) {
         aj.aHN();
      }
   }

   public void a(Tessellator var1, WorldRenderer var2, Entity var3, float var4) {
      double var5 = var3.cvC + (var3.gW - var3.cvC) * (double)var4;
      double var7 = var3.cvD + (var3.gX - var3.cvD) * (double)var4;
      double var9 = var3.cvE + (var3.gY - var3.cvE) * (double)var4;
      if (!this.bRz.isEmpty()) {
         this.bRl.a(TextureMap.cdc);
         this.LA();
         var2.a(7, DefaultVertexFormats.ceT);
         var2.I(-var5, -var7, -var9);
         var2.Mi();
         Iterator var11 = this.bRz.values().iterator();

         while (var11.hasNext()) {
            DestroyBlockProgress var12 = (DestroyBlockProgress)var11.next();
            b var13 = var12.yY();
            double var14 = (double)var13.xf() - var5;
            double var16 = (double)var13.xg() - var7;
            double var18 = (double)var13.xj() - var9;
            Block var20 = this.bkd.L(var13).dg();
            boolean var21;
            if (net.optifine.reflect.g.esT.aEm()) {
               boolean var22 = var20 instanceof BlockChest || var20 instanceof BlockEnderChest || var20 instanceof BlockSign || var20 instanceof BlockSkull;
               if (!var22) {
                  net.minecraft.tileentity.d var23 = this.bkd.K(var13);
                  if (var23 != null) {
                     var22 = net.optifine.reflect.g.b(var23, net.optifine.reflect.g.esT);
                  }
               }

               var21 = !var22;
            } else {
               var21 = !(var20 instanceof BlockChest) && !(var20 instanceof BlockEnderChest) && !(var20 instanceof BlockSign) && !(var20 instanceof BlockSkull);
            }

            if (var21) {
               if (var14 * var14 + var16 * var16 + var18 * var18 > 1024.0) {
                  var11.remove();
               } else {
                  IBlockState var26 = this.bkd.L(var13);
                  if (var26.dg().xO() != Material.bhM) {
                     int var27 = var12.JM();
                     TextureAtlasSprite var24 = this.bRB[var27];
                     BlockRendererDispatcher var25 = this.bRk.Cq();
                     var25.a(var26, var13, var24, this.bkd);
                  }
               }
            }
         }

         var1.qu();
         var2.I(0.0, 0.0, 0.0);
         this.LB();
      }
   }

   public void a(EntityPlayer var1, ce var2, int var3, float var4) {
      if (var3 == 0 && var2.dCK == cf.dCO) {
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.e(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         GlStateManager.KA();
         if (net.minecraft.src.a.aps()) {
            ah.KA();
         }

         GlStateManager.ao(false);
         float var5 = 0.002F;
         b var6 = var2.dh();
         Block var7 = this.bkd.L(var6).dg();
         if (var7.xO() != Material.bhM && this.bkd.Th().bm(var6)) {
            var7.c((l)this.bkd, var6);
            double var8 = var1.cvC + (var1.gW - var1.cvC) * (double)var4;
            double var10 = var1.cvD + (var1.gX - var1.cvD) * (double)var4;
            double var12 = var1.cvE + (var1.gY - var1.cvE) * (double)var4;
            AxisAlignedBB var14 = var7.c((World)this.bkd, var6);
            Block$EnumOffsetType var15 = var7.yA();
            if (var15 != Block$EnumOffsetType.aWh) {
               var14 = net.optifine.model.b.a(var14, var15, var6);
            }

            j(var14.af(0.002F, 0.002F, 0.002F).ag(-var8, -var10, -var12));
         }

         GlStateManager.ao(true);
         GlStateManager.Kz();
         if (net.minecraft.src.a.aps()) {
            ah.Kz();
         }

         GlStateManager.ul();
      }
   }

   public static void j(AxisAlignedBB var0) {
      Tessellator var1 = Tessellator.LU();
      WorldRenderer var2 = var1.LV();
      var2.a(3, DefaultVertexFormats.cfc);
      var2.H(var0.dwX, var0.dwY, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dwY, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dwY, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dwY, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dwY, var0.dwZ).Mj();
      var1.qu();
      var2.a(3, DefaultVertexFormats.cfc);
      var2.H(var0.dwX, var0.dxb, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dxb, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dxb, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dxb, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dxb, var0.dwZ).Mj();
      var1.qu();
      var2.a(1, DefaultVertexFormats.cfc);
      var2.H(var0.dwX, var0.dwY, var0.dwZ).Mj();
      var2.H(var0.dwX, var0.dxb, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dwY, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dxb, var0.dwZ).Mj();
      var2.H(var0.dxa, var0.dwY, var0.dxc).Mj();
      var2.H(var0.dxa, var0.dxb, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dwY, var0.dxc).Mj();
      var2.H(var0.dwX, var0.dxb, var0.dxc).Mj();
      var1.qu();
   }

   public static void a(AxisAlignedBB var0, int var1, int var2, int var3, int var4) {
      Tessellator var5 = Tessellator.LU();
      WorldRenderer var6 = var5.LV();
      var6.a(3, DefaultVertexFormats.cfd);
      var6.H(var0.dwX, var0.dwY, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dwY, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dwY, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dwY, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dwY, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var5.qu();
      var6.a(3, DefaultVertexFormats.cfd);
      var6.H(var0.dwX, var0.dxb, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dxb, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dxb, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dxb, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dxb, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var5.qu();
      var6.a(1, DefaultVertexFormats.cfd);
      var6.H(var0.dwX, var0.dwY, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dxb, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dwY, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dxb, var0.dwZ).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dwY, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dxa, var0.dxb, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dwY, var0.dxc).s(var1, var2, var3, var4).Mj();
      var6.H(var0.dwX, var0.dxb, var0.dxc).s(var1, var2, var3, var4).Mj();
      var5.qu();
   }

   private void e(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bRq.e(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void P(b var1) {
      int var2 = var1.xf();
      int var3 = var1.xg();
      int var4 = var1.xj();
      this.e(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void Q(b var1) {
      int var2 = var1.xf();
      int var3 = var1.xg();
      int var4 = var1.xj();
      this.e(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   @Override
   public void f(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.e(var1 - 1, var2 - 1, var3 - 1, var4 + 1, var5 + 1, var6 + 1);
   }

   @Override
   public void a(String var1, b var2) {
      ISound var3 = this.bRA.get(var2);
      if (var3 != null) {
         this.bRk.Cj().b(var3);
         this.bRA.remove(var2);
      }

      if (var1 != null) {
         bz var4 = bz.eA(var1);
         if (var4 != null) {
            this.bRk.bky.cO(var4.aeM());
         }

         PositionedSoundRecord var5 = PositionedSoundRecord.a(new ResourceLocation(var1), (float)var2.xf(), (float)var2.xg(), (float)var2.xj());
         this.bRA.put(var2, var5);
         this.bRk.Cj().a(var5);
      }
   }

   @Override
   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public void a(EntityPlayer var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   @Override
   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      try {
         this.b(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      } catch (Throwable var19) {
         net.minecraft.crash.a var17 = net.minecraft.crash.a.a(var19, "Exception while adding particle");
         i var18 = var17.eb("Particle being added");
         var18.b("ID", var1);
         if (var15 != null) {
            var18.b("Parameters", var15);
         }

         var18.a("Position", new RenderGlobal$1(this, var3, var5, var7));
      }
   }

   private void a(as var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(var1.atK(), var1.atM(), var2, var4, var6, var8, var10, var12, var14);
   }

   private ae b(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.bRk != null && this.bRk.Co() != null && this.bRk.bkl != null) {
         int var16 = this.bRk.aLB.clx;
         if (var16 == 1 && this.bkd.dGA.nextInt(3) == 0) {
            var16 = 2;
         }

         double var17 = this.bRk.Co().gW - var3;
         double var19 = this.bRk.Co().gX - var5;
         double var21 = this.bRk.Co().gY - var7;
         if (var1 == as.dAo.atK() && !net.minecraft.src.a.aoq()) {
            return null;
         } else if (var1 == as.dAn.atK() && !net.minecraft.src.a.aoq()) {
            return null;
         } else if (var1 == as.dAm.atK() && !net.minecraft.src.a.aoq()) {
            return null;
         } else if (var1 == as.dAt.atK() && !net.minecraft.src.a.aou()) {
            return null;
         } else if (var1 == as.dAu.atK() && !net.minecraft.src.a.aot()) {
            return null;
         } else if (var1 == as.dAx.atK() && !net.minecraft.src.a.aos()) {
            return null;
         } else if (var1 == as.dAy.atK() && !net.minecraft.src.a.aos()) {
            return null;
         } else if (var1 == as.dAB.atK() && !net.minecraft.src.a.aox()) {
            return null;
         } else if (var1 == as.dAC.atK() && !net.minecraft.src.a.aox()) {
            return null;
         } else if (var1 == as.dAz.atK() && !net.minecraft.src.a.aox()) {
            return null;
         } else if (var1 == as.dAA.atK() && !net.minecraft.src.a.aox()) {
            return null;
         } else if (var1 == as.dAD.atK() && !net.minecraft.src.a.aox()) {
            return null;
         } else if (var1 == as.dAK.atK() && !net.minecraft.src.a.aow()) {
            return null;
         } else if (var1 == as.dAM.atK() && !net.minecraft.src.a.aor()) {
            return null;
         } else if (var1 == as.dAQ.atK() && !net.minecraft.src.a.aop()) {
            return null;
         } else if (var1 == as.dAE.atK() && !net.minecraft.src.a.aoW()) {
            return null;
         } else if (var1 == as.dAF.atK() && !net.minecraft.src.a.aoW()) {
            return null;
         } else if (var1 == as.dAp.atK() && !net.minecraft.src.a.aoy()) {
            return null;
         } else {
            if (!var2) {
               double var23 = 1024.0;
               if (var1 == as.dAv.atK()) {
                  var23 = 38416.0;
               }

               if (var17 * var17 + var19 * var19 + var21 * var21 > var23) {
                  return null;
               }

               if (var16 > 1) {
                  return null;
               }
            }

            ae var25 = this.bRk.bkl.a(var1, var3, var5, var7, var9, var11, var13, var15);
            if (var1 == as.dAq.atK()) {
               s.a(var25, this.bkd, var3, var5, var7, this.bSA);
            }

            if (var1 == as.dAr.atK()) {
               s.a(var25, this.bkd, var3, var5, var7, this.bSA);
            }

            if (var1 == as.dAZ.atK()) {
               s.a(var25, this.bkd, var3, var5, var7, this.bSA);
            }

            if (var1 == as.dAI.atK()) {
               s.f(var25);
            }

            if (var1 == as.dAK.atK()) {
               s.e(var25);
            }

            if (var1 == as.dAQ.atK()) {
               s.a(var25, this.bkd, var3, var5, var7);
            }

            return var25;
         }
      } else {
         return null;
      }
   }

   @Override
   public void J(Entity var1) {
      bd.a(var1, this.bkd);
      if (net.minecraft.src.a.apM()) {
         net.optifine.ao.a(var1, this);
      }
   }

   @Override
   public void K(Entity var1) {
      bd.b(var1, this.bkd);
      if (net.minecraft.src.a.apM()) {
         net.optifine.ao.b(var1, this);
      }
   }

   public void LC() {
   }

   @Override
   public void a(int var1, b var2, int var3) {
      switch (var1) {
         case 1013:
         case 1018:
            if (this.bRk.Co() != null) {
               double var4 = (double)var2.xf() - this.bRk.Co().gW;
               double var6 = (double)var2.xg() - this.bRk.Co().gX;
               double var8 = (double)var2.xj() - this.bRk.Co().gY;
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               double var12 = this.bRk.Co().gW;
               double var14 = this.bRk.Co().gX;
               double var16 = this.bRk.Co().gY;
               if (var10 > 0.0) {
                  var12 += var4 / var10 * 2.0;
                  var14 += var6 / var10 * 2.0;
                  var16 += var8 / var10 * 2.0;
               }

               if (var1 == 1013) {
                  this.bkd.a(var12, var14, var16, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.bkd.a(var12, var14, var16, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   @Override
   public void a(EntityPlayer var1, int var2, b var3, int var4) {
      Random var5 = this.bkd.dGA;
      switch (var2) {
         case 1000:
            this.bkd.a(var3, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.bkd.a(var3, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.bkd.a(var3, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.bkd.a(var3, "random.door_open", 1.0F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.bkd.a(var3, "random.fizz", 0.5F, 2.6F + (var5.nextFloat() - var5.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (Item.fT(var4) instanceof bz) {
               this.bkd.a(var3, "records." + ((bz)Item.fT(var4)).dae);
            } else {
               this.bkd.a(var3, null);
            }
            break;
         case 1006:
            this.bkd.a(var3, "random.door_close", 1.0F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.bkd.a(var3, "mob.ghast.charge", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.bkd.a(var3, "mob.ghast.fireball", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.bkd.a(var3, "mob.ghast.fireball", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.bkd.a(var3, "mob.zombie.wood", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.bkd.a(var3, "mob.zombie.metal", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.bkd.a(var3, "mob.zombie.woodbreak", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.bkd.a(var3, "mob.wither.shoot", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.bkd.a(var3, "mob.bat.takeoff", 0.05F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.bkd.a(var3, "mob.zombie.infect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.bkd.a(var3, "mob.zombie.unfect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.bkd.a(var3, "random.anvil_break", 1.0F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.bkd.a(var3, "random.anvil_use", 1.0F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.bkd.a(var3, "random.anvil_land", 0.3F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int var6 = var4 % 3 - 1;
            int var7 = var4 / 3 % 3 - 1;
            double var8 = (double)var3.xf() + (double)var6 * 0.6 + 0.5;
            double var10 = (double)var3.xg() + 0.5;
            double var12 = (double)var3.xj() + (double)var7 * 0.6 + 0.5;

            for (int var39 = 0; var39 < 10; var39++) {
               double var40 = var5.nextDouble() * 0.2 + 0.01;
               double var41 = var8 + (double)var6 * 0.01 + (var5.nextDouble() - 0.5) * (double)var7 * 0.5;
               double var42 = var10 + (var5.nextDouble() - 0.5) * 0.5;
               double var44 = var12 + (double)var7 * 0.01 + (var5.nextDouble() - 0.5) * (double)var6 * 0.5;
               double var45 = (double)var6 * var40 + var5.nextGaussian() * 0.01;
               double var46 = -0.03 + var5.nextGaussian() * 0.01;
               double var48 = (double)var7 * var40 + var5.nextGaussian() * 0.01;
               this.a(as.dAx, var41, var42, var44, var45, var46, var48);
            }

            return;
         case 2001:
            Block var14 = Block.aK(var4 & 4095);
            if (var14.xO() != Material.bhM) {
               this.bRk
                  .Cj()
                  .a(
                     new PositionedSoundRecord(
                        new ResourceLocation(var14.aVZ.yC()),
                        (var14.aVZ.getVolume() + 1.0F) / 2.0F,
                        var14.aVZ.yG() * 0.8F,
                        (float)var3.xf() + 0.5F,
                        (float)var3.xg() + 0.5F,
                        (float)var3.xj() + 0.5F
                     )
                  );
            }

            this.bRk.bkl.b(var3, var14.aM(var4 >> 12 & 0xFF));
            break;
         case 2002:
            double var15 = (double)var3.xf();
            double var17 = (double)var3.xg();
            double var19 = (double)var3.xj();

            for (int var21 = 0; var21 < 8; var21++) {
               this.a(as.dAW, var15, var17, var19, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, Item.p(Items.cUT), var4);
            }

            int var43 = Items.cUT.gc(var4);
            float var22 = (float)(var43 >> 16 & 0xFF) / 255.0F;
            float var23 = (float)(var43 >> 8 & 0xFF) / 255.0F;
            float var24 = (float)(var43 & 0xFF) / 255.0F;
            as var25 = as.dAz;
            if (Items.cUT.gd(var4)) {
               var25 = as.dAA;
            }

            for (int var47 = 0; var47 < 100; var47++) {
               double var27 = var5.nextDouble() * 4.0;
               double var29 = var5.nextDouble() * Math.PI * 2.0;
               double var31 = Math.cos(var29) * var27;
               double var51 = 0.01 + var5.nextDouble() * 0.5;
               double var52 = Math.sin(var29) * var27;
               ae var53 = this.b(var25.atK(), var25.atM(), var15 + var31 * 0.1, var17 + 0.3, var19 + var52 * 0.1, var31, var51, var52);
               if (var53 != null) {
                  float var38 = 0.75F + var5.nextFloat() * 0.25F;
                  var53.h(var22 * var38, var23 * var38, var24 * var38);
                  var53.ah((float)var27);
               }
            }

            this.bkd.a(var3, "game.potion.smash", 1.0F, this.bkd.dGA.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double var26 = (double)var3.xf() + 0.5;
            double var28 = (double)var3.xg();
            double var30 = (double)var3.xj() + 0.5;

            for (int var49 = 0; var49 < 8; var49++) {
               this.a(as.dAW, var26, var28, var30, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, Item.p(Items.cVb));
            }

            for (double var50 = 0.0; var50 < Math.PI * 2; var50 += Math.PI / 20) {
               this.a(as.dAK, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -5.0, 0.0, Math.sin(var50) * -5.0);
               this.a(as.dAK, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -7.0, 0.0, Math.sin(var50) * -7.0);
            }

            return;
         case 2004:
            for (int var32 = 0; var32 < 20; var32++) {
               double var33 = (double)var3.xf() + 0.5 + ((double)this.bkd.dGA.nextFloat() - 0.5) * 2.0;
               double var35 = (double)var3.xg() + 0.5 + ((double)this.bkd.dGA.nextFloat() - 0.5) * 2.0;
               double var37 = (double)var3.xj() + 0.5 + ((double)this.bkd.dGA.nextFloat() - 0.5) * 2.0;
               this.bkd.a(as.dAx, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
               this.bkd.a(as.dAM, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
            }

            return;
         case 2005:
            ar.e(this.bkd, var3, var4);
      }
   }

   @Override
   public void b(int var1, b var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         if (this.bRk.bkA != null && this.bRk.bkA.dCK.equals(cf.dCO) && this.bRk.bkA.dh().equals(var2)) {
            Event_ev var4 = new Event_ev(this.bRk.bki, this.bRk.bki.bes, var2);
            hackclient.rise.a.a.e().d(var4);
         }

         DestroyBlockProgress var5 = this.bRz.get(var1);
         if (var5 == null || var5.yY().xf() != var2.xf() || var5.yY().xg() != var2.xg() || var5.yY().xj() != var2.xj()) {
            var5 = new DestroyBlockProgress(var1, var2);
            this.bRz.put(var1, var5);
         }

         var5.cy(var3);
         var5.cz(this.bRy);
      } else {
         this.bRz.remove(var1);
      }
   }

   @Override
   public void c(int var1, b var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         DestroyBlockProgress var4 = this.bRz.get(var1);
         if (var4 == null || var4.yY().xf() != var2.xf() || var4.yY().xg() != var2.xg() || var4.yY().xj() != var2.xj()) {
            var4 = new DestroyBlockProgress(var1, var2);
            this.bRz.put(var1, var4);
         }

         var4.cy(var3);
         var4.cz(this.bRy);
      } else {
         this.bRz.remove(var1);
      }
   }

   public void LD() {
      this.bSf = true;
   }

   public boolean LE() {
      return this.bRn.isEmpty() && this.bRP.NC();
   }

   public void LF() {
      this.bSg.aX();
   }

   public int LG() {
      return this.bRq.bTl.length;
   }

   public int LH() {
      return this.bRo.size();
   }

   public int LI() {
      return this.bRU;
   }

   public int LJ() {
      return this.bSw;
   }

   public int LK() {
      if (this.bkd == null) {
         return 0;
      } else {
         h var1 = this.bkd.awr();
         if (var1 == null) {
            return 0;
         } else {
            if (var1 != this.bSx) {
               this.bSx = var1;
               this.bSy = (bq)net.optifine.reflect.g.a(var1, net.optifine.reflect.g.eul);
            }

            return this.bSy == null ? 0 : this.bSy.atZ();
         }
      }
   }

   public int LL() {
      return this.bRn.size();
   }

   public RenderChunk R(b var1) {
      return this.bRq.R(var1);
   }

   public j LM() {
      return this.bkd;
   }

   private void LN() {
      if (bSE > 0) {
         this.bRo = new ArrayList<>(this.bRo.size() + 16);
         this.bSl = new ArrayList(this.bSl.size() + 16);
         this.bSm = new ArrayList(this.bSm.size() + 16);
      } else {
         this.bRo.clear();
         this.bSl.clear();
         this.bSm.clear();
      }
   }

   public void LO() {
      if (this.bSD) {
         this.Lu();
         this.bSD = false;
      }
   }

   public void LP() {
      if (this.bRP != null) {
         this.bRP.LP();
      }
   }

   public void LQ() {
      if (this.bRP != null) {
         this.bRP.LQ();
      }
   }

   public void a(Collection<net.minecraft.tileentity.d> var1, Collection<net.minecraft.tileentity.d> var2) {
      synchronized (this.bRp) {
         this.bRp.removeAll(var1);
         this.bRp.addAll(var2);
      }
   }
}
