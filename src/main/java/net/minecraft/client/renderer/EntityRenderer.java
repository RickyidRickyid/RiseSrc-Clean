package net.minecraft.client.renderer;

import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import hackclient.rise.aeh;
import hackclient.rise.aje;
import hackclient.rise.ajf;
import hackclient.rise.ajh;
import hackclient.rise.ajl;
import hackclient.rise.aks;
import hackclient.rise.dz;
import hackclient.rise.fs;
import hackclient.rise.ft;
import hackclient.rise.fu;
import hackclient.rise.fv;
import hackclient.rise.gb;
import hackclient.rise.gj;
import hackclient.rise.lz;
import hackclient.rise.tn;
import hackclient.rise.wl;
import hackclient.rise.xj;
import hackclient.rise.xn;
import hackclient.rise.xp;
import hackclient.rise.ya;
import java.awt.Color;
import java.io.IOException;
import java.nio.FloatBuffer;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.gui.am;
import net.minecraft.client.gui.cx;
import net.minecraft.client.gui.cz;
import net.minecraft.client.gui.f;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.i;
import net.minecraft.entity.aj;
import net.minecraft.entity.c;
import net.minecraft.entity.r;
import net.minecraft.entity.item.j;
import net.minecraft.entity.monster.ap;
import net.minecraft.entity.monster.e;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ab;
import net.minecraft.item.co;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.ah;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.util.ca;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.util.cl;
import net.minecraft.util.cm;
import net.minecraft.util.da;
import net.minecraft.util.v;
import net.minecraft.world.ac;
import net.minecraft.world.w;
import net.optifine.au;
import net.optifine.bd;
import net.optifine.s;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.util.ak;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;
import rip.vantage.commons.util.time.a;
import rise.local.input.RawMouseInput;

public class EntityRenderer implements aeh, IResourceManagerReloadListener {
   private static final Logger bMk = LogManager.getLogger();
   private static final cm bMl = new cm("textures/environment/rain.png");
   private static final cm bMm = new cm("textures/environment/snow.png");
   private static final cm bMn = new cm("textures/environment/snow_light.png");
   private static final cm bMo = new cm("textures/environment/nether_particles.png");
   public static boolean bMp;
   public static int bMq;
   private final d bMr;
   private final IResourceManager bMs;
   private final Random bMt = new Random();
   private float bMu;
   public ItemRenderer bkh;
   private final cx bMv;
   private int bMw;
   private c bkk;
   private ca bMx = new ca();
   private ca bMy = new ca();
   private final float bMz = 4.0F;
   public static float bMA;
   public static float bMB;
   private float bMC = 4.0F;
   private float bMD;
   private float bME;
   private float bMF;
   private float bMG;
   private float bMH;
   private float bMI;
   private float bMJ;
   private float bMK;
   private float bML;
   private boolean bMM;
   private final boolean bMN = true;
   private final boolean bMO = true;
   private long bls = d.BV();
   private long bMP;
   private final DynamicTexture bMQ;
   private final int[] bMR;
   private final cm bMS;
   private boolean bMT;
   private float bMU;
   private float bMV;
   private int bMW;
   private final float[] bMX = new float[1024];
   private final float[] bMY = new float[1024];
   private final FloatBuffer bMZ = GLAllocation.cG(16);
   public float bNa;
   public float bNb;
   public float bNc;
   private float bNd;
   private float bNe;
   private final int bNf = 0;
   private final boolean bNg = false;
   private final double bNh = 1.0;
   private double bNi;
   private double bNj;
   private net.minecraft.client.shader.d bNk;
   private static final cm[] bNl = new cm[]{
      new cm("shaders/post/notch.json"),
      new cm("shaders/post/fxaa.json"),
      new cm("shaders/post/art.json"),
      new cm("shaders/post/bumpy.json"),
      new cm("shaders/post/blobs2.json"),
      new cm("shaders/post/pencil.json"),
      new cm("shaders/post/color_convolve.json"),
      new cm("shaders/post/deconverge.json"),
      new cm("shaders/post/flip.json"),
      new cm("shaders/post/invert.json"),
      new cm("shaders/post/ntsc.json"),
      new cm("shaders/post/outline.json"),
      new cm("shaders/post/phosphor.json"),
      new cm("shaders/post/scan_pincushion.json"),
      new cm("shaders/post/sobel.json"),
      new cm("shaders/post/bits.json"),
      new cm("shaders/post/desaturate.json"),
      new cm("shaders/post/green.json"),
      new cm("shaders/post/blur.json"),
      new cm("shaders/post/wobble.json"),
      new cm("shaders/post/blobs.json"),
      new cm("shaders/post/antialias.json"),
      new cm("shaders/post/creeper.json"),
      new cm("shaders/post/spider.json")
   };
   public static final int bNm = bNl.length;
   private int bNn;
   private boolean bNo;
   public int avc;
   private boolean OA = false;
   private w bNp = null;
   private final boolean bNq = false;
   public boolean bNr = false;
   private float bNs = 128.0F;
   private long bNt = 0L;
   private int bNu = 0;
   private int bNv = 0;
   private int bNw = 0;
   private float bNx = 0.0F;
   private float bNy = 0.0F;
   private final net.minecraft.client.shader.d[] bNz = new net.minecraft.client.shader.d[10];
   private boolean bNA = false;
   private a bNB = new a();
   private net.minecraft.client.shader.a aEY = new net.minecraft.client.shader.a(1, 1, false);
   private static final Tessellator bNC = Tessellator.LU();
   private static final WorldRenderer bND = bNC.LV();

   public EntityRenderer(d var1, IResourceManager var2) {
      this.bNn = bNm;
      this.bNo = false;
      this.avc = 0;
      this.bMr = var1;
      this.bMs = var2;
      this.bkh = var1.Ct();
      this.bMv = new cx(var1.Cc());
      this.bMQ = new DynamicTexture(16, 16);
      this.bMS = var1.Cc().a("lightMap", this.bMQ);
      this.bMR = this.bMQ.Oy();
      this.bNk = null;

      for (int var3 = 0; var3 < 32; var3++) {
         for (int var4 = 0; var4 < 32; var4++) {
            float var5 = (float)(var4 - 16);
            float var6 = (float)(var3 - 16);
            float var7 = bt.bK(var5 * var5 + var6 * var6);
            this.bMX[var3 << 5 | var4] = -var6 / var7;
            this.bMY[var3 << 5 | var4] = var5 / var7;
         }
      }
   }

   public boolean JO() {
      return OpenGlHelper.bQG && this.bNk != null;
   }

   public void JP() {
      if (this.bNk != null) {
         this.bNk.Sf();
      }

      this.bNk = null;
      this.bNn = bNm;
   }

   public void JQ() {
      this.bNo = !this.bNo;
   }

   public void L(c var1) {
      if (OpenGlHelper.bQG) {
         if (this.bNk != null) {
            this.bNk.Sf();
         }

         this.bNk = null;
         if (var1 instanceof net.minecraft.entity.monster.d) {
            this.h(new cm("shaders/post/creeper.json"));
         } else if (var1 instanceof ap) {
            this.h(new cm("shaders/post/spider.json"));
         } else if (var1 instanceof e) {
            this.h(new cm("shaders/post/invert.json"));
         } else if (g.esv.aEm()) {
            g.g(g.esv, new Object[]{var1, this});
         }
      }
   }

   public void JR() {
      if (OpenGlHelper.bQG && this.bMr.Co() instanceof net.minecraft.entity.player.a) {
         if (this.bNk != null) {
            this.bNk.Sf();
         }

         this.bNn = (this.bNn + 1) % (bNl.length + 1);
         if (this.bNn != bNm) {
            this.h(bNl[this.bNn]);
         } else {
            this.bNk = null;
         }
      }
   }

   private void h(cm var1) {
      if (OpenGlHelper.Lk()) {
         try {
            this.bNk = new net.minecraft.client.shader.d(this.bMr.Cc(), this.bMs, this.bMr.Bi(), var1);
            this.bNk.an(this.bMr.bjX, this.bMr.bjY);
            this.bNo = true;
         } catch (JsonSyntaxException | IOException var3) {
            bMk.warn("Failed to load shader: " + var1, var3);
            this.bNn = bNm;
            this.bNo = false;
         }
      }
   }

   public void a(IResourceManager var1) {
      if (this.bNk != null) {
         this.bNk.Sf();
      }

      this.bNk = null;
      if (this.bNn != bNm) {
         this.h(bNl[this.bNn]);
      } else {
         this.L(this.bMr.Co());
      }
   }

   public void JS() {
      if (OpenGlHelper.bQG && net.minecraft.client.shader.e.Sj() == null) {
         net.minecraft.client.shader.e.Si();
      }

      this.JU();
      this.JX();
      this.bNd = this.bNe;
      this.bMC = 4.0F;
      if (this.bMr.aLB.clr) {
         float var1 = this.bMr.aLB.cjO * 0.6F + 0.2F;
         float var2 = var1 * var1 * var1 * 8.0F;
         this.bMF = this.bMx.z(this.bMD, 0.05F * var2);
         this.bMG = this.bMy.z(this.bME, 0.05F * var2);
         this.bMH = 0.0F;
         this.bMD = 0.0F;
         this.bME = 0.0F;
      } else {
         this.bMF = 0.0F;
         this.bMG = 0.0F;
         this.bMx.aX();
         this.bMy.aX();
      }

      if (this.bMr.Co() == null) {
         this.bMr.D(this.bMr.bki);
      }

      c var11 = this.bMr.Co();
      double var12 = var11.gW;
      double var4 = var11.gX + (double)var11.getEyeHeight();
      double var6 = var11.gY;
      float var8 = this.bMr.bkd.aR(new b(var12, var4, var6));
      float var9 = (float)this.bMr.aLB.bRR / 16.0F;
      var9 = bt.I(var9, 0.0F, 1.0F);
      float var10 = var8 * (1.0F - var9) + var9;
      this.bNe = this.bNe + (var10 - this.bNe) * 0.1F;
      this.bMw++;
      this.bkh.KZ();
      this.JZ();
      this.bML = this.bMK;
      if (net.minecraft.entity.boss.a.cEr) {
         this.bMK += 0.05F;
         if (this.bMK > 1.0F) {
            this.bMK = 1.0F;
         }

         net.minecraft.entity.boss.a.cEr = false;
      } else if (this.bMK > 0.0F) {
         this.bMK -= 0.0125F;
      }
   }

   public net.minecraft.client.shader.d JT() {
      return this.bNk;
   }

   public void N(int var1, int var2) {
      if (OpenGlHelper.bQG) {
         if (this.bNk != null) {
            this.bNk.an(var1, var2);
         }

         this.bMr.bke.ab(var1, var2);
      }
   }

