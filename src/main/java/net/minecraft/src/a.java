package net.minecraft.src;

import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.c;
import net.minecraft.client.d;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ax;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.optifine.ao;
import net.optifine.bn;
import net.optifine.config.e;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.shaders.ah;
import net.optifine.util.af;
import net.optifine.util.ak;
import net.optifine.util.j;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.PixelFormat;

public class a {
   public static final String dra = "OptiFine";
   public static final String drb = "1.8.9";
   public static final String drc = "HD_U";
   public static final String drd = "L5";
   public static final String dre = "OptiFine_1.8.9_HD_U_L5";
   private static String drf = null;
   private static String drg = null;
   private static boolean drh = false;
   public static String dri = null;
   public static String drj = null;
   public static String drk = null;
   public static String[] drl = null;
   public static e drm = null;
   public static e drn = null;
   public static int dro = -1;
   public static boolean drp = false;
   public static boolean drq = false;
   private static net.minecraft.client.settings.a aLB = null;
   private static final d drr = d.BL();
   private static boolean OA = false;
   private static Thread drs = null;
   private static DisplayMode drt = null;
   private static DisplayMode[] dru = null;
   private static int drv = 0;
   private static int drw = 0;
   public static boolean drx = false;
   private static int dry = 0;
   public static boolean drz = false;
   private static boolean drA = false;
   private static boolean drB = false;
   private static DefaultResourcePack drC = null;
   public static final Float drD = 0.1F;
   private static final Logger drE = LogManager.getLogger();
   public static final boolean drF = System.getProperty("log.detail", "false").equals("true");
   private static String drG = null;
   private static int drH = 0;
   public static float caw;

   public static String getVersion() {
      return "OptiFine_1.8.9_HD_U_L5";
   }

   public static String any() {
      StringBuffer var0 = new StringBuffer(32);
      if (apM()) {
         var0.append("DL: ");
         var0.append(ao.akS());
         var0.append(", ");
      }

      var0.append("OptiFine_1.8.9_HD_U_L5");
      String var1 = ah.aHn();
      if (var1 != null) {
         var0.append(", ");
         var0.append(var1);
      }

      return var0.toString();
   }

   public static void a(net.minecraft.client.settings.a var0) {
      if (aLB == null) {
         aLB = var0;
         drt = Display.getDesktopDisplayMode();
         apw();
         l.f("optifine.ForgeSplashCompatible", Boolean.TRUE);
      }
   }

   public static void anz() {
      anA();
      drv = aLB.clK;
      apD();
      apE();
      drs = Thread.currentThread();
      anM();
      ah.a(d.BL());
   }

   public static void anA() {
      if (!OA && Display.isCreated()) {
         OA = true;
         anB();
      }
   }

