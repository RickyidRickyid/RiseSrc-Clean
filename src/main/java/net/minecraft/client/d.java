package net.minecraft.client;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.viaversion.viabackwards.protocol.v1_20_3to1_20_2.Protocol1_20_3To1_20_2;
import com.viaversion.viabackwards.protocol.v1_21_2to1_21.Protocol1_21_2To1_21;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundConfigurationPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.viamcp.ViaMCP;
import de.florianmichael.viamcp.fixes.AttackOrder;
import hackclient.rise.ChatUtil;
import hackclient.rise.Event_dr;
import hackclient.rise.Event_dw;
import hackclient.rise.Event_dx;
import hackclient.rise.Event_eb;
import hackclient.rise.Event_er;
import hackclient.rise.Event_ff;
import hackclient.rise.FreeLookModule;
import hackclient.rise.RenderUtil;
import hackclient.rise.RiseFontRenderer;
import hackclient.rise.ScreenResizeEvent;
import hackclient.rise.adx;
import hackclient.rise.aeb;
import hackclient.rise.ahk;
import hackclient.rise.bu;
import hackclient.rise.ex;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.MusicTicker$MusicType;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.aa;
import net.minecraft.client.gui.an;
import net.minecraft.client.gui.aq;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.ci;
import net.minecraft.client.gui.x;
import net.minecraft.client.gui.z;
import net.minecraft.client.gui.inventory.q;
import net.minecraft.client.multiplayer.j;
import net.minecraft.client.network.h;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.resources.ResourceIndex;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.crash.i;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.n;
import net.minecraft.entity.item.k;
import net.minecraft.entity.item.t;
import net.minecraft.entity.player.g;
import net.minecraft.init.Bootstrap;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.nbt.v;
import net.minecraft.network.r;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.stats.m;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ax;
import net.minecraft.util.bh;
import net.minecraft.util.bt;
import net.minecraft.util.bz;
import net.minecraft.util.cb;
import net.minecraft.util.cd;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.util.cl;
import net.minecraft.util.co;
import net.minecraft.util.cp;
import net.minecraft.util.cv;
import net.minecraft.util.cy;
import net.minecraft.util.cz;
import net.minecraft.world.ad;
import net.minecraft.world.ae;
import net.minecraft.world.storage.o;
import net.optifine.au;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class d implements ahk, net.minecraft.profiler.a, bh {
   private static final Logger bjH = LogManager.getLogger();
   private static final ResourceLocation bjI = new ResourceLocation("textures/gui/title/mojang.png");
   public static final boolean bjJ = cy.auB() == cz.dDT;
   public boolean bjK = false;
   public static byte[] bjL = new byte[10485760];
   private static final List<DisplayMode> bjM = Lists.newArrayList(new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
   private final File bjN;
   private final PropertyMap bjO;
   private final PropertyMap bjP;
   private net.minecraft.client.multiplayer.f bjQ;
   public TextureManager aLn;
   private static d bjR;
   public net.minecraft.client.multiplayer.d bjS;
   private boolean bjT;
   private boolean bjU = false;
   private boolean bjV;
   private net.minecraft.crash.a bjW;
   public int bjX;
   public int bjY;
   private boolean bjZ = false;
   public cv bka = new cv(20.0F);
   public List<Runnable> bkb = new ArrayList<>();
   private final net.minecraft.profiler.b bkc = new net.minecraft.profiler.b("client", this, MinecraftServer.amz());
   public j bkd;
   public RenderGlobal bke;
   private RenderManager bkf;
   private RenderItem bkg;
   private ItemRenderer bkh;
   public net.minecraft.client.entity.c bki;
   public Entity bkj;
   public Entity bkk;
   public net.minecraft.client.particle.c bkl;
   public cp bkm;
   private boolean bkn;
   public RiseFontRenderer fontRendererObj;
   public RiseFontRenderer bko;
   public bp bkp;
   public c bkq;
   public EntityRenderer bkr;
   public rip.vantage.commons.util.time.a bks = new rip.vantage.commons.util.time.a();
   public int bkt;
   private int bku;
   private int bkv;
   public IntegratedServer bkw;
   public net.minecraft.client.gui.achievement.a bkx;
   public z bky;
   public boolean bkz;
   public ce bkA;
   public rip.vantage.commons.util.time.a bkB = new rip.vantage.commons.util.time.a();
   public net.minecraft.client.settings.a aLB;
   public cb bkC;
   public final File bkD;
   private final File bkE;
   private final String bkF;
   private final Proxy bkG;
   private net.minecraft.world.storage.c bkH;
   private static int bkI;
   public int bkJ;
   private String fc;
   private int bkK;
   public boolean bkL;
   long bjD = BV();
   private int bkM;
   public final ax bkN = new ax();
   long bkO = System.nanoTime();
   private final long bkP = System.currentTimeMillis();
   private final boolean bkQ;
   private final boolean bkR;
   private r bkS;
   public boolean bkT;
   public final net.minecraft.profiler.d bkU = new net.minecraft.profiler.d();
   private long bkV = -1L;
   private IReloadableResourceManager bkW;
   private final IMetadataSerializer bkX = new IMetadataSerializer();
   private final List<IResourcePack> bkY = Lists.newArrayList();
   private final DefaultResourcePack bkZ;
   private ResourcePackRepository bla;
   private LanguageManager blb;
   private net.minecraft.client.shader.a blc;
   private TextureMap bld;
   private SoundHandler ble;
   private MusicTicker blf;
   private ResourceLocation blg;
   private final MinecraftSessionService blh;
   private SkinManager bli;
   private final Queue<FutureTask<?>> blj = Queues.newArrayDeque();
   private final Thread blk = Thread.currentThread();
   private ModelManager bll;
   private BlockRendererDispatcher blm;
   volatile boolean bln = true;
   public String blo = "";
   public boolean blp = true;
   long blq = BV();
   int blr;
   long bls = -1L;
   private String blt = "root";
   public ScaledResolution ka;

   public d(net.minecraft.client.main.a var1) {
      bjR = this;
      this.bkD = var1.bBk.bBr;
      this.bkE = var1.bBk.bBt;
      this.bjN = var1.bBk.bBs;
      this.bkF = var1.bBl.bBw;
      this.bjO = var1.bBi.bBA;
      this.bjP = var1.bBi.bBB;
      this.bkZ = new DefaultResourcePack(new ResourceIndex(var1.bBk.bBt, var1.bBk.bBu).Qg());
      this.bkG = var1.bBi.bBC == null ? Proxy.NO_PROXY : var1.bBi.bBC;
      this.blh = new YggdrasilAuthenticationService(var1.bBi.bBC, UUID.randomUUID().toString()).createMinecraftSessionService();
      this.bkm = var1.bBi.bBz;
      bjH.info("Setting user: " + this.bkm.bX());
      bjH.info("(Session ID is " + this.bkm.aup() + ")");
      this.bkR = var1.bBl.bBv;
      this.bjX = var1.bBj.bBn > 0 ? var1.bBj.bBn : 1;
      this.bjY = var1.bBj.bBo > 0 ? var1.bBj.bBo : 1;
      this.bku = var1.bBj.bBn;
      this.bkv = var1.bBj.bBo;
      this.bjT = var1.bBj.bBp;
      this.bkQ = Bh();
      this.bkw = new IntegratedServer(this);
      this.ka = new ScaledResolution(this);
      if (var1.bBm.bBx != null) {
         this.fc = var1.bBm.bBx;
         this.bkK = var1.bBm.bBy;
      }

      ImageIO.setUseCache(false);
      Bootstrap.a();
   }

   private String Bb() {
      Map var1 = System.getenv();
      return var1.containsKey("COMPUTERNAME") ? (String)var1.get("COMPUTERNAME") : var1.getOrDefault("HOSTNAME", "Unknown Computer");
   }

   List t(String var1, int var2) {
      ArrayList var3 = new ArrayList();
      int var4 = 0;

      while (var4 < var1.length()) {
         var3.add(var1.substring(var4, Math.min(var4 + var2, var1.length())));
         var4 += var2;
      }

      return var3;
   }

   public void cB(String var1) {
   }

   public void run() {
      this.bln = true;

      try {
         this.Bc();
      } catch (Throwable var11) {
         net.minecraft.crash.a var2 = net.minecraft.crash.a.a(var11, "Initializing game");
         var2.eb("Initialization");
         this.b(this.c(var2));
         return;
      }

      try {
         while (this.bln) {
            if (this.bjV && this.bjW != null) {
               this.cB(this.bjW.Tu());
               this.b(this.bjW);
            } else {
               try {
                  this.Bp();
               } catch (OutOfMemoryError var10) {
                  this.Bu();
                  this.a(new an());
                  System.gc();
               }
            }
         }

         return;
      } catch (bz var12) {
      } catch (cl var13) {
         this.c(var13.aul());
         this.Bu();
         bjH.fatal("Reported exception thrown!", (Throwable)var13);
         this.b(var13.aul());
      } catch (Throwable var14) {
         net.minecraft.crash.a var16 = this.c(new net.minecraft.crash.a("Unexpected error", var14));
         this.cB(var16.Tu());
         this.Bu();
         bjH.fatal("Unreported exception thrown!", var14);
         this.b(var16);
      } finally {
         this.Bo();
      }
   }

   private void Bc() {
      this.aLB = new net.minecraft.client.settings.a(this, this.bkD);
      this.bkY.add(this.bkZ);
      this.Bj();
      if (this.aLB.cko > 0 && this.aLB.ckn > 0) {
         this.bjX = this.aLB.ckn;
         this.bjY = this.aLB.cko;
      }

      bjH.info("LWJGL Version: " + Sys.getVersion());
      this.Bg();
      this.Bf();
      this.Be();
      OpenGlHelper.Lc();
      this.blc = new net.minecraft.client.shader.a(this.bjX, this.bjY, true);
      this.blc.i(0.0F, 0.0F, 0.0F, 0.0F);
      this.Bd();
      this.bla = new ResourcePackRepository(this.bjN, new File(this.bkD, "server-resource-packs"), this.bkZ, this.bkX, this.aLB);
      this.bkW = new SimpleReloadableResourceManager(this.bkX);
      this.blb = new LanguageManager(this.bkX, this.aLB.cly);
      this.bkW.a(this.blb);
      this.Bl();
      this.aLn = new TextureManager(this.bkW);
      this.bkW.a(this.aLn);
      this.a(this.aLn);
      this.bli = new SkinManager(this.aLn, new File(this.bkE, "skins"), this.blh);
      this.bkH = new net.minecraft.world.chunk.storage.b(new File(this.bkD, "saves"));
      this.ble = new SoundHandler(this.bkW, this.aLB);
      this.bkW.a(this.ble);
      this.blf = new MusicTicker(this);
      this.fontRendererObj = new RiseFontRenderer(this.aLB, new ResourceLocation("textures/font/ascii.png"), this.aLn, false);
      if (this.aLB.cly != null) {
         this.fontRendererObj.D(this.Bk());
         this.fontRendererObj.E(this.blb.Qc());
      }

      this.bko = new RiseFontRenderer(this.aLB, new ResourceLocation("textures/font/ascii_sga.png"), this.aLn, false);
      this.bkW.a(this.fontRendererObj);
      this.bkW.a(this.bko);
      this.bkW.a(new GrassColorReloadListener());
      this.bkW.a(new FoliageColorReloadListener());
      net.minecraft.stats.b.drU.a(var1 -> {
         try {
            return String.format(var1, net.minecraft.client.settings.a.dY(this.aLB.ckR.cO()));
         } catch (Exception var3) {
            return "Error: " + var3.getLocalizedMessage();
         }
      });
      this.bkC = new cb();
      this.cC("Pre startup");
      GlStateManager.Kz();
      GlStateManager.cP(7425);
      GlStateManager.an(1.0);
      GlStateManager.Kq();
      GlStateManager.cJ(515);
      GlStateManager.uf();
      GlStateManager.e(516, 0.1F);
      GlStateManager.cL(1029);
      GlStateManager.cR(5889);
      GlStateManager.KG();
      GlStateManager.cR(5888);
      this.cC("Startup");
      this.bld = new TextureMap("textures");
      this.bld.dK(this.aLB.ccH);
      this.aLn.a(TextureMap.cdc, (ITickableTextureObject)this.bld);
      this.aLn.a(TextureMap.cdc);
      this.bld.e(false, this.aLB.ccH > 0);
      this.bll = new ModelManager(this.bld);
      this.bkW.a(this.bll);
      this.bkg = new RenderItem(this.aLn, this.bll);
      this.bkf = new RenderManager(this.aLn, this.bkg);
      this.bkh = new ItemRenderer(this);
      this.bkW.a(this.bkg);
      this.bkr = new EntityRenderer(this, this.bkW);
      this.bkW.a(this.bkr);
      this.blm = new BlockRendererDispatcher(this.bll.JK(), this.aLB);
      this.bkW.a(this.blm);
      this.bke = new RenderGlobal(this);
      this.bkW.a(this.bke);
      this.bkx = new net.minecraft.client.gui.achievement.a(this);
      GlStateManager.i(0, 0, this.bjX, this.bjY);
      this.bkl = new net.minecraft.client.particle.c(this.bkd, this.aLn);
      this.cC("Post startup");
      this.bky = new z(this);
      if (this.fc != null) {
         this.a(new net.minecraft.client.multiplayer.b(new adx(), this, this.fc, this.bkK));
      } else {
         this.a(new adx());
      }

      this.aLn.l(this.blg);
      this.blg = null;
      this.bkq = new c(this);
      if (this.aLB.ckd && !this.bjT) {
         this.BB();
      }

      hackclient.rise.a.a.init();

      try {
         Display.setVSyncEnabled(this.aLB.cke);
      } catch (OpenGLException var2) {
         this.aLB.cke = false;
         this.aLB.Rw();
      }

      this.bke.Lo();
   }

   private void Bd() {
      this.bkX.a(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
      this.bkX.a(new FontMetadataSectionSerializer(), FontMetadataSection.class);
      this.bkX.a(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
      this.bkX.a(new PackMetadataSectionSerializer(), PackMetadataSection.class);
      this.bkX.a(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
   }

   private void Be() {
      Display.setResizable(true);
      Display.setTitle("Initializing " + hackclient.rise.a.b + "...");

      try {
         Display.create(new PixelFormat().withDepthBits(24));
      } catch (LWJGLException var4) {
         bjH.error("Couldn't set pixel format", (Throwable)var4);

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var3) {
         }

         if (this.bjT) {
            this.Bm();
         }

         Display.create();
      }
   }

   private void Bf() {
      if (this.bjT) {
         Display.setFullscreen(true);
         DisplayMode var1 = Display.getDisplayMode();
         this.bjX = Math.max(1, var1.getWidth());
         this.bjY = Math.max(1, var1.getHeight());
      } else {
         Display.setDisplayMode(new DisplayMode(this.bjX, this.bjY));
      }
   }

   private void Bg() {
      cz var1 = cy.auB();
      if (var1 != cz.dDT) {
         InputStream var2 = null;
         InputStream var3 = null;

         try {
            var2 = this.bkZ.t(new ResourceLocation("icons/icon_16x16.png"));
            var3 = this.bkZ.t(new ResourceLocation("icons/icon_32x32.png"));
            if (var2 != null && var3 != null) {
               Display.setIcon(new ByteBuffer[]{this.b(var2), this.b(var3)});
            }
         } catch (IOException var8) {
            bjH.error("Couldn't set icon", (Throwable)var8);
         } finally {
            IOUtils.closeQuietly(var2);
            IOUtils.closeQuietly(var3);
         }
      }
   }

   private static boolean Bh() {
      String[] var0 = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String var4 : var0) {
         String var5 = System.getProperty(var4);
         if (var5 != null && var5.contains("64")) {
            return true;
         }
      }

      return false;
   }

   public net.minecraft.client.shader.a Bi() {
      return this.blc;
   }

   public String getVersion() {
      return this.bkF;
   }

   private void Bj() {
      e var1 = new e(this, "Timer hack thread");
      var1.setDaemon(true);
      var1.start();
   }

   public void a(net.minecraft.crash.a var1) {
      this.bjV = true;
      this.bjW = var1;
   }

   public void b(net.minecraft.crash.a var1) {
      try {
         hackclient.rise.a.a.b();
      } catch (Throwable var4) {
      }

      File var2 = new File(BL().bkD, "crash-reports");
      File var3 = new File(var2, "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-client.txt");
      Bootstrap.es(var1.Tu());
      if (var1.tt() != null) {
         Bootstrap.es("#@!@# Game crashed! Crash report saved to: #@!@# " + var1.tt());
         System.exit(-1);
      } else if (var1.g(var3)) {
         Bootstrap.es("#@!@# Game crashed! Crash report saved to: #@!@# " + var3.getAbsolutePath());
         System.exit(-1);
      } else {
         Bootstrap.es("#@?@# Game crashed! Crash report could not be saved. #@?@#");
         System.exit(-2);
      }
   }

   public boolean Bk() {
      return this.blb != null && this.aLB != null && (this.blb.Qb() || this.aLB.clz);
   }

   public void Bl() {
      ArrayList var1 = Lists.newArrayList(this.bkY);

      for (ResourcePackRepository$Entry var3 : this.bla.Qv()) {
         var1.add(var3.QC());
      }

      if (this.bla.Qy() != null) {
         var1.add(this.bla.Qy());
      }

      try {
         this.bkW.v(var1);
      } catch (RuntimeException var4) {
         bjH.info("Caught error stitching, removing all assigned resourcepacks", (Throwable)var4);
         var1.clear();
         var1.addAll(this.bkY);
         this.bla.y(Collections.emptyList());
         this.bkW.v(var1);
         this.aLB.cgi.clear();
         this.aLB.cjW.clear();
         this.aLB.Rw();
      }

      this.blb.w(var1);
      if (this.bke != null) {
         this.bke.Lu();
      }
   }

   private ByteBuffer b(InputStream var1) {
      BufferedImage var2 = ImageIO.read(var1);
      int[] var3 = var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), null, 0, var2.getWidth());
      ByteBuffer var4 = ByteBuffer.allocate(4 * var3.length);

      for (int var8 : var3) {
         var4.putInt(var8 << 8 | var8 >> 24 & 0xFF);
      }

      var4.flip();
      return var4;
   }

   private void Bm() {
      HashSet var1 = Sets.newHashSet();
      Collections.addAll(var1, Display.getAvailableDisplayModes());
      DisplayMode var2 = Display.getDesktopDisplayMode();
      if (!var1.contains(var2) && cy.auB() == cz.dDT) {
         for (DisplayMode var4 : bjM) {
            boolean var5 = true;

            for (DisplayMode var7 : var1) {
               if (var7.getBitsPerPixel() == 32 && var7.getWidth() == var4.getWidth() && var7.getHeight() == var4.getHeight()) {
                  var5 = false;
                  break;
               }
            }

            if (!var5) {
               for (DisplayMode var9 : var1) {
                  if (var9.getBitsPerPixel() == 32 && var9.getWidth() == var4.getWidth() / 2 && var9.getHeight() == var4.getHeight() / 2) {
                     var2 = var9;
                     break;
                  }
               }
            }
         }
      }

      Display.setDisplayMode(var2);
      this.bjX = var2.getWidth();
      this.bjY = var2.getHeight();
   }

   private void a(TextureManager var1) {
      ScaledResolution var2 = this.ka;
      int var3 = var2.getScaleFactor();
      net.minecraft.client.shader.a var4 = new net.minecraft.client.shader.a(var2.getScaledWidth() * var3, var2.getScaledHeight() * var3, true);
      var4.aA(false);
      GlStateManager.cR(5889);
      GlStateManager.KG();
      GlStateManager.e(0.0, (double)var2.getScaledWidth(), (double)var2.getScaledHeight(), 0.0, 1000.0, 3000.0);
      GlStateManager.cR(5888);
      GlStateManager.KG();
      GlStateManager.j(0.0F, 0.0F, -2000.0F);
      GlStateManager.Km();
      GlStateManager.Ks();
      GlStateManager.Kp();
      GlStateManager.Kz();
      RenderUtil.e(Color.WHITE);
      RenderUtil.d(0.0, 0.0, (double)var2.getScaledWidth(), (double)var2.getScaledHeight(), Color.BLACK);
      RenderUtil.a(
         new ResourceLocation("rise/images/splash.png"), (double)var2.getScaledWidth() / 2.0 - 75.0, (double)var2.getScaledHeight() / 2.0 - 25.0, 150.0, 50.0
      );
      GlStateManager.Km();
      GlStateManager.Ks();
      var4.Sa();
      var4.am(var2.getScaledWidth() * var3, var2.getScaledHeight() * var3);
      GlStateManager.uf();
      GlStateManager.e(516, 0.1F);
      this.Bq();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      float var11 = 0.00390625F;
      float var12 = 0.00390625F;
      WorldRenderer var13 = Tessellator.LU().LV();
      var13.a(7, DefaultVertexFormats.cfg);
      var13.H((double)var1, (double)(var2 + var6), 0.0)
         .s((double)((float)var3 * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .s(var7, var8, var9, var10)
         .Mj();
      var13.H((double)(var1 + var5), (double)(var2 + var6), 0.0)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .s(var7, var8, var9, var10)
         .Mj();
      var13.H((double)(var1 + var5), (double)var2, 0.0)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)var4 * 0.00390625F))
         .s(var7, var8, var9, var10)
         .Mj();
      var13.H((double)var1, (double)var2, 0.0).s((double)((float)var3 * 0.00390625F), (double)((float)var4 * 0.00390625F)).s(var7, var8, var9, var10).Mj();
      Tessellator.LU().qu();
   }

   public net.minecraft.world.storage.c Bn() {
      return this.bkH;
   }

   public void a(bp var1) {
      if (this.bkp != null) {
         this.bkp.onGuiClosed();
      }

      if (var1 == null && this.bkd == null) {
         var1 = new aeb();
      } else if (var1 == null && this.bki.getHealth() <= 0.0F) {
         var1 = new x();
      }

      if (var1 instanceof aeb) {
         this.aLB.bNq = false;
         this.bky.Fk().FD();
      }

      this.bkp = (bp)var1;
      if (var1 != null) {
         this.Bx();
         int var2 = this.ka.getScaledWidth();
         int var3 = this.ka.getScaledHeight();
         ((bp)var1).setWorldAndResolution(this, var2, var3);
         this.bkz = false;
      } else {
         this.ble.Do();
         this.Bw();
      }
   }

   private void cC(String var1) {
      if (this.bjU) {
         int var2 = GL11.glGetError();
         if (var2 != 0) {
            String var3 = GLU.gluErrorString(var2);
            bjH.error("########## GL ERROR ##########");
            bjH.error("@ " + var1);
            bjH.error(var2 + ": " + var3);
         }
      }
   }

   public void Bo() {
      try {
         bjH.info("Stopping!");

         try {
            hackclient.rise.a.a.b();
         } catch (Throwable var7) {
         }

         try {
            this.a(null);
         } catch (Throwable var6) {
         }

         this.ble.Dn();
      } finally {
         Display.destroy();
         if (!this.bjV) {
            System.exit(0);
         }
      }

      System.gc();
   }

   private void Bp() {
      long var1 = System.nanoTime();
      this.bkU.fb("root");
      if (Display.isCreated() && Display.isCloseRequested()) {
         this.Bv();
      }

      if (this.bkn && this.bkd != null) {
         float var3 = this.bka.caw;
         this.bka.auy();
         this.bka.caw = var3;
      } else {
         this.bka.auy();
      }

      this.bkU.fb("scheduledExecutables");

      try {
         while (!this.blj.isEmpty()) {
            cy.a(this.blj.poll(), bjH);
         }
      } catch (Exception var9) {
      }

      this.bkU.akh();
      long var10 = System.nanoTime();
      this.bkU.fb("tick");
      au.egb.kw_if();

      for (int var5 = 0; var5 < this.bka.Kw; var5++) {
         this.bka.dDF = 1.0F;
         Event_ff var6 = new Event_ff();
         hackclient.rise.a.a.e().d(var6);
         if (!var6.isCancelled()) {
            this.BE();
         }
      }

      au.egb.wJ();
      if (this.bkB.T(5000L)) {
         this.bkB.aX();
         hackclient.rise.a.a.e().d(new ex());
      }

      this.bkU.fd("preRenderErrors");
      long var11 = System.nanoTime() - var10;
      this.cC("Pre render");
      this.bkU.fd("sound");
      this.ble.b(this.bki, this.bka.caw);
      this.bkU.akh();
      this.bkU.fb("render");
      GlStateManager.KH();
      GlStateManager.cQ(16640);
      this.blc.aA(true);
      this.bkU.fb("display");
      GlStateManager.Kz();
      this.bkU.akh();
      if (!this.bkz) {
         this.bkU.fd("gameRenderer");
         this.bkr.a(this.bka.caw, var1);
         this.bkU.akh();
      }

      this.bkU.akh();
      if (this.aLB.bNq && this.aLB.clo && !this.aLB.clm) {
         if (!this.bkU.dlk) {
            this.bkU.akg();
         }

         this.bkU.dlk = true;
         this.l(var11);
      } else {
         this.bkU.dlk = false;
         this.bls = System.nanoTime();
      }

      this.blc.Sa();
      GlStateManager.KI();
      GlStateManager.KH();
      this.blc.am(this.bjX, this.bjY);
      GlStateManager.KI();
      this.bkU.fb("root");
      this.Bq();
      Thread.yield();
      this.cC("Post render");
      this.blr++;
      this.bkn = this.isSingleplayer() && this.bkp != null && this.bkp.doesGuiPauseGame() && !this.bkw.amN();
      long var7 = System.nanoTime();
      this.bkN.z(var7 - this.bkO);
      this.bkO = var7;

      while (BV() >= this.blq + 1000L) {
         bkI = this.blr;
         if (this.aLB.bNq) {
            this.blo = String.format(
               "%d fps (%d chunk update%s) T: %s%s%s%s%s",
               bkI,
               RenderChunk.bWN,
               RenderChunk.bWN != 1 ? "s" : "",
               (float)this.aLB.cjT == net.minecraft.client.settings.c.cnp.RL() ? "inf" : this.aLB.cjT,
               this.aLB.cke ? " vsync" : "",
               this.aLB.bab ? "" : " fast",
               this.aLB.cjU == 0 ? "" : (this.aLB.cjU == 1 ? " fast-clouds" : " fancy-clouds"),
               OpenGlHelper.Lh() ? " vbo" : ""
            );
         }

         RenderChunk.bWN = 0;
         this.blq += 1000L;
         this.blr = 0;
         this.bkc.aka();
         if (!this.bkc.akc()) {
            this.bkc.ajX();
         }
      }

      if (this.Bt()) {
         this.bkU.fb("fpslimit_wait");
         Display.sync(this.Bs());
         this.bkU.akh();
      }

      this.bkU.akh();
   }

   public void Bq() {
      this.bkU.fb("display_update");
      Display.update();
      this.bkU.akh();
      this.Br();
   }

   protected void Br() {
      if (!this.bjT && Display.wasResized()) {
         int var1 = this.bjX;
         int var2 = this.bjY;
         this.bjX = Display.getWidth();
         this.bjY = Display.getHeight();
         if (this.bjX != var1 || this.bjY != var2) {
            if (this.bjX <= 0) {
               this.bjX = 1;
            }

            if (this.bjY <= 0) {
               this.bjY = 1;
            }

            this.s(this.bjX, this.bjY);
         }
      }
   }

   public int Bs() {
      return Display.isActive() ? (this.bkd == null && this.bkp != null ? 23423 : this.aLB.cjT) : 120;
   }

   public boolean Bt() {
      return (float)this.Bs() < net.minecraft.client.settings.c.cnp.RL();
   }

   public void Bu() {
      try {
         bjL = new byte[0];
         this.bke.LC();
      } catch (Throwable var3) {
      }

      try {
         System.gc();
         this.a(null);
      } catch (Throwable var2) {
      }

      System.gc();
   }

   private void bw(int var1) {
      List var2 = this.bkU.fc(this.blt);
      if (var2 != null && !var2.isEmpty()) {
         net.minecraft.profiler.e var3 = (net.minecraft.profiler.e)var2.remove(0);
         if (var1 == 0) {
            if (var3.dlB.length() > 0) {
               int var4 = this.blt.lastIndexOf(".");
               if (var4 >= 0) {
                  this.blt = this.blt.substring(0, var4);
               }
            }
         } else {
            var1--;
            if (var1 < var2.size() && !((net.minecraft.profiler.e)var2.get(var1)).dlB.equals("unspecified")) {
               if (this.blt.length() > 0) {
                  this.blt = this.blt + ".";
               }

               this.blt = this.blt + ((net.minecraft.profiler.e)var2.get(var1)).dlB;
            }
         }
      }
   }

   private void l(long var1) {
      try {
         if (this.bkU.dlk) {
            List var3 = this.bkU.fc(this.blt);
            net.minecraft.profiler.e var4 = (net.minecraft.profiler.e)var3.remove(0);
            GlStateManager.cQ(256);
            GlStateManager.cR(5889);
            GlStateManager.Kn();
            GlStateManager.KG();
            GlStateManager.e(0.0, (double)this.bjX, (double)this.bjY, 0.0, 1000.0, 3000.0);
            GlStateManager.cR(5888);
            GlStateManager.KG();
            GlStateManager.j(0.0F, 0.0F, -2000.0F);
            GL11.glLineWidth(1.0F);
            GlStateManager.KA();
            Tessellator var5 = Tessellator.LU();
            WorldRenderer var6 = var5.LV();
            short var7 = 160;
            int var8 = this.bjX - 160 - 10;
            int var9 = this.bjY - 320;
            GlStateManager.uk();
            var6.a(7, DefaultVertexFormats.cfd);
            var6.H((double)((float)var8 - 176.0F), (double)((float)var9 - 96.0F - 16.0F), 0.0).s(200, 0, 0, 0).Mj();
            var6.H((double)((float)var8 - 176.0F), (double)(var9 + 320), 0.0).s(200, 0, 0, 0).Mj();
            var6.H((double)((float)var8 + 176.0F), (double)(var9 + 320), 0.0).s(200, 0, 0, 0).Mj();
            var6.H((double)((float)var8 + 176.0F), (double)((float)var9 - 96.0F - 16.0F), 0.0).s(200, 0, 0, 0).Mj();
            var5.qu();
            GlStateManager.ul();
            double var10 = 0.0;

            for (net.minecraft.profiler.e var13 : var3) {
               int var14 = bt.aI(var13.dlz / 4.0) + 1;
               var6.a(6, DefaultVertexFormats.cfd);
               int var15 = var13.akj();
               int var16 = var15 >> 16 & 0xFF;
               int var17 = var15 >> 8 & 0xFF;
               int var18 = var15 & 0xFF;
               var6.H((double)var8, (double)var9, 0.0).s(var16, var17, var18, 255).Mj();

               for (int var19 = var14; var19 >= 0; var19--) {
                  float var20 = (float)((var10 + var13.dlz * (double)var19 / (double)var14) * Math.PI * 2.0 / 100.0);
                  float var21 = bt.bx(var20) * 160.0F;
                  float var22 = bt.bB(var20) * 160.0F * 0.5F;
                  var6.H((double)((float)var8 + var21), (double)((float)var9 - var22), 0.0).s(var16, var17, var18, 255).Mj();
               }

               var5.qu();
               var6.a(5, DefaultVertexFormats.cfd);

               for (int var36 = var14; var36 >= 0; var36--) {
                  float var37 = (float)((var10 + var13.dlz * (double)var36 / (double)var14) * Math.PI * 2.0 / 100.0);
                  float var38 = bt.bx(var37) * 160.0F;
                  float var39 = bt.bB(var37) * 160.0F * 0.5F;
                  var6.H((double)((float)var8 + var38), (double)((float)var9 - var39), 0.0).s(var16 >> 1, var17 >> 1, var18 >> 1, 255).Mj();
                  var6.H((double)((float)var8 + var38), (double)((float)var9 - var39 + 10.0F), 0.0).s(var16 >> 1, var17 >> 1, var18 >> 1, 255).Mj();
               }

               var5.qu();
               var10 += var13.dlz;
            }

            DecimalFormat var24 = new DecimalFormat("##0.00");
            GlStateManager.Kz();
            String var25 = "";
            if (!var4.dlB.equals("unspecified")) {
               var25 = var25 + "[0] ";
            }

            if (var4.dlB.length() == 0) {
               var25 = var25 + "ROOT ";
            } else {
               var25 = var25 + var4.dlB + " ";
            }

            int var28 = 16777215;
            this.fontRendererObj.b(var25, (double)((float)(var8 - 160)), (double)((float)(var9 - 80 - 16)), 16777215);
            this.fontRendererObj
               .b(
                  var25 = var24.format(var4.dlA) + "%",
                  (double)((float)(var8 + 160 - this.fontRendererObj.bQ(var25))),
                  (double)((float)(var9 - 80 - 16)),
                  16777215
               );

            for (int var29 = 0; var29 < var3.size(); var29++) {
               net.minecraft.profiler.e var30 = (net.minecraft.profiler.e)var3.get(var29);
               String var31 = "";
               if (var30.dlB.equals("unspecified")) {
                  var31 = var31 + "[?] ";
               } else {
                  var31 = var31 + "[" + (var29 + 1) + "] ";
               }

               var31 = var31 + var30.dlB;
               this.fontRendererObj.b(var31, (double)((float)(var8 - 160)), (double)((float)(var9 + 80 + var29 * 8 + 20)), var30.akj());
               this.fontRendererObj
                  .b(
                     var31 = var24.format(var30.dlz) + "%",
                     (double)((float)(var8 + 160 - 50 - this.fontRendererObj.bQ(var31))),
                     (double)((float)(var9 + 80 + var29 * 8 + 20)),
                     var30.akj()
                  );
               this.fontRendererObj
                  .b(
                     var31 = var24.format(var30.dlA) + "%",
                     (double)((float)(var8 + 160 - this.fontRendererObj.bQ(var31))),
                     (double)((float)(var9 + 80 + var29 * 8 + 20)),
                     var30.akj()
                  );
            }
         }
      } catch (Exception var23) {
      }
   }

   public void Bv() {
      try {
         hackclient.rise.a.a.b();
      } catch (Throwable var2) {
      }

      this.bln = false;
   }

   public void Bw() {
      if (Display.isActive() && !this.bkL) {
         this.bkL = true;
         this.bkC.aue();
         this.a((bp)null);
         this.bkt = 10000;
      }
   }

   public void Bx() {
      if (this.bkL) {
         net.minecraft.client.settings.d.RN();
         this.bkL = false;
         this.bkC.auf();
      }
   }

   public void By() {
      if (this.bkp == null) {
         this.a(new aa());
         if (this.isSingleplayer() && !this.bkw.amN()) {
            this.ble.Dl();
         }
      }
   }

   private void R(boolean var1) {
      if (!var1) {
         this.bkt = 0;
      }

      if (this.bkt <= 0 && !this.bki.isUsingItem()) {
         if (var1 && this.bkA != null && this.bkA.dCK == cf.dCO) {
            net.minecraft.util.b var2 = this.bkA.dh();
            if (this.bkd.L(var2).dg().xO() != Material.bhM && this.bjS.f(var2, this.bkA.dCL)) {
               this.bkl.g(var2, this.bkA.dCL);
               this.bki.swingItem();
            }
         } else {
            this.bjS.Ic();
         }
      }

      hackclient.rise.a.a.e().d(new Event_dw());
   }

   public void Bz() {
      this.d(true, true);
   }

   public void d(boolean var1, boolean var2) {
      if (this.bkt <= 0) {
         if (var2) {
            Event_dr var3 = new Event_dr();
            hackclient.rise.a.a.e().d(var3);
            if (var3.isCancelled()) {
               return;
            }

            if (this.bkA != null && this.bkA.dCK == cf.dCP && this.bkA.dCM instanceof EntityLivingBase) {
               Event_er var4 = new Event_er((EntityLivingBase)this.bkA.dCM);
               hackclient.rise.a.a.e().d(var4);
               if (var4.isCancelled()) {
                  return;
               }
            }
         }

         if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() < ProtocolVersion.v1_8.getVersion()) {
            AttackOrder.sendConditionalSwing(this.bkA);
         }

         if (this.bkA == null) {
            bjH.error("Null returned as 'hitResult', this shouldn't happen!");
            if (this.bjS.Ii()) {
               this.bkt = 10;
            }
         } else {
            switch (this.bkA.dCK) {
               case dCP:
                  AttackOrder.sendFixedAttack(this.bki, this.bkA.dCM);
                  break;
               case dCO:
                  net.minecraft.util.b var5 = this.bkA.dh();
                  if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= ProtocolVersion.v1_8.getVersion()) {
                     this.bki.swingItem();
                  }

                  if (this.bkd.L(var5).dg().xO() != Material.bhM) {
                     this.bjS.e(var5, this.bkA.dCL);
                     break;
                  }
               case dCN:
                  if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= ProtocolVersion.v1_8.getVersion()) {
                     this.bki.swingItem();
                  }
               default:
                  if (this.bjS.Ii()) {
                     this.bkt = 10;
                  }
            }

            if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() > ProtocolVersion.v1_8.getVersion()) {
               AttackOrder.sendConditionalSwing(this.bkA);
            }
         }
      }
   }

   public void BA() {
      Event_eb var1 = new Event_eb();
      hackclient.rise.a.a.e().d(var1);
      if (!var1.isCancelled()) {
         if (!this.bjS.In()) {
            this.bkJ = 4;
            boolean var2 = true;
            bu var10000 = hackclient.rise.a.a.h().b(bu.class);
            ItemStack var3 = bu.bO();
            if (this.bkA == null) {
               bjH.warn("Null returned as 'hitResult', this shouldn't happen!");
            } else {
               switch (this.bkA.dCK) {
                  case dCP:
                     if (this.bjS.a(this.bki, this.bkA.dCM, this.bkA)) {
                        var2 = false;
                     } else if (this.bjS.b(this.bki, this.bkA.dCM)) {
                        var2 = false;
                     }
                     break;
                  case dCO:
                     net.minecraft.util.b var4 = this.bkA.dh();
                     if (this.bkd.L(var4).dg().xO() != Material.bhM) {
                        int var5 = var3 != null ? var3.dap : 0;
                        if (this.bjS.a(this.bki, this.bkd, var3, var4, this.bkA.dCL, this.bkA.dei)) {
                           var2 = false;
                           this.bki.swingItem();
                        }

                        if (var3 == null) {
                           return;
                        }

                        if (var3.dap == 0) {
                           ItemStack[] var7 = this.bki.cLn.cMS;
                           bu var10001 = hackclient.rise.a.a.h().b(bu.class);
                           var7[bu.bQ()] = null;
                        } else if (var3.dap != var5 || this.bjS.Ij()) {
                           this.bkr.bkh.La();
                        }
                     }
               }
            }

            if (var2) {
               var10000 = hackclient.rise.a.a.h().b(bu.class);
               ItemStack var6 = bu.bO();
               if (var6 != null && this.bjS.a(this.bki, this.bkd, var6)) {
                  this.bkr.bkh.Lb();
               }
            }
         }
      }
   }

   public void BB() {
      try {
         this.bjT = !this.bjT;
         this.aLB.ckd = this.bjT;
         if (this.bjT) {
            this.Bm();
            this.bjX = Display.getDisplayMode().getWidth();
            this.bjY = Display.getDisplayMode().getHeight();
         } else {
            Display.setDisplayMode(new DisplayMode(this.bku, this.bkv));
            this.bjX = this.bku;
            this.bjY = this.bkv;
         }

         if (this.bjX <= 0) {
            this.bjX = 1;
         }

         if (this.bjY <= 0) {
            this.bjY = 1;
         }

         if (this.bkp != null) {
            this.s(this.bjX, this.bjY);
         } else {
            this.BC();
         }

         Display.setFullscreen(this.bjT);
         Display.setVSyncEnabled(this.aLB.cke);
         this.Bq();
      } catch (Exception var2) {
         bjH.error("Couldn't toggle fullscreen", (Throwable)var2);
      }
   }

   private void s(int var1, int var2) {
      this.bjX = Math.max(1, var1);
      this.bjY = Math.max(1, var2);
      if (this.bkp != null) {
         ScaledResolution var3 = new ScaledResolution(this);
         this.bkp.onResize(this, var3.getScaledWidth(), var3.getScaledHeight());
      }

      this.bkq = new c(this);
      this.BC();
   }

   private void BC() {
      this.blc.ak(this.bjX, this.bjY);
      if (this.bkr != null) {
         this.bkr.N(this.bjX, this.bjY);
      }

      hackclient.rise.a.a.e().d(new ScreenResizeEvent(this.bjX, this.bjY));
   }

   public MusicTicker BD() {
      return this.blf;
   }

   public void BE() {
      this.ka = new ScaledResolution(this);
      if (ViaMCP.INSTANCE != null && ViaMCP.INSTANCE.user != null) {
         try {
            PacketWrapper var1 = PacketWrapper.create(ServerboundConfigurationPackets1_20_2.CUSTOM_PAYLOAD, ViaMCP.INSTANCE.user);
            var1.write(Types.STRING, "minecraft:brand");
            var1.write(Types.STRING, "vanilla");
            var1.sendToServer(Protocol1_20_3To1_20_2.class);
            d var2 = BL();
            var1 = PacketWrapper.create(ServerboundConfigurationPackets1_20_2.CLIENT_INFORMATION, ViaMCP.INSTANCE.user);
            var1.write(Types.STRING, var2.aLB.cly.toLowerCase());
            var1.write(Types.BYTE, (byte)var2.aLB.bRR);
            var1.write(Types.VAR_INT, var2.aLB.cjX.ordinal());
            var1.write(Types.BOOLEAN, var2.aLB.cjY);
            int var3 = 0;

            for (net.minecraft.entity.player.f var5 : var2.aLB.Ry()) {
               var3 |= var5.adl();
            }

            var1.write(Types.UNSIGNED_BYTE, (short)var3);
            var1.write(Types.VAR_INT, 1);
            var1.write(Types.BOOLEAN, true);
            var1.write(Types.BOOLEAN, true);
            var1.sendToServer(Protocol1_20_3To1_20_2.class);
         } catch (Exception var15) {
            bjH.debug("ViaVersion packet transformation failed (expected during connection setup): " + var15.getMessage());
         } finally {
            ViaMCP.INSTANCE.user = null;
         }
      }

      if (this.bki != null) {
         this.bki.Hg = this.bki.uf;
         this.bki.Hh = this.bki.ug;
         this.bki.Hi = this.bki.uh;
         this.bki.im = this.bki.aO;
         this.bki.pt = this.bki.pr;
         this.bki.pr = this.bki.ps = this.bki.pn;
      }

      if (this.bkJ > 0) {
         this.bkJ--;
      }

      if (!this.bkn) {
         aQf.execute(() -> this.bky.Fj());
      }

      this.bkr.al(1.0F);
      this.bkU.fb("gameMode");
      if (!this.bkn && this.bkd != null) {
         this.bjS.Ie();
      }

      if (!this.bkn) {
         this.aLn.tick();
      }

      if (this.bkp == null && this.bki != null) {
         if (this.bki.getHealth() <= 0.0F) {
            this.a(null);
         } else if (this.bki.WS() && this.bkd != null) {
            this.a(new ci());
         }
      } else if (this.bkp != null && this.bkp instanceof ci && !this.bki.WS()) {
         this.a(null);
      }

      if (this.bkp != null) {
         this.bkt = 10000;
      }

      if (this.bkp != null) {
         try {
            this.bkp.handleInput();
         } catch (Throwable var13) {
            net.minecraft.crash.a var23 = net.minecraft.crash.a.a(var13, "Updating screen events");
            i var30 = var23.eb("Affected screen");
            var30.a("Screen name", () -> this.bkp.getClass().getCanonicalName());
            throw new cl(var23);
         }

         if (this.bkp != null) {
            try {
               this.bkp.updateScreen();
            } catch (Throwable var12) {
               net.minecraft.crash.a var24 = net.minecraft.crash.a.a(var12, "Ticking screen");
               i var31 = var24.eb("Affected screen");
               var31.a("Screen name", () -> this.bkp.getClass().getCanonicalName());
               throw new cl(var24);
            }
         }
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() > ProtocolVersion.v1_8.getVersion()) {
      }

      if (this.bkp == null || this.bkp.allowUserInput) {
         this.bkU.fd("mouse");

         while (Mouse.next()) {
            int var18 = Mouse.getEventButton();
            net.minecraft.client.settings.d.k(var18 - 100, Mouse.getEventButtonState());
            if (Mouse.getEventButtonState()) {
               if (this.bki.DL() && var18 == 2) {
                  this.bky.Fn().GM();
               } else {
                  net.minecraft.client.settings.d.ea(var18 - 100);
               }
            }

            long var25 = BV() - this.bjD;
            if (var25 <= 200L) {
               int var34 = Mouse.getEventDWheel();
               if (var34 != 0) {
                  if (this.bki.DL()) {
                     var34 = var34 < 0 ? -1 : 1;
                     if (this.bky.Fn().GL()) {
                        this.bky.Fn().bP(-var34);
                     } else {
                        float var36 = bt.I(this.bki.cLJ.getFlySpeed() + (float)var34 * 0.005F, 0.0F, 0.2F);
                        this.bki.cLJ.bt(var36);
                     }
                  } else {
                     this.bki.cLn.fI(var34);
                  }
               }

               if (this.bkp == null) {
                  if (!this.bkL && Mouse.getEventButtonState()) {
                     this.Bw();
                  }
               } else {
                  this.bkp.handleMouseInput();
               }
            }
         }

         if (this.bkt > 0) {
            this.bkt--;
         }

         this.bkU.fd("keyboard");

         while (Keyboard.next()) {
            int var19 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            if (this.bjK) {
               boolean var26 = true;
               if (var19 == this.aLB.ckK.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckM.cO();
               }

               if (var19 == this.aLB.ckM.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckK.cO();
               }

               if (var19 == this.aLB.ckL.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckN.cO();
               }

               if (var19 == this.aLB.ckN.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckL.cO();
               }

               if (var19 == this.aLB.ckP.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckO.cO();
               }

               if (var19 == this.aLB.ckO.cO() && var26) {
                  var26 = false;
                  var19 = this.aLB.ckP.cO();
               }
            }

            net.minecraft.client.settings.d.k(var19, Keyboard.getEventKeyState());
            if (Keyboard.getEventKeyState()) {
               net.minecraft.client.settings.d.ea(var19);
            }

            if (this.bkV > 0L) {
               if (BV() - this.bkV >= 6000L) {
                  throw new cl(new net.minecraft.crash.a("Manually triggered debug crash", new Throwable()));
               }

               if (!Keyboard.isKeyDown(46) || !Keyboard.isKeyDown(61)) {
                  this.bkV = -1L;
               }
            } else if (Keyboard.isKeyDown(46) && Keyboard.isKeyDown(61)) {
               this.bkV = BV();
            }

            this.Cl();
            if (Keyboard.getEventKeyState()) {
               Event_dx var28 = new Event_dx(var19, Keyboard.getEventCharacter(), this.bkp);
               hackclient.rise.a.a.e().d(var28);
               if (!var28.isCancelled()) {
                  if (var19 == 62 && this.bkr != null) {
                     this.bkr.JQ();
                  }

                  if (this.bkp != null) {
                     this.bkp.handleKeyboardInput();
                  } else {
                     switch (var19) {
                        case 1:
                           this.By();
                           break;
                        case 20:
                        case 31:
                           if (Keyboard.isKeyDown(61)) {
                              this.Bl();
                           }
                           break;
                        case 25:
                           if (Keyboard.isKeyDown(61)) {
                              this.aLB.ckk = !this.aLB.ckk;
                              this.aLB.Rw();
                           }
                           break;
                        case 30:
                           if (Keyboard.isKeyDown(61)) {
                              this.bke.Lu();
                           }
                           break;
                        case 32:
                           if (Keyboard.isKeyDown(61) && this.bky != null) {
                              this.bky.Fk().FD();
                           }
                           break;
                        case 33:
                           if (Keyboard.isKeyDown(61)) {
                              this.aLB.a(net.minecraft.client.settings.c.cnm, bp.isShiftKeyDown() ? -1 : 1);
                           }
                           break;
                        case 35:
                           if (Keyboard.isKeyDown(61)) {
                              this.aLB.ckj = !this.aLB.ckj;
                              this.aLB.Rw();
                           }
                           break;
                        case 48:
                           if (Keyboard.isKeyDown(61)) {
                              this.bkf.au(!this.bkf.Oi());
                           }
                           break;
                        case 59:
                           this.aLB.clm = !this.aLB.clm;
                           break;
                        case 61:
                           this.aLB.bNq = !this.aLB.bNq;
                           this.aLB.clo = bp.isShiftKeyDown();
                           this.aLB.clp = bp.isAltKeyDown();
                     }

                     if (this.aLB.cla.RS() && !hackclient.rise.a.a.g().c(FreeLookModule.class).isEnabled()) {
                        this.aLB.cln++;
                        if (this.aLB.cln > 2) {
                           this.aLB.cln = 0;
                        }

                        if (this.aLB.cln == 0) {
                           this.bkr.L(this.Co());
                        } else if (this.aLB.cln == 1) {
                           this.bkr.L(null);
                        }

                        this.bke.LD();
                     }

                     if (this.aLB.clb.RS()) {
                        this.aLB.clr = !this.aLB.clr;
                     }
                  }

                  if (this.aLB.bNq && this.aLB.clo) {
                     if (var19 == 11) {
                        this.bw(0);
                     }

                     for (int var32 = 0; var32 < 9; var32++) {
                        if (var19 == 2 + var32) {
                           this.bw(var32 + 1);
                        }
                     }
                  }
               }
            }
         }

         for (int var20 = 0; var20 < 9; var20++) {
            if (this.aLB.cli[var20].RS()) {
               if (this.bki.DL()) {
                  this.bky.Fn().bO(var20);
               } else {
                  this.bki.cLn.cMU = var20;
               }
            }
         }

         boolean var21 = this.aLB.cjX != net.minecraft.entity.player.c.cLZ;

         while (this.aLB.ckR.RS()) {
            if (this.bjS.El()) {
               this.bki.Eh();
            } else {
               this.BG().u(new net.minecraft.network.play.client.z(net.minecraft.network.play.client.aa.dfh));
               this.a(new q(this.bki));
            }
         }

         while (this.aLB.ckT.RS()) {
            if (!this.bki.DL()) {
               this.bki.W(bp.isCtrlKeyDown());
            }
         }

         if (var21) {
            while (this.aLB.ckW.RS()) {
               this.a(new net.minecraft.client.gui.f());
            }

            if (this.bkp == null) {
               if (this.aLB.ckY.RS()) {
                  this.a(new net.minecraft.client.gui.f("/"));
               } else if (Keyboard.isKeyDown(52)) {
                  this.a(new net.minecraft.client.gui.f("."));
               }
            }
         }

         if (this.bki.isUsingItem()) {
            if (!this.aLB.ckS.RQ()) {
               this.bjS.l(this.bki);
            }
         } else {
            while (this.aLB.ckU.RS()) {
               this.Bz();
            }

            while (this.aLB.ckS.RS()) {
               this.BA();
            }

            while (this.aLB.ckV.RS()) {
               this.BK();
            }
         }

         if (this.aLB.ckS.RQ() && this.bkJ == 0 && !this.bki.isUsingItem()) {
            this.BA();
         }

         this.R(this.bkp == null && this.aLB.ckU.RQ() && this.bkL);
      }

      if (this.bkd != null) {
         if (this.bki != null) {
            this.bkM++;
            if (this.bkM == 30) {
               this.bkM = 0;
               this.bkd.aC(this.bki);
            }
         }

         this.bkU.fd("gameRenderer");
         if (!this.bkn) {
            aQf.execute(() -> this.bkr.JS());
         }

         this.bkU.fd("levelRenderer");
         this.bkU.fd("level");
         if (!this.bkn) {
            this.bkd.awg();
         }
      } else if (this.bkr.JO()) {
         this.bkr.JP();
      }

      if (!this.bkn) {
         aQf.execute(() -> {
            this.blf.jR();
            this.ble.jR();
         });
      }

      if (this.bkd != null) {
         if (!this.bkn) {
            this.bkd.j(this.bkd.agY() != net.minecraft.world.f.dFh, true);

            try {
               this.bkd.tick();
            } catch (Throwable var14) {
               net.minecraft.crash.a var29 = net.minecraft.crash.a.a(var14, "Exception in world tick");
               if (this.bkd == null) {
                  i var33 = var29.eb("Affected level");
                  var33.b("Problem", "Level is null!");
               } else {
                  this.bkd.d(var29);
               }

               throw new cl(var29);
            }
         }

         this.bkU.fd("animateTick");
         this.bkU.fd("particles");
         if (!this.bkn) {
            aQf.execute(() -> this.bkl.Jf());
         }
      } else if (this.bkS != null) {
         this.bkU.fd("pendingConnection");
         this.bkS.afM();
      }

      this.bkU.akh();
      this.bjD = BV();
      if (this.bkb.size() != 0) {
         ChatUtil.b("Schedules:" + this.bkb.size());
      }

      this.bkb.forEach(Runnable::run);
      this.bkb.clear();
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)
         && this.bki != null
         && this.bkd != null
         && Via.getManager().getConnectionManager() != null
         && !Via.getManager().getConnectionManager().getConnections().isEmpty()) {
         PacketWrapper var22 = PacketWrapper.create(
            ServerboundPackets1_21_2.CLIENT_TICK_END, null, (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next()
         );
         var22.sendToServer(Protocol1_21_2To1_21.class);
      }
   }

   public void a(String var1, String var2, net.minecraft.world.an var3) {
      rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.f("Singleplayer").aKl());
      this.a(null);
      System.gc();
      net.minecraft.world.storage.d var4 = this.bkH.q(var1, false);
      o var5 = var4.aAj();
      if (var5 == null && var3 != null) {
         var5 = new o(var3, var1);
         var4.b(var5);
      }

      if (var3 == null) {
         var3 = new net.minecraft.world.an(var5);
      }

      try {
         this.bkw = new IntegratedServer(this, var1, var2, var3);
         this.bkw.alO();
         this.bkT = true;
      } catch (Throwable var10) {
         net.minecraft.crash.a var7 = net.minecraft.crash.a.a(var10, "Starting integrated server");
         i var8 = var7.eb("Starting integrated server");
         var8.b("Level ID", var1);
         var8.b("Level Name", var2);
         throw new cl(var7);
      }

      this.bkq.cy(I18n.b("menu.loadingLevel"));

      while (!this.bkw.ams()) {
         String var6 = this.bkw.alA();
         if (var6 != null) {
            this.bkq.cA(I18n.b(var6));
         } else {
            this.bkq.cA("");
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var9) {
         }
      }

      this.a(null);
      SocketAddress var11 = this.bkw.amr().agb();
      r var12 = r.a(var11);
      var12.b(new net.minecraft.client.network.f(var12, this, null));
      var12.B(new net.minecraft.network.handshake.client.a(47, var11.toString(), 0, net.minecraft.network.a.dbY));
      var12.B(new net.minecraft.network.login.client.a(this.BX().agw()));
      this.bkS = var12;
   }

   public void a(j var1) {
      this.a(var1, "");
   }

   public void a(j var1, String var2) {
      if (var1 == null) {
         h var3 = this.BG();
         if (var3 != null) {
            var3.hK();
         }

         if (this.bkw != null && this.bkw.alT()) {
            this.bkw.alI();
            this.bkw.amM();
         }

         this.bkw = null;
         this.bkx.Hl();
         this.bkr.Kb().Ha();
      }

      this.bkj = null;
      this.bkS = null;
      if (this.bkq != null) {
         this.bkq.cx(var2);
         this.bkq.cA("");
      }

      if (var1 == null && this.bkd != null) {
         this.bla.Qz();
         this.bky.Fp();
         this.b(null);
         this.bkT = false;
      }

      this.ble.Dm();
      this.bkd = var1;
      if (var1 != null) {
         if (this.bke != null) {
            this.bke.b(var1);
         }

         if (this.bkl != null) {
            this.bkl.d(var1);
         }

         if (this.bki == null) {
            this.bki = this.bjS.a(var1, new m());
            this.bjS.k(this.bki);
         }

         this.bki.Ue();
         var1.H(this.bki);
         this.bki.bnP = new cd(this.aLB);
         this.bjS.j(this.bki);
         this.bkj = this.bki;
      } else {
         this.bkH.ayH();
         this.bki = null;
      }

      System.gc();
      this.bjD = 0L;
   }

   public void bx(int var1) {
      this.bkd.awc();
      this.bkd.IE();
      int var2 = 0;
      String var3 = null;
      if (this.bki != null) {
         var2 = this.bki.getEntityId();
         this.bkd.I(this.bki);
         var3 = this.bki.Ei();
      }

      this.bkj = null;
      net.minecraft.client.entity.c var4 = this.bki;
      this.bki = this.bjS.a(this.bkd, this.bki == null ? new m() : this.bki.Ej());
      this.bki.Ub().B(var4.Ub().TU());
      this.bki.cwk = var1;
      this.bkj = this.bki;
      this.bki.Ue();
      this.bki.cI(var3);
      this.bkd.H(this.bki);
      this.bjS.k(this.bki);
      this.bki.bnP = new cd(this.aLB);
      this.bki.eu(var2);
      this.bjS.j(this.bki);
      this.bki.bL(var4.acP());
      if (this.bkp instanceof x) {
         this.a(null);
      }
   }

   public final boolean BF() {
      return this.bkR;
   }

   public h BG() {
      return this.bki != null ? this.bki.bnB : null;
   }

   public static boolean BH() {
      return bjR == null || !bjR.aLB.clm;
   }

   public static boolean BI() {
      return bjR != null && bjR.aLB.bab;
   }

   public static boolean BJ() {
      return bjR != null && bjR.aLB.cjV != 0;
   }

   private void BK() {
      if (this.bkA != null) {
         boolean var1 = this.bki.cLJ.cNc;
         int var2 = 0;
         boolean var3 = false;
         net.minecraft.tileentity.d var4 = null;
         Object var5;
         if (this.bkA.dCK == cf.dCO) {
            net.minecraft.util.b var6 = this.bkA.dh();
            Block var7 = this.bkd.L(var6).dg();
            if (var7.xO() == Material.bhM) {
               return;
            }

            var5 = var7.e(this.bkd, var6);
            if (var5 == null) {
               return;
            }

            if (var1 && bp.isCtrlKeyDown()) {
               var4 = this.bkd.K(var6);
            }

            Block var8 = var5 instanceof af && !var7.yu() ? Block.f((Item)var5) : var7;
            var2 = var8.f(this.bkd, var6);
            var3 = ((Item)var5).aee();
         } else {
            if (this.bkA.dCK != cf.dCP || this.bkA.dCM == null || !var1) {
               return;
            }

            if (this.bkA.dCM instanceof t) {
               var5 = Items.cTH;
            } else if (this.bkA.dCM instanceof net.minecraft.entity.m) {
               var5 = Items.cVH;
            } else if (this.bkA.dCM instanceof net.minecraft.entity.item.j var9) {
               ItemStack var12 = var9.Zf();
               if (var12 == null) {
                  var5 = Items.cVj;
               } else {
                  var5 = var12.bP();
                  var2 = var12.yP();
                  var3 = true;
               }
            } else if (this.bkA.dCM instanceof k var10) {
               switch (var10.WY()) {
                  case cGa:
                     var5 = Items.cUi;
                     break;
                  case cFZ:
                     var5 = Items.cUh;
                     break;
                  case cGb:
                     var5 = Items.cVB;
                     break;
                  case cGd:
                     var5 = Items.cVC;
                     break;
                  case cGe:
                     var5 = Items.cVJ;
                     break;
                  default:
                     var5 = Items.cTT;
               }
            } else if (this.bkA.dCM instanceof net.minecraft.entity.item.b) {
               var5 = Items.cTY;
            } else if (this.bkA.dCM instanceof net.minecraft.entity.item.a) {
               var5 = Items.cVD;
            } else {
               var5 = Items.cVd;
               var2 = n.ad(this.bkA.dCM);
               var3 = true;
               if (!n.cxa.containsKey(var2)) {
                  return;
               }
            }
         }

         g var11 = this.bki.cLn;
         if (var4 == null) {
            var11.a((Item)var5, var2, var3, var1);
         } else {
            ItemStack var13 = this.a((Item)var5, var2, var4);
            var11.g(var11.cMU, var13);
         }

         if (var1) {
            int var14 = this.bki.cLp.cWa.size() - 9 + var11.cMU;
            this.bjS.a(var11.fi(var11.cMU), var14);
         }
      }
   }

   private ItemStack a(Item var1, int var2, net.minecraft.tileentity.d var3) {
      ItemStack var4 = new ItemStack(var1, 1, var2);
      net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
      var3.b(var5);
      if (var1 == Items.cVr && var5.eG("Owner")) {
         net.minecraft.nbt.n var8 = var5.eQ("Owner");
         net.minecraft.nbt.n var9 = new net.minecraft.nbt.n();
         var9.b("SkullOwner", var8);
         var4.u(var9);
      } else {
         var4.a("BlockEntityTag", var5);
         net.minecraft.nbt.n var6 = new net.minecraft.nbt.n();
         v var7 = new v();
         var7.a(new net.minecraft.nbt.z("(+NBT)"));
         var6.b("Lore", var7);
         var4.a("display", var6);
      }

      return var4;
   }

   public net.minecraft.crash.a c(net.minecraft.crash.a var1) {
      var1.Tv().a("Launched Version", () -> this.bkF);
      var1.Tv().a("LWJGL", Sys::getVersion);
      var1.Tv().a("OpenGL", () -> GL11.glGetString(7937) + " GL version " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936));
      var1.Tv().a("GL Caps", OpenGlHelper::Le);
      var1.Tv().a("Using VBOs", () -> this.aLB.ckf ? "Yes" : "No");
      var1.Tv()
         .a(
            "Is Modded",
            () -> {
               String var0 = b.AZ();
               return !var0.equals("vanilla")
                  ? "Definitely; Client brand changed to '" + var0 + "'"
                  : (
                     d.class.getSigners() == null
                        ? "Very likely; Jar signature invalidated"
                        : "Probably not. Jar signature remains and client brand is untouched."
                  );
            }
         );
      var1.Tv().a("Type", () -> "Client (map_client.txt)");
      var1.Tv().a("Resource Packs", () -> {
         StringBuilder var1x = new StringBuilder();

         for (String var3 : this.aLB.cgi) {
            if (var1x.length() > 0) {
               var1x.append(", ");
            }

            var1x.append(var3);
            if (this.aLB.cjW.contains(var3)) {
               var1x.append(" (incompatible)");
            }
         }

         return var1x.toString();
      });
      var1.Tv().a("Current Language", () -> this.blb.Qd().toString());
      var1.Tv().a("Profiler Position", () -> this.bkU.dlk ? this.bkU.aki() : "N/A (disabled)");
      var1.Tv().a("CPU", OpenGlHelper::Ll);
      if (this.bkd != null) {
         this.bkd.d(var1);
      }

      return var1;
   }

   public static d BL() {
      return bjR;
   }

   public ListenableFuture<Object> BM() {
      return this.f(this::Bl);
   }

   @Override
   public void a(net.minecraft.profiler.b var1) {
      var1.c("fps", bkI);
      var1.c("vsync_enabled", this.aLB.cke);
      var1.c("display_frequency", Display.getDisplayMode().getFrequency());
      var1.c("display_type", this.bjT ? "fullscreen" : "windowed");
      var1.c("run_time", (MinecraftServer.amz() - var1.akf()) / 60L * 1000L);
      var1.c("current_action", this.BN());
      String var2 = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
      var1.c("endianness", var2);
      var1.c("resource_packs", this.bla.Qv().size());
      int var3 = 0;

      for (ResourcePackRepository$Entry var5 : this.bla.Qv()) {
         var1.c("resource_pack[" + var3++ + "]", var5.PY());
      }

      if (this.bkw != null && this.bkw.BU() != null) {
         var1.c("snooper_partner", this.bkw.BU().ake());
      }
   }

   private String BN() {
      return this.bkw != null
         ? (this.bkw.amN() ? "hosting_lan" : "singleplayer")
         : (this.bjQ != null ? (this.bjQ.Is() ? "playing_lan" : "multiplayer") : "out_of_game");
   }

   @Override
   public void b(net.minecraft.profiler.b var1) {
      var1.d("opengl_version", GL11.glGetString(7938));
      var1.d("opengl_vendor", GL11.glGetString(7936));
      var1.d("client_brand", b.AZ());
      var1.d("launched_version", this.bkF);
      ContextCapabilities var2 = GLContext.getCapabilities();
      var1.d("gl_caps[ARB_arrays_of_arrays]", var2.GL_ARB_arrays_of_arrays);
      var1.d("gl_caps[ARB_base_instance]", var2.GL_ARB_base_instance);
      var1.d("gl_caps[ARB_blend_func_extended]", var2.GL_ARB_blend_func_extended);
      var1.d("gl_caps[ARB_clear_buffer_object]", var2.GL_ARB_clear_buffer_object);
      var1.d("gl_caps[ARB_color_buffer_float]", var2.GL_ARB_color_buffer_float);
      var1.d("gl_caps[ARB_compatibility]", var2.GL_ARB_compatibility);
      var1.d("gl_caps[ARB_compressed_texture_pixel_storage]", var2.GL_ARB_compressed_texture_pixel_storage);
      var1.d("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.d("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.d("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.d("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.d("gl_caps[ARB_compute_shader]", var2.GL_ARB_compute_shader);
      var1.d("gl_caps[ARB_copy_buffer]", var2.GL_ARB_copy_buffer);
      var1.d("gl_caps[ARB_copy_image]", var2.GL_ARB_copy_image);
      var1.d("gl_caps[ARB_depth_buffer_float]", var2.GL_ARB_depth_buffer_float);
      var1.d("gl_caps[ARB_depth_clamp]", var2.GL_ARB_depth_clamp);
      var1.d("gl_caps[ARB_depth_texture]", var2.GL_ARB_depth_texture);
      var1.d("gl_caps[ARB_draw_buffers]", var2.GL_ARB_draw_buffers);
      var1.d("gl_caps[ARB_draw_buffers_blend]", var2.GL_ARB_draw_buffers_blend);
      var1.d("gl_caps[ARB_draw_elements_base_vertex]", var2.GL_ARB_draw_elements_base_vertex);
      var1.d("gl_caps[ARB_draw_indirect]", var2.GL_ARB_draw_indirect);
      var1.d("gl_caps[ARB_draw_instanced]", var2.GL_ARB_draw_instanced);
      var1.d("gl_caps[ARB_explicit_attrib_location]", var2.GL_ARB_explicit_attrib_location);
      var1.d("gl_caps[ARB_explicit_uniform_location]", var2.GL_ARB_explicit_uniform_location);
      var1.d("gl_caps[ARB_fragment_layer_viewport]", var2.GL_ARB_fragment_layer_viewport);
      var1.d("gl_caps[ARB_fragment_program]", var2.GL_ARB_fragment_program);
      var1.d("gl_caps[ARB_fragment_shader]", var2.GL_ARB_fragment_shader);
      var1.d("gl_caps[ARB_fragment_program_shadow]", var2.GL_ARB_fragment_program_shadow);
      var1.d("gl_caps[ARB_framebuffer_object]", var2.GL_ARB_framebuffer_object);
      var1.d("gl_caps[ARB_framebuffer_sRGB]", var2.GL_ARB_framebuffer_sRGB);
      var1.d("gl_caps[ARB_geometry_shader4]", var2.GL_ARB_geometry_shader4);
      var1.d("gl_caps[ARB_gpu_shader5]", var2.GL_ARB_gpu_shader5);
      var1.d("gl_caps[ARB_half_float_pixel]", var2.GL_ARB_half_float_pixel);
      var1.d("gl_caps[ARB_half_float_vertex]", var2.GL_ARB_half_float_vertex);
      var1.d("gl_caps[ARB_instanced_arrays]", var2.GL_ARB_instanced_arrays);
      var1.d("gl_caps[ARB_map_buffer_alignment]", var2.GL_ARB_map_buffer_alignment);
      var1.d("gl_caps[ARB_map_buffer_range]", var2.GL_ARB_map_buffer_range);
      var1.d("gl_caps[ARB_multisample]", var2.GL_ARB_multisample);
      var1.d("gl_caps[ARB_multitexture]", var2.GL_ARB_multitexture);
      var1.d("gl_caps[ARB_occlusion_query2]", var2.GL_ARB_occlusion_query2);
      var1.d("gl_caps[ARB_pixel_buffer_object]", var2.GL_ARB_pixel_buffer_object);
      var1.d("gl_caps[ARB_seamless_cube_map]", var2.GL_ARB_seamless_cube_map);
      var1.d("gl_caps[ARB_shader_objects]", var2.GL_ARB_shader_objects);
      var1.d("gl_caps[ARB_shader_stencil_export]", var2.GL_ARB_shader_stencil_export);
      var1.d("gl_caps[ARB_shader_texture_lod]", var2.GL_ARB_shader_texture_lod);
      var1.d("gl_caps[ARB_shadow]", var2.GL_ARB_shadow);
      var1.d("gl_caps[ARB_shadow_ambient]", var2.GL_ARB_shadow_ambient);
      var1.d("gl_caps[ARB_stencil_texturing]", var2.GL_ARB_stencil_texturing);
      var1.d("gl_caps[ARB_sync]", var2.GL_ARB_sync);
      var1.d("gl_caps[ARB_tessellation_shader]", var2.GL_ARB_tessellation_shader);
      var1.d("gl_caps[ARB_texture_border_clamp]", var2.GL_ARB_texture_border_clamp);
      var1.d("gl_caps[ARB_texture_buffer_object]", var2.GL_ARB_texture_buffer_object);
      var1.d("gl_caps[ARB_texture_cube_map]", var2.GL_ARB_texture_cube_map);
      var1.d("gl_caps[ARB_texture_cube_map_array]", var2.GL_ARB_texture_cube_map_array);
      var1.d("gl_caps[ARB_texture_non_power_of_two]", var2.GL_ARB_texture_non_power_of_two);
      var1.d("gl_caps[ARB_uniform_buffer_object]", var2.GL_ARB_uniform_buffer_object);
      var1.d("gl_caps[ARB_vertex_blend]", var2.GL_ARB_vertex_blend);
      var1.d("gl_caps[ARB_vertex_buffer_object]", var2.GL_ARB_vertex_buffer_object);
      var1.d("gl_caps[ARB_vertex_program]", var2.GL_ARB_vertex_program);
      var1.d("gl_caps[ARB_vertex_shader]", var2.GL_ARB_vertex_shader);
      var1.d("gl_caps[EXT_bindable_uniform]", var2.GL_EXT_bindable_uniform);
      var1.d("gl_caps[EXT_blend_equation_separate]", var2.GL_EXT_blend_equation_separate);
      var1.d("gl_caps[EXT_blend_func_separate]", var2.GL_EXT_blend_func_separate);
      var1.d("gl_caps[EXT_blend_minmax]", var2.GL_EXT_blend_minmax);
      var1.d("gl_caps[EXT_blend_subtract]", var2.GL_EXT_blend_subtract);
      var1.d("gl_caps[EXT_draw_instanced]", var2.GL_EXT_draw_instanced);
      var1.d("gl_caps[EXT_framebuffer_multisample]", var2.GL_EXT_framebuffer_multisample);
      var1.d("gl_caps[EXT_framebuffer_object]", var2.GL_EXT_framebuffer_object);
      var1.d("gl_caps[EXT_framebuffer_sRGB]", var2.GL_EXT_framebuffer_sRGB);
      var1.d("gl_caps[EXT_geometry_shader4]", var2.GL_EXT_geometry_shader4);
      var1.d("gl_caps[EXT_gpu_program_parameters]", var2.GL_EXT_gpu_program_parameters);
      var1.d("gl_caps[EXT_gpu_shader4]", var2.GL_EXT_gpu_shader4);
      var1.d("gl_caps[EXT_multi_draw_arrays]", var2.GL_EXT_multi_draw_arrays);
      var1.d("gl_caps[EXT_packed_depth_stencil]", var2.GL_EXT_packed_depth_stencil);
      var1.d("gl_caps[EXT_paletted_texture]", var2.GL_EXT_paletted_texture);
      var1.d("gl_caps[EXT_rescale_normal]", var2.GL_EXT_rescale_normal);
      var1.d("gl_caps[EXT_separate_shader_objects]", var2.GL_EXT_separate_shader_objects);
      var1.d("gl_caps[EXT_shader_image_load_store]", var2.GL_EXT_shader_image_load_store);
      var1.d("gl_caps[EXT_shadow_funcs]", var2.GL_EXT_shadow_funcs);
      var1.d("gl_caps[EXT_shared_texture_palette]", var2.GL_EXT_shared_texture_palette);
      var1.d("gl_caps[EXT_stencil_clear_tag]", var2.GL_EXT_stencil_clear_tag);
      var1.d("gl_caps[EXT_stencil_two_side]", var2.GL_EXT_stencil_two_side);
      var1.d("gl_caps[EXT_stencil_wrap]", var2.GL_EXT_stencil_wrap);
      var1.d("gl_caps[EXT_texture_3d]", var2.GL_EXT_texture_3d);
      var1.d("gl_caps[EXT_texture_array]", var2.GL_EXT_texture_array);
      var1.d("gl_caps[EXT_texture_buffer_object]", var2.GL_EXT_texture_buffer_object);
      var1.d("gl_caps[EXT_texture_integer]", var2.GL_EXT_texture_integer);
      var1.d("gl_caps[EXT_texture_lod_bias]", var2.GL_EXT_texture_lod_bias);
      var1.d("gl_caps[EXT_texture_sRGB]", var2.GL_EXT_texture_sRGB);
      var1.d("gl_caps[EXT_vertex_shader]", var2.GL_EXT_vertex_shader);
      var1.d("gl_caps[EXT_vertex_weighting]", var2.GL_EXT_vertex_weighting);
      var1.d("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger(35658));
      GL11.glGetError();
      var1.d("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger(35657));
      GL11.glGetError();
      var1.d("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger(34921));
      GL11.glGetError();
      var1.d("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger(35660));
      GL11.glGetError();
      var1.d("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(34930));
      GL11.glGetError();
      var1.d("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(35071));
      GL11.glGetError();
      var1.d("gl_max_texture_size", BO());
   }

   public static int BO() {
      for (short var0 = 16384; var0 > 0; var0 >>= 1) {
         GL11.glTexImage2D(32868, 0, 6408, var0, var0, 0, 6408, 5121, (ByteBuffer)null);
         int var1 = GL11.glGetTexLevelParameteri(32868, 0, 4096);
         if (var1 != 0) {
            return var0;
         }
      }

      return -1;
   }

   @Override
   public boolean BP() {
      return this.aLB.ckc;
   }

   public void b(net.minecraft.client.multiplayer.f var1) {
      this.bjQ = var1;
   }

   public net.minecraft.client.multiplayer.f BQ() {
      return this.bjQ;
   }

   public boolean BR() {
      return this.bkT;
   }

   public boolean isSingleplayer() {
      return this.bkT && this.bkw != null;
   }

   public IntegratedServer BS() {
      return this.bkw;
   }

   public static void BT() {
      if (bjR != null) {
         IntegratedServer var0 = bjR.BS();
         if (var0 != null) {
            var0.stopServer();
         }
      }
   }

   public net.minecraft.profiler.b BU() {
      return this.bkc;
   }

   public static long BV() {
      return Sys.getTime() * 1000L / Sys.getTimerResolution();
   }

   public boolean BW() {
      return this.bjT;
   }

   public cp BX() {
      return this.bkm;
   }

   public void a(cp var1) {
      this.bkm = var1;
   }

   public cv BY() {
      return this.bka;
   }

   public PropertyMap BZ() {
      return this.bjO;
   }

   public PropertyMap Ca() {
      if (this.bjP.isEmpty()) {
         GameProfile var1 = this.Cm().fillProfileProperties(this.bkm.agw(), false);
         this.bjP.putAll(var1.getProperties());
      }

      return this.bjP;
   }

   public Proxy Cb() {
      return this.bkG;
   }

   public TextureManager Cc() {
      return this.aLn;
   }

   public IResourceManager Cd() {
      return this.bkW;
   }

   public ResourcePackRepository Ce() {
      return this.bla;
   }

   public LanguageManager Cf() {
      return this.blb;
   }

   public TextureMap Cg() {
      return this.bld;
   }

   public boolean Ch() {
      return this.bkQ;
   }

   public boolean Ci() {
      return this.bkn;
   }

   public SoundHandler Cj() {
      return this.ble;
   }

   public MusicTicker$MusicType Ck() {
      return this.bki != null
         ? (
            this.bki.bes.dGB instanceof ae
               ? MusicTicker$MusicType.blR
               : (
                  this.bki.bes.dGB instanceof ad
                     ? (net.minecraft.entity.boss.a.cEq != null && net.minecraft.entity.boss.a.cEp > 0 ? MusicTicker$MusicType.blS : MusicTicker$MusicType.blT)
                     : (this.bki.cLJ.cNc && this.bki.cLJ.cNb ? MusicTicker$MusicType.blP : MusicTicker$MusicType.blO)
               )
         )
         : MusicTicker$MusicType.blN;
   }

   public void Cl() {
      int var1 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() : Keyboard.getEventKey();
      if (var1 != 0
         && !Keyboard.isRepeatEvent()
         && (!(this.bkp instanceof net.minecraft.client.gui.j) || ((net.minecraft.client.gui.j)this.bkp).sm <= BV() - 20L)
         && Keyboard.getEventKeyState()) {
         if (var1 == this.aLB.clc.cO()) {
            this.BB();
         } else if (var1 == this.aLB.ckZ.cO()) {
            this.bky.Fk().c(co.a(this.bkD, this.bjX, this.bjY, this.blc));
         }
      }
   }

   public MinecraftSessionService Cm() {
      return this.blh;
   }

   public SkinManager Cn() {
      return this.bli;
   }

   public Entity Co() {
      return this.bkj;
   }

   public void D(Entity var1) {
      this.bkj = var1;
      this.bkr.L(var1);
   }

   public <V> ListenableFuture<V> a(Callable<V> var1) {
      Validate.notNull(var1);
      if (!this.Cp()) {
         ListenableFutureTask var2 = ListenableFutureTask.create(var1);
         synchronized (this.blj) {
            this.blj.add(var2);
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
      return this.a(Executors.callable(var1));
   }

   @Override
   public boolean Cp() {
      return Thread.currentThread() == this.blk;
   }

   public BlockRendererDispatcher Cq() {
      return this.blm;
   }

   public RenderManager Cr() {
      return this.bkf;
   }

   public RenderItem Cs() {
      return this.bkg;
   }

   public ItemRenderer Ct() {
      return this.bkh;
   }

   public static int Cu() {
      return bkI;
   }

   public ax Cv() {
      return this.bkN;
   }

   public static Map<String, String> Cw() {
      HashMap var0 = Maps.newHashMap();
      var0.put("X-Minecraft-Username", BL().BX().bX());
      var0.put("X-Minecraft-UUID", BL().BX().getPlayerID());
      var0.put("X-Minecraft-Version", "1.8.9");
      return var0;
   }

   public boolean Cx() {
      return this.bjZ;
   }

   public void S(boolean var1) {
      this.bjZ = var1;
   }

   public long Cy() {
      return this.bkP;
   }

   public void Cz() {
      if (this.bkd != null) {
         rip.vantage.network.core.a.aLC().aLL().sendMessage(new rip.vantage.commons.packet.impl.client.community.f("Main menu").aKl());
         boolean var1 = this.BR();
         this.bkd.IB();
         this.a(null);
         if (var1) {
            this.a(new aeb());
         } else {
            this.a(new aq(new aeb()));
         }
      }
   }
}