   public void al(float var1) {
      c var2 = this.bMr.Co();
      if (var2 != null && this.bMr.bkd != null) {
         this.bMr.bkU.fb("pick");
         this.bMr.bkk = null;
         double var3 = (double)this.bMr.bjS.Id();
         this.bMr.bkA = var2.b(var3, var1);
         double var5 = var3;
         da var7 = var2.aQ(var1);
         boolean var8 = false;
         double var9 = 3.0;
         float var11 = 0.0F;
         fs var12 = new fs(var9, var11);
         hackclient.rise.a.a.e().d(var12);
         var9 = var12.dC();
         var11 = var12.dD();
         if (var12.dE() != null) {
            this.bMr.bkA = var12.dE();
            return;
         }

         if (this.bMr.bjS.Ik()) {
            var3 = 6.0;
            var5 = 6.0;
         } else if (var3 > 3.0) {
            var8 = true;
         }

         if (var9 > 3.0001) {
            var8 = true;
         }

         if (this.bMr.bkA != null) {
            var5 = this.bMr.bkA.dei.x(var7);
         }

         if ((this.bMr.bkA == null || this.bMr.bkA.dCK == cf.dCN) && var9 > var5) {
            var5 = var9;
         }

         da var13 = var2.O(var1);
         double var14 = Math.max(var3, var9);
         da var16 = var7.an(var13.dDW * var14, var13.dDX * var14, var13.dDY * var14);
         this.bkk = null;
         da var17 = null;
         float var18 = 1.0F;
         List var19 = this.bMr
            .bkd
            .a(var2, var2.Ve().ae(var13.dDW * var14, var13.dDX * var14, var13.dDY * var14).af(1.0, 1.0, 1.0), Predicates.and(ah.dyZ, c::UA));
         double var20 = var5;

         for (c var23 : var19) {
            float var24 = var23.UJ() + (var2 instanceof net.minecraft.entity.player.a && !var2.isInvisible() ? var11 : 0.0F);
            net.minecraft.util.a var25 = var23.Ve().af((double)var24, (double)var24, (double)var24);
            ce var26 = var25.c(var7, var16);
            if (var25.o(var7)) {
               if (var20 >= 0.0) {
                  this.bkk = var23;
                  var17 = var26 == null ? var7 : var26.dei;
                  var20 = 0.0;
               }
            } else if (var26 != null) {
               double var27 = var7.x(var26.dei);
               if (var27 < var20 || var20 == 0.0) {
                  boolean var29 = false;
                  if (g.erN.aEm()) {
                     var29 = g.b(var23, g.erN, new Object[0]);
                  }

                  if (var29 || var23 != var2.cva) {
                     this.bkk = var23;
                     var17 = var26.dei;
                     var20 = var27;
                  } else if (var20 == 0.0) {
                     this.bkk = var23;
                     var17 = var26.dei;
                  }
               }
            }
         }

         if (this.bkk != null && var8 && var17 != null && var7.x(var17) > var9) {
            this.bkk = null;
            this.bMr.bkA = new ce(cf.dCN, var17, null, new b(var17));
         }

         if (this.bkk != null && (var20 < var5 || this.bMr.bkA == null)) {
            this.bMr.bkA = new ce(this.bkk, var17);
            if (this.bkk instanceof r || this.bkk instanceof j) {
               this.bMr.bkk = this.bkk;
            }
         }

         this.bMr.bkU.akh();
      }
   }

   private void JU() {
      float var1 = 1.0F;
      if (this.bMr.Co() instanceof net.minecraft.client.entity.a) {
         net.minecraft.client.entity.a var2 = (net.minecraft.client.entity.a)this.bMr.Co();
         var1 = var2.DS();
         tn var3 = (tn)hackclient.rise.a.a.g().c(tn.class);
         if (var3 != null && var3.kO()) {
            net.minecraft.entity.ai.attributes.e var4 = var2.a(aj.czI);
            double var5 = var4.Yn();
            if (!var2.isSprinting()) {
               var5 *= 1.300000011920929;
            }

            if (var2.a(net.minecraft.potion.a.djM)) {
               int var7 = var2.b(net.minecraft.potion.a.djM).ajR() + 1;
               var5 /= 1.0 + (double)var7 * 0.2F;
            }

            float var8 = var2.cLJ.cNa ? 1.1F : 1.0F;
            var8 = (float)((double)var8 * ((var5 / (double)var2.cLJ.getWalkSpeed() + 1.0) / 2.0));
            if (var2.cLJ.getWalkSpeed() == 0.0F || Float.isNaN(var8) || Float.isInfinite(var8)) {
               var8 = 1.0F;
            }

            var1 = Math.max(var1, var8);
         }
      }

      this.bMJ = this.bMI;
      this.bMI = this.bMI + (var1 - this.bMI) * 0.5F;
      if (this.bMI > 1.5F) {
         this.bMI = 1.5F;
      }

      if (this.bMI < 0.1F) {
         this.bMI = 0.1F;
      }
   }

   private float b(float var1, boolean var2) {
      Objects.requireNonNull(this);
      c var3 = this.bMr.Co();
      float var4 = 70.0F;
      if (var2) {
         var4 = this.bMr.aLB.clt;
         if (net.minecraft.src.a.apA()) {
            var4 *= this.bMJ + (this.bMI - this.bMJ) * var1;
         }
      }

      boolean var5 = false;
      if (this.bMr.bkp == null) {
         var5 = net.minecraft.client.settings.a.a(this.bMr.aLB.cnf);
      }

      if (var5) {
         if (!net.minecraft.src.a.drx) {
            net.minecraft.src.a.drx = true;
            this.bMr.aLB.clr = true;
            this.bMr.bke.bSf = true;
         }

         var4 /= 4.0F;
      } else if (net.minecraft.src.a.drx) {
         net.minecraft.src.a.drx = false;
         this.bMr.aLB.clr = false;
         this.bMx = new ca();
         this.bMy = new ca();
         this.bMr.bke.bSf = true;
      }

      if (var3 instanceof r && ((r)var3).getHealth() <= 0.0F) {
         float var6 = (float)((r)var3).cxQ + var1;
         var4 /= (1.0F - 500.0F / (var6 + 500.0F)) * 2.0F + 1.0F;
      }

      Block var7 = ActiveRenderInfo.a(this.bMr.bkd, var3, var1);
      if (var7.xO() == Material.bhT) {
         var4 = var4 * 60.0F / 70.0F;
      }

      return g.ess.aEm() ? g.d(g.ess, new Object[]{this, var3, var7, var1, var4}) : var4;
   }

   private void am(float var1) {
      if (this.bMr.Co() instanceof r) {
         xn var2 = (xn)hackclient.rise.a.a.g().c(xn.class);
         r var3 = (r)this.bMr.Co();
         float var4 = (float)var3.cxN - var1;
         if (!var2.isEnabled()
               && (!((lz)this.e(lz.class)).isEnabled() || this.bMr.bki.tT >= 10 || !((aks)((lz)this.e(lz.class)).DF.xq()).getName().equals("Watchdog"))
            || var2.isEnabled()
               && ((lz)this.e(lz.class)).isEnabled()
               && this.bMr.bki.tT > 10
               && ((aks)((lz)this.e(lz.class)).DF.xq()).getName().equals("Watchdog")) {
            if (var3.getHealth() <= 0.0F) {
               float var5 = (float)var3.cxQ + var1;
               GlStateManager.d(40.0F - 8000.0F / (var5 + 200.0F), 0.0F, 0.0F, 1.0F);
            }

            if (var4 < 0.0F) {
               return;
            }

            var4 /= (float)var3.cxO;
            var4 = bt.bx(var4 * var4 * var4 * var4 * (float) Math.PI);
            float var8 = var2.isEnabled() ? 0.0F : var3.cxP;
            GlStateManager.d(-var8, 0.0F, 1.0F, 0.0F);
            GlStateManager.d(-var4 * 14.0F, 0.0F, 0.0F, var2.isEnabled() ? ((Number)var2.arg.xq()).floatValue() : 1.0F);
            GlStateManager.d(var8, 0.0F, 1.0F, 0.0F);
         }
      }
   }