   private static void anB() {
      co("");
      co(getVersion());
      co("Build: " + anC());
      co("OS: " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version"));
      co("Java: " + System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
      co("VM: " + System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor"));
      co("LWJGL: " + Sys.getVersion());
      dri = GL11.glGetString(7938);
      drj = GL11.glGetString(7937);
      drk = GL11.glGetString(7936);
      co("OpenGL: " + drj + ", version " + dri + ", " + drk);
      co("OpenGL Version: " + anG());
      if (!GLContext.getCapabilities().OpenGL12) {
         co("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
      }

      drp = GLContext.getCapabilities().GL_NV_fog_distance;
      if (!drp) {
         co("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
      }

      drq = GLContext.getCapabilities().GL_ARB_occlusion_query;
      if (!drq) {
         co("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
      }

      int var0 = ak.BO();
      fQ("Maximum texture size: " + var0 + "x" + var0);
   }

   public static String anC() {
      if (drf == null) {
         try {
            InputStream var0 = a.class.getResourceAsStream("/buildof.txt");
            if (var0 == null) {
               return null;
            }

            drf = g(var0)[0];
         } catch (Exception var1) {
            warn(var1.getClass().getName() + ": " + var1.getMessage());
            drf = "";
         }
      }

      return drf;
   }

   public static boolean anD() {
      return drp;
   }

   public static boolean anE() {
      return drq;
   }

   public static int anF() {
      if (dro < 0) {
         String[] var0 = V("1.8.9", ".");
         int var1 = 0;
         if (var0.length > 0) {
            var1 += 10000 * x(var0[0], 0);
         }

         if (var0.length > 1) {
            var1 += 100 * x(var0[1], 0);
         }

         if (var0.length > 2) {
            var1 += 1 * x(var0[2], 0);
         }

         dro = var1;
      }

      return dro;
   }

   public static String anG() {
      e var0 = anI();
      return var0.aCF() + "." + var0.aCG() + "." + var0.aCH();
   }

   private static e anH() {
      return GLContext.getCapabilities().OpenGL44
         ? new e(4, 4)
         : (
            GLContext.getCapabilities().OpenGL43
               ? new e(4, 3)
               : (
                  GLContext.getCapabilities().OpenGL42
                     ? new e(4, 2)
                     : (
                        GLContext.getCapabilities().OpenGL41
                           ? new e(4, 1)
                           : (
                              GLContext.getCapabilities().OpenGL40
                                 ? new e(4, 0)
                                 : (
                                    GLContext.getCapabilities().OpenGL33
                                       ? new e(3, 3)
                                       : (
                                          GLContext.getCapabilities().OpenGL32
                                             ? new e(3, 2)
                                             : (
                                                GLContext.getCapabilities().OpenGL31
                                                   ? new e(3, 1)
                                                   : (
                                                      GLContext.getCapabilities().OpenGL30
                                                         ? new e(3, 0)
                                                         : (
                                                            GLContext.getCapabilities().OpenGL21
                                                               ? new e(2, 1)
                                                               : (
                                                                  GLContext.getCapabilities().OpenGL20
                                                                     ? new e(2, 0)
                                                                     : (
                                                                        GLContext.getCapabilities().OpenGL15
                                                                           ? new e(1, 5)
                                                                           : (
                                                                              GLContext.getCapabilities().OpenGL14
                                                                                 ? new e(1, 4)
                                                                                 : (
                                                                                    GLContext.getCapabilities().OpenGL13
                                                                                       ? new e(1, 3)
                                                                                       : (
                                                                                          GLContext.getCapabilities().OpenGL12
                                                                                             ? new e(1, 2)
                                                                                             : (
                                                                                                GLContext.getCapabilities().OpenGL11
                                                                                                   ? new e(1, 1)
                                                                                                   : new e(1, 0)
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public static e anI() {
      if (drm == null) {
         String var0 = GL11.glGetString(7938);
         drm = a(var0, null);
         if (drm == null) {
            drm = anH();
         }

         if (drm == null) {
            drm = new e(1, 0);
         }
      }

      return drm;
   }

   public static e anJ() {
      if (drn == null) {
         String var0 = GL11.glGetString(35724);
         drn = a(var0, null);
         if (drn == null) {
            drn = new e(1, 10);
         }
      }

      return drn;
   }

   public static e a(String var0, e var1) {
      try {
         if (var0 == null) {
            return var1;
         } else {
            Pattern var2 = Pattern.compile("([0-9]+)\\.([0-9]+)(\\.([0-9]+))?(.+)?");
            Matcher var3 = var2.matcher(var0);
            if (!var3.matches()) {
               return var1;
            } else {
               int var4 = Integer.parseInt(var3.group(1));
               int var5 = Integer.parseInt(var3.group(2));
               int var6 = var3.group(4) != null ? Integer.parseInt(var3.group(4)) : 0;
               String var7 = var3.group(5);
               return new e(var4, var5, var6, var7);
            }
         }
      } catch (Exception var8) {
         var8.printStackTrace();
         return var1;
      }
   }

   public static String[] anK() {
      if (drl == null) {
         drl = anL();
      }

      return drl;
   }

   private static String[] anL() {
      try {
         e var0 = anI();
         if (var0.aCF() >= 3) {
            int var1 = GL11.glGetInteger(33309);
            if (var1 > 0) {
               String[] var2 = new String[var1];

               for (int var3 = 0; var3 < var1; var3++) {
                  var2[var3] = GL30.glGetStringi(7939, var3);
               }

               return var2;
            }
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      try {
         String var6 = GL11.glGetString(7939);
         return var6.split(" ");
      } catch (Exception var4) {
         var4.printStackTrace();
         return new String[0];
      }
   }

   public static void anM() {
      apw();
      byte var0 = 8;
      if (apx()) {
         if (apy()) {
            drs.setPriority(10);
            G("Server thread", 1);
         } else {
            drs.setPriority(5);
            G("Server thread", 5);
         }
      } else {
         drs.setPriority(10);
         G("Server thread", 5);
      }
   }

   private static void G(String var0, int var1) {
      try {
         ThreadGroup var2 = Thread.currentThread().getThreadGroup();
         if (var2 == null) {
            return;
         }

         int var3 = (var2.activeCount() + 10) * 2;
         Thread[] var4 = new Thread[var3];
         var2.enumerate(var4, false);

         for (int var5 = 0; var5 < var4.length; var5++) {
            Thread var6 = var4[var5];
            if (var6 != null && var6.getName().startsWith(var0)) {
               var6.setPriority(var1);
            }
         }
      } catch (Throwable var7) {
         warn(var7.getClass().getName() + ": " + var7.getMessage());
      }
   }

   public static boolean anN() {
      return Thread.currentThread() == drs;
   }

   private static void anO() {
      bn var0 = new bn();
      var0.start();
   }

   public static boolean anP() {
      return aLB.ccH > 0;
   }

   public static int Pi() {
      return aLB.ccH;
   }

   public static int anQ() {
      switch (aLB.clC) {
         case 0:
            return 9986;
         case 1:
            return 9986;
         case 2:
            if (Mq()) {
               return 9985;
            }

            return 9986;
         case 3:
            if (Mq()) {
               return 9987;
            }

            return 9986;
         default:
            return 9986;
      }
   }

   public static boolean anR() {
      float var0 = anS();
      return var0 > drD + 1.0E-5F;
   }

   public static float anS() {
      return drD;
   }

   public static boolean anT() {
      return anD() && aLB.clA == 2;
   }

   public static boolean anU() {
      return aLB.clA == 1;
   }

   public static boolean anV() {
      return aLB.clA == 3;
   }

   public static boolean anW() {
      return aLB.clA != 3;
   }

   public static float anX() {
      return aLB.clB;
   }

   public static void fP(String var0) {
      if (drF) {
         drE.info("[OptiFine] " + var0);
      }
   }

   public static void fQ(String var0) {
      drE.info("[OptiFine] " + var0);
   }

   public static void warn(String var0) {
      drE.warn("[OptiFine] " + var0);
   }

   public static void error(String var0) {
      drE.error("[OptiFine] " + var0);
   }

   public static void co(String var0) {
      fQ(var0);
   }

   public static int anY() {
      return aLB.cmb;
   }

   public static boolean anZ() {
      return aLB.cmc;
   }

   public static boolean aoa() {
      return aLB.clP == 0 ? aLB.bab : aLB.clP == 2;
   }

   public static boolean aob() {
      return aLB.clP == 3;
   }

   public static boolean aoc() {
      return aLB.clM != 0 ? aLB.clM == 2 : (aps() && !ah.eGU.aCv() ? ah.eGU.aIm() : (dry != 0 ? dry == 2 : aLB.bab));
   }

   public static boolean aod() {
      return aLB.clM != 0 ? aLB.clM == 3 : (aps() && !ah.eGU.aCv() ? ah.eGU.aIn() : dry != 0 && dry == 3);
   }

   public static void aoe() {
      dry = 0;
      IResourceManager var0 = Cd();
      if (var0 != null) {
         try {
            InputStream var1 = var0.v(new ResourceLocation("mcpatcher/color.properties")).getInputStream();
            if (var1 == null) {
               return;
            }

            af var2 = new af();
            var2.load(var1);
            var1.close();
            String var3 = var2.getProperty("clouds");
            if (var3 == null) {
               return;
            }

            fQ("Texture pack clouds: " + var3);
            var3 = var3.toLowerCase();
            if (var3.equals("fast")) {
               dry = 1;
            }

            if (var3.equals("fancy")) {
               dry = 2;
            }

            if (var3.equals("off")) {
               dry = 3;
            }
         } catch (Exception var4) {
         }
      }
   }

   public static ModelManager JH() {
      return drr.Cs().bll;
   }

   public static boolean aof() {
      return aLB.clO == 0 ? aLB.bab : aLB.clO != 1;
   }

   public static boolean aog() {
      return aLB.clO == 4;
   }

   public static boolean aoh() {
      return aLB.clO == 0 ? !aLB.bab : aLB.clO == 4;
   }

   public static boolean aoi() {
      return aLB.clQ == 0 ? aLB.bab : aLB.clQ == 2;
   }

   public static int A(int var0, int var1, int var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static float F(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   public static double ad(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   public static float bE(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   public static boolean aoj() {
      return aLB.cmC != 2;
   }

   public static boolean aok() {
      return aLB.cmC == 1;
   }

   public static boolean aol() {
      return aLB.cmF;
   }

   public static boolean aom() {
      return aLB.cmD != 2;
   }

   public static boolean aon() {
      return aLB.cmD == 1;
   }

   public static boolean aoo() {
      return aLB.cmE;
   }

   public static boolean aop() {
      return aLB.cmG;
   }

   public static boolean aoq() {
      return aLB.cmH;
   }

   public static boolean aor() {
      return aLB.cmI;
   }

   public static boolean aos() {
      return aLB.cmJ;
   }

   public static boolean aot() {
      return aLB.cmK;
   }

   public static boolean aou() {
      return aLB.cmL;
   }

   public static boolean aov() {
      return aLB.cmM;
   }

   public static boolean aow() {
      return aLB.cmN;
   }

   public static boolean aox() {
      return aLB.cmO;
   }

   public static boolean aoy() {
      return aLB.cmP;
   }

   public static float aoz() {
      return aps() && ah.eHC >= 0.0F ? ah.eHC : aLB.clJ;
   }

   public static String J(List var0) {
      return b(var0, ", ");
   }

   public static String b(List var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.size() * 5);

         for (int var3 = 0; var3 < var0.size(); var3++) {
            Object var4 = var0.get(var3);
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static String c(Object[] var0) {
      return a(var0, ", ");
   }

   public static String a(Object[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            Object var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static String k(int[] var0) {
      return a(var0, ", ");
   }

   public static String a(int[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            int var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static String f(float[] var0) {
      return a(var0, ", ");
   }

   public static String a(float[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            float var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static d BL() {
      return drr;
   }

   public static TextureManager Cc() {
      return drr.Cc();
   }

   public static IResourceManager Cd() {
      return drr.Cd();
   }

   public static InputStream u(ResourceLocation var0) {
      return d(drr.Cd(), var0);
   }

   public static InputStream d(IResourceManager var0, ResourceLocation var1) {
      IResource var2 = var0.v(var1);
      return var2 == null ? null : var2.getInputStream();
   }

   public static IResource v(ResourceLocation var0) {
      return drr.Cd().v(var0);
   }

   public static boolean F(ResourceLocation var0) {
      if (var0 == null) {
         return false;
      } else {
         IResourcePack var1 = H(var0);
         return var1 != null;
      }
   }

   public static boolean e(IResourceManager var0, ResourceLocation var1) {
      try {
         IResource var2 = var0.v(var1);
         return var2 != null;
      } catch (IOException var3) {
         return false;
      }
   }

   public static IResourcePack[] aoA() {
      ResourcePackRepository var0 = drr.Ce();
      List var1 = var0.Qv();
      ArrayList var2 = new ArrayList();

      for (Object var4 : var1) {
         ResourcePackRepository$Entry var5 = (ResourcePackRepository$Entry)var4;
         var2.add(var5.QC());
      }

      if (var0.Qy() != null) {
         var2.add(var0.Qy());
      }

      return var2.toArray(new IResourcePack[var2.size()]);
   }

   public static String aoB() {
      if (drr.Ce() == null) {
         return "";
      } else {
         IResourcePack[] var0 = aoA();
         if (var0.length <= 0) {
            return aoC().PR();
         } else {
            String[] var1 = new String[var0.length];

            for (int var2 = 0; var2 < var0.length; var2++) {
               var1[var2] = var0[var2].PR();
            }

            return c(var1);
         }
      }
   }

   public static DefaultResourcePack aoC() {
      if (drC == null) {
         d var0 = d.BL();
         drC = (DefaultResourcePack)g.a(var0, g.euE);
         if (drC == null) {
            ResourcePackRepository var1 = var0.Ce();
            if (var1 != null) {
               drC = (DefaultResourcePack)var1.cgV;
            }
         }
      }

      return drC;
   }

   public static boolean G(ResourceLocation var0) {
      IResourcePack var1 = H(var0);
      return var1 == aoC();
   }

   public static IResourcePack H(ResourceLocation var0) {
      ResourcePackRepository var1 = drr.Ce();
      IResourcePack var2 = var1.Qy();
      if (var2 != null && var2.s(var0)) {
         return var2;
      } else {
         List var3 = var1.chc;

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            ResourcePackRepository$Entry var5 = (ResourcePackRepository$Entry)var3.get(var4);
            IResourcePack var6 = var5.QC();
            if (var6.s(var0)) {
               return var6;
            }
         }

         return aoC().s(var0) ? aoC() : null;
      }
   }

   public static RenderGlobal aoD() {
      return drr.bke;
   }

   public static boolean aoE() {
      return aLB.clR != 3;
   }

   public static boolean aoF() {
      return aLB.clR == 2;
   }

   public static boolean aoG() {
      return aLB.clW;
   }

   public static boolean aoH() {
      return aLB.clX;
   }

   public static boolean aoI() {
      return aLB.clZ;
   }

   public static boolean aoJ() {
      return aoI() && (!aps() || ah.aFZ());
   }

   public static boolean aoK() {
      return aoI() && (!aps() || ah.aGa());
   }

   public static boolean aoL() {
      return (!aps() || ah.aGb()) && (aLB.cma == 0 ? aLB.bab : aLB.cma == 2);
   }

   public static boolean aoM() {
      return aLB.clY;
   }

   public static void k(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         var3.printStackTrace();
      }
   }

   public static boolean aoN() {
      return aLB.cmd == 1;
   }

   public static boolean aoO() {
      return aLB.cmd == 0;
   }

   public static boolean aoP() {
      return aLB.cmd == 2;
   }

   public static boolean aoQ() {
      return aLB.cme;
   }

   public static int aoR() {
      return aLB.clL;
   }

   public static boolean aoS() {
      return aoR() > 1;
   }

   public static int aoT() {
      return drv;
   }

   public static boolean aoU() {
      return aoT() > 0;
   }

   public static boolean aoV() {
      return apt().clK > 0;
   }

   public static boolean Mq() {
      return aoR() > 1 || aoT() > 0;
   }

   public static boolean B(int var0, int var1, int var2) {
      return var0 >= var1 && var0 <= var2;
   }

   public static boolean G(float var0, float var1, float var2) {
      return var0 >= var1 && var0 <= var2;
   }

   public static boolean aoW() {
      return aLB.cmQ;
   }

   public static boolean aoX() {
      return aLB.cmf;
   }

   public static Dimension aoY() {
      if (drt == null) {
         return null;
      } else if (aLB == null) {
         return new Dimension(drt.getWidth(), drt.getHeight());
      } else {
         String var0 = aLB.cmg;
         if (var0.equals("Default")) {
            return new Dimension(drt.getWidth(), drt.getHeight());
         } else {
            String[] var1 = V(var0, " x");
            return var1.length < 2 ? new Dimension(drt.getWidth(), drt.getHeight()) : new Dimension(x(var1[0], -1), x(var1[1], -1));
         }
      }
   }

   public static int x(String var0, int var1) {
      try {
         if (var0 == null) {
            return var1;
         } else {
            var0 = var0.trim();
            return Integer.parseInt(var0);
         }
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   public static float b(String var0, float var1) {
      try {
         if (var0 == null) {
            return var1;
         } else {
            var0 = var0.trim();
            return Float.parseFloat(var0);
         }
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   public static boolean p(String var0, boolean var1) {
      try {
         if (var0 == null) {
            return var1;
         } else {
            var0 = var0.trim();
            return Boolean.parseBoolean(var0);
         }
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   public static Boolean a(String var0, Boolean var1) {
      try {
         if (var0 == null) {
            return var1;
         } else {
            var0 = var0.trim().toLowerCase();
            return var0.equals("true") ? Boolean.TRUE : (var0.equals("false") ? Boolean.FALSE : var1);
         }
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   public static String[] V(String var0, String var1) {
      StringTokenizer var2 = new StringTokenizer(var0, var1);
      ArrayList var3 = new ArrayList();

      while (var2.hasMoreTokens()) {
         String var4 = var2.nextToken();
         var3.add(var4);
      }

      return var3.toArray(new String[var3.size()]);
   }

   public static DisplayMode aoZ() {
      return drt;
   }

   public static DisplayMode[] apa() {
      if (dru == null) {
         try {
            DisplayMode[] var0 = Display.getAvailableDisplayModes();
            Set var1 = a(var0);
            ArrayList var2 = new ArrayList();

            for (Dimension var4 : var1) {
               DisplayMode[] var5 = a(var0, var4);
               DisplayMode var6 = a(var5, drt);
               if (var6 != null) {
                  var2.add(var6);
               }
            }

            DisplayMode[] var8 = var2.toArray(new DisplayMode[var2.size()]);
            Arrays.sort(var8, new j());
            return var8;
         } catch (Exception var7) {
            var7.printStackTrace();
            dru = new DisplayMode[]{drt};
         }
      }

      return dru;
   }

   public static DisplayMode apb() {
      DisplayMode[] var0 = apa();
      if (var0 != null && var0.length >= 1) {
         DisplayMode var1 = var0[var0.length - 1];
         return drt.getWidth() > var1.getWidth() ? drt : (drt.getWidth() == var1.getWidth() && drt.getHeight() > var1.getHeight() ? drt : var1);
      } else {
         return drt;
      }
   }

   private static Set<Dimension> a(DisplayMode[] var0) {
      HashSet var1 = new HashSet();

      for (int var2 = 0; var2 < var0.length; var2++) {
         DisplayMode var3 = var0[var2];
         Dimension var4 = new Dimension(var3.getWidth(), var3.getHeight());
         var1.add(var4);
      }

      return var1;
   }

   private static DisplayMode[] a(DisplayMode[] var0, Dimension var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var0.length; var3++) {
         DisplayMode var4 = var0[var3];
         if ((double)var4.getWidth() == var1.getWidth() && (double)var4.getHeight() == var1.getHeight()) {
            var2.add(var4);
         }
      }

      return var2.toArray(new DisplayMode[var2.size()]);
   }

   private static DisplayMode a(DisplayMode[] var0, DisplayMode var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            DisplayMode var3 = var0[var2];
            if (var3.getBitsPerPixel() == var1.getBitsPerPixel() && var3.getFrequency() == var1.getFrequency()) {
               return var3;
            }
         }
      }

      if (var0.length <= 0) {
         return null;
      } else {
         Arrays.sort(var0, new j());
         return var0[var0.length - 1];
      }
   }

   public static String[] apc() {
      DisplayMode[] var0 = apa();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         DisplayMode var3 = var0[var2];
         String var4 = var3.getWidth() + "x" + var3.getHeight();
         var1[var2] = var4;
      }

      return var1;
   }

   public static DisplayMode a(Dimension var0) {
      DisplayMode[] var1 = apa();

      for (int var2 = 0; var2 < var1.length; var2++) {
         DisplayMode var3 = var1[var2];
         if (var3.getWidth() == var0.width && var3.getHeight() == var0.height) {
            return var3;
         }
      }

      return drt;
   }

   public static boolean apd() {
      return aLB.cmR;
   }

   public static boolean ape() {
      return aLB.cmS;
   }

   public static boolean apf() {
      return aLB.cmh;
   }

   public static boolean apg() {
      return aLB.cmi;
   }

   public static void fR(String var0) {
   }

   public static boolean aph() {
      return aLB.cmj;
   }

   public static boolean api() {
      return aLB.cml;
   }

   public static boolean apj() {
      return aLB.cmm;
   }

   public static boolean apk() {
      return aLB.cmk;
   }

   public static boolean apl() {
      return aLB.cmn;
   }

   public static boolean apm() {
      return aLB.cmo != 3;
   }

   public static boolean apn() {
      return aLB.cmq;
   }

   public static boolean apo() {
      return aLB.cmr;
   }

   public static boolean app() {
      return aLB.cmo == 2;
   }

   public static boolean apq() {
      return aLB.cmt;
   }

   public static boolean apr() {
      return aLB.cmu == 0 ? aLB.bab : aLB.cmu == 2;
   }

   public static boolean aps() {
      return ah.eGG;
   }

   public static String[] i(File var0) {
      FileInputStream var1 = new FileInputStream(var0);
      return g(var1);
   }

   public static String[] g(InputStream var0) {
      ArrayList var1 = new ArrayList();
      InputStreamReader var2 = new InputStreamReader(var0, StandardCharsets.US_ASCII);
      BufferedReader var3 = new BufferedReader(var2);

      while (true) {
         String var4 = var3.readLine();
         if (var4 == null) {
            return var1.toArray(new String[var1.size()]);
         }

         var1.add(var4);
      }
   }

   public static String j(File var0) {
      FileInputStream var1 = new FileInputStream(var0);
      return a(var1, "ASCII");
   }

   public static String h(InputStream var0) {
      return a(var0, "ASCII");
   }

   public static String a(InputStream var0, String var1) {
      InputStreamReader var2 = new InputStreamReader(var0, var1);
      BufferedReader var3 = new BufferedReader(var2);
      StringBuffer var4 = new StringBuffer();

      while (true) {
         String var5 = var3.readLine();
         if (var5 == null) {
            return var4.toString();
         }

         var4.append(var5);
         var4.append("\n");
      }
   }

   public static byte[] i(InputStream var0) {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[1024];

      while (true) {
         int var3 = var0.read(var2);
         if (var3 < 0) {
            var0.close();
            return var1.toByteArray();
         }

         var1.write(var2, 0, var3);
      }
   }

   public static net.minecraft.client.settings.a apt() {
      return aLB;
   }

   public static String apu() {
      return drg;
   }

   public static void fS(String var0) {
      drg = var0;
   }

   public static int W(String var0, String var1) {
      String[] var2 = fT(var0);
      String[] var3 = fT(var1);
      String var4 = var2[0];
      String var5 = var3[0];
      if (!var4.equals(var5)) {
         return var4.compareTo(var5);
      } else {
         int var6 = x(var2[1], -1);
         int var7 = x(var3[1], -1);
         if (var6 != var7) {
            return var6 - var7;
         } else {
            String var8 = var2[2];
            String var9 = var3[2];
            if (!var8.equals(var9)) {
               if (var8.isEmpty()) {
                  return 1;
               }

               if (var9.isEmpty()) {
                  return -1;
               }
            }

            return var8.compareTo(var9);
         }
      }
   }

   private static String[] fT(String var0) {
      if (var0 != null && var0.length() > 0) {
         Pattern var1 = Pattern.compile("([A-Z])([0-9]+)(.*)");
         Matcher var2 = var1.matcher(var0);
         if (!var2.matches()) {
            return new String[]{"", "", ""};
         } else {
            String var3 = fU(var2.group(1));
            String var4 = fU(var2.group(2));
            String var5 = fU(var2.group(3));
            return new String[]{var3, var4, var5};
         }
      } else {
         return new String[]{"", "", ""};
      }
   }

   public static int hh(int var0) {
      var0 = var0 ^ 61 ^ var0 >> 16;
      var0 += var0 << 3;
      var0 ^= var0 >> 4;
      var0 *= 668265261;
      return var0 ^ var0 >> 15;
   }

   public static int d(b var0, int var1) {
      int var2 = hh(var1 + 37);
      var2 = hh(var2 + var0.xf());
      var2 = hh(var2 + var0.xj());
      return hh(var2 + var0.xg());
   }

   public static int apv() {
      return drw;
   }

   public static void apw() {
      drw = Runtime.getRuntime().availableProcessors();
   }

   public static boolean apx() {
      return apv() <= 1;
   }

   public static boolean apy() {
      return aLB.clF;
   }

   public static boolean apz() {
      return aLB.clG;
   }

   public static boolean apA() {
      return aLB.cmv;
   }

   public static boolean apB() {
      return aLB.cmw;
   }

   public static int apC() {
      return aLB == null ? 10 : aLB.bRR;
   }

   public static boolean a(Object var0, Object var1) {
      return var0 == var1 || var0 != null && var0.equals(var1);
   }

   public static boolean e(Object var0, Object[] var1) {
      if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var1[var2];
            if (a(var0, var3)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean d(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return true;
         }
      }

      return false;
   }

   public static boolean f(Object var0, Object[] var1) {
      if (var1 == null) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = var1[var2];
            if (var0 == var3) {
               return true;
            }
         }

         return false;
      }
   }

   public static String fU(String var0) {
      return var0 == null ? "" : var0;
   }

   public static void apD() {
      int var0 = aoT();
      if (var0 > 0) {
         DisplayMode var1 = Display.getDisplayMode();
         fQ("FSAA Samples: " + var0);

         try {
            Display.destroy();
            Display.setDisplayMode(var1);
            Display.create(new PixelFormat().withDepthBits(24).withSamples(var0));
            Display.setResizable(false);
            Display.setResizable(true);
         } catch (LWJGLException var15) {
            warn("Error setting FSAA: " + var0 + "x");
            var15.printStackTrace();

            try {
               Display.setDisplayMode(var1);
               Display.create(new PixelFormat().withDepthBits(24));
               Display.setResizable(false);
               Display.setResizable(true);
            } catch (LWJGLException var14) {
               var14.printStackTrace();

               try {
                  Display.setDisplayMode(var1);
                  Display.create();
                  Display.setResizable(false);
                  Display.setResizable(true);
               } catch (LWJGLException var13) {
                  var13.printStackTrace();
               }
            }
         }

         if (!d.bjJ && aoC() != null) {
            InputStream var2 = null;
            InputStream var3 = null;

            try {
               var2 = aoC().t(new ResourceLocation("icons/icon_16x16.png"));
               var3 = aoC().t(new ResourceLocation("icons/icon_32x32.png"));
               if (var2 != null && var3 != null) {
                  Display.setIcon(new ByteBuffer[]{j(var2), j(var3)});
               }
            } catch (IOException var11) {
               warn("Error setting window icon: " + var11.getClass().getName() + ": " + var11.getMessage());
            } finally {
               IOUtils.closeQuietly(var2);
               IOUtils.closeQuietly(var3);
            }
         }
      }
   }

   private static ByteBuffer j(InputStream var0) {
      BufferedImage var1 = ImageIO.read(var0);
      int[] var2 = var1.getRGB(0, 0, var1.getWidth(), var1.getHeight(), null, 0, var1.getWidth());
      ByteBuffer var3 = ByteBuffer.allocate(4 * var2.length);

      for (int var7 : var2) {
         var3.putInt(var7 << 8 | var7 >> 24 & 0xFF);
      }

      var3.flip();
      return var3;
   }

   public static void apE() {
      try {
         if (drr.BW()) {
            if (drA) {
               return;
            }

            drA = true;
            drB = false;
            DisplayMode var0 = Display.getDisplayMode();
            Dimension var1 = aoY();
            if (var1 == null) {
               return;
            }

            if (var0.getWidth() == var1.width && var0.getHeight() == var1.height) {
               return;
            }

            DisplayMode var2 = a(var1);
            if (var2 == null) {
               return;
            }

            Display.setDisplayMode(var2);
            drr.bjX = Display.getDisplayMode().getWidth();
            drr.bjY = Display.getDisplayMode().getHeight();
            if (drr.bjX <= 0) {
               drr.bjX = 1;
            }

            if (drr.bjY <= 0) {
               drr.bjY = 1;
            }

            if (drr.bkp != null) {
               ScaledResolution var3 = new ScaledResolution(drr);
               int var4 = var3.getScaledWidth();
               int var5 = var3.getScaledHeight();
               drr.bkp.setWorldAndResolution(drr, var4, var5);
            }

            BC();
            Display.setFullscreen(true);
            drr.aLB.RF();
            GlStateManager.Kz();
         } else {
            if (drB) {
               return;
            }

            drB = true;
            drA = false;
            drr.aLB.RF();
            Display.update();
            GlStateManager.Kz();
            Display.setResizable(false);
            Display.setResizable(true);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
         aLB.cmg = "Default";
         aLB.RC();
      }
   }

   public static void BC() {
      drr.Bi().ak(drr.bjX, drr.bjY);
      if (drr.bkr != null) {
         drr.bkr.N(drr.bjX, drr.bjY);
      }

      drr.bkq = new c(drr);
   }

   public static Object[] a(Object[] var0, Object var1) {
      if (var0 == null) {
         throw new NullPointerException("The given array is NULL");
      } else {
         int var2 = var0.length;
         int var3 = var2 + 1;
         Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3);
         System.arraycopy(var0, 0, var4, 0, var2);
         var4[var2] = var1;
         return var4;
      }
   }

   public static Object[] a(Object[] var0, Object var1, int var2) {
      ArrayList var3 = new ArrayList<>(Arrays.asList(var0));
      var3.add(var2, var1);
      Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3.size());
      return var3.toArray(var4);
   }

   public static Object[] a(Object[] var0, Object[] var1) {
      if (var0 == null) {
         throw new NullPointerException("The given array is NULL");
      } else if (var1.length == 0) {
         return var0;
      } else {
         int var2 = var0.length;
         int var3 = var2 + var1.length;
         Object[] var4 = (Object[])Array.newInstance(var0.getClass().getComponentType(), var3);
         System.arraycopy(var0, 0, var4, 0, var2);
         System.arraycopy(var1, 0, var4, var2, var1.length);
         return var4;
      }
   }

   public static Object[] b(Object[] var0, Object var1) {
      ArrayList var2 = new ArrayList<>(Arrays.asList(var0));
      var2.remove(var1);
      return a(var2, var0.getClass().getComponentType());
   }

   public static Object[] a(Collection var0, Class var1) {
      if (var0 == null) {
         return null;
      } else if (var1 == null) {
         return null;
      } else if (var1.isPrimitive()) {
         throw new IllegalArgumentException("Can not make arrays with primitive elements (int, double), element class: " + var1);
      } else {
         Object[] var2 = (Object[])Array.newInstance(var1, var0.size());
         return var0.toArray(var2);
      }
   }

   public static boolean apF() {
      return aLB.cmp;
   }

   public static void apG() {
      int var0 = d.Cu();
      String var1 = fV(drr.blo);
      int var2 = drr.bke.LH();
      int var3 = drr.bke.LI();
      int var4 = drr.bke.LJ();
      String var5 = var0 + "/" + apH() + " fps, C: " + var2 + ", E: " + var3 + "+" + var4 + ", U: " + var1;
      drr.fontRendererObj.a(var5, 2.0, 2.0, -2039584);
   }

   public static int apH() {
      if (drr.blo == drG) {
         return drH;
      } else {
         drG = drr.blo;
         ax var0 = drr.Cv();
         long[] var1 = var0.atU();
         int var2 = var0.atT();
         int var3 = var0.atS();
         if (var2 == var3) {
            return drH;
         } else {
            int var4 = d.Cu();
            if (var4 <= 0) {
               var4 = 1;
            }

            long var5 = (long)(1.0 / (double)var4 * 1.0E9);
            long var7 = var5;
            long var9 = 0L;

            for (int var11 = bt.aI(var2 - 1, var1.length); var11 != var3 && (double)var9 < 1.0E9; var11 = bt.aI(var11 - 1, var1.length)) {
               long var12 = var1[var11];
               if (var12 > var7) {
                  var7 = var12;
               }

               var9 += var12;
            }

            double var14 = (double)var7 / 1.0E9;
            drH = (int)(1.0 / var14);
            return drH;
         }
      }
   }

   private static String fV(String var0) {
      int var1 = var0.indexOf(40);
      if (var1 < 0) {
         return "";
      } else {
         int var2 = var0.indexOf(32, var1);
         return var2 < 0 ? "" : var0.substring(var1 + 1, var2);
      }
   }

   public static int apI() {
      String var0 = System.getenv("ProgramFiles(X86)");
      return var0 != null ? 64 : 32;
   }

   public static int apJ() {
      String[] var0 = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var2 = var0[var1];
         String var3 = System.getProperty(var2);
         if (var3 != null && var3.contains("64")) {
            return 64;
         }
      }

      return 32;
   }

   public static boolean apK() {
      return drh;
   }

   public static void cq(boolean var0) {
      drh = var0;
   }

   public static boolean apL() {
      return false;
   }

   public static void X(String var0, String var1) {
      net.optifine.gui.e var2 = new net.optifine.gui.e(drr.bkp, var0, var1);
      drr.a(var2);
   }

   public static int[] b(int[] var0, int var1) {
      return a(var0, new int[]{var1});
   }

   public static int[] a(int[] var0, int[] var1) {
      if (var0 != null && var1 != null) {
         int var2 = var0.length;
         int var3 = var2 + var1.length;
         int[] var4 = new int[var3];
         System.arraycopy(var0, 0, var4, 0, var2);
         System.arraycopy(var1, 0, var4, var2, var1.length);
         return var4;
      } else {
         throw new NullPointerException("The given array is NULL");
      }
   }

   public static DynamicTexture a(DynamicTexture var0) {
      try {
         ResourceLocation var1 = new ResourceLocation("textures/gui/title/mojang.png");
         InputStream var2 = u(var1);
         if (var2 == null) {
            return var0;
         } else {
            BufferedImage var3 = ImageIO.read(var2);
            return var3 == null ? var0 : new DynamicTexture(var3);
         }
      } catch (Exception var5) {
         warn(var5.getClass().getName() + ": " + var5.getMessage());
         return var0;
      }
   }

   public static void f(File var0, String var1) {
      FileOutputStream var2 = new FileOutputStream(var0);
      byte[] var3 = var1.getBytes(StandardCharsets.US_ASCII);
      var2.write(var3);
      var2.close();
   }

   public static TextureMap Rn() {
      return BL().Cg();
   }

   public static boolean apM() {
      return aLB.cmx != 3;
   }

   public static boolean apN() {
      return aLB.cmx == 1;
   }

   public static boolean apO() {
      return apM() && (!aps() || ah.apO());
   }

   public static boolean apP() {
      return aLB.cmy;
   }

   public static boolean apQ() {
      return aLB.cmz;
   }

   public static int apR() {
      return aLB.cmB;
   }

   public static int[] a(Integer[] var0) {
      if (var0 == null) {
         return null;
      } else if (var0.length == 0) {
         return new int[0];
      } else {
         int[] var1 = new int[var0.length];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var0[var2];
         }

         return var1;
      }
   }

   public static boolean apS() {
      return aLB.clH;
   }

   public static boolean apT() {
      return OpenGlHelper.Lh();
   }

   public static boolean apU() {
      return aLB.clE;
   }

   public static boolean a(URI var0) {
      try {
         Desktop.getDesktop().browse(var0);
         return true;
      } catch (Exception var2) {
         warn("Error opening link: " + var0);
         warn(var2.getClass().getName() + ": " + var2.getMessage());
         return false;
      }
   }

   public static boolean apV() {
      return aLB.cmA;
   }

   public static String a(boolean[] var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuffer var2 = new StringBuffer(var0.length * 5);

         for (int var3 = 0; var3 < var0.length; var3++) {
            boolean var4 = var0[var3];
            if (var3 > 0) {
               var2.append(var1);
            }

            var2.append(var4);
         }

         return var2.toString();
      }
   }

   public static boolean BR() {
      return drr.BS() != null && drr.BR();
   }

   public static IntBuffer cF(int var0) {
      return GLAllocation.cE(var0 << 2).asIntBuffer();
   }

   public static String hi(int var0) {
      switch (var0) {
         case 0:
            return "No error";
         case 1280:
            return "Invalid enum";
         case 1281:
            return "Invalid value";
         case 1282:
            return "Invalid operation";
         case 1283:
            return "Stack overflow";
         case 1284:
            return "Stack underflow";
         case 1285:
            return "Out of memory";
         case 1286:
            return "Invalid framebuffer operation";
         default:
            return "Unknown";
      }
   }

   public static boolean e(Boolean var0) {
      return var0 != null && var0;
   }

   public static boolean apW() {
      return aps() && !ah.aHF();
   }
}