   private void an(float var1) {
      if (this.bMr.Co() instanceof net.minecraft.entity.player.a) {
         net.minecraft.entity.player.a var2 = (net.minecraft.entity.player.a)this.bMr.Co();
         float var3 = var2.cvy - var2.cvx;
         float var4 = -(var2.cvy + var3 * var1);
         float var5 = var2.aTu + (var2.aTt - var2.aTu) * var1;
         float var6 = var2.aTw + (var2.aTv - var2.aTw) * var1;
         GlStateManager.j(bt.bx(var4 * (float) Math.PI) * var5 * 0.5F, -Math.abs(bt.bB(var4 * (float) Math.PI) * var5), 0.0F);
         GlStateManager.d(bt.bx(var4 * (float) Math.PI) * var5 * 3.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.d(Math.abs(bt.bB(var4 * (float) Math.PI - 0.2F) * var5) * 5.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(var6, 1.0F, 0.0F, 0.0F);
      }
   }

   public void ao(float var1) {
      c var2 = this.bMr.Co();
      float var3 = var2.getEyeHeight();
      double var4 = var2.aTq + (var2.gW - var2.aTq) * (double)var1;
      double var6 = var2.aTr + (var2.gX - var2.aTr) * (double)var1 + (double)var3;
      double var8 = var2.aTs + (var2.gY - var2.aTs) * (double)var1;
      if (var2 instanceof r && ((r)var2).WS()) {
         var3 = (float)((double)var3 + 1.0);
         GlStateManager.j(0.0F, 0.3F, 0.0F);
         if (!this.bMr.aLB.cls) {
            b var31 = new b(var2);
            IBlockState var11 = this.bMr.bkd.L(var31);
            Block var38 = var11.dg();
            if (g.esA.aEm()) {
               g.a(g.esA, new Object[]{this.bMr.bkd, var31, var11, var2});
            } else if (var38 == Blocks.cOU) {
               int var41 = ((ao)var11.b(BlockBed.aWZ)).atm();
               GlStateManager.d((float)(var41 * 90), 0.0F, 1.0F, 0.0F);
            }

            GlStateManager.d(var2.cvh + (var2.pn - var2.cvh) * var1 + 180.0F, 0.0F, -1.0F, 0.0F);
            GlStateManager.d(var2.cvj + (var2.po - var2.cvj) * var1, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.bMr.aLB.cln > 0) {
         double var10 = (double)(this.bMC + (4.0F - this.bMC) * var1);
         if (this.bMr.aLB.cls) {
            GlStateManager.j(0.0F, 0.0F, (float)(-var10));
         } else {
            float var12 = var2.pn;
            float var13 = var2.po;
            if (this.bMr.aLB.cln == 2) {
               var13 += 180.0F;
            }

            gj var14 = hackclient.rise.a.a.g().c(ya.class);
            if (var14 == null || !var14.isEnabled()) {
               double var15 = (double)(-bt.bx(var12 / 180.0F * (float) Math.PI) * bt.bB(var13 / 180.0F * (float) Math.PI)) * var10;
               double var17 = (double)(bt.bB(var12 / 180.0F * (float) Math.PI) * bt.bB(var13 / 180.0F * (float) Math.PI)) * var10;
               double var19 = (double)(-bt.bx(var13 / 180.0F * (float) Math.PI)) * var10;

               for (int var21 = 0; var21 < 8; var21++) {
                  float var22 = (float)((var21 & 1) * 2 - 1);
                  float var23 = (float)((var21 >> 1 & 1) * 2 - 1);
                  float var24 = (float)((var21 >> 2 & 1) * 2 - 1);
                  var22 *= 0.1F;
                  var23 *= 0.1F;
                  var24 *= 0.1F;
                  ce var25 = this.bMr
                     .bkd
                     .d(
                        new da(var4 + (double)var22, var6 + (double)var23, var8 + (double)var24),
                        new da(var4 - var15 + (double)var22 + (double)var24, var6 - var19 + (double)var23, var8 - var17 + (double)var24)
                     );
                  if (var25 != null) {
                     double var26 = var25.dei.x(new da(var4, var6, var8));
                     if (var26 < var10) {
                        var10 = var26;
                     }
                  }
               }
            }

            if (this.bMr.aLB.cln == 2) {
               GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
            }

            GlStateManager.d(var2.po - var13, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(var2.pn - var12, 0.0F, 1.0F, 0.0F);
            GlStateManager.j(0.0F, 0.0F, (float)(-var10));
            GlStateManager.d(var12 - var2.pn, 0.0F, 1.0F, 0.0F);
            GlStateManager.d(var13 - var2.po, 1.0F, 0.0F, 0.0F);
         }
      } else {
         GlStateManager.j(0.0F, 0.0F, -0.1F);
      }

      if (g.eqN.aEm()) {
         if (!this.bMr.aLB.cls) {
            float var32 = var2.cvh + (var2.pn - var2.cvh) * var1 + 180.0F;
            float var35 = var2.cvj + (var2.po - var2.cvj) * var1;
            float var39 = 0.0F;
            if (var2 instanceof net.minecraft.entity.passive.b var42) {
               var32 = var42.cya + (var42.pp - var42.cya) * var1 + 180.0F;
            }

            Block var43 = ActiveRenderInfo.a(this.bMr.bkd, var2, var1);
            Object var44 = g.b(g.eqN, new Object[]{this, var2, var43, var1, var32, var35, var39});
            g.E(var44);
            var39 = g.a(var44, g.eqQ, var39);
            var35 = g.a(var44, g.eqP, var35);
            var32 = g.a(var44, g.eqO, var32);
            GlStateManager.d(var39, 0.0F, 0.0F, 1.0F);
            GlStateManager.d(var35, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(var32, 0.0F, 1.0F, 0.0F);
         }
      } else if (!this.bMr.aLB.cls) {
         xj var34 = (xj)this.e(xj.class);
         if (var34 != null && var34.isEnabled()) {
            GlStateManager.d(var34.Kv * (float)(var34.aqM.xq() ? -1 : 1), 1.0F, 0.0F, 0.0F);
         } else {
            GlStateManager.d(var2.cvj + (var2.po - var2.cvj) * var1, 1.0F, 0.0F, 0.0F);
         }

         if (var2 instanceof net.minecraft.entity.passive.b var37) {
            GlStateManager.d(var37.cya + (var37.pp - var37.cya) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         } else if (var34 != null && var34.isEnabled()) {
            GlStateManager.d(var34.Ku + 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            GlStateManager.d(var2.cvh + (var2.pn - var2.cvh) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      GlStateManager.j(0.0F, -var3, 0.0F);
      var4 = var2.aTq + (var2.gW - var2.aTq) * (double)var1;
      var6 = var2.aTr + (var2.gX - var2.aTr) * (double)var1 + (double)var3;
      var8 = var2.aTs + (var2.gY - var2.aTs) * (double)var1;
      this.bMM = this.bMr.bke.a(var4, var6, var8, var1);
   }

   public void b(float var1, int var2) {
      this.bMu = (float)(this.bMr.aLB.bRR * 16);
      if (net.minecraft.src.a.anT()) {
         this.bMu *= 0.95F;
      }

      if (net.minecraft.src.a.anU()) {
         this.bMu *= 0.83F;
      }

      GlStateManager.cR(5889);
      GlStateManager.KG();
      float var3 = 0.07F;
      if (this.bMr.aLB.cjR) {
         GlStateManager.j((float)(-(var2 * 2 - 1)) * 0.07F, 0.0F, 0.0F);
      }

      this.bNs = this.bMu * 2.0F;
      if (this.bNs < 173.0F) {
         this.bNs = 173.0F;
      }

      Project.gluPerspective(this.b(var1, true), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bNs);
      GlStateManager.cR(5888);
      GlStateManager.KG();
      if (this.bMr.aLB.cjR) {
         GlStateManager.j((float)(var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.am(var1);
      gb var4 = new gb(0);
      if (this.bMr.aLB.cjQ && !var4.isCancelled()) {
         this.an(var1);
      }

      float var5 = this.bMr.bki.boa + (this.bMr.bki.bnZ - this.bMr.bki.boa) * var1;
      if (var5 > 0.0F) {
         byte var6 = 20;
         if (this.bMr.bki.a(net.minecraft.potion.a.djU)) {
            var6 = 7;
         }

         float var7 = 5.0F / (var5 * var5 + 5.0F) - var5 * 0.04F;
         var7 *= var7;
         GlStateManager.d(((float)this.bMw + var1) * (float)var6, 0.0F, 1.0F, 1.0F);
         GlStateManager.i(1.0F / var7, 1.0F, 1.0F);
         GlStateManager.d(-((float)this.bMw + var1) * (float)var6, 0.0F, 1.0F, 1.0F);
      }

      this.ao(var1);
      Objects.requireNonNull(this);
   }

   private void c(float var1, int var2) {
      this.a(var1, var2, true, true, false);
   }

   public void a(float var1, int var2, boolean var3, boolean var4, boolean var5) {
      GlStateManager.cR(5889);
      GlStateManager.KG();
      float var6 = 0.07F;
      if (this.bMr.aLB.cjR) {
         GlStateManager.j((float)(-(var2 * 2 - 1)) * 0.07F, 0.0F, 0.0F);
      }

      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.aHe();
      }

      Project.gluPerspective(this.b(var1, false), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bMu * 2.0F);
      GlStateManager.cR(5888);
      GlStateManager.KG();
      if (this.bMr.aLB.cjR) {
         GlStateManager.j((float)(var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      boolean var7 = false;
      if (var3) {
         GlStateManager.KH();
         this.am(var1);
         gb var8 = new gb(1);
         if (this.bMr.aLB.cjQ && !var8.isCancelled()) {
            this.an(var1);
         }

         var7 = this.bMr.Co() instanceof r && ((r)this.bMr.Co()).WS();
         boolean var9 = !l.b(this.bMr.bke, var1, var2);
         if (var9 && this.bMr.aLB.cln == 0 && !var7 && !this.bMr.aLB.clm && !this.bMr.bjS.DL()) {
            this.JW();
            if (net.minecraft.src.a.aps()) {
               net.optifine.shaders.aj.a(this.bkh, var1, var5);
            } else {
               this.bkh.ay(var1);
            }

            this.JV();
         }

         GlStateManager.KI();
      }

      if (var4) {
         this.JV();
         if (this.bMr.aLB.cln == 0 && !var7) {
            this.bkh.az(var1);
            this.am(var1);
         }

         gb var10 = new gb(2);
         if (this.bMr.aLB.cjQ && !var10.isCancelled()) {
            this.an(var1);
         }
      }
   }

   public void JV() {
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.KA();
      GlStateManager.cN(OpenGlHelper.bQg);
      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.JV();
      }
   }

   public void JW() {
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.cR(5890);
      GlStateManager.KG();
      float var1 = 0.00390625F;
      GlStateManager.i(0.00390625F, 0.00390625F, 0.00390625F);
      GlStateManager.j(8.0F, 8.0F, 8.0F);
      GlStateManager.cR(5888);
      this.bMr.Cc().a(this.bMS);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Kz();
      GlStateManager.cN(OpenGlHelper.bQg);
      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.JW();
      }
   }

   private void JX() {
      this.bMV = (float)((double)this.bMV + (Math.random() - Math.random()) * Math.random() * Math.random());
      this.bMV = (float)((double)this.bMV * 0.9);
      this.bMU = this.bMU + (this.bMV - this.bMU);
      this.bMT = true;
   }

   private void ap(float var1) {
      if (this.bMT) {
         this.bMr.bkU.fb("lightTex");
         net.minecraft.client.multiplayer.j var2 = this.bMr.bkd;
         if (var2 != null) {
            if (net.minecraft.src.a.api() && s.a(var2, this.bMU, this.bMR, this.bMr.bki.a(net.minecraft.potion.a.dkb), var1)) {
               this.bMQ.Ox();
               this.bMT = false;
               this.bMr.bkU.akh();
               return;
            }

            float var3 = var2.bS(1.0F);
            float var4 = var3 * 0.95F + 0.05F;

            for (int var5 = 0; var5 < 256; var5++) {
               float var6 = var2.dGB.awS()[var5 / 16] * var4;
               float var7 = var2.dGB.awS()[var5 % 16] * (this.bMU * 0.1F + 1.5F);
               if (var2.awC() > 0) {
                  var6 = var2.dGB.awS()[var5 / 16];
               }

               float var8 = var6 * (var3 * 0.65F + 0.35F);
               float var9 = var6 * (var3 * 0.65F + 0.35F);
               float var10 = var7 * ((var7 * 0.6F + 0.4F) * 0.6F + 0.4F);
               float var11 = var7 * (var7 * var7 * 0.6F + 0.4F);
               float var12 = var8 + var7;
               float var13 = var9 + var10;
               float var14 = var6 + var11;
               var12 = var12 * 0.96F + 0.03F;
               var13 = var13 * 0.96F + 0.03F;
               var14 = var14 * 0.96F + 0.03F;
               if (this.bMK > 0.0F) {
                  float var15 = this.bML + (this.bMK - this.bML) * var1;
                  var12 = var12 * (1.0F - var15) + var12 * 0.7F * var15;
                  var13 = var13 * (1.0F - var15) + var13 * 0.6F * var15;
                  var14 = var14 * (1.0F - var15) + var14 * 0.6F * var15;
               }

               if (var2.dGB.getDimensionId() == 1) {
                  var12 = 0.22F + var7 * 0.75F;
                  var13 = 0.28F + var10 * 0.75F;
                  var14 = 0.25F + var11 * 0.75F;
               }

               if (this.bMr.bki.a(net.minecraft.potion.a.dkb)) {
                  float var32 = this.b(this.bMr.bki, var1);
                  float var16 = 1.0F / var12;
                  if (var16 > 1.0F / var13) {
                     var16 = 1.0F / var13;
                  }

                  if (var16 > 1.0F / var14) {
                     var16 = 1.0F / var14;
                  }

                  var12 = var12 * (1.0F - var32) + var12 * var16 * var32;
                  var13 = var13 * (1.0F - var32) + var13 * var16 * var32;
                  var14 = var14 * (1.0F - var32) + var14 * var16 * var32;
               }

               if (var12 > 1.0F) {
                  var12 = 1.0F;
               }

               if (var13 > 1.0F) {
                  var13 = 1.0F;
               }

               if (var14 > 1.0F) {
                  var14 = 1.0F;
               }

               float var33 = this.bMr.aLB.clu;
               float var34 = 1.0F - var12;
               float var17 = 1.0F - var13;
               float var18 = 1.0F - var14;
               var34 = 1.0F - var34 * var34 * var34 * var34;
               var17 = 1.0F - var17 * var17 * var17 * var17;
               var18 = 1.0F - var18 * var18 * var18 * var18;
               var12 = var12 * (1.0F - var33) + var34 * var33;
               var13 = var13 * (1.0F - var33) + var17 * var33;
               var14 = var14 * (1.0F - var33) + var18 * var33;
               var12 = var12 * 0.96F + 0.03F;
               var13 = var13 * 0.96F + 0.03F;
               var14 = var14 * 0.96F + 0.03F;
               if (var12 > 1.0F) {
                  var12 = 1.0F;
               }

               if (var13 > 1.0F) {
                  var13 = 1.0F;
               }

               if (var14 > 1.0F) {
                  var14 = 1.0F;
               }

               if (var12 < 0.0F) {
                  var12 = 0.0F;
               }

               if (var13 < 0.0F) {
                  var13 = 0.0F;
               }

               if (var14 < 0.0F) {
                  var14 = 0.0F;
               }

               short var19 = 255;
               int var20 = (int)(var12 * 255.0F);
               int var21 = (int)(var13 * 255.0F);
               int var22 = (int)(var14 * 255.0F);
               this.bMR[var5] = 0xFF000000 | var20 << 16 | var21 << 8 | var22;
            }

            this.bMQ.Ox();
            this.bMT = false;
            this.bMr.bkU.akh();
         }
      }
   }

   public float b(r var1, float var2) {
      int var3 = var1.b(net.minecraft.potion.a.dkb).getDuration();
      return var3 > 200 ? 1.0F : 0.7F + bt.bx(((float)var3 - var2) * (float) Math.PI * 0.2F) * 0.3F;
   }

   public void a(float var1, long var2) {
      RawMouseInput.syncFocus();
      net.minecraft.src.a.caw = var1;
      this.Kd();
      boolean var4 = Display.isActive();
      if (!var4 && this.bMr.aLB.ckk && (!this.bMr.aLB.ckm || !Mouse.isButtonDown(1))) {
         if (d.BV() - this.bls > 500L) {
            this.bMr.By();
         }
      } else {
         this.bls = d.BV();
      }

      this.bMr.bkU.fb("mouse");
      if (var4 && d.bjJ && this.bMr.bkL && !Mouse.isInsideWindow()) {
         Mouse.setGrabbed(false);
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
         Mouse.setGrabbed(true);
      }

      xj var5 = (xj)this.e(xj.class);
      if (this.bMr.bkL && var4 && var5 != null && !var5.isEnabled()) {
         this.bMr.bkC.aug();
         float var6 = this.bMr.aLB.cjO * 0.6F + 0.2F;
         float var7 = var6 * var6 * var6 * 8.0F;
         float var8 = (float)((int)((float)this.bMr.bkC.dCF + bMA)) * var7;
         float var9 = (float)((int)((float)this.bMr.bkC.dCG + bMB)) * var7;
         byte var10 = 1;
         bMB = 0.0F;
         bMA = 0.0F;
         if (this.bMr.aLB.cjP) {
            var10 = -1;
         }

         if (this.bMr.aLB.clr) {
            this.bMD += var8;
            this.bME += var9;
            float var11 = var1 - this.bMH;
            this.bMH = var1;
            var8 = this.bMF * var11;
            var9 = this.bMG * var11;
         } else {
            this.bMD = 0.0F;
            this.bME = 0.0F;
         }

         dz var24 = new dz();
         hackclient.rise.a.a.e().d(var24);
         if (!var24.isCancelled()) {
            this.bMr.bki.q(var8, var9 * (float)var10);
         }
      }

      this.bMr.bkU.akh();
      if (!this.bMr.bkz) {
         bMp = this.bMr.aLB.cjR;
         int var19 = this.bMr.ka.getScaledWidth();
         int var20 = this.bMr.ka.getScaledHeight();
         int var21 = Mouse.getX() * var19 / this.bMr.bjX;
         int var22 = var20 - Mouse.getY() * var20 / this.bMr.bjY - 1;
         int var23 = this.bMr.aLB.cjT;
         if (this.bMr.bkd != null) {
            this.bMr.bkU.fb("level");
            int var25 = Math.min(d.Cu(), var23);
            var25 = Math.max(var25, 60);
            long var12 = System.nanoTime() - var2;
            long var14 = Math.max((long)(1000000000 / var25 / 4) - var12, 0L);
            this.b(var1, System.nanoTime() + var14);
            if (OpenGlHelper.bQG) {
               this.bMr.bke.Lp();
               if (this.bNk != null && this.bNo) {
                  GlStateManager.cR(5890);
                  GlStateManager.KH();
                  GlStateManager.KG();
                  this.bNk.aO(var1);
                  GlStateManager.KI();
               }

               this.bMr.Bi().aA(true);
            }

            this.bMP = System.nanoTime();
            this.bMr.bkU.fd("gui");
            this.aEY = ajf.a(this.aEY);
            this.bMr.bky.brs++;
            if (!this.bMr.aLB.clm || this.bMr.bkp != null) {
               this.bMr.bkr.Ka();
               GlStateManager.e(516, 0.1F);
               GlStateManager.h(770, 771, 1, 0);
               GlStateManager.KH();
               hackclient.rise.a.a.e().d(new ft(this.bMr.ka, var1));
               GlStateManager.KI();
               xp var16 = (xp)this.e(xp.class);
               if (var16 != null && !(Boolean)var16.arp.xq()) {
                  boolean var28 = false;
               } else {
                  boolean var10000 = true;
               }

               GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
               GlStateManager.Km();
               GlStateManager.uf();
               this.bMr.Bi().aA(false);
               this.aEY.RY();
               ajl.c(this.bMr.ka);
               GlStateManager.ap(0);
               if (this.bMr.aLB.clV && !this.bMr.aLB.bNq) {
                  net.minecraft.src.a.apG();
               }

               if (this.bMr.aLB.bNq) {
                  au.l(this.bMr.ka);
               }
            }

            this.bMr.bkU.akh();
         } else {
            GlStateManager.i(0, 0, this.bMr.bjX, this.bMr.bjY);
            GlStateManager.cR(5889);
            GlStateManager.KG();
            GlStateManager.cR(5888);
            GlStateManager.KG();
            this.Ka();
            this.bMP = System.nanoTime();
            TileEntityRendererDispatcher.cet.aLn = this.bMr.Cc();
            TileEntityRendererDispatcher.cet.brT = this.bMr.fontRendererObj;
         }

         if (this.bMr.bkp != null) {
            d.BL().bks.aX();
            GlStateManager.cQ(256);

            try {
               if (g.esm.aEm()) {
                  g.a(g.esm, new Object[]{this.bMr.bkp, var21, var22, var1});
               } else {
                  this.bMr.bkp.drawScreen(var21, var22, var1);
                  hackclient.rise.a.a.e().d(new fv());
               }
            } catch (Throwable var18) {
               net.minecraft.crash.a var27 = net.minecraft.crash.a.a(var18, "Rendering screen");
               i var13 = var27.eb("Screen render details");
               var13.a("Screen name", () -> this.bMr.bkp.getClass().getCanonicalName());
               var13.a("Mouse location", () -> String.format("Scaled: (%d, %d). Absolute: (%d, %d)", var21, var22, Mouse.getX(), Mouse.getY()));
               var13.a(
                  "Screen size",
                  () -> String.format(
                        "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d",
                        this.bMr.ka.getScaledWidth(),
                        this.bMr.ka.getScaledHeight(),
                        this.bMr.bjX,
                        this.bMr.bjY,
                        this.bMr.ka.getScaleFactor()
                     )
               );
               throw new cl(var27);
            }
         }
      }

      this.Ke();
      this.Kc();
      au.aCl();
      if (this.bMr.aLB.clU) {
         this.bMr.aLB.clo = true;
      }
   }

   private boolean JY() {
      Objects.requireNonNull(this);
      c var1 = this.bMr.Co();
      boolean var2 = var1 instanceof net.minecraft.entity.player.a && !this.bMr.aLB.clm;
      if (var2 && !((net.minecraft.entity.player.a)var1).cLJ.cNd) {
         co var3 = ((net.minecraft.entity.player.a)var1).acA();
         if (this.bMr.bkA != null && this.bMr.bkA.dCK == cf.dCO) {
            b var4 = this.bMr.bkA.dh();
            IBlockState var5 = this.bMr.bkd.L(var4);
            Block var6 = var5.dg();
            if (this.bMr.bjS.Im() == net.minecraft.world.ao.dHQ) {
               var2 = l.K(var5) && this.bMr.bkd.K(var4) instanceof ab;
            } else {
               var2 = var3 != null && (var3.K(var6) || var3.w(var6));
            }
         }
      }

      return var2;
   }

   private void aq(float var1) {
      if (this.bMr.aLB.bNq && !this.bMr.aLB.clm && !this.bMr.bki.acP() && !this.bMr.aLB.ckh) {
         c var2 = this.bMr.Co();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         GlStateManager.KA();
         GlStateManager.ao(false);
         GlStateManager.KH();
         GlStateManager.cR(5888);
         GlStateManager.KG();
         this.ao(var1);
         GlStateManager.j(0.0F, var2.getEyeHeight(), 0.0F);
         RenderGlobal.a(new net.minecraft.util.a(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
         RenderGlobal.a(new net.minecraft.util.a(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
         RenderGlobal.a(new net.minecraft.util.a(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
         GlStateManager.KI();
         GlStateManager.ao(true);
         GlStateManager.Kz();
         GlStateManager.ul();
      }
   }

   public void b(float var1, long var2) {
      this.ap(var1);
      if (this.bMr.Co() == null) {
         this.bMr.D(this.bMr.bki);
      }

      this.al(var1);
      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.a(this.bMr, var1, var2);
      }

      GlStateManager.Kq();
      GlStateManager.uf();
      GlStateManager.e(516, 0.1F);
      this.bMr.bkU.fb("center");
      aje.wG();

      try {
         if (this.bMr.aLB.cjR) {
            bMq = 0;
            GlStateManager.a(false, true, true, false);
            this.a(0, var1, var2);
            bMq = 1;
            GlStateManager.a(true, false, false, false);
            this.a(1, var1, var2);
            GlStateManager.a(true, true, true, false);
         } else {
            this.a(2, var1, var2);
         }
      } finally {
         aje.wH();
      }

      this.bMr.bkU.akh();
   }

   private void a(int var1, float var2, long var3) {
      boolean var5 = net.minecraft.src.a.aps();
      if (var5) {
         net.optifine.shaders.ah.b(var1, var2, var3);
      }

      RenderGlobal var6 = this.bMr.bke;
      net.minecraft.client.particle.c var7 = this.bMr.bkl;
      boolean var8 = this.JY();
      GlStateManager.Kt();
      this.bMr.bkU.fd("clear");
      if (var5) {
         net.optifine.shaders.ah.K(0, 0, this.bMr.bjX, this.bMr.bjY);
      } else {
         GlStateManager.i(0, 0, this.bMr.bjX, this.bMr.bjY);
      }

      this.as(var2);
      GlStateManager.cQ(16640);
      if (var5) {
         net.optifine.shaders.ah.aGr();
      }

      this.bMr.bkU.fd("camera");
      this.b(var2, var1);
      if (var5) {
         net.optifine.shaders.ah.ci(var2);
      }

      ActiveRenderInfo.a(this.bMr.bki, this.bMr.aLB.cln == 2);
      this.bMr.bkU.fd("frustum");
      ClippingHelper var9 = ClippingHelperImpl.NU();
      this.bMr.bkU.fd("culling");
      var9.qY = net.minecraft.src.a.aps() && !net.optifine.shaders.ah.aGf();
      Frustum var10 = new Frustum(var9);
      c var11 = this.bMr.Co();
      double var12 = var11.cvC + (var11.gW - var11.cvC) * (double)var2;
      double var14 = var11.cvD + (var11.gX - var11.cvD) * (double)var2 + (double)var11.getEyeHeight();
      double var16 = var11.cvE + (var11.gY - var11.cvE) * (double)var2;
      if (var5) {
         net.optifine.shaders.aj.a(var10, var12, var14, var16);
      } else {
         var10.setPosition(var12, var14, var16);
      }

      if ((net.minecraft.src.a.aoH() || net.minecraft.src.a.aoI() || net.minecraft.src.a.aoM()) && !net.optifine.shaders.ah.eBu) {
         this.d(-1, var2);
         this.bMr.bkU.fd("sky");
         GlStateManager.cR(5889);
         GlStateManager.KG();
         Project.gluPerspective(this.b(var2, true), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bNs);
         GlStateManager.cR(5888);
         if (var5) {
            net.optifine.shaders.ah.aGD();
         }

         var6.d(var2, var1);
         if (var5) {
            net.optifine.shaders.ah.aGG();
         }

         GlStateManager.cR(5889);
         GlStateManager.KG();
         Project.gluPerspective(this.b(var2, true), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bNs);
         GlStateManager.cR(5888);
      } else {
         GlStateManager.ul();
      }

      this.d(0, var2);
      GlStateManager.cP(7425);
      if (var11.gX + (double)var11.getEyeHeight() < 128.0 + (double)(this.bMr.aLB.clN * 128.0F)) {
         this.a(var6, var2, var1);
      }

      this.bMr.bkU.fd("prepareterrain");
      this.d(0, var2);
      this.bMr.Cc().a(TextureMap.cdc);
      RenderHelper.LR();
      this.bMr.bkU.fd("terrain_setup");
      this.a(var11, var2, var10, this.bMr.bki.DL());
      if (var5) {
         net.optifine.shaders.aj.a(var6, var11, (double)var2, var10, this.avc++, this.bMr.bki.DL());
      } else {
         var6.a(var11, (double)var2, var10, this.avc++, this.bMr.bki.DL());
      }

      if (var1 == 2 || var1 == 0) {
         this.bMr.bkU.fd("updatechunks");
         au.egd.if();
         this.bMr.bke.s(var3);
         au.egd.wJ();
      }

      this.bMr.bkU.fd("terrain");
      au.egg.if();
      if (this.bMr.aLB.clE && var1 > 0) {
         this.bMr.bkU.fd("finish");
         GL11.glFinish();
         this.bMr.bkU.fd("terrain");
      }

      GlStateManager.cR(5888);
      GlStateManager.KH();
      GlStateManager.Kk();
      if (var5) {
         net.optifine.shaders.aj.aHG();
      }

      var6.a(av.dBl, (double)var2, var1, var11);
      GlStateManager.uf();
      if (var5) {
         net.optifine.shaders.aj.aHH();
      }

      this.bMr.Cc().k(TextureMap.cdc).f(false, this.bMr.aLB.ccH > 0);
      var6.a(av.dBm, (double)var2, var1, var11);
      this.bMr.Cc().k(TextureMap.cdc).Ou();
      this.bMr.Cc().k(TextureMap.cdc).f(false, false);
      if (var5) {
         net.optifine.shaders.aj.aHI();
      }

      var6.a(av.dBn, (double)var2, var1, var11);
      this.bMr.Cc().k(TextureMap.cdc).Ou();
      if (var5) {
         net.optifine.shaders.aj.aHJ();
      }

      au.egg.wJ();
      GlStateManager.cP(7424);
      GlStateManager.e(516, 0.1F);
      GlStateManager.cR(5888);
      GlStateManager.KI();
      GlStateManager.KH();
      RenderHelper.LS();
      this.bMr.bkU.fd("entities");
      if (g.esF.aEm()) {
         g.a(g.esF, new Object[]{0});
      }

      var6.a(var11, var10, var2);
      if (g.esF.aEm()) {
         g.a(g.esF, new Object[]{-1});
      }

      RenderHelper.LR();
      this.JV();
      GlStateManager.cR(5888);
      GlStateManager.KI();
      GlStateManager.KH();
      if (this.bMr.bkA != null && var11.c(Material.bhT) && var8) {
         net.minecraft.entity.player.a var18 = (net.minecraft.entity.player.a)var11;
         GlStateManager.Kk();
         this.bMr.bkU.fd("outline");
         var6.a(var18, this.bMr.bkA, 0, var2);
         GlStateManager.uf();
      }

      GlStateManager.cR(5888);
      GlStateManager.KI();
      if (var8 && this.bMr.bkA != null && !var11.c(Material.bhT)) {
         net.minecraft.entity.player.a var19 = (net.minecraft.entity.player.a)var11;
         GlStateManager.Kk();
         this.bMr.bkU.fd("outline");
         if ((!g.esw.aEm() || !g.b(g.esw, new Object[]{var6, var19, this.bMr.bkA, 0, var19.VW(), var2})) && !this.bMr.aLB.clm) {
            var6.a(var19, this.bMr.bkA, 0, var2);
         }

         GlStateManager.uf();
      }

      if (!var6.bRz.isEmpty()) {
         this.bMr.bkU.fd("destroyProgress");
         GlStateManager.uk();
         GlStateManager.h(770, 1, 1, 0);
         this.bMr.Cc().k(TextureMap.cdc).f(false, false);
         var6.a(bNC, bND, var11, var2);
         this.bMr.Cc().k(TextureMap.cdc).Ou();
         GlStateManager.ul();
      }

      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.ul();
      Objects.requireNonNull(this);
      this.JW();
      this.bMr.bkU.fd("litParticles");
      if (var5) {
         net.optifine.shaders.ah.aGV();
      }

      RenderHelper.LR();
      this.d(0, var2);
      this.bMr.bkU.fd("particles");
      if (var5) {
         net.optifine.shaders.ah.aGW();
      }

      var7.b(var11, var2);
      if (var5) {
         net.optifine.shaders.ah.aGX();
      }

      this.JV();
      GlStateManager.ao(false);
      if (net.minecraft.src.a.aps()) {
         GlStateManager.ao(net.optifine.shaders.ah.aGc());
      }

      GlStateManager.Kt();
      this.bMr.bkU.fd("weather");
      if (var5) {
         net.optifine.shaders.ah.aGZ();
      }

      this.ar(var2);
      if (var5) {
         net.optifine.shaders.ah.aHa();
      }

      GlStateManager.ao(true);
      var6.d(var11, var2);
      if (var5) {
         net.optifine.shaders.aj.a(this, var2, var1);
         net.optifine.shaders.ah.aHb();
      }

      GlStateManager.ul();
      GlStateManager.Kt();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(516, 0.1F);
      this.d(0, var2);
      GlStateManager.uk();
      GlStateManager.ao(false);
      this.bMr.Cc().a(TextureMap.cdc);
      GlStateManager.cP(7425);
      this.bMr.bkU.fd("translucent");
      if (var5) {
         net.optifine.shaders.ah.aHc();
      }

      var6.a(av.dBo, (double)var2, var1, var11);
      if (var5) {
         net.optifine.shaders.ah.aHd();
      }

      if (g.esF.aEm()) {
         Objects.requireNonNull(this);
         RenderHelper.LS();
         this.bMr.bkU.fd("entities");
         g.a(g.esF, new Object[]{1});
         this.bMr.bke.a(var11, var10, var2);
         GlStateManager.h(770, 771, 1, 0);
         g.a(g.esF, new Object[]{-1});
         RenderHelper.LR();
      }

      GlStateManager.cP(7424);
      GlStateManager.ao(true);
      GlStateManager.Kt();
      GlStateManager.ul();
      GlStateManager.Ks();
      if (var11.gX + (double)var11.getEyeHeight() >= 128.0 + (double)(this.bMr.aLB.clN * 128.0F)) {
         this.bMr.bkU.fd("aboveClouds");
         this.a(var6, var2, var1);
      }

      if (g.esl.aEm()) {
         this.bMr.bkU.fd("forge_render_last");
         g.a(g.esl, new Object[]{var6, var2});
      }

      this.bMr.bkU.fd("hand");
      Objects.requireNonNull(this);
      if (!net.optifine.shaders.ah.eBu) {
         if (var5) {
            net.optifine.shaders.aj.b(this, var2, var1);
            net.optifine.shaders.ah.aGz();
         }

         GlStateManager.cQ(256);
         if (var5) {
            net.optifine.shaders.aj.c(this, var2, var1);
         } else {
            this.c(var2, var1);
         }

         this.aq(var2);
      }

      if (var5) {
         net.optifine.shaders.ah.aCc();
      }

      this.b(var2, 0);
      hackclient.rise.a.a.e().d(new fu(var2));
   }

   private void a(RenderGlobal var1, float var2, int var3) {
      if (this.bMr.aLB.bRR >= 4 && !net.minecraft.src.a.aod() && net.optifine.shaders.ah.b(this.bMr.aLB)) {
         this.bMr.bkU.fd("clouds");
         GlStateManager.cR(5889);
         GlStateManager.KG();
         Project.gluPerspective(this.b(var2, true), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bNs * 4.0F);
         GlStateManager.cR(5888);
         GlStateManager.KH();
         this.d(0, var2);
         var1.e(var2, var3);
         GlStateManager.Ks();
         GlStateManager.KI();
         GlStateManager.cR(5889);
         GlStateManager.KG();
         Project.gluPerspective(this.b(var2, true), (float)this.bMr.bjX / (float)this.bMr.bjY, 0.05F, this.bNs);
         GlStateManager.cR(5888);
      }
   }

   private void JZ() {
      float var1 = this.bMr.bkd.ca(1.0F);
      wl var2 = (wl)hackclient.rise.a.a.g().c(wl.class);
      if (var2 == null || !var2.lq()) {
         if (!net.minecraft.src.a.aoa()) {
            var1 /= 2.0F;
         }

         if (var1 != 0.0F && net.minecraft.src.a.aov()) {
            this.bMt.setSeed((long)this.bMw * 312987231L);
            c var3 = this.bMr.Co();
            net.minecraft.client.multiplayer.j var4 = this.bMr.bkd;
            b var5 = new b(var3);
            byte var6 = 10;
            double var7 = 0.0;
            double var9 = 0.0;
            double var11 = 0.0;
            int var13 = 0;
            int var14 = (int)(100.0F * var1 * var1);
            if (this.bMr.aLB.clx == 1) {
               var14 >>= 1;
            } else if (this.bMr.aLB.clx == 2) {
               var14 = 0;
            }

            for (int var15 = 0; var15 < var14; var15++) {
               b var16 = var4.aS(var5.C(this.bMt.nextInt(10) - this.bMt.nextInt(10), 0, this.bMt.nextInt(10) - this.bMt.nextInt(10)));
               net.minecraft.world.biome.j var17 = var4.aF(var16);
               b var18 = var16.arK();
               Block var19 = var4.L(var18).dg();
               if (var16.xg() <= var5.xg() + 10 && var16.xg() >= var5.xg() - 10 && var17.axJ() && var17.bi(var16) >= 0.15F) {
                  double var20 = this.bMt.nextDouble();
                  double var22 = this.bMt.nextDouble();
                  if (var19.xO() == Material.bhU) {
                     this.bMr
                        .bkd
                        .a(
                           as.dAx,
                           (double)var16.xf() + var20,
                           (double)((float)var16.xg() + 0.1F) - var19.yd(),
                           (double)var16.xj() + var22,
                           0.0,
                           0.0,
                           0.0,
                           new int[0]
                        );
                  } else if (var19.xO() != Material.bhM) {
                     var19.c(var4, var18);
                     if (this.bMt.nextInt(++var13) == 0) {
                        var7 = (double)var18.xf() + var20;
                        var9 = (double)((float)var18.xg() + 0.1F) + var19.ye() - 1.0;
                        var11 = (double)var18.xj() + var22;
                     }

                     this.bMr
                        .bkd
                        .a(
                           as.dAZ,
                           (double)var18.xf() + var20,
                           (double)((float)var18.xg() + 0.1F) + var19.ye(),
                           (double)var18.xj() + var22,
                           0.0,
                           0.0,
                           0.0,
                           new int[0]
                        );
                  }
               }
            }

            if (var13 > 0 && this.bMt.nextInt(3) < this.bMW++) {
               this.bMW = 0;
               if (var9 > (double)(var5.xg() + 1) && var4.aS(var5).xg() > bt.bL((float)var5.xg())) {
                  this.bMr.bkd.a(var7, var9, var11, "ambient.weather.rain", 0.1F, 0.5F, false);
               } else {
                  this.bMr.bkd.a(var7, var9, var11, "ambient.weather.rain", 0.2F, 1.0F, false);
               }
            }
         }
      }
   }

   protected void ar(float var1) {
      if (g.etg.aEm()) {
         ac var2 = this.bMr.bkd.dGB;
         Object var3 = g.g(var2, g.etg, new Object[0]);
         if (var3 != null) {
            g.a(var3, g.etq, new Object[]{var1, this.bMr.bkd, this.bMr});
            return;
         }
      }

      float var50 = this.bMr.bkd.ca(var1);
      if (var50 > 0.0F) {
         if (net.minecraft.src.a.aob()) {
            return;
         }

         this.JW();
         c var51 = this.bMr.Co();
         net.minecraft.client.multiplayer.j var4 = this.bMr.bkd;
         int var5 = bt.aI(var51.gW);
         int var6 = bt.aI(var51.gX);
         int var7 = bt.aI(var51.gY);
         GlStateManager.Ku();
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.e(516, 0.1F);
         double var8 = var51.cvC + (var51.gW - var51.cvC) * (double)var1;
         double var10 = var51.cvD + (var51.gX - var51.cvD) * (double)var1 + (double)var51.getEyeHeight();
         double var12 = var51.cvE + (var51.gY - var51.cvE) * (double)var1;
         int var14 = bt.aI(var10);
         byte var15 = 5;
         if (net.minecraft.src.a.aoa()) {
            var15 = 10;
         }

         byte var16 = -1;
         float var17 = (float)this.bMw + var1;
         bND.I(-var8, -var10, -var12);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         net.minecraft.util.g var18 = new net.minecraft.util.g();

         for (int var19 = var7 - var15; var19 <= var7 + var15; var19++) {
            for (int var20 = var5 - var15; var20 <= var5 + var15; var20++) {
               int var21 = (var19 - var7 + 16) * 32 + var20 - var5 + 16;
               double var22 = (double)this.bMX[var21] * 0.5;
               double var24 = (double)this.bMY[var21] * 0.5;
               var18.E(var20, 0, var19);
               net.minecraft.world.biome.j var26 = var4.aF(var18);
               if (var26.axJ() || var26.axI()) {
                  int var27 = var4.aS(var18).xg();
                  int var28 = var6 - var15;
                  int var29 = var6 + var15;
                  if (var28 < var27) {
                     var28 = var27;
                  }

                  if (var29 < var27) {
                     var29 = var27;
                  }

                  int var30 = Math.max(var27, var14);
                  if (var28 != var29) {
                     this.bMt.setSeed((long)(var20 * var20 * 3121 + var20 * 45238971 ^ var19 * var19 * 418711 + var19 * 13761));
                     var18.E(var20, var28, var19);
                     wl var31 = (wl)hackclient.rise.a.a.g().c(wl.class);
                     float var32 = var31.a(var18, var26);
                     if (var4.awb().g(var32, var27) >= 0.15F) {
                        if (var16 != 0) {
                           if (var16 >= 0) {
                              bNC.qu();
                           }

                           var16 = 0;
                           this.bMr.Cc().a(bMl);
                           bND.a(7, DefaultVertexFormats.cfb);
                        }

                        double var33 = (
                              (double)(this.bMw + var20 * var20 * 3121 + var20 * 45238971 + var19 * var19 * 418711 + var19 * 13761 & 31) + (double)var1
                           )
                           / 32.0
                           * (3.0 + this.bMt.nextDouble());
                        double var35 = (double)((float)var20 + 0.5F) - var51.gW;
                        double var37 = (double)((float)var19 + 0.5F) - var51.gY;
                        float var39 = bt.aG(var35 * var35 + var37 * var37) / (float)var15;
                        float var40 = ((1.0F - var39 * var39) * 0.5F + 0.5F) * var50;
                        var18.E(var20, var30, var19);
                        int var41 = var4.b(var18, 0);
                        int var42 = var41 >> 16 & 65535;
                        int var43 = var41 & 65535;
                        bND.H((double)var20 - var22 + 0.5, (double)var28, (double)var19 - var24 + 0.5)
                           .s(0.0, (double)var28 * 0.25 + var33)
                           .g(1.0F, 1.0F, 1.0F, var40)
                           .ac(var42, var43)
                           .Mj();
                        bND.H((double)var20 + var22 + 0.5, (double)var28, (double)var19 + var24 + 0.5)
                           .s(1.0, (double)var28 * 0.25 + var33)
                           .g(1.0F, 1.0F, 1.0F, var40)
                           .ac(var42, var43)
                           .Mj();
                        bND.H((double)var20 + var22 + 0.5, (double)var29, (double)var19 + var24 + 0.5)
                           .s(1.0, (double)var29 * 0.25 + var33)
                           .g(1.0F, 1.0F, 1.0F, var40)
                           .ac(var42, var43)
                           .Mj();
                        bND.H((double)var20 - var22 + 0.5, (double)var29, (double)var19 - var24 + 0.5)
                           .s(0.0, (double)var29 * 0.25 + var33)
                           .g(1.0F, 1.0F, 1.0F, var40)
                           .ac(var42, var43)
                           .Mj();
                     } else {
                        Color var52 = Color.WHITE;
                        cm var34 = bMm;
                        if (var31.isEnabled()) {
                           var52 = (Color)var31.anP.xq();
                           if (((aks)var31.ls().xq()).getName().equals("Light Snow")) {
                              var34 = bMn;
                           } else if (((aks)var31.ls().xq()).getName().equals("Nether Particles")) {
                              var34 = bMo;
                              var52 = new Color(220, 200, 230);
                           }
                        }

                        if (var16 != 1) {
                           if (var16 >= 0) {
                              bNC.qu();
                           }

                           var16 = 1;
                           this.bMr.Cc().a(var34);
                           bND.a(7, DefaultVertexFormats.cfb);
                        }

                        double var53 = (double)(((float)(this.bMw & 511) + var1) / 512.0F);
                        double var54 = this.bMt.nextDouble() + (double)var17 * 0.01 * (double)((float)this.bMt.nextGaussian());
                        double var55 = this.bMt.nextDouble() + (double)(var17 * (float)this.bMt.nextGaussian()) * 0.001;
                        double var56 = (double)((float)var20 + 0.5F) - var51.gW;
                        double var57 = (double)((float)var19 + 0.5F) - var51.gY;
                        float var45 = bt.aG(var56 * var56 + var57 * var57) / (float)var15;
                        float var46 = ((1.0F - var45 * var45) * 0.3F + 0.5F) * var50;
                        var18.E(var20, var30, var19);
                        int var47 = (var4.b(var18, 0) * 3 + 15728880) / 4;
                        int var48 = var47 >> 16 & 65535;
                        int var49 = var47 & 65535;
                        bND.H((double)var20 - var22 + 0.5, (double)var28, (double)var19 - var24 + 0.5)
                           .s(0.0 + var54, (double)var28 * 0.25 + var53 + var55)
                           .g((float)var52.getRed() / 255.0F, (float)var52.getGreen() / 255.0F, (float)var52.getBlue() / 255.0F, var46)
                           .ac(var48, var49)
                           .Mj();
                        bND.H((double)var20 + var22 + 0.5, (double)var28, (double)var19 + var24 + 0.5)
                           .s(1.0 + var54, (double)var28 * 0.25 + var53 + var55)
                           .g((float)var52.getRed() / 255.0F, (float)var52.getGreen() / 255.0F, (float)var52.getBlue() / 255.0F, var46)
                           .ac(var48, var49)
                           .Mj();
                        bND.H((double)var20 + var22 + 0.5, (double)var29, (double)var19 + var24 + 0.5)
                           .s(1.0 + var54, (double)var29 * 0.25 + var53 + var55)
                           .g((float)var52.getRed() / 255.0F, (float)var52.getGreen() / 255.0F, (float)var52.getBlue() / 255.0F, var46)
                           .ac(var48, var49)
                           .Mj();
                        bND.H((double)var20 - var22 + 0.5, (double)var29, (double)var19 - var24 + 0.5)
                           .s(0.0 + var54, (double)var29 * 0.25 + var53 + var55)
                           .g((float)var52.getRed() / 255.0F, (float)var52.getGreen() / 255.0F, (float)var52.getBlue() / 255.0F, var46)
                           .ac(var48, var49)
                           .Mj();
                     }
                  }
               }
            }
         }

         if (var16 >= 0) {
            bNC.qu();
         }

         bND.I(0.0, 0.0, 0.0);
         GlStateManager.Kt();
         GlStateManager.ul();
         GlStateManager.e(516, 0.1F);
         this.JV();
      }
   }

   public void Ka() {
      cz var1 = this.bMr.ka;
      GlStateManager.cQ(256);
      GlStateManager.cR(5889);
      GlStateManager.KG();
      GlStateManager.e(0.0, var1.Hc(), var1.Hd(), 0.0, 1000.0, 3000.0);
      GlStateManager.cR(5888);
      GlStateManager.KG();
      GlStateManager.j(0.0F, 0.0F, -2000.0F);
   }

   private void as(float var1) {
      net.minecraft.client.multiplayer.j var2 = this.bMr.bkd;
      c var3 = this.bMr.Co();
      float var4 = 0.25F + 0.75F * (float)this.bMr.aLB.bRR / 32.0F;
      var4 = 1.0F - (float)Math.pow((double)var4, 0.25);
      da var5 = var2.i(this.bMr.Co(), var1);
      var5 = s.b(var5, var2, this.bMr.Co(), var1);
      float var6 = (float)var5.dDW;
      float var7 = (float)var5.dDX;
      float var8 = (float)var5.dDY;
      da var9 = var2.bW(var1);
      var9 = s.a(var9, var2, this.bMr.Co(), var1);
      this.bNa = (float)var9.dDW;
      this.bNb = (float)var9.dDX;
      this.bNc = (float)var9.dDY;
      if (this.bMr.aLB.bRR >= 4) {
         double var10 = -1.0;
         da var12 = bt.bx(var2.bU(var1)) > 0.0F ? new da(-1.0, 0.0, 0.0) : new da(1.0, 0.0, 0.0);
         float var13 = (float)var3.O(var1).t(var12);
         if (var13 < 0.0F) {
            var13 = 0.0F;
         }

         if (var13 > 0.0F) {
            float[] var14 = var2.dGB.A(var2.bT(var1), var1);
            if (var14 != null) {
               var13 *= var14[3];
               this.bNa = this.bNa * (1.0F - var13) + var14[0] * var13;
               this.bNb = this.bNb * (1.0F - var13) + var14[1] * var13;
               this.bNc = this.bNc * (1.0F - var13) + var14[2] * var13;
            }
         }
      }

      this.bNa = this.bNa + (var6 - this.bNa) * var4;
      this.bNb = this.bNb + (var7 - this.bNb) * var4;
      this.bNc = this.bNc + (var8 - this.bNc) * var4;
      float var22 = var2.ca(var1);
      if (var22 > 0.0F) {
         float var11 = 1.0F - var22 * 0.5F;
         float var24 = 1.0F - var22 * 0.4F;
         this.bNa *= var11;
         this.bNb *= var11;
         this.bNc *= var24;
      }

      float var23 = var2.bY(var1);
      if (var23 > 0.0F) {
         float var25 = 1.0F - var23 * 0.5F;
         this.bNa *= var25;
         this.bNb *= var25;
         this.bNc *= var25;
      }

      Block var26 = ActiveRenderInfo.a(this.bMr.bkd, var3, var1);
      if (this.bMM) {
         da var28 = var2.bV(var1);
         this.bNa = (float)var28.dDW;
         this.bNb = (float)var28.dDX;
         this.bNc = (float)var28.dDY;
      } else if (var26.xO() == Material.bhT) {
         float var29 = (float)net.minecraft.enchantment.l.R(var3) * 0.2F;
         var29 = net.minecraft.src.a.F(var29, 0.0F, 0.6F);
         if (var3 instanceof r && ((r)var3).a(net.minecraft.potion.a.djY)) {
            var29 = var29 * 0.3F + 0.6F;
         }

         this.bNa = 0.02F + var29;
         this.bNb = 0.02F + var29;
         this.bNc = 0.2F + var29;
         da var33 = s.a(this.bMr.bkd, this.bMr.Co().gW, this.bMr.Co().gX + 1.0, this.bMr.Co().gY);
         if (var33 != null) {
            this.bNa = (float)var33.dDW;
            this.bNb = (float)var33.dDX;
            this.bNc = (float)var33.dDY;
         }
      } else if (var26.xO() == Material.bhU) {
         this.bNa = 0.6F;
         this.bNb = 0.1F;
         this.bNc = 0.0F;
         da var31 = s.b(this.bMr.bkd, this.bMr.Co().gW, this.bMr.Co().gX + 1.0, this.bMr.Co().gY);
         if (var31 != null) {
            this.bNa = (float)var31.dDW;
            this.bNb = (float)var31.dDX;
            this.bNc = (float)var31.dDY;
         }
      }

      float var32 = this.bNd + (this.bNe - this.bNd) * var1;
      this.bNa *= var32;
      this.bNb *= var32;
      this.bNc *= var32;
      double var34 = (var3.cvD + (var3.gX - var3.cvD) * (double)var1) * var2.dGB.awO();
      if (var3 instanceof r && ((r)var3).a(net.minecraft.potion.a.dka)) {
         int var16 = ((r)var3).b(net.minecraft.potion.a.dka).getDuration();
         if (var16 < 20) {
            var34 *= (double)(1.0F - (float)var16 / 20.0F);
         } else {
            var34 = 0.0;
         }
      }

      if (var34 < 1.0) {
         if (var34 < 0.0) {
            var34 = 0.0;
         }

         var34 *= var34;
         this.bNa = (float)((double)this.bNa * var34);
         this.bNb = (float)((double)this.bNb * var34);
         this.bNc = (float)((double)this.bNc * var34);
      }

      if (this.bMK > 0.0F) {
         float var36 = this.bML + (this.bMK - this.bML) * var1;
         this.bNa = this.bNa * (1.0F - var36) + this.bNa * 0.7F * var36;
         this.bNb = this.bNb * (1.0F - var36) + this.bNb * 0.6F * var36;
         this.bNc = this.bNc * (1.0F - var36) + this.bNc * 0.6F * var36;
      }

      if (var3 instanceof r && ((r)var3).a(net.minecraft.potion.a.dkb)) {
         float var37 = this.b((r)var3, var1);
         float var17 = 1.0F / this.bNa;
         if (var17 > 1.0F / this.bNb) {
            var17 = 1.0F / this.bNb;
         }

         if (var17 > 1.0F / this.bNc) {
            var17 = 1.0F / this.bNc;
         }

         if (Float.isInfinite(var17)) {
            var17 = Math.nextAfter(var17, 0.0);
         }

         this.bNa = this.bNa * (1.0F - var37) + this.bNa * var17 * var37;
         this.bNb = this.bNb * (1.0F - var37) + this.bNb * var17 * var37;
         this.bNc = this.bNc * (1.0F - var37) + this.bNc * var17 * var37;
      }

      if (this.bMr.aLB.cjR) {
         float var38 = (this.bNa * 30.0F + this.bNb * 59.0F + this.bNc * 11.0F) / 100.0F;
         float var40 = (this.bNa * 30.0F + this.bNb * 70.0F) / 100.0F;
         float var18 = (this.bNa * 30.0F + this.bNc * 70.0F) / 100.0F;
         this.bNa = var38;
         this.bNb = var40;
         this.bNc = var18;
      }

      if (g.eqS.aEm()) {
         Object var39 = g.b(g.eqS, new Object[]{this, var3, var26, var1, this.bNa, this.bNb, this.bNc});
         g.E(var39);
         this.bNa = g.a(var39, g.eqT, this.bNa);
         this.bNb = g.a(var39, g.eqU, this.bNb);
         this.bNc = g.a(var39, g.eqV, this.bNc);
      }

      net.optifine.shaders.ah.n(this.bNa, this.bNb, this.bNc, 0.0F);
   }

   private void d(int var1, float var2) {
      this.bNr = false;
      c var3 = this.bMr.Co();
      GL11.glFog(2918, this.b(this.bNa, this.bNb, this.bNc, 1.0F));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      Block var4 = ActiveRenderInfo.a(this.bMr.bkd, var3, var2);
      float var5 = -1.0F;
      if (g.esr.aEm()) {
         var5 = g.d(g.esr, new Object[]{this, var3, var4, var2, 0.1F});
      }

      if (var5 >= 0.0F) {
         GlStateManager.at(var5);
      } else if (var3 instanceof r && ((r)var3).a(net.minecraft.potion.a.dka)) {
         float var9 = 5.0F;
         int var10 = ((r)var3).b(net.minecraft.potion.a.dka).getDuration();
         if (var10 < 20) {
            var9 = 5.0F + (this.bMu - 5.0F) * (1.0F - (float)var10 / 20.0F);
         }

         GlStateManager.cK(9729);
         if (var1 == -1) {
            GlStateManager.au(0.0F);
            GlStateManager.av(var9 * 0.8F);
         } else {
            GlStateManager.au(var9 * 0.25F);
            GlStateManager.av(var9);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance && net.minecraft.src.a.anT()) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.bMM) {
         GlStateManager.cK(2048);
         GlStateManager.at(0.1F);
      } else if (var4.xO() == Material.bhT) {
         GlStateManager.cK(2048);
         float var6 = net.minecraft.src.a.aoQ() ? 0.02F : 0.1F;
         if (var3 instanceof r && ((r)var3).a(net.minecraft.potion.a.djY)) {
            GlStateManager.at(0.01F);
         } else {
            float var7 = 0.1F - (float)net.minecraft.enchantment.l.R(var3) * 0.03F;
            GlStateManager.at(net.minecraft.src.a.F(var7, 0.0F, var6));
         }
      } else if (var4.xO() == Material.bhU) {
         GlStateManager.cK(2048);
         GlStateManager.at(2.0F);
      } else {
         float var8 = this.bMu;
         this.bNr = true;
         GlStateManager.cK(9729);
         if (var1 == -1) {
            GlStateManager.au(0.0F);
            GlStateManager.av(var8);
         } else {
            GlStateManager.au(var8 * net.minecraft.src.a.anX());
            GlStateManager.av(var8);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            if (net.minecraft.src.a.anT()) {
               GL11.glFogi(34138, 34139);
            }

            if (net.minecraft.src.a.anU()) {
               GL11.glFogi(34138, 34140);
            }
         }

         if (this.bMr.bkd.dGB.aR((int)var3.gW, (int)var3.gY)) {
            GlStateManager.au(var8 * 0.05F);
            GlStateManager.av(var8);
         }

         if (g.esx.aEm()) {
            g.a(g.esx, new Object[]{this, var3, var4, var2, var1, var8});
         }
      }

      GlStateManager.Kn();
      GlStateManager.Kr();
      GlStateManager.Q(1028, 4608);
   }

   private FloatBuffer b(float var1, float var2, float var3, float var4) {
      if (net.minecraft.src.a.aps()) {
         net.optifine.shaders.ah.N(var1, var2, var3);
      }

      this.bMZ.clear();
      this.bMZ.put(var1).put(var2).put(var3).put(var4);
      this.bMZ.flip();
      return this.bMZ;
   }

   public cx Kb() {
      return this.bMv;
   }

   private void Kc() {
      this.bNw = 0;
      if (!net.minecraft.src.a.apy() || !net.minecraft.src.a.apx()) {
         this.bNt = 0L;
         this.bNu = 0;
      } else if (this.bMr.BR()) {
         IntegratedServer var1 = this.bMr.BS();
         if (var1 != null) {
            boolean var2 = this.bMr.Ci();
            if (!var2 && !(this.bMr.bkp instanceof net.minecraft.client.gui.r)) {
               if (this.bNv > 0) {
                  au.egh.if();
                  net.minecraft.src.a.k((long)this.bNv);
                  au.egh.wJ();
                  this.bNw = this.bNv;
               }

               long var3 = System.nanoTime() / 1000000L;
               if (this.bNt != 0L && this.bNu != 0) {
                  long var5 = var3 - this.bNt;
                  if (var5 < 0L) {
                     this.bNt = var3;
                     var5 = 0L;
                  }

                  if (var5 >= 50L) {
                     this.bNt = var3;
                     int var7 = var1.amu();
                     int var8 = var7 - this.bNu;
                     if (var8 < 0) {
                        this.bNu = var7;
                        var8 = 0;
                     }

                     if (var8 < 1 && this.bNv < 100) {
                        this.bNv += 2;
                     }

                     if (var8 > 1 && this.bNv > 0) {
                        this.bNv--;
                     }

                     this.bNu = var7;
                  }
               } else {
                  this.bNt = var3;
                  this.bNu = var1.amu();
                  this.bNy = 1.0F;
                  this.bNx = 50.0F;
               }
            } else {
               if (this.bMr.bkp instanceof net.minecraft.client.gui.r) {
                  net.minecraft.src.a.k(20L);
               }

               this.bNt = 0L;
               this.bNu = 0;
            }
         }
      }
   }

   private void Kd() {
      net.optifine.as.aCe();
      if (!this.OA) {
         ak.aKj();
         if (net.minecraft.src.a.apI() == 64 && net.minecraft.src.a.apJ() == 32) {
            net.minecraft.src.a.cq(true);
         }

         this.OA = true;
      }

      net.minecraft.src.a.apE();
      net.minecraft.client.multiplayer.j var1 = this.bMr.bkd;
      if (var1 != null) {
         if (net.minecraft.src.a.apu() != null) {
            String var2 = "HD_U".replace("HD_U", "HD Ultra").replace("L", "Light");
            String var3 = var2 + " " + net.minecraft.src.a.apu();
            net.minecraft.util.s var4 = new net.minecraft.util.s(I18n.b("of.message.newVersion", new Object[]{"§n" + var3 + "§r"}));
            var4.a(new v().a(new net.minecraft.event.a(net.minecraft.event.b.cNY, "https://optifine.net/downloads")));
            this.bMr.bky.Fk().c(var4);
            net.minecraft.src.a.fS(null);
         }

         if (net.minecraft.src.a.apK()) {
            net.minecraft.src.a.cq(false);
            net.minecraft.util.s var5 = new net.minecraft.util.s(I18n.b("of.message.java64Bit", new Object[0]));
            this.bMr.bky.Fk().c(var5);
         }
      }

      if (this.bMr.bkp instanceof am) {
         this.a((am)this.bMr.bkp);
      }

      if (this.bNp != var1) {
         bd.a(this.bNp, var1);
         net.minecraft.src.a.anM();
         this.bNt = 0L;
         this.bNu = 0;
         this.bNp = var1;
      }

      if (!this.cA(net.optifine.shaders.ah.eGy)) {
         net.optifine.shaders.ah.eGy = 0;
      }

      if (this.bMr.bkp != null && this.bMr.bkp.getClass() == f.class) {
         this.bMr.a(new net.optifine.gui.c((f)this.bMr.bkp));
      }

      ajh.c(this.bMr.Bi());
   }

   private void Ke() {
      if (this.bMr.bkd != null && net.minecraft.src.a.apV() && net.optifine.util.ao.f("CheckGlErrorFrameFinish", 10000L)) {
         int var1 = GlStateManager.KL();
         if (var1 != 0 && net.optifine.as.aX(var1)) {
            String var2 = net.minecraft.src.a.hi(var1);
            net.minecraft.util.s var3 = new net.minecraft.util.s(I18n.b("of.message.openglError", new Object[]{var1, var2}));
            this.bMr.bky.Fk().c(var3);
         }
      }
   }

   private void a(am var1) {
      try {
         String var2 = null;
         Calendar var3 = Calendar.getInstance();
         var3.setTime(new Date());
         int var4 = var3.get(5);
         int var5 = var3.get(2) + 1;
         if (var4 == 8 && var5 == 4) {
            var2 = "Happy birthday, OptiFine!";
         }

         if (var4 == 14 && var5 == 8) {
            var2 = "Happy birthday, sp614x!";
         }

         if (var2 == null) {
            return;
         }

         g.a(var1, g.euC, var2);
      } catch (Throwable var6) {
      }
   }

   public boolean cA(int var1) {
      if (!OpenGlHelper.Lk()) {
         return false;
      } else if (this.bNk != null && this.bNk != this.bNz[2] && this.bNk != this.bNz[4]) {
         return true;
      } else if (var1 != 2 && var1 != 4) {
         if (this.bNk != null) {
            this.bNk.Sf();
            this.bNk = null;
         }

         return true;
      } else if (this.bNk != null && this.bNk == this.bNz[var1]) {
         return true;
      } else if (this.bMr.bkd == null) {
         return true;
      } else {
         this.h(new cm("shaders/post/fxaa_of_" + var1 + "x.json"));
         this.bNz[var1] = this.bNk;
         return this.bNo;
      }
   }

   private void a(c var1, float var2, ICamera var3, boolean var4) {
      int var5 = 201435902;
      if (this.bNA) {
         this.bNA = false;
         this.a(var1, (double)var2, var3, var4);
         this.bMr.bky.Fk().bF(201435902);
      }

      if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(38)) {
         if (this.bMr.bkp != null) {
            return;
         }

         this.bNA = true;
         net.minecraft.util.s var6 = new net.minecraft.util.s(I18n.b("of.message.loadingVisibleChunks", new Object[0]));
         this.bMr.bky.Fk().a(var6, 201435902);
      }
   }

   private void a(c var1, double var2, ICamera var4, boolean var5) {
      int var6 = this.bMr.aLB.cmb;
      boolean var7 = this.bMr.aLB.clG;

      try {
         this.bMr.aLB.cmb = 1000;
         this.bMr.aLB.clG = false;
         RenderGlobal var8 = net.minecraft.src.a.aoD();
         int var9 = var8.LK();
         long var10 = System.currentTimeMillis();
         net.minecraft.src.a.fQ("Loading visible chunks");
         long var12 = System.currentTimeMillis() + 5000L;
         int var14 = 0;

         boolean var15;
         do {
            var15 = false;
            var8.bSf = true;
            var8.a(var1, var2, var4, this.avc++, var5);

            for (int var16 = 0; var16 < 100; var16++) {
               if (!var8.LE()) {
                  var15 = true;
               }

               var14 += var8.LL();

               while (!var8.LE()) {
                  var8.s(System.nanoTime() + 1000000000L);
               }

               var14 -= var8.LL();
               if (!var15) {
                  break;
               }
            }

            if (var8.LK() != var9) {
               var15 = true;
               var9 = var8.LK();
            }

            if (System.currentTimeMillis() > var12) {
               net.minecraft.src.a.co("Chunks loaded: " + var14);
               var12 = System.currentTimeMillis() + 5000L;
            }
         } while (var15);

         net.minecraft.src.a.co("Chunks loaded: " + var14);
         net.minecraft.src.a.co("Finished loading visible chunks");
         RenderChunk.bWN = 0;
      } finally {
         this.bMr.aLB.cmb = var6;
         this.bMr.aLB.clG = var7;
      }
   }
}
