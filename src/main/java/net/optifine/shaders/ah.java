package net.optifine.shaders;

import com.google.common.base.Charsets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.av;
import net.minecraft.world.World;
import net.optifine.aw;
import org.apache.commons.io.IOUtils;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.ARBGeometryShader4;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.util.vector.Vector4f;

public class ah {
   static net.minecraft.client.d P;
   static EntityRenderer bkr;
   public static boolean eBe = false;
   public static boolean eBf = false;
   public static ContextCapabilities eBg;
   public static String eBh;
   public static String eBi;
   public static String eBj;
   public static boolean eBk = false;
   public static int eBl = 0;
   private static int eBm = 0;
   private static int eBn = 0;
   public static int eBo = 0;
   public static int eBp = 0;
   public static boolean eBq = false;
   public static boolean eBr = false;
   public static boolean eBs = false;
   public static boolean eBt = false;
   public static boolean eBu = false;
   public static boolean eBv = false;
   public static boolean eBw;
   private static boolean eBx;
   private static boolean eBy;
   private static boolean eBz;
   private static boolean eBA;
   private static boolean eBB;
   public static boolean eBC = false;
   public static boolean eBD = false;
   public static boolean eBE = false;
   static float[] eBF = new float[4];
   static float[] eBG = new float[4];
   static float[] eBH = new float[4];
   static float[] eBI = new float[4];
   static float[] eBJ = new float[4];
   static float[] eBK = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
   static float[] eBL = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
   static float[] eBM = new float[]{0.0F, -100.0F, 0.0F, 0.0F};
   private static final float[] eBN = new float[16];
   static float eBO;
   static float eBP;
   static float eBQ;
   static float eBR;
   static float eBS;
   static float eBT;
   static long dfv = 0L;
   static long eBU = 0L;
   static long eBV = 0L;
   static float eBW = 0.0F;
   static float eBX = 0.0F;
   static float eBY = 0.0F;
   static int eBZ = 0;
   static long bjD = 0L;
   static long brq = 0L;
   static long eCa = 0L;
   static int ccw = 0;
   static float eCb = 0.0F;
   static float eCc = 0.0F;
   static int eCd = 0;
   static float eCe = 0.0F;
   static float eCf = 0.0F;
   public static float eCg = 600.0F;
   public static float eCh = 200.0F;
   public static float eCi = 10.0F;
   static boolean eCj = false;
   static int eCk = 0;
   static int eCl = 0;
   static float eCm = 0.0F;
   static float eCn = 0.0F;
   static float eCo = 0.0F;
   static float eCp = 0.0F;
   static float eCq = 0.0F;
   static float eCr = 1.0F;
   static boolean eCs = false;
   static int eCt = 1;
   static float eCu = 0.0F;
   static float eCv = 0.0F;
   static boolean eCw = false;
   static boolean eCx = true;
   public static int eCy = 10;
   public static int eCz = 11;
   public static int eCA = 12;
   public static boolean eCB = false;
   public static boolean eCC = false;
   public static boolean eCD = false;
   public static boolean eCE = false;
   public static boolean eCF = false;
   public static boolean eCG = false;
   private static boolean eCH = false;
   private static int eCI = 3;
   private static boolean eCJ = false;
   public static int eCK = 0;
   public static int eCL = 0;
   private static final net.optifine.shaders.uniform.p eCM = new net.optifine.shaders.uniform.p();
   public static net.optifine.shaders.uniform.l eCN = eCM.jY("entityColor");
   public static net.optifine.shaders.uniform.h eCO = eCM.jT("entityId");
   public static net.optifine.shaders.uniform.h eCP = eCM.jT("blockEntityId");
   public static net.optifine.shaders.uniform.h eCQ = eCM.jT("texture");
   public static net.optifine.shaders.uniform.h eCR = eCM.jT("lightmap");
   public static net.optifine.shaders.uniform.h eCS = eCM.jT("normals");
   public static net.optifine.shaders.uniform.h eCT = eCM.jT("specular");
   public static net.optifine.shaders.uniform.h eCU = eCM.jT("shadow");
   public static net.optifine.shaders.uniform.h eCV = eCM.jT("watershadow");
   public static net.optifine.shaders.uniform.h eCW = eCM.jT("shadowtex0");
   public static net.optifine.shaders.uniform.h eCX = eCM.jT("shadowtex1");
   public static net.optifine.shaders.uniform.h eCY = eCM.jT("depthtex0");
   public static net.optifine.shaders.uniform.h eCZ = eCM.jT("depthtex1");
   public static net.optifine.shaders.uniform.h eDa = eCM.jT("shadowcolor");
   public static net.optifine.shaders.uniform.h eDb = eCM.jT("shadowcolor0");
   public static net.optifine.shaders.uniform.h eDc = eCM.jT("shadowcolor1");
   public static net.optifine.shaders.uniform.h eDd = eCM.jT("noisetex");
   public static net.optifine.shaders.uniform.h eDe = eCM.jT("gcolor");
   public static net.optifine.shaders.uniform.h eDf = eCM.jT("gdepth");
   public static net.optifine.shaders.uniform.h eDg = eCM.jT("gnormal");
   public static net.optifine.shaders.uniform.h eDh = eCM.jT("composite");
   public static net.optifine.shaders.uniform.h eDi = eCM.jT("gaux1");
   public static net.optifine.shaders.uniform.h eDj = eCM.jT("gaux2");
   public static net.optifine.shaders.uniform.h eDk = eCM.jT("gaux3");
   public static net.optifine.shaders.uniform.h eDl = eCM.jT("gaux4");
   public static net.optifine.shaders.uniform.h eDm = eCM.jT("colortex0");
   public static net.optifine.shaders.uniform.h eDn = eCM.jT("colortex1");
   public static net.optifine.shaders.uniform.h eDo = eCM.jT("colortex2");
   public static net.optifine.shaders.uniform.h eDp = eCM.jT("colortex3");
   public static net.optifine.shaders.uniform.h eDq = eCM.jT("colortex4");
   public static net.optifine.shaders.uniform.h eDr = eCM.jT("colortex5");
   public static net.optifine.shaders.uniform.h eDs = eCM.jT("colortex6");
   public static net.optifine.shaders.uniform.h eDt = eCM.jT("colortex7");
   public static net.optifine.shaders.uniform.h eDu = eCM.jT("gdepthtex");
   public static net.optifine.shaders.uniform.h eDv = eCM.jT("depthtex2");
   public static net.optifine.shaders.uniform.h eDw = eCM.jT("tex");
   public static net.optifine.shaders.uniform.h eDx = eCM.jT("heldItemId");
   public static net.optifine.shaders.uniform.h eDy = eCM.jT("heldBlockLightValue");
   public static net.optifine.shaders.uniform.h eDz = eCM.jT("heldItemId2");
   public static net.optifine.shaders.uniform.h eDA = eCM.jT("heldBlockLightValue2");
   public static net.optifine.shaders.uniform.h eDB = eCM.jT("fogMode");
   public static net.optifine.shaders.uniform.g eDC = eCM.jW("fogDensity");
   public static net.optifine.shaders.uniform.k eDD = eCM.jX("fogColor");
   public static net.optifine.shaders.uniform.k eDE = eCM.jX("skyColor");
   public static net.optifine.shaders.uniform.h eDF = eCM.jT("worldTime");
   public static net.optifine.shaders.uniform.h eDG = eCM.jT("worldDay");
   public static net.optifine.shaders.uniform.h eDH = eCM.jT("moonPhase");
   public static net.optifine.shaders.uniform.h eDI = eCM.jT("frameCounter");
   public static net.optifine.shaders.uniform.g eDJ = eCM.jW("frameTime");
   public static net.optifine.shaders.uniform.g eDK = eCM.jW("frameTimeCounter");
   public static net.optifine.shaders.uniform.g eDL = eCM.jW("sunAngle");
   public static net.optifine.shaders.uniform.g eDM = eCM.jW("shadowAngle");
   public static net.optifine.shaders.uniform.g eDN = eCM.jW("rainStrength");
   public static net.optifine.shaders.uniform.g eDO = eCM.jW("aspectRatio");
   public static net.optifine.shaders.uniform.g eDP = eCM.jW("viewWidth");
   public static net.optifine.shaders.uniform.g eDQ = eCM.jW("viewHeight");
   public static net.optifine.shaders.uniform.g eDR = eCM.jW("near");
   public static net.optifine.shaders.uniform.g eDS = eCM.jW("far");
   public static net.optifine.shaders.uniform.k eDT = eCM.jX("sunPosition");
   public static net.optifine.shaders.uniform.k eDU = eCM.jX("moonPosition");
   public static net.optifine.shaders.uniform.k eDV = eCM.jX("shadowLightPosition");
   public static net.optifine.shaders.uniform.k eDW = eCM.jX("upPosition");
   public static net.optifine.shaders.uniform.k eDX = eCM.jX("previousCameraPosition");
   public static net.optifine.shaders.uniform.k eDY = eCM.jX("cameraPosition");
   public static net.optifine.shaders.uniform.o eDZ = eCM.jZ("gbufferModelView");
   public static net.optifine.shaders.uniform.o eEa = eCM.jZ("gbufferModelViewInverse");
   public static net.optifine.shaders.uniform.o eEb = eCM.jZ("gbufferPreviousProjection");
   public static net.optifine.shaders.uniform.o eEc = eCM.jZ("gbufferProjection");
   public static net.optifine.shaders.uniform.o eEd = eCM.jZ("gbufferProjectionInverse");
   public static net.optifine.shaders.uniform.o eEe = eCM.jZ("gbufferPreviousModelView");
   public static net.optifine.shaders.uniform.o eEf = eCM.jZ("shadowProjection");
   public static net.optifine.shaders.uniform.o eEg = eCM.jZ("shadowProjectionInverse");
   public static net.optifine.shaders.uniform.o eEh = eCM.jZ("shadowModelView");
   public static net.optifine.shaders.uniform.o eEi = eCM.jZ("shadowModelViewInverse");
   public static net.optifine.shaders.uniform.g eEj = eCM.jW("wetness");
   public static net.optifine.shaders.uniform.g eEk = eCM.jW("eyeAltitude");
   public static net.optifine.shaders.uniform.j eEl = eCM.jU("eyeBrightness");
   public static net.optifine.shaders.uniform.j eEm = eCM.jU("eyeBrightnessSmooth");
   public static net.optifine.shaders.uniform.j eEn = eCM.jU("terrainTextureSize");
   public static net.optifine.shaders.uniform.h eEo = eCM.jT("terrainIconSize");
   public static net.optifine.shaders.uniform.h eEp = eCM.jT("isEyeInWater");
   public static net.optifine.shaders.uniform.g eEq = eCM.jW("nightVision");
   public static net.optifine.shaders.uniform.g eEr = eCM.jW("blindness");
   public static net.optifine.shaders.uniform.g eEs = eCM.jW("screenBrightness");
   public static net.optifine.shaders.uniform.h eEt = eCM.jT("hideGUI");
   public static net.optifine.shaders.uniform.g eEu = eCM.jW("centerDepthSmooth");
   public static net.optifine.shaders.uniform.j eEv = eCM.jU("atlasSize");
   public static net.optifine.shaders.uniform.m eEw = eCM.jV("blendFunc");
   public static net.optifine.shaders.uniform.h eEx = eCM.jT("instanceId");
   static double eEy;
   static double eEz;
   static double eEA;
   static double eEB;
   static double eEC;
   static double eED;
   static int eEE;
   static int eEF;
   static int eEG = 0;
   public static boolean eEH = false;
   static int eEI = 1024;
   static int eEJ = 1024;
   static int eEK = 1024;
   static int eEL = 1024;
   static float eEM = 90.0F;
   static float eEN = 160.0F;
   static boolean eEO = true;
   static float eEP = -1.0F;
   static int eEQ = 0;
   static int eER;
   public static boolean eES = false;
   static boolean eET = false;
   static final int eEU = 8;
   static final int eEV = 8;
   static final int eEW = 3;
   static final int eEX = 8;
   static final int eEY = 2;
   static int eEZ = 0;
   static int eFa = 0;
   static int eFb = 0;
   static int eFc = 0;
   static int eFd = 0;
   static int eFe = 0;
   static int eFf = 0;
   static int eFg = 0;
   private static final int[] eFh = new int[8];
   public static boolean[] eFi = new boolean[8];
   public static Vector4f[] eFj = new Vector4f[8];
   private static final v eFk = new v();
   public static final s eFl = eFk.aFC();
   public static final s eFm = eFk.b("shadow", eFl);
   public static final s eFn = eFk.b("shadow_solid", eFm);
   public static final s eFo = eFk.b("shadow_cutout", eFm);
   public static final s eFp = eFk.a("gbuffers_basic", eFl);
   public static final s eFq = eFk.a("gbuffers_textured", eFp);
   public static final s eFr = eFk.a("gbuffers_textured_lit", eFq);
   public static final s eFs = eFk.a("gbuffers_skybasic", eFp);
   public static final s eFt = eFk.a("gbuffers_skytextured", eFq);
   public static final s eFu = eFk.a("gbuffers_clouds", eFq);
   public static final s eFv = eFk.a("gbuffers_terrain", eFr);
   public static final s eFw = eFk.a("gbuffers_terrain_solid", eFv);
   public static final s eFx = eFk.a("gbuffers_terrain_cutout_mip", eFv);
   public static final s eFy = eFk.a("gbuffers_terrain_cutout", eFv);
   public static final s eFz = eFk.a("gbuffers_damagedblock", eFv);
   public static final s eFA = eFk.a("gbuffers_block", eFv);
   public static final s eFB = eFk.a("gbuffers_beaconbeam", eFq);
   public static final s eFC = eFk.a("gbuffers_item", eFr);
   public static final s eFD = eFk.a("gbuffers_entities", eFr);
   public static final s eFE = eFk.a("gbuffers_entities_glowing", eFD);
   public static final s eFF = eFk.a("gbuffers_armor_glint", eFq);
   public static final s eFG = eFk.a("gbuffers_spidereyes", eFq);
   public static final s eFH = eFk.a("gbuffers_hand", eFr);
   public static final s eFI = eFk.a("gbuffers_weather", eFr);
   public static final s eFJ = eFk.iG("deferred_pre");
   public static final s[] eFK = eFk.S("deferred", 16);
   public static final s eFL = eFK[0];
   public static final s eFM = eFk.a("gbuffers_water", eFv);
   public static final s eFN = eFk.a("gbuffers_hand_water", eFH);
   public static final s eFO = eFk.iG("composite_pre");
   public static final s[] eFP = eFk.R("composite", 16);
   public static final s eFQ = eFP[0];
   public static final s eFR = eFk.iE("final");
   public static final int eFS = eFk.akS();
   public static final s[] eFT = eFk.aFE();
   public static s eFU = eFl;
   public static int eFV = 0;
   private static final t eFW = new t();
   private static boolean eFX = false;
   static IntBuffer eFY = null;
   private static int eFZ = 0;
   public static Properties eGa = null;
   public static Properties eGb = null;
   public static ITextureObject eGc = null;
   public static boolean[] eGd = new boolean[2];
   public static boolean[] eGe = new boolean[2];
   public static boolean[] eGf = new boolean[2];
   public static boolean[] eGg = new boolean[8];
   public static boolean[] eGh = new boolean[8];
   public static boolean eGi = false;
   public static boolean eGj = false;
   public static float eGk = 0.125F;
   public static float eGl = 1.0F;
   public static float eGm = 1.0F;
   public static int eGn = 0;
   public static int eGo = 0;
   public static int eGp = 0;
   public static int eGq = 0;
   public static int eGr = 0;
   public static int eGs = 0;
   public static boolean eGt = true;
   public static boolean eGu = true;
   public static boolean eGv = true;
   public static net.optifine.shaders.config.h eGw = new net.optifine.shaders.config.h("oldLighting", "Classic Lighting", 0);
   public static net.optifine.shaders.config.h eGx = new net.optifine.shaders.config.h("oldHandLight", "Old Hand Light", 0);
   public static int eGy = 0;
   public static final int eGz = 3;
   public static final int eGA = 2;
   public static final String[] eGB = new String[]{"Nearest", "Nearest-Nearest", "Nearest-Linear"};
   public static final String[] eGC = new String[]{"Nearest", "Linear"};
   public static final int[] eGD = new int[]{9728, 9984, 9986};
   public static final int[] eGE = new int[]{9728, 9729};
   private static m eGF = null;
   public static boolean eGG = false;
   public static String eGH;
   public static final String eGI = "OFF";
   public static final String eGJ = "(internal)";
   public static final String eGK = "shaderpacks";
   public static final String eGL = "optionsshaders.txt";
   public static final File eGM = new File(net.minecraft.client.d.BL().bkD, "shaderpacks");
   static File eGN = new File(net.minecraft.client.d.BL().bkD, "optionsshaders.txt");
   private static net.optifine.shaders.config.o[] eGO = null;
   private static Set<String> eGP = null;
   static net.optifine.shaders.config.aa[] eGQ = null;
   static Map<String, net.optifine.shaders.config.j> eGR = null;
   static Map<String, net.optifine.expr.m> eGS = new HashMap<>();
   public static final String eGT = "/shaders/shaders.properties";
   public static net.optifine.shaders.config.g eGU = new net.optifine.shaders.config.g("clouds", "Clouds", 0);
   public static net.optifine.shaders.config.h eGV = new net.optifine.shaders.config.h("oldLighting", "Classic Lighting", 0);
   public static net.optifine.shaders.config.h eGW = new net.optifine.shaders.config.h("oldHandLight", "Old Hand Light", 0);
   public static net.optifine.shaders.config.h eGX = new net.optifine.shaders.config.h("dynamicHandLight", "Dynamic Hand Light", 0);
   public static net.optifine.shaders.config.h eGY = new net.optifine.shaders.config.h("shadowTranslucent", "Shadow Translucent", 0);
   public static net.optifine.shaders.config.h eGZ = new net.optifine.shaders.config.h("underwaterOverlay", "Underwater Overlay", 0);
   public static net.optifine.shaders.config.h eHa = new net.optifine.shaders.config.h("sun", "Sun", 0);
   public static net.optifine.shaders.config.h eHb = new net.optifine.shaders.config.h("moon", "Moon", 0);
   public static net.optifine.shaders.config.h eHc = new net.optifine.shaders.config.h("vignette", "Vignette", 0);
   public static net.optifine.shaders.config.h eHd = new net.optifine.shaders.config.h("backFace.solid", "Back-face Solid", 0);
   public static net.optifine.shaders.config.h eHe = new net.optifine.shaders.config.h("backFace.cutout", "Back-face Cutout", 0);
   public static net.optifine.shaders.config.h eHf = new net.optifine.shaders.config.h("backFace.cutoutMipped", "Back-face Cutout Mipped", 0);
   public static net.optifine.shaders.config.h eHg = new net.optifine.shaders.config.h("backFace.translucent", "Back-face Translucent", 0);
   public static net.optifine.shaders.config.h eHh = new net.optifine.shaders.config.h("rain.depth", "Rain Depth", 0);
   public static net.optifine.shaders.config.h eHi = new net.optifine.shaders.config.h("beacon.beam.depth", "Rain Depth", 0);
   public static net.optifine.shaders.config.h eHj = new net.optifine.shaders.config.h("separateAo", "Separate AO", 0);
   public static net.optifine.shaders.config.h eHk = new net.optifine.shaders.config.h("frustum.culling", "Frustum Culling", 0);
   private static Map<String, String> eHl = new HashMap<>();
   private static World dIr = null;
   private static final List<Integer> eHm = new ArrayList<>();
   private static l[] eHn = null;
   private static l[] eHo = null;
   private static l[] eHp = null;
   private static String eHq = null;
   private static net.optifine.shaders.uniform.b eHr = null;
   private static final int eHs = 0;
   private static final int eHt = 1;
   private static final int eHu = 2;
   private static final String[] eHv = new String[]{"gbuffers", "composite", "deferred"};
   public static final boolean eHw = true;
   private static final boolean eHx = true;
   public static final boolean eHy = System.getProperty("shaders.debug.save", "false").equals("true");
   public static float eHz = 0.5F;
   public static float eHA = 0.6F;
   public static float eHB = 0.8F;
   public static float eHC = -1.0F;
   public static float eHD = 0.0F;
   public static float eHE = 0.0F;
   public static int eHF = 0;
   public static float eHG = 0.0F;
   public static float eHH;
   public static float eHI;
   public static float eHJ;
   public static float eHK = 2.0F;
   public static int eHL = 16;
   public static int[] eHM = new int[2];
   private static l eHN;
   private static boolean eHO = false;
   private static int eHP = 256;
   static final int[] eHQ = new int[]{0, 1, 2, 3, 7, 8, 9, 10};
   private static final int eHR = (285 + 8 * eFS) * 4;
   private static final ByteBuffer eHS = BufferUtils.createByteBuffer(eHR).limit(0);
   static final float[] eHT = new float[16];
   static final float[] eHU = new float[16];
   static final float[] eHV = new float[16];
   static final float[] eHW = new float[16];
   static final float[] eHX = new float[16];
   static final float[] eHY = new float[16];
   static final float[] eHZ = new float[16];
   static final float[] eIa = new float[16];
   static final FloatBuffer eIb = jT(16);
   static final FloatBuffer eIc = jT(16);
   static final FloatBuffer eId = jT(16);
   static final FloatBuffer eIe = jT(16);
   static final FloatBuffer eIf = jT(16);
   static final FloatBuffer eIg = jT(16);
   static final FloatBuffer eIh = jT(16);
   static final FloatBuffer eIi = jT(16);
   static final FloatBuffer eIj = jT(16);
   static final FloatBuffer eIk = jT(16);
   static final FloatBuffer eIl = jT(16);
   static final FloatBuffer eIm = jT(16);
   static final IntBuffer eIn = jS(16);
   static final IntBuffer eIo = jS(3);
   static final IntBuffer eIp = jS(8);
   static final IntBuffer eIq = jS(2);
   static final IntBuffer eIr = jS(8);
   static final IntBuffer eIs = jS(8);
   static final IntBuffer eIt = jS(8).limit(0);
   static final IntBuffer eIu = jS(8).put(36064).position(0).limit(1);
   static final j eIv = new j(eIn, 8);
   static Map<Block, Integer> eIw;
   private static final String[] eIx = new String[]{
      "R8",
      "RG8",
      "RGB8",
      "RGBA8",
      "R8_SNORM",
      "RG8_SNORM",
      "RGB8_SNORM",
      "RGBA8_SNORM",
      "R16",
      "RG16",
      "RGB16",
      "RGBA16",
      "R16_SNORM",
      "RG16_SNORM",
      "RGB16_SNORM",
      "RGBA16_SNORM",
      "R16F",
      "RG16F",
      "RGB16F",
      "RGBA16F",
      "R32F",
      "RG32F",
      "RGB32F",
      "RGBA32F",
      "R32I",
      "RG32I",
      "RGB32I",
      "RGBA32I",
      "R32UI",
      "RG32UI",
      "RGB32UI",
      "RGBA32UI",
      "R3_G3_B2",
      "RGB5_A1",
      "RGB10_A2",
      "R11F_G11F_B10F",
      "RGB9_E5"
   };
   private static final int[] eIy = new int[]{
      33321,
      33323,
      32849,
      32856,
      36756,
      36757,
      36758,
      36759,
      33322,
      33324,
      32852,
      32859,
      36760,
      36761,
      36762,
      36763,
      33325,
      33327,
      34843,
      34842,
      33326,
      33328,
      34837,
      34836,
      33333,
      33339,
      36227,
      36226,
      33334,
      33340,
      36209,
      36208,
      10768,
      32855,
      32857,
      35898,
      35901
   };
   private static final Pattern eIz = Pattern.compile("\\s*([\\w:]+)\\s*=\\s*([-]?\\d+)\\s*");
   public static int[] eIA = new int[32];
   public static int ezy = 0;

   private static ByteBuffer jR(int var0) {
      ByteBuffer var1 = eHS;
      int var2 = var1.limit();
      var1.position(var2).limit(var2 + var0);
      return var1.slice();
   }

   public static IntBuffer jS(int var0) {
      ByteBuffer var1 = eHS;
      int var2 = var1.limit();
      var1.position(var2).limit(var2 + var0 * 4);
      return var1.asIntBuffer();
   }

   private static FloatBuffer jT(int var0) {
      ByteBuffer var1 = eHS;
      int var2 = var1.limit();
      var1.position(var2).limit(var2 + var0 * 4);
      return var1.asFloatBuffer();
   }

   private static IntBuffer[] bN(int var0, int var1) {
      IntBuffer[] var2 = new IntBuffer[var0];

      for (int var3 = 0; var3 < var0; var3++) {
         var2[var3] = jS(var1);
      }

      return var2;
   }

   public static void aFJ() {
      w.info("Load shaders configuration.");

      try {
         if (!eGM.exists()) {
            eGM.mkdir();
         }
      } catch (Exception var8) {
         w.iI("Failed to open the shaderpacks directory: " + eGM);
      }

      eGb = new net.optifine.util.af();
      eGb.setProperty(net.optifine.shaders.config.a.eJd.aIa(), "");
      if (eGN.exists()) {
         try {
            FileReader var0 = new FileReader(eGN);
            eGb.load(var0);
            var0.close();
         } catch (Exception var7) {
         }
      }

      if (!eGN.exists()) {
         try {
            aFK();
         } catch (Exception var6) {
         }
      }

      net.optifine.shaders.config.a[] var9 = net.optifine.shaders.config.a.values();

      for (int var1 = 0; var1 < var9.length; var1++) {
         net.optifine.shaders.config.a var2 = var9[var1];
         String var3 = var2.aIa();
         String var4 = var2.aIb();
         String var5 = eGb.getProperty(var3, var4);
         a(var2, var5);
      }

      aFL();
   }

   private static void a(net.optifine.shaders.config.a var0, String var1) {
      if (var1 == null) {
         var1 = var0.aIb();
      }

      switch (var0) {
         case eIU:
            eGy = net.minecraft.src.a.x(var1, 0);
            break;
         case eIV:
            eGu = net.minecraft.src.a.p(var1, true);
            break;
         case eIW:
            eGv = net.minecraft.src.a.p(var1, true);
            break;
         case eIX:
            eGl = net.minecraft.src.a.b(var1, 1.0F);
            break;
         case eIY:
            eGm = net.minecraft.src.a.b(var1, 1.0F);
            break;
         case eIZ:
            eGk = net.minecraft.src.a.b(var1, 0.125F);
            break;
         case eJa:
            eGj = net.minecraft.src.a.p(var1, true);
            break;
         case eJb:
            eGx.jg(var1);
            break;
         case eJc:
            eGw.jg(var1);
            break;
         case eJd:
            eGH = var1;
            break;
         case eJe:
            eGi = net.minecraft.src.a.p(var1, true);
            break;
         case eJf:
            eGt = net.minecraft.src.a.p(var1, true);
            break;
         case eJg:
            eGn = net.minecraft.src.a.x(var1, 0);
            break;
         case eJh:
            eGo = net.minecraft.src.a.x(var1, 0);
            break;
         case eJi:
            eGp = net.minecraft.src.a.x(var1, 0);
            break;
         case eJj:
            eGq = net.minecraft.src.a.x(var1, 0);
            break;
         case eJk:
            eGq = net.minecraft.src.a.x(var1, 0);
            break;
         case eJl:
            eGq = net.minecraft.src.a.x(var1, 0);
            break;
         default:
            throw new IllegalArgumentException("Unknown option: " + var0);
      }
   }

   public static void aFK() {
      w.info("Save shaders configuration.");
      if (eGb == null) {
         eGb = new net.optifine.util.af();
      }

      net.optifine.shaders.config.a[] var0 = net.optifine.shaders.config.a.values();

      for (int var1 = 0; var1 < var0.length; var1++) {
         net.optifine.shaders.config.a var2 = var0[var1];
         String var3 = var2.aIa();
         String var4 = b(var2);
         eGb.setProperty(var3, var4);
      }

      try {
         FileWriter var6 = new FileWriter(eGN);
         eGb.store(var6, null);
         var6.close();
      } catch (Exception var5) {
         w.iI("Error saving configuration: " + var5.getClass().getName() + ": " + var5.getMessage());
      }
   }

   public static String b(net.optifine.shaders.config.a var0) {
      switch (var0) {
         case eIU:
            return Integer.toString(eGy);
         case eIV:
            return Boolean.toString(eGu);
         case eIW:
            return Boolean.toString(eGv);
         case eIX:
            return Float.toString(eGl);
         case eIY:
            return Float.toString(eGm);
         case eIZ:
            return Float.toString(eGk);
         case eJa:
            return Boolean.toString(eGj);
         case eJb:
            return eGx.aIh();
         case eJc:
            return eGw.aIh();
         case eJd:
            return eGH;
         case eJe:
            return Boolean.toString(eGi);
         case eJf:
            return Boolean.toString(eGt);
         case eJg:
            return Integer.toString(eGn);
         case eJh:
            return Integer.toString(eGo);
         case eJi:
            return Integer.toString(eGp);
         case eJj:
            return Integer.toString(eGq);
         case eJk:
            return Integer.toString(eGq);
         case eJl:
            return Integer.toString(eGq);
         default:
            throw new IllegalArgumentException("Unknown option: " + var0);
      }
   }

   public static void iM(String var0) {
      eGH = var0;
      eGb.setProperty(net.optifine.shaders.config.a.eJd.aIa(), var0);
      aFL();
   }

   public static void aFL() {
      boolean var0 = eGG;
      boolean var1 = aFW();
      if (P.bke != null) {
         P.bke.LP();
      }

      eGG = false;
      if (eGF != null) {
         eGF.close();
         eGF = null;
         eHl.clear();
         eHm.clear();
         eGO = null;
         eGP = null;
         eGQ = null;
         eGR = null;
         eGS.clear();
         eGU.aIk();
         eGW.aIk();
         eGX.aIk();
         eGV.aIk();
         aFP();
         eHq = null;
      }

      boolean var2 = false;
      if (net.minecraft.src.a.aoU()) {
         w.info("Shaders can not be loaded, Antialiasing is enabled: " + net.minecraft.src.a.aoT() + "x");
         var2 = true;
      }

      if (net.minecraft.src.a.aoS()) {
         w.info("Shaders can not be loaded, Anisotropic Filtering is enabled: " + net.minecraft.src.a.aoR() + "x");
         var2 = true;
      }

      if (net.minecraft.src.a.apq()) {
         w.info("Shaders can not be loaded, Fast Render is enabled.");
         var2 = true;
      }

      String var3 = eGb.getProperty(net.optifine.shaders.config.a.eJd.aIa(), "(internal)");
      if (!var2) {
         eGF = iN(var3);
         eGG = eGF != null;
      }

      if (eGG) {
         w.info("Loaded shaderpack: " + aHn());
      } else {
         w.info("No shaderpack loaded.");
         eGF = new ad();
      }

      if (eHy) {
         l(new File(eGM, "debug"));
      }

      aHq();
      aFN();
      eGO = aFS();
      aFO();
      boolean var4 = eGG != var0;
      boolean var5 = aFW() != var1;
      if (var4 || var5) {
         DefaultVertexFormats.Pt();
         if (net.optifine.reflect.g.etv.aEm()) {
            net.optifine.reflect.g.etw.n(null);
            net.optifine.reflect.g.etz.n(null);
         }

         aFU();
      }

      if (P.Ce() != null) {
         net.optifine.p.jR();
      }

      if (P.bke != null) {
         P.bke.LQ();
      }

      if ((var4 || var5) && P.Cd() != null) {
         P.BM();
      }
   }

   public static m iN(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.trim();
         if (var0.isEmpty() || var0.equals("OFF")) {
            return null;
         } else if (var0.equals("(internal)")) {
            return new ab();
         } else {
            try {
               File var1 = new File(eGM, var0);
               return (m)(var1.isDirectory() ? new ac(var0, var1) : (var1.isFile() && var0.toLowerCase().endsWith(".zip") ? new ae(var0, var1) : null));
            } catch (Exception var2) {
               var2.printStackTrace();
               return null;
            }
         }
      }
   }

   public static m aFM() {
      return eGF;
   }

   private static void aFN() {
      eHm.clear();

      for (int var0 = -128; var0 <= 128; var0++) {
         String var1 = "/shaders/world" + var0;
         if (eGF.iC(var1)) {
            eHm.add(var0);
         }
      }

      if (eHm.size() > 0) {
         Integer[] var2 = eHm.toArray(new Integer[eHm.size()]);
         net.minecraft.src.a.fQ("[Shaders] Worlds: " + net.minecraft.src.a.c(var2));
      }
   }

   private static void aFO() {
      eGU.aIk();
      eGW.aIk();
      eGX.aIk();
      eGV.aIk();
      eGY.aIk();
      eGZ.aIk();
      eHa.aIk();
      eHb.aIk();
      eHc.aIk();
      eHd.aIk();
      eHe.aIk();
      eHf.aIk();
      eHg.aIk();
      eHh.aIk();
      eHi.aIk();
      eHj.aIk();
      eHk.aIk();
      b.aX();
      n.aX();
      i.aX();
      eHr = null;

      for (int var0 = 0; var0 < eFT.length; var0++) {
         s var1 = eFT[var0];
         var1.aFj();
      }

      if (eGF != null) {
         b.a(eGF);
         n.a(eGF);
         i.a(eGF);
         String var4 = "/shaders/shaders.properties";

         try {
            InputStream var5 = eGF.iB("/shaders/shaders.properties");
            if (var5 == null) {
               return;
            }

            var5 = net.optifine.shaders.config.d.b(var5, "/shaders/shaders.properties");
            net.optifine.util.af var2 = new net.optifine.util.af();
            var2.load(var5);
            var5.close();
            eGU.c(var2);
            eGW.c(var2);
            eGX.c(var2);
            eGV.c(var2);
            eGY.c(var2);
            eGZ.c(var2);
            eHa.c(var2);
            eHc.c(var2);
            eHb.c(var2);
            eHd.c(var2);
            eHe.c(var2);
            eHf.c(var2);
            eHg.c(var2);
            eHh.c(var2);
            eHi.c(var2);
            eHj.c(var2);
            eHk.c(var2);
            eGP = net.optifine.shaders.config.x.c(var2, eGO);
            eGQ = net.optifine.shaders.config.x.a(var2, eGO);
            eGR = net.optifine.shaders.config.x.a(var2, eGQ, eGO);
            eGS = net.optifine.shaders.config.x.b(var2, eGO);
            eHn = b(var2, 0);
            eHo = b(var2, 1);
            eHp = b(var2, 2);
            eHq = var2.getProperty("texture.noise");
            if (eHq != null) {
               eHO = true;
            }

            eHr = net.optifine.shaders.config.x.e(var2);
            net.optifine.shaders.config.x.f(var2);
            net.optifine.shaders.config.x.g(var2);
            net.optifine.shaders.config.x.h(var2);
            net.optifine.shaders.config.x.i(var2);
         } catch (IOException var3) {
            net.minecraft.src.a.warn("[Shaders] Error reading: /shaders/shaders.properties");
         }
      }
   }

   private static l[] b(Properties var0, int var1) {
      String var2 = "texture." + eHv[var1] + ".";
      Set var3 = var0.keySet();
      ArrayList var4 = new ArrayList();

      for (Object var6 : var3) {
         String var7 = (String)var6;
         if (var7.startsWith(var2)) {
            String var8 = net.optifine.util.aj.ax(var7, var2);
            var8 = net.optifine.util.aj.e(var8, new String[]{".0", ".1", ".2", ".3", ".4", ".5", ".6", ".7", ".8", ".9"});
            String var9 = var0.getProperty(var7).trim();
            int var10 = m(var1, var8);
            if (var10 < 0) {
               w.iJ("Invalid texture name: " + var7);
            } else {
               l var11 = i(var10, var9);
               if (var11 != null) {
                  w.info("Custom texture: " + var7 + " = " + var9);
                  var4.add(var11);
               }
            }
         }
      }

      return var4.size() <= 0 ? null : var4.toArray(new l[var4.size()]);
   }

   private static l i(int var0, String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         return var1.indexOf(58) >= 0 ? j(var0, var1) : (var1.indexOf(32) >= 0 ? k(var0, var1) : l(var0, var1));
      }
   }

   private static l j(int var0, String var1) {
      String var2 = var1.trim();
      byte var3 = 0;
      if (var2.startsWith("minecraft:textures/")) {
         var2 = net.optifine.util.aj.az(var2, ".png");
         if (var2.endsWith("_n.png")) {
            var2 = net.optifine.util.aj.h(var2, "_n.png", ".png");
            var3 = 1;
         } else if (var2.endsWith("_s.png")) {
            var2 = net.optifine.util.aj.h(var2, "_s.png", ".png");
            var3 = 2;
         }
      }

      ResourceLocation var4 = new ResourceLocation(var2);
      return new e(var0, var4, var3);
   }

   private static l k(int var0, String var1) {
      net.optifine.config.a var2 = new net.optifine.config.a("Shaders");
      String[] var3 = net.minecraft.src.a.V(var1, " ");
      ArrayDeque var4 = new ArrayDeque<>(Arrays.asList(var3));
      String var5 = (String)var4.poll();
      net.optifine.texture.d var6 = (net.optifine.texture.d)var2.a((String)var4.poll(), net.optifine.texture.d.values(), "texture type");
      if (var6 == null) {
         w.iJ("Invalid raw texture type: " + var1);
         return null;
      } else {
         net.optifine.texture.a var7 = (net.optifine.texture.a)var2.a((String)var4.poll(), net.optifine.texture.a.values(), "internal format");
         if (var7 == null) {
            w.iJ("Invalid raw texture internal format: " + var1);
            return null;
         } else {
            int var8 = 0;
            int var9 = 0;
            int var10 = 0;
            switch (var6) {
               case ePD:
                  var8 = var2.x((String)var4.poll(), -1);
                  break;
               case ePE:
                  var8 = var2.x((String)var4.poll(), -1);
                  var9 = var2.x((String)var4.poll(), -1);
                  break;
               case ePF:
                  var8 = var2.x((String)var4.poll(), -1);
                  var9 = var2.x((String)var4.poll(), -1);
                  var10 = var2.x((String)var4.poll(), -1);
                  break;
               case ePG:
                  var8 = var2.x((String)var4.poll(), -1);
                  var9 = var2.x((String)var4.poll(), -1);
                  break;
               default:
                  w.iJ("Invalid raw texture type: " + var6);
                  return null;
            }

            if (var8 >= 0 && var9 >= 0 && var10 >= 0) {
               net.optifine.texture.b var11 = (net.optifine.texture.b)var2.a((String)var4.poll(), net.optifine.texture.b.values(), "pixel format");
               if (var11 == null) {
                  w.iJ("Invalid raw texture pixel format: " + var1);
                  return null;
               } else {
                  net.optifine.texture.c var12 = (net.optifine.texture.c)var2.a((String)var4.poll(), net.optifine.texture.c.values(), "pixel type");
                  if (var12 == null) {
                     w.iJ("Invalid raw texture pixel type: " + var1);
                     return null;
                  } else if (!var4.isEmpty()) {
                     w.iJ("Invalid raw texture, too many parameters: " + var1);
                     return null;
                  } else {
                     return a(var0, var1, var5, var6, var7, var8, var9, var10, var11, var12);
                  }
               }
            } else {
               w.iJ("Invalid raw texture size: " + var1);
               return null;
            }
         }
      }
   }

   private static l a(
      int var0,
      String var1,
      String var2,
      net.optifine.texture.d var3,
      net.optifine.texture.a var4,
      int var5,
      int var6,
      int var7,
      net.optifine.texture.b var8,
      net.optifine.texture.c var9
   ) {
      try {
         String var10 = "shaders/" + net.optifine.util.aj.ax(var2, "/");
         InputStream var11 = eGF.iB(var10);
         if (var11 == null) {
            w.iJ("Raw texture not found: " + var2);
            return null;
         } else {
            byte[] var12 = net.minecraft.src.a.i(var11);
            IOUtils.closeQuietly(var11);
            ByteBuffer var13 = GLAllocation.cE(var12.length);
            var13.put(var12);
            var13.flip();
            return new f(var3, var4, var5, var6, var7, var8, var9, var13, var0);
         }
      } catch (IOException var15) {
         w.iJ("Error loading raw texture: " + var2);
         w.iJ(var15.getClass().getName() + ": " + var15.getMessage());
         return null;
      }
   }

   private static l l(int var0, String var1) {
      var1 = var1.trim();
      if (var1.indexOf(46) < 0) {
         var1 = var1 + ".png";
      }

      try {
         String var2 = "shaders/" + net.optifine.util.aj.ax(var1, "/");
         InputStream var3 = eGF.iB(var2);
         if (var3 == null) {
            w.iJ("Texture not found: " + var1);
            return null;
         } else {
            IOUtils.closeQuietly(var3);
            am var4 = new am(var2);
            var4.b(P.Cd());
            return new d(var0, var2, var4);
         }
      } catch (IOException var6) {
         w.iJ("Error loading texture: " + var1);
         w.iJ(var6.getClass().getName() + ": " + var6.getMessage());
         return null;
      }
   }

   private static int m(int var0, String var1) {
      if (var0 == 0) {
         if (var1.equals("texture")) {
            return 0;
         }

         if (var1.equals("lightmap")) {
            return 1;
         }

         if (var1.equals("normals")) {
            return 2;
         }

         if (var1.equals("specular")) {
            return 3;
         }

         if (var1.equals("shadowtex0") || var1.equals("watershadow")) {
            return 4;
         }

         if (var1.equals("shadow")) {
            return eET ? 5 : 4;
         }

         if (var1.equals("shadowtex1")) {
            return 5;
         }

         if (var1.equals("depthtex0")) {
            return 6;
         }

         if (var1.equals("gaux1")) {
            return 7;
         }

         if (var1.equals("gaux2")) {
            return 8;
         }

         if (var1.equals("gaux3")) {
            return 9;
         }

         if (var1.equals("gaux4")) {
            return 10;
         }

         if (var1.equals("depthtex1")) {
            return 12;
         }

         if (var1.equals("shadowcolor0") || var1.equals("shadowcolor")) {
            return 13;
         }

         if (var1.equals("shadowcolor1")) {
            return 14;
         }

         if (var1.equals("noisetex")) {
            return 15;
         }
      }

      if (var0 == 1 || var0 == 2) {
         if (var1.equals("colortex0") || var1.equals("colortex0")) {
            return 0;
         }

         if (var1.equals("colortex1") || var1.equals("gdepth")) {
            return 1;
         }

         if (var1.equals("colortex2") || var1.equals("gnormal")) {
            return 2;
         }

         if (var1.equals("colortex3") || var1.equals("composite")) {
            return 3;
         }

         if (var1.equals("shadowtex0") || var1.equals("watershadow")) {
            return 4;
         }

         if (var1.equals("shadow")) {
            return eET ? 5 : 4;
         }

         if (var1.equals("shadowtex1")) {
            return 5;
         }

         if (var1.equals("depthtex0") || var1.equals("gdepthtex")) {
            return 6;
         }

         if (var1.equals("colortex4") || var1.equals("gaux1")) {
            return 7;
         }

         if (var1.equals("colortex5") || var1.equals("gaux2")) {
            return 8;
         }

         if (var1.equals("colortex6") || var1.equals("gaux3")) {
            return 9;
         }

         if (var1.equals("colortex7") || var1.equals("gaux4")) {
            return 10;
         }

         if (var1.equals("depthtex1")) {
            return 11;
         }

         if (var1.equals("depthtex2")) {
            return 12;
         }

         if (var1.equals("shadowcolor0") || var1.equals("shadowcolor")) {
            return 13;
         }

         if (var1.equals("shadowcolor1")) {
            return 14;
         }

         if (var1.equals("noisetex")) {
            return 15;
         }
      }

      return -1;
   }

   private static void a(l[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            l var2 = var0[var1];
            GlStateManager.cN(33984 + var2.aFb());
            int var3 = var2.aFd();
            int var4 = var2.aFf();
            if (var4 == 3553) {
               GlStateManager.ap(var3);
            } else {
               GL11.glBindTexture(var4, var3);
            }
         }
      }
   }

   private static void aFP() {
      b(eHn);
      b(eHo);
      b(eHp);
      eHn = null;
      eHo = null;
      eHp = null;
   }

   private static void b(l[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            l var2 = var0[var1];
            var2.aFe();
         }
      }
   }

   public static net.optifine.shaders.config.o[] iO(String var0) {
      net.optifine.shaders.config.o[] var1 = (net.optifine.shaders.config.o[])eGO.clone();
      if (eGR == null) {
         if (eGQ != null) {
            net.optifine.shaders.config.p var9 = new net.optifine.shaders.config.p(eGQ, var1);
            var1 = (net.optifine.shaders.config.o[])net.minecraft.src.a.a(var1, var9, 0);
         }

         return a(var1);
      } else {
         String var2 = var0 != null ? "screen." + var0 : "screen";
         net.optifine.shaders.config.j var3 = eGR.get(var2);
         if (var3 == null) {
            return new net.optifine.shaders.config.o[0];
         } else {
            net.optifine.shaders.config.o[] var4 = var3.aIt();
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < var4.length; var6++) {
               net.optifine.shaders.config.o var7 = var4[var6];
               if (var7 == null) {
                  var5.add(null);
               } else if (var7 instanceof net.optifine.shaders.config.r) {
                  net.optifine.shaders.config.o[] var8 = a(eGR, var1);
                  var5.addAll(Arrays.asList(var8));
               } else {
                  var5.add(var7);
               }
            }

            return var5.toArray(new net.optifine.shaders.config.o[var5.size()]);
         }
      }
   }

   public static int T(String var0, int var1) {
      String var2 = var0 != null ? "screen." + var0 : "screen";
      if (eGR == null) {
         return var1;
      } else {
         net.optifine.shaders.config.j var3 = eGR.get(var2);
         return var3 == null ? var1 : var3.aIu();
      }
   }

   private static net.optifine.shaders.config.o[] a(Map<String, net.optifine.shaders.config.j> var0, net.optifine.shaders.config.o[] var1) {
      HashSet var2 = new HashSet();

      for (String var4 : var0.keySet()) {
         net.optifine.shaders.config.j var5 = (net.optifine.shaders.config.j)var0.get(var4);
         net.optifine.shaders.config.o[] var6 = var5.aIt();

         for (int var7 = 0; var7 < var6.length; var7++) {
            net.optifine.shaders.config.o var8 = var6[var7];
            if (var8 != null) {
               var2.add(var8.getName());
            }
         }
      }

      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < var1.length; var10++) {
         net.optifine.shaders.config.o var11 = var1[var10];
         if (var11.xr()) {
            String var12 = var11.getName();
            if (!var2.contains(var12)) {
               var9.add(var11);
            }
         }
      }

      return var9.toArray(new net.optifine.shaders.config.o[var9.size()]);
   }

   public static net.optifine.shaders.config.o iP(String var0) {
      return ag.a(var0, eGO);
   }

   public static net.optifine.shaders.config.o[] aFQ() {
      return eGO;
   }

   public static boolean iQ(String var0) {
      return eGP != null && eGP.contains(var0);
   }

   private static net.optifine.shaders.config.o[] a(net.optifine.shaders.config.o[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         net.optifine.shaders.config.o var3 = var0[var2];
         if (var3.xr()) {
            var1.add(var3);
         }
      }

      return var1.toArray(new net.optifine.shaders.config.o[var1.size()]);
   }

   public static void aFR() {
      a(eGO, eGF);
   }

   private static void a(net.optifine.shaders.config.o[] var0, m var1) {
      net.optifine.util.af var2 = new net.optifine.util.af();
      if (eGO != null) {
         for (int var3 = 0; var3 < var0.length; var3++) {
            net.optifine.shaders.config.o var4 = var0[var3];
            if (var4.aIS() && var4.isEnabled()) {
               var2.setProperty(var4.getName(), var4.Tz());
            }
         }
      }

      try {
         a(var1, var2);
      } catch (IOException var5) {
         net.minecraft.src.a.warn("[Shaders] Error saving configuration for " + eGF.getName());
         var5.printStackTrace();
      }
   }

   private static void a(m var0, Properties var1) {
      String var2 = "shaderpacks/" + var0.getName() + ".txt";
      File var3 = new File(net.minecraft.client.d.BL().bkD, var2);
      if (var1.isEmpty()) {
         var3.delete();
      } else {
         FileOutputStream var4 = new FileOutputStream(var3);
         var1.store(var4, null);
         var4.flush();
         var4.close();
      }
   }

   private static net.optifine.shaders.config.o[] aFS() {
      try {
         String[] var0 = eFk.aFD();
         net.optifine.shaders.config.o[] var1 = net.optifine.shaders.config.x.a(eGF, var0, eHm);
         Properties var2 = b(eGF);

         for (int var3 = 0; var3 < var1.length; var3++) {
            net.optifine.shaders.config.o var4 = var1[var3];
            String var5 = var2.getProperty(var4.getName());
            if (var5 != null) {
               var4.aIk();
               if (!var4.js(var5)) {
                  net.minecraft.src.a.warn("[Shaders] Invalid value, option: " + var4.getName() + ", value: " + var5);
               }
            }
         }

         return var1;
      } catch (IOException var6) {
         net.minecraft.src.a.warn("[Shaders] Error reading configuration for " + eGF.getName());
         var6.printStackTrace();
         return null;
      }
   }

   private static Properties b(m var0) {
      net.optifine.util.af var1 = new net.optifine.util.af();
      String var2 = "shaderpacks/" + var0.getName() + ".txt";
      File var3 = new File(net.minecraft.client.d.BL().bkD, var2);
      if (var3.exists() && var3.isFile() && var3.canRead()) {
         FileInputStream var4 = new FileInputStream(var3);
         var1.load(var4);
         var4.close();
         return var1;
      } else {
         return var1;
      }
   }

   public static net.optifine.shaders.config.o[] b(net.optifine.shaders.config.o[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         net.optifine.shaders.config.o var3 = var0[var2];
         if (var3.isEnabled() && var3.aIS()) {
            var1.add(var3);
         }
      }

      return var1.toArray(new net.optifine.shaders.config.o[var1.size()]);
   }

   private static String b(String var0, net.optifine.shaders.config.o[] var1) {
      if (var1 != null && var1.length > 0) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            net.optifine.shaders.config.o var3 = var1[var2];
            if (var3.jw(var0)) {
               var0 = var3.aIH();
               break;
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static ArrayList aFT() {
      ArrayList var0 = new ArrayList();
      var0.add("OFF");
      var0.add("(internal)");
      int var1 = var0.size();

      try {
         if (!eGM.exists()) {
            eGM.mkdir();
         }

         File[] var2 = eGM.listFiles();

         for (int var3 = 0; var3 < var2.length; var3++) {
            File var4 = var2[var3];
            String var5 = var4.getName();
            if (var4.isDirectory()) {
               if (!var5.equals("debug")) {
                  File var6 = new File(var4, "shaders");
                  if (var6.exists() && var6.isDirectory()) {
                     var0.add(var5);
                  }
               }
            } else if (var4.isFile() && var5.toLowerCase().endsWith(".zip")) {
               var0.add(var5);
            }
         }
      } catch (Exception var7) {
      }

      List var8 = var0.subList(var1, var0.size());
      Collections.sort(var8, String.CASE_INSENSITIVE_ORDER);
      return var0;
   }

   public static int iR(String var0) {
      int var1 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
      if (var1 != 36053) {
         System.err.format("FramebufferStatus 0x%04X at %s\n", var1, var0);
      }

      return var1;
   }

   public static int iS(String var0) {
      return GlStateManager.KL();
   }

   private static String n(int var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      if (var0 == 1286) {
         int var3 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         String var4 = jV(var3);
         String var5 = ", fbStatus: " + var3 + " (" + var4 + ")";
         var2.append(var5);
      }

      String var6 = eFU.getName();
      if (var6.isEmpty()) {
         var6 = "none";
      }

      var2.append(", program: " + var6);
      s var7 = jU(eFV);
      if (var7 != eFU) {
         String var8 = var7.getName();
         if (var8.isEmpty()) {
            var8 = "none";
         }

         var2.append(" (" + var8 + ")");
      }

      if (var1.equals("setDrawBuffers")) {
         var2.append(", drawBuffers: " + eFU.aFp());
      }

      return var2.toString();
   }

   private static s jU(int var0) {
      for (int var1 = 0; var1 < eFT.length; var1++) {
         s var2 = eFT[var1];
         if (var2.getId() == var0) {
            return var2;
         }
      }

      return eFl;
   }

   private static String jV(int var0) {
      switch (var0) {
         case 33305:
            return "Undefined";
         case 36053:
            return "Complete";
         case 36054:
            return "Incomplete attachment";
         case 36055:
            return "Incomplete missing attachment";
         case 36059:
            return "Incomplete draw buffer";
         case 36060:
            return "Incomplete read buffer";
         case 36061:
            return "Unsupported";
         case 36182:
            return "Incomplete multisample";
         case 36264:
            return "Incomplete layer targets";
         default:
            return "Unknown";
      }
   }

   private static void iT(String var0) {
      P.bky.Fk().c(new net.minecraft.util.s(var0));
   }

   private static void iU(String var0) {
      w.iI(var0);
      P.bky.Fk().c(new net.minecraft.util.s(var0));
   }

   public static void a(String var0, IntBuffer var1) {
      StringBuilder var2 = new StringBuilder(128);
      var2.append(var0).append(" [pos ").append(var1.position()).append(" lim ").append(var1.limit()).append(" cap ").append(var1.capacity()).append(" :");
      int var3 = var1.limit();

      for (int var4 = 0; var4 < var3; var4++) {
         var2.append(" ").append(var1.get(var4));
      }

      var2.append("]");
      w.info(var2.toString());
   }

   public static void a(net.minecraft.client.d var0) {
      aHp();
      P = var0;
      eBg = GLContext.getCapabilities();
      eBh = GL11.glGetString(7938);
      eBi = GL11.glGetString(7936);
      eBj = GL11.glGetString(7937);
      w.info("OpenGL Version: " + eBh);
      w.info("Vendor:  " + eBi);
      w.info("Renderer: " + eBj);
      w.info(
         "Capabilities: "
            + (eBg.OpenGL20 ? " 2.0 " : " - ")
            + (eBg.OpenGL21 ? " 2.1 " : " - ")
            + (eBg.OpenGL30 ? " 3.0 " : " - ")
            + (eBg.OpenGL32 ? " 3.2 " : " - ")
            + (eBg.OpenGL40 ? " 4.0 " : " - ")
      );
      w.info("GL_MAX_DRAW_BUFFERS: " + GL11.glGetInteger(34852));
      w.info("GL_MAX_COLOR_ATTACHMENTS_EXT: " + GL11.glGetInteger(36063));
      w.info("GL_MAX_TEXTURE_IMAGE_UNITS: " + GL11.glGetInteger(34930));
      eBk = eBg.OpenGL30;
      aFJ();
   }

   public static void aFU() {
      if (aFW()) {
         eHz = 0.5F;
         eHA = 0.6F;
         eHB = 0.8F;
      } else {
         eHz = 1.0F;
         eHA = 1.0F;
         eHB = 1.0F;
      }
   }

   public static boolean aFV() {
      return !eGx.aCv() ? eGx.aIo() : eGW.aCv() || eGW.aIo();
   }

   public static boolean apO() {
      return eGX.aCv() || eGX.aIo();
   }

   public static boolean aFW() {
      return !eGw.aCv() ? eGw.aIo() : eGV.aCv() || eGV.aIo();
   }

   public static boolean aFX() {
      return !eGY.aIp();
   }

   public static boolean aFY() {
      return !eGZ.aIp();
   }

   public static boolean aFZ() {
      return !eHa.aIp();
   }

   public static boolean aGa() {
      return !eHb.aIp();
   }

   public static boolean aGb() {
      return !eHc.aIp();
   }

   public static boolean l(av var0) {
      switch (var0) {
         case dBl:
            return eHd.aIo();
         case dBn:
            return eHe.aIo();
         case dBm:
            return eHf.aIo();
         case dBo:
            return eHg.aIo();
         default:
            return false;
      }
   }

   public static boolean aGc() {
      return eHh.aIo();
   }

   public static boolean aGd() {
      return eHi.aIo();
   }

   public static boolean aGe() {
      return eHj.aIo();
   }

   public static boolean aGf() {
      return !eHk.aIp();
   }

   public static void init() {
      boolean var0;
      if (!eBe) {
         eBe = true;
         var0 = true;
      } else {
         var0 = false;
      }

      if (!eBf) {
         iS("Shaders.init pre");
         if (aHn() != null) {
         }

         if (!eBg.OpenGL20) {
            iU("No OpenGL 2.0");
         }

         if (!eBg.GL_EXT_framebuffer_object) {
            iU("No EXT_framebuffer_object");
         }

         eIr.position(0).limit(8);
         eIn.position(0).limit(16);
         eIo.position(0).limit(3);
         eIs.position(0).limit(8);
         eIq.position(0).limit(2);
         eIp.position(0).limit(8);
         eEZ = 4;
         eFa = 1;
         eFb = 0;
         eFc = 0;
         eFd = 1;
         eFe = 1;
         Arrays.fill(eFh, 6408);
         Arrays.fill(eFi, true);
         Arrays.fill(eFj, null);
         Arrays.fill(eGd, false);
         Arrays.fill(eGe, false);
         Arrays.fill(eGf, false);
         Arrays.fill(eGg, false);
         Arrays.fill(eGh, false);
         eCs = false;
         eHO = false;
         eHD = 0.0F;
         eHK = 2.0F;
         eEI = 1024;
         eEJ = 1024;
         eEK = 1024;
         eEL = 1024;
         eEM = 90.0F;
         eEN = 160.0F;
         eEO = true;
         eEP = -1.0F;
         eHC = -1.0F;
         eCB = false;
         eCC = false;
         eCD = false;
         eET = false;
         eCJ = false;
         aFU();
         net.optifine.shaders.uniform.q.aJE();
         eCM.aX();
         if (eHr != null) {
            eHr.aX();
         }

         net.optifine.shaders.config.aa var1 = ag.a(eGQ, eGO, false);
         String var2 = "";
         if (dIr != null) {
            int var3 = dIr.dGB.getDimensionId();
            if (eHm.contains(var3)) {
               var2 = "world" + var3 + "/";
            }
         }

         for (int var13 = 0; var13 < eFT.length; var13++) {
            s var4 = eFT[var13];
            var4.aFk();
            var4.aFl();
            if (var4.aFm() != u.eze) {
               String var5 = var4.getName();
               String var6 = var2 + var5;
               boolean var7 = true;
               if (eGS.containsKey(var6)) {
                  var7 = var7 && eGS.get(var6).aDf();
               }

               if (var1 != null) {
                  var7 = var7 && !var1.jQ(var6);
               }

               if (!var7) {
                  w.info("Program disabled: " + var6);
                  var5 = "<disabled>";
                  var6 = var2 + var5;
               }

               String var8 = "/shaders/" + var6;
               String var9 = var8 + ".vsh";
               String var10 = var8 + ".gsh";
               String var11 = var8 + ".fsh";
               a(var4, var9, var10, var11);
               int var12 = var4.getId();
               if (var12 > 0) {
                  w.info("Program loaded: " + var6);
               }

               c(var4);
               d(var4);
            }
         }

         eFX = false;

         for (int var14 = 0; var14 < eFK.length; var14++) {
            if (eFK[var14].getId() != 0) {
               eFX = true;
               break;
            }
         }

         eFd = eEZ;
         eEG = eFc > 0 ? 1 : 0;
         eES = eFc > 0;
         w.info("usedColorBuffers: " + eEZ);
         w.info("usedDepthBuffers: " + eFa);
         w.info("usedShadowColorBuffers: " + eFb);
         w.info("usedShadowDepthBuffers: " + eFc);
         w.info("usedColorAttachs: " + eFd);
         w.info("usedDrawBuffers: " + eFe);
         eIr.position(0).limit(eFe);
         eIn.position(0).limit(eEZ * 2);
         eIv.aX();

         for (int var15 = 0; var15 < eFe; var15++) {
            eIr.put(var15, 36064 + var15);
         }

         int var16 = GL11.glGetInteger(34852);
         if (eFe > var16) {
            iU("[Shaders] Error: Not enough draw buffers, needed: " + eFe + ", available: " + var16);
         }

         eIs.position(0).limit(eFb);

         for (int var17 = 0; var17 < eFb; var17++) {
            eIs.put(var17, 36064 + var17);
         }

         for (int var18 = 0; var18 < eFT.length; var18++) {
            s var20 = eFT[var18];
            s var21 = var20;

            while (var21.getId() == 0 && var21.aFn() != var21) {
               var21 = var21.aFn();
            }

            if (var21 != var20 && var20 != eFm) {
               var20.a(var21);
            }
         }

         aGm();
         aGn();
         if (eHO) {
            aGh();
         }

         if (eGc == null) {
            eGc = ak.aHW();
         }

         GlStateManager.KH();
         GlStateManager.d(-90.0F, 0.0F, 1.0F, 0.0F);
         aGs();
         aGt();
         GlStateManager.KI();
         eBf = true;
         aGi();
         aGg();
         if (!var0) {
         }

         iS("Shaders.init");
      }
   }

   private static void c(s var0) {
      int var1 = GL11.glGetInteger(34852);
      Arrays.fill(var0.aFy(), false);
      if (var0 == eFR) {
         var0.c(null);
      } else if (var0.getId() == 0) {
         if (var0 == eFm) {
            var0.c(eIt);
         } else {
            var0.c(eIu);
         }
      } else {
         String var2 = var0.aFp();
         if (var2 == null) {
            if (var0 != eFm && var0 != eFn && var0 != eFo) {
               var0.c(eIr);
               eFe = eEZ;
               Arrays.fill(var0.aFy(), 0, eEZ, true);
            } else {
               var0.c(eIs);
            }
         } else {
            IntBuffer var3 = var0.aFr();
            int var4 = var2.length();
            eFe = Math.max(eFe, var4);
            var4 = Math.min(var4, var1);
            var0.c(var3);
            var3.limit(var4);

            for (int var5 = 0; var5 < var4; var5++) {
               int var6 = a(var0, var2, var5);
               var3.put(var5, var6);
            }
         }
      }
   }

   private static int a(s var0, String var1, int var2) {
      int var3 = 0;
      if (var2 >= var1.length()) {
         return var3;
      } else {
         int var4 = var1.charAt(var2) - '0';
         if (var0 == eFm) {
            if (var4 >= 0 && var4 <= 1) {
               var3 = var4 + 36064;
               eFb = Math.max(eFb, var4);
            }

            return var3;
         } else {
            if (var4 >= 0 && var4 <= 7) {
               var0.aFy()[var4] = true;
               var3 = var4 + 36064;
               eFd = Math.max(eFd, var4);
               eEZ = Math.max(eEZ, var4);
            }

            return var3;
         }
      }
   }

   private static void d(s var0) {
      boolean[] var1 = var0.aFy();
      Boolean[] var2 = var0.aFx();

      for (int var3 = 0; var3 < var2.length; var3++) {
         Boolean var4 = var2[var3];
         if (var4 != null) {
            var1[var3] = var4;
         }
      }
   }

   public static void aGg() {
      w.info("Reset model renderers");
      eBl++;
      w.info("Reset world renderers");
      P.bke.Lu();
   }

   private static void a(s var0, String var1, String var2, String var3) {
      iS("pre setupProgram");
      int var4 = ARBShaderObjects.glCreateProgramObjectARB();
      iS("create");
      if (var4 != 0) {
         eCE = false;
         eCF = false;
         eCG = false;
         int var5 = a(var0, var1);
         int var6 = b(var0, var2);
         int var7 = c(var0, var3);
         iS("create");
         if (var5 == 0 && var6 == 0 && var7 == 0) {
            ARBShaderObjects.glDeleteObjectARB(var4);
            boolean var11 = false;
            var0.aFk();
         } else {
            if (var5 != 0) {
               ARBShaderObjects.glAttachObjectARB(var4, var5);
               iS("attach");
            }

            if (var6 != 0) {
               ARBShaderObjects.glAttachObjectARB(var4, var6);
               iS("attach");
               if (eCH) {
                  ARBGeometryShader4.glProgramParameteriARB(var4, 36315, 4);
                  ARBGeometryShader4.glProgramParameteriARB(var4, 36316, 5);
                  ARBGeometryShader4.glProgramParameteriARB(var4, 36314, eCI);
                  iS("arbGeometryShader4");
               }

               eCJ = true;
            }

            if (var7 != 0) {
               ARBShaderObjects.glAttachObjectARB(var4, var7);
               iS("attach");
            }

            if (eCE) {
               ARBVertexShader.glBindAttribLocationARB(var4, eCy, "mc_Entity");
               iS("mc_Entity");
            }

            if (eCF) {
               ARBVertexShader.glBindAttribLocationARB(var4, eCz, "mc_midTexCoord");
               iS("mc_midTexCoord");
            }

            if (eCG) {
               ARBVertexShader.glBindAttribLocationARB(var4, eCA, "at_tangent");
               iS("at_tangent");
            }

            ARBShaderObjects.glLinkProgramARB(var4);
            if (GL20.glGetProgrami(var4, 35714) != 1) {
               w.iI("Error linking program: " + var4 + " (" + var0.getName() + ")");
            }

            o(var4, var0.getName());
            if (var5 != 0) {
               ARBShaderObjects.glDetachObjectARB(var4, var5);
               ARBShaderObjects.glDeleteObjectARB(var5);
            }

            if (var6 != 0) {
               ARBShaderObjects.glDetachObjectARB(var4, var6);
               ARBShaderObjects.glDeleteObjectARB(var6);
            }

            if (var7 != 0) {
               ARBShaderObjects.glDetachObjectARB(var4, var7);
               ARBShaderObjects.glDeleteObjectARB(var7);
            }

            var0.k(var4);
            var0.jO(var4);
            e(var0);
            ARBShaderObjects.glValidateProgramARB(var4);
            e(eFl);
            o(var4, var0.getName());
            int var8 = GL20.glGetProgrami(var4, 35715);
            if (var8 != 1) {
               String var9 = "\"";
               iU("[Shaders] Error: Invalid program \"" + var0.getName() + "\"");
               ARBShaderObjects.glDeleteObjectARB(var4);
               boolean var10 = false;
               var0.aFk();
            }
         }
      }
   }

   private static int a(s var0, String var1) {
      int var2 = ARBShaderObjects.glCreateShaderObjectARB(35633);
      if (var2 == 0) {
         return 0;
      } else {
         StringBuilder var3 = new StringBuilder(131072);
         BufferedReader var4 = null;

         try {
            var4 = new BufferedReader(iV(var1));
         } catch (Exception var10) {
            ARBShaderObjects.glDeleteObjectARB(var2);
            return 0;
         }

         net.optifine.shaders.config.o[] var5 = b(eGO);
         ArrayList var6 = new ArrayList();
         if (var4 != null) {
            try {
               var4 = net.optifine.shaders.config.x.a((BufferedReader)var4, var1, eGF, 0, var6, 0);
               net.optifine.shaders.config.e var7 = new net.optifine.shaders.config.e();

               while (true) {
                  String var8 = var4.readLine();
                  if (var8 == null) {
                     var4.close();
                     break;
                  }

                  var8 = b(var8, var5);
                  var3.append(var8).append('\n');
                  if (var7.jd(var8)) {
                     net.optifine.shaders.config.k var9 = net.optifine.shaders.config.z.jE(var8);
                     if (var9 != null) {
                        if (var9.ji("mc_Entity")) {
                           eCB = true;
                           eCE = true;
                        } else if (var9.ji("mc_midTexCoord")) {
                           eCC = true;
                           eCF = true;
                        } else if (var9.ji("at_tangent")) {
                           eCD = true;
                           eCG = true;
                        }

                        if (var9.jk("countInstances")) {
                           var0.jQ(var9.aID());
                           w.info("countInstances: " + var0.aFt());
                        }
                     }
                  }
               }
            } catch (Exception var11) {
               w.iI("Couldn't read " + var1 + "!");
               var11.printStackTrace();
               ARBShaderObjects.glDeleteObjectARB(var2);
               return 0;
            }
         }

         if (eHy) {
            aj(var1, var3.toString());
         }

         ARBShaderObjects.glShaderSourceARB(var2, var3);
         ARBShaderObjects.glCompileShaderARB(var2);
         if (GL20.glGetShaderi(var2, 35713) != 1) {
            w.iI("Error compiling vertex shader: " + var1);
         }

         a(var2, var1, var6);
         return var2;
      }
   }

   private static int b(s var0, String var1) {
      int var2 = ARBShaderObjects.glCreateShaderObjectARB(36313);
      if (var2 == 0) {
         return 0;
      } else {
         StringBuilder var3 = new StringBuilder(131072);
         BufferedReader var4 = null;

         try {
            var4 = new BufferedReader(iV(var1));
         } catch (Exception var11) {
            ARBShaderObjects.glDeleteObjectARB(var2);
            return 0;
         }

         net.optifine.shaders.config.o[] var5 = b(eGO);
         ArrayList var6 = new ArrayList();
         eCH = false;
         eCI = 3;
         if (var4 != null) {
            try {
               var4 = net.optifine.shaders.config.x.a((BufferedReader)var4, var1, eGF, 0, var6, 0);
               net.optifine.shaders.config.e var7 = new net.optifine.shaders.config.e();

               while (true) {
                  String var8 = var4.readLine();
                  if (var8 == null) {
                     var4.close();
                     break;
                  }

                  var8 = b(var8, var5);
                  var3.append(var8).append('\n');
                  if (var7.jd(var8)) {
                     net.optifine.shaders.config.k var9 = net.optifine.shaders.config.z.jE(var8);
                     if (var9 != null) {
                        if (var9.jo("GL_ARB_geometry_shader4")) {
                           String var10 = net.minecraft.src.a.fU(var9.Tz());
                           if (var10.equals("enable") || var10.equals("require") || var10.equals("warn")) {
                              eCH = true;
                           }
                        }

                        if (var9.jk("maxVerticesOut")) {
                           eCI = var9.aID();
                        }
                     }
                  }
               }
            } catch (Exception var12) {
               w.iI("Couldn't read " + var1 + "!");
               var12.printStackTrace();
               ARBShaderObjects.glDeleteObjectARB(var2);
               return 0;
            }
         }

         if (eHy) {
            aj(var1, var3.toString());
         }

         ARBShaderObjects.glShaderSourceARB(var2, var3);
         ARBShaderObjects.glCompileShaderARB(var2);
         if (GL20.glGetShaderi(var2, 35713) != 1) {
            w.iI("Error compiling geometry shader: " + var1);
         }

         a(var2, var1, var6);
         return var2;
      }
   }

   private static int c(s var0, String var1) {
      int var2 = ARBShaderObjects.glCreateShaderObjectARB(35632);
      if (var2 == 0) {
         return 0;
      } else {
         StringBuilder var3 = new StringBuilder(131072);
         BufferedReader var4 = null;

         try {
            var4 = new BufferedReader(iV(var1));
         } catch (Exception var14) {
            ARBShaderObjects.glDeleteObjectARB(var2);
            return 0;
         }

         net.optifine.shaders.config.o[] var5 = b(eGO);
         ArrayList var6 = new ArrayList();
         if (var4 != null) {
            try {
               var4 = net.optifine.shaders.config.x.a((BufferedReader)var4, var1, eGF, 0, var6, 0);
               net.optifine.shaders.config.e var7 = new net.optifine.shaders.config.e();

               while (true) {
                  String var8 = var4.readLine();
                  if (var8 == null) {
                     var4.close();
                     break;
                  }

                  var8 = b(var8, var5);
                  var3.append(var8).append('\n');
                  if (var7.jd(var8)) {
                     net.optifine.shaders.config.k var9 = net.optifine.shaders.config.z.jE(var8);
                     if (var9 != null) {
                        if (var9.aIv()) {
                           String var10 = var9.getName();
                           int var11;
                           if ((var11 = net.optifine.shaders.config.z.jF(var10)) >= 0) {
                              eFc = Math.max(eFc, var11 + 1);
                           } else if ((var11 = net.optifine.shaders.config.z.jG(var10)) >= 0) {
                              eFb = Math.max(eFb, var11 + 1);
                           } else if ((var11 = net.optifine.shaders.config.z.jH(var10)) >= 0) {
                              eFa = Math.max(eFa, var11 + 1);
                           } else if (var10.equals("gdepth") && eFh[1] == 6408) {
                              eFh[1] = 34836;
                           } else if ((var11 = net.optifine.shaders.config.z.jI(var10)) >= 0) {
                              eEZ = Math.max(eEZ, var11 + 1);
                           } else if (var10.equals("centerDepthSmooth")) {
                              eCs = true;
                           }
                        } else if (var9.jk("shadowMapResolution") || var9.jj("SHADOWRES")) {
                           eEK = eEL = var9.aID();
                           eEI = eEJ = Math.round((float)eEK * eGm);
                           w.info("Shadow map resolution: " + eEK);
                        } else if (var9.jm("shadowMapFov") || var9.jj("SHADOWFOV")) {
                           eEM = var9.aIE();
                           eEO = false;
                           w.info("Shadow map field of view: " + eEM);
                        } else if (var9.jm("shadowDistance") || var9.jj("SHADOWHPL")) {
                           eEN = var9.aIE();
                           eEO = true;
                           w.info("Shadow map distance: " + eEN);
                        } else if (var9.jm("shadowDistanceRenderMul")) {
                           eEP = var9.aIE();
                           w.info("Shadow distance render mul: " + eEP);
                        } else if (var9.jm("shadowIntervalSize")) {
                           eHK = var9.aIE();
                           w.info("Shadow map interval size: " + eHK);
                        } else if (var9.s("generateShadowMipmap", true)) {
                           Arrays.fill(eGe, true);
                           w.info("Generate shadow mipmap");
                        } else if (var9.s("generateShadowColorMipmap", true)) {
                           Arrays.fill(eGg, true);
                           w.info("Generate shadow color mipmap");
                        } else if (var9.s("shadowHardwareFiltering", true)) {
                           Arrays.fill(eGd, true);
                           w.info("Hardware shadow filtering enabled.");
                        } else if (var9.s("shadowHardwareFiltering0", true)) {
                           eGd[0] = true;
                           w.info("shadowHardwareFiltering0");
                        } else if (var9.s("shadowHardwareFiltering1", true)) {
                           eGd[1] = true;
                           w.info("shadowHardwareFiltering1");
                        } else if (var9.b("shadowtex0Mipmap", "shadowtexMipmap", true)) {
                           eGe[0] = true;
                           w.info("shadowtex0Mipmap");
                        } else if (var9.s("shadowtex1Mipmap", true)) {
                           eGe[1] = true;
                           w.info("shadowtex1Mipmap");
                        } else if (var9.b("shadowcolor0Mipmap", "shadowColor0Mipmap", true)) {
                           eGg[0] = true;
                           w.info("shadowcolor0Mipmap");
                        } else if (var9.b("shadowcolor1Mipmap", "shadowColor1Mipmap", true)) {
                           eGg[1] = true;
                           w.info("shadowcolor1Mipmap");
                        } else if (var9.a("shadowtex0Nearest", "shadowtexNearest", "shadow0MinMagNearest", true)) {
                           eGf[0] = true;
                           w.info("shadowtex0Nearest");
                        } else if (var9.b("shadowtex1Nearest", "shadow1MinMagNearest", true)) {
                           eGf[1] = true;
                           w.info("shadowtex1Nearest");
                        } else if (var9.a("shadowcolor0Nearest", "shadowColor0Nearest", "shadowColor0MinMagNearest", true)) {
                           eGh[0] = true;
                           w.info("shadowcolor0Nearest");
                        } else if (var9.a("shadowcolor1Nearest", "shadowColor1Nearest", "shadowColor1MinMagNearest", true)) {
                           eGh[1] = true;
                           w.info("shadowcolor1Nearest");
                        } else if (var9.jm("wetnessHalflife") || var9.jj("WETNESSHL")) {
                           eCg = var9.aIE();
                           w.info("Wetness halflife: " + eCg);
                        } else if (var9.jm("drynessHalflife") || var9.jj("DRYNESSHL")) {
                           eCh = var9.aIE();
                           w.info("Dryness halflife: " + eCh);
                        } else if (var9.jm("eyeBrightnessHalflife")) {
                           eCi = var9.aIE();
                           w.info("Eye brightness halflife: " + eCi);
                        } else if (var9.jm("centerDepthHalflife")) {
                           eCr = var9.aIE();
                           w.info("Center depth halflife: " + eCr);
                        } else if (var9.jm("sunPathRotation")) {
                           eHD = var9.aIE();
                           w.info("Sun path rotation: " + eHD);
                        } else if (var9.jm("ambientOcclusionLevel")) {
                           eHC = net.minecraft.src.a.F(var9.aIE(), 0.0F, 1.0F);
                           w.info("AO Level: " + eHC);
                        } else if (var9.jk("superSamplingLevel")) {
                           int var19 = var9.aID();
                           if (var19 > 1) {
                              w.info("Super sampling level: " + var19 + "x");
                              eCt = var19;
                           } else {
                              eCt = 1;
                           }
                        } else if (var9.jk("noiseTextureResolution")) {
                           eHP = var9.aID();
                           eHO = true;
                           w.info("Noise texture enabled");
                           w.info("Noise texture resolution: " + eHP);
                        } else if (var9.jl("Format")) {
                           String var20 = net.optifine.util.aj.ay(var9.getName(), "Format");
                           String var28 = var9.Tz();
                           int var12 = iW(var20);
                           int var13 = iX(var28);
                           if (var12 >= 0 && var13 != 0) {
                              eFh[var12] = var13;
                              w.info("%s format: %s", var20, var28);
                           }
                        } else if (var9.r("Clear", false)) {
                           if (net.optifine.shaders.config.z.jK(var1) || net.optifine.shaders.config.z.jJ(var1)) {
                              String var21 = net.optifine.util.aj.ay(var9.getName(), "Clear");
                              int var29 = iW(var21);
                              if (var29 >= 0) {
                                 eFi[var29] = false;
                                 w.info("%s clear disabled", var21);
                              }
                           }
                        } else if (var9.jq("ClearColor")) {
                           if (net.optifine.shaders.config.z.jK(var1) || net.optifine.shaders.config.z.jJ(var1)) {
                              String var22 = net.optifine.util.aj.ay(var9.getName(), "ClearColor");
                              int var30 = iW(var22);
                              if (var30 >= 0) {
                                 Vector4f var32 = var9.aIF();
                                 if (var32 != null) {
                                    eFj[var30] = var32;
                                    w.info("%s clear color: %s %s %s %s", var22, var32.getX(), var32.getY(), var32.getZ(), var32.getW());
                                 } else {
                                    w.iJ("Invalid color value: " + var9.Tz());
                                 }
                              }
                           }
                        } else if (var9.am("GAUX4FORMAT", "RGBA32F")) {
                           eFh[7] = 34836;
                           w.info("gaux4 format : RGB32AF");
                        } else if (var9.am("GAUX4FORMAT", "RGB32F")) {
                           eFh[7] = 34837;
                           w.info("gaux4 format : RGB32F");
                        } else if (var9.am("GAUX4FORMAT", "RGB16")) {
                           eFh[7] = 32852;
                           w.info("gaux4 format : RGB16");
                        } else if (var9.r("MipmapEnabled", true)) {
                           if (net.optifine.shaders.config.z.jK(var1) || net.optifine.shaders.config.z.jJ(var1) || net.optifine.shaders.config.z.jL(var1)) {
                              String var23 = net.optifine.util.aj.ay(var9.getName(), "MipmapEnabled");
                              int var31 = iW(var23);
                              if (var31 >= 0) {
                                 int var33 = var0.aFs();
                                 var33 |= 1 << var31;
                                 var0.jP(var33);
                                 w.info("%s mipmap enabled", var23);
                              }
                           }
                        } else if (var9.jj("DRAWBUFFERS")) {
                           String var24 = var9.Tz();
                           if (net.optifine.shaders.config.z.jM(var24)) {
                              var0.iD(var24);
                           } else {
                              w.iJ("Invalid draw buffers: " + var24);
                           }
                        }
                     }
                  }
               }
            } catch (Exception var15) {
               w.iI("Couldn't read " + var1 + "!");
               var15.printStackTrace();
               ARBShaderObjects.glDeleteObjectARB(var2);
               return 0;
            }
         }

         if (eHy) {
            aj(var1, var3.toString());
         }

         ARBShaderObjects.glShaderSourceARB(var2, var3);
         ARBShaderObjects.glCompileShaderARB(var2);
         if (GL20.glGetShaderi(var2, 35713) != 1) {
            w.iI("Error compiling fragment shader: " + var1);
         }

         a(var2, var1, var6);
         return var2;
      }
   }

   private static Reader iV(String var0) {
      return new InputStreamReader(eGF.iB(var0));
   }

   public static void aj(String var0, String var1) {
      try {
         File var2 = new File(eGM, "debug/" + var0);
         var2.getParentFile().mkdirs();
         net.minecraft.src.a.f(var2, var1);
      } catch (IOException var3) {
         net.minecraft.src.a.warn("Error saving: " + var0);
         var3.printStackTrace();
      }
   }

   private static void l(File var0) {
      if (var0.exists() && var0.isDirectory()) {
         File[] var1 = var0.listFiles();
         if (var1 != null) {
            for (int var2 = 0; var2 < var1.length; var2++) {
               File var3 = var1[var2];
               if (var3.isDirectory()) {
                  l(var3);
               }

               var3.delete();
            }
         }
      }
   }

   private static boolean o(int var0, String var1) {
      IntBuffer var2 = BufferUtils.createIntBuffer(1);
      ARBShaderObjects.glGetObjectParameterARB(var0, 35716, var2);
      int var3 = var2.get();
      if (var3 > 1) {
         ByteBuffer var4 = BufferUtils.createByteBuffer(var3);
         var2.flip();
         ARBShaderObjects.glGetInfoLogARB(var0, var2, var4);
         byte[] var5 = new byte[var3];
         var4.get(var5);
         if (var5[var3 - 1] == 0) {
            var5[var3 - 1] = 10;
         }

         String var6 = new String(var5, Charsets.US_ASCII);
         var6 = net.optifine.util.aj.aB(var6, " \n\r\t");
         w.info("Info log: " + var1 + "\n" + var6);
         return false;
      } else {
         return true;
      }
   }

   private static boolean a(int var0, String var1, List<String> var2) {
      IntBuffer var3 = BufferUtils.createIntBuffer(1);
      int var4 = GL20.glGetShaderi(var0, 35716);
      if (var4 <= 1) {
         return true;
      } else {
         for (int var5 = 0; var5 < var2.size(); var5++) {
            String var6 = (String)var2.get(var5);
            w.info("File: " + (var5 + 1) + " = " + var6);
         }

         String var7 = GL20.glGetShaderInfoLog(var0, var4);
         var7 = net.optifine.util.aj.aB(var7, " \n\r\t");
         w.info("Shader info log: " + var1 + "\n" + var7);
         return false;
      }
   }

   public static void c(IntBuffer var0) {
      if (var0 == null) {
         var0 = eIt;
      }

      if (eFY != var0) {
         eFY = var0;
         GL20.glDrawBuffers(var0);
         iS("setDrawBuffers");
      }
   }

   public static void e(s var0) {
      iS("pre-useProgram");
      if (eBu) {
         var0 = eFm;
      } else if (eBv) {
         var0 = eFE;
      }

      if (eFU != var0) {
         b(eFU, var0);
         eFU = var0;
         int var1 = var0.getId();
         eFV = var1;
         ARBShaderObjects.glUseProgramObjectARB(var1);
         if (iS("useProgram") != 0) {
            var0.k(0);
            var1 = var0.getId();
            eFV = var1;
            ARBShaderObjects.glUseProgramObjectARB(var1);
         }

         eCM.kp(var1);
         if (eHr != null) {
            eHr.kp(var1);
         }

         if (var1 != 0) {
            IntBuffer var2 = var0.aFq();
            if (eBt) {
               c(var2);
            }

            eFZ = var0.aFs();
            switch (var0.aFm()) {
               case ezg:
                  a(eCQ, 0);
                  a(eCR, 1);
                  a(eCS, 2);
                  a(eCT, 3);
                  a(eCU, eET ? 5 : 4);
                  a(eCV, 4);
                  a(eCW, 4);
                  a(eCX, 5);
                  a(eCY, 6);
                  if (eHn != null || eFX) {
                     a(eDi, 7);
                     a(eDj, 8);
                     a(eDk, 9);
                     a(eDl, 10);
                  }

                  a(eCZ, 11);
                  a(eDa, 13);
                  a(eDb, 13);
                  a(eDc, 14);
                  a(eDd, 15);
                  break;
               case ezh:
               case ezi:
                  a(eDe, 0);
                  a(eDf, 1);
                  a(eDg, 2);
                  a(eDh, 3);
                  a(eDi, 7);
                  a(eDj, 8);
                  a(eDk, 9);
                  a(eDl, 10);
                  a(eDm, 0);
                  a(eDn, 1);
                  a(eDo, 2);
                  a(eDp, 3);
                  a(eDq, 7);
                  a(eDr, 8);
                  a(eDs, 9);
                  a(eDt, 10);
                  a(eCU, eET ? 5 : 4);
                  a(eCV, 4);
                  a(eCW, 4);
                  a(eCX, 5);
                  a(eDu, 6);
                  a(eCY, 6);
                  a(eCZ, 11);
                  a(eDv, 12);
                  a(eDa, 13);
                  a(eDb, 13);
                  a(eDc, 14);
                  a(eDd, 15);
                  break;
               case ezf:
                  a(eDw, 0);
                  a(eCQ, 0);
                  a(eCR, 1);
                  a(eCS, 2);
                  a(eCT, 3);
                  a(eCU, eET ? 5 : 4);
                  a(eCV, 4);
                  a(eCW, 4);
                  a(eCX, 5);
                  if (eHn != null) {
                     a(eDi, 7);
                     a(eDj, 8);
                     a(eDk, 9);
                     a(eDl, 10);
                  }

                  a(eDa, 13);
                  a(eDb, 13);
                  a(eDc, 14);
                  a(eDd, 15);
            }

            ItemStack var3 = P.bki != null ? P.bki.VW() : null;
            Item var4 = var3 != null ? var3.bP() : null;
            int var5 = -1;
            Block var6 = null;
            if (var4 != null) {
               var5 = Item.cYy.z(var4);
               var6 = Block.aVt.hT(var5);
               var5 = n.jN(var5);
            }

            int var7 = var6 != null ? var6.xM() : 0;
            a(eDx, var5);
            a(eDy, var7);
            a(eDB, eCx ? eHF : 0);
            a(eDC, eCx ? eHG : 0.0F);
            a(eDD, eHH, eHI, eHJ);
            a(eDE, eBR, eBS, eBT);
            a(eDF, (int)(dfv % 24000L));
            a(eDG, (int)(dfv / 24000L));
            a(eDH, eBZ);
            a(eDI, ccw);
            a(eDJ, eCb);
            a(eDK, eCc);
            a(eDL, eBX);
            a(eDM, eBY);
            a(eDN, eCe);
            a(eDO, (float)eBo / (float)eBp);
            a(eDP, (float)eBo);
            a(eDQ, (float)eBp);
            a(eDR, 0.05F);
            a(eDS, (float)(P.aLB.bRR * 16));
            a(eDT, eBF[0], eBF[1], eBF[2]);
            a(eDU, eBG[0], eBG[1], eBG[2]);
            a(eDV, eBH[0], eBH[1], eBH[2]);
            a(eDW, eBI[0], eBI[1], eBI[2]);
            a(eDX, (float)eEy, (float)eEz, (float)eEA);
            a(eDY, (float)eEB, (float)eEC, (float)eED);
            a(eDZ, false, eId);
            a(eEa, false, eIe);
            a(eEb, false, eIj);
            a(eEc, false, eIb);
            a(eEd, false, eIc);
            a(eEe, false, eIk);
            if (eFc > 0) {
               a(eEf, false, eIf);
               a(eEg, false, eIg);
               a(eEh, false, eIh);
               a(eEi, false, eIi);
            }

            a(eEj, eCf);
            a(eEk, eCo);
            a(eEl, eCl & 65535, eCl >> 16);
            a(eEm, Math.round(eCm), Math.round(eCn));
            a(eEn, eHM[0], eHM[1]);
            a(eEo, eHL);
            a(eEp, eCk);
            a(eEq, eCu);
            a(eEr, eCv);
            a(eEs, P.aLB.clu);
            a(eEt, P.aLB.clm ? 1 : 0);
            a(eEu, eCq);
            a(eEv, eCK, eCL);
            if (eHr != null) {
               eHr.jR();
            }

            iS("end useProgram");
         }
      }
   }

   private static void b(s var0, s var1) {
      if (var0.aFu() != null) {
         GlStateManager.KP();
      }

      if (var0.aFv() != null) {
         GlStateManager.KQ();
      }

      net.optifine.render.e var2 = var1.aFu();
      if (var2 != null) {
         GlStateManager.a(var2);
      }

      net.optifine.render.f var3 = var1.aFv();
      if (var3 != null) {
         GlStateManager.a(var3);
      }
   }

   private static void a(net.optifine.shaders.uniform.h var0, int var1) {
      var0.km(var1);
   }

   private static void a(net.optifine.shaders.uniform.j var0, int var1, int var2) {
      var0.bU(var1, var2);
   }

   private static void a(net.optifine.shaders.uniform.g var0, float var1) {
      var0.cf(var1);
   }

   private static void a(net.optifine.shaders.uniform.k var0, float var1, float var2, float var3) {
      var0.O(var1, var2, var3);
   }

   private static void a(net.optifine.shaders.uniform.o var0, boolean var1, FloatBuffer var2) {
      var0.a(var1, var2);
   }

   public static int iW(String var0) {
      return var0.equals("colortex0") || var0.equals("gcolor")
         ? 0
         : (
            var0.equals("colortex1") || var0.equals("gdepth")
               ? 1
               : (
                  var0.equals("colortex2") || var0.equals("gnormal")
                     ? 2
                     : (
                        var0.equals("colortex3") || var0.equals("composite")
                           ? 3
                           : (
                              var0.equals("colortex4") || var0.equals("gaux1")
                                 ? 4
                                 : (
                                    var0.equals("colortex5") || var0.equals("gaux2")
                                       ? 5
                                       : (
                                          !var0.equals("colortex6") && !var0.equals("gaux3")
                                             ? (!var0.equals("colortex7") && !var0.equals("gaux4") ? -1 : 7)
                                             : 6
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private static int iX(String var0) {
      var0 = var0.trim();

      for (int var1 = 0; var1 < eIx.length; var1++) {
         String var2 = eIx[var1];
         if (var0.equals(var2)) {
            return eIy[var1];
         }
      }

      return 0;
   }

   private static void aGh() {
      if (eHN == null && eHq != null) {
         eHN = i(15, eHq);
      }

      if (eHN == null) {
         eHN = new k(eHP, eHP);
      }
   }

   private static void aGi() {
      eIw = new IdentityHashMap<>(300);
      if (eIw.isEmpty()) {
         for (ResourceLocation var1 : Block.aVt.auk()) {
            Block var2 = Block.aVt.w(var1);
            int var3 = Block.aVt.z(var2);
            eIw.put(var2, var3);
         }
      }

      BufferedReader var10 = null;

      try {
         var10 = new BufferedReader(new InputStreamReader(eGF.iB("/mc_Entity_x.txt")));
      } catch (Exception var8) {
      }

      if (var10 != null) {
         String var11;
         try {
            while ((var11 = var10.readLine()) != null) {
               Matcher var12 = eIz.matcher(var11);
               if (var12.matches()) {
                  String var13 = var12.group(1);
                  String var4 = var12.group(2);
                  int var5 = Integer.parseInt(var4);
                  Block var6 = Block.ct(var13);
                  if (var6 != null) {
                     eIw.put(var6, var5);
                  } else {
                     w.g("Unknown block name %s", var13);
                  }
               } else {
                  w.g("unmatched %s\n", var11);
               }
            }
         } catch (Exception var9) {
            w.iJ("Error parsing mc_Entity_x.txt");
         }
      }

      if (var10 != null) {
         try {
            var10.close();
         } catch (Exception var7) {
         }
      }
   }

   private static IntBuffer d(IntBuffer var0) {
      int var1 = var0.limit();

      for (int var2 = var0.position(); var2 < var1; var2++) {
         var0.put(var2, 0);
      }

      return var0;
   }

   public static void aGj() {
      if (eBf) {
         iS("Shaders.uninit pre");

         for (int var0 = 0; var0 < eFT.length; var0++) {
            s var1 = eFT[var0];
            if (var1.aFo() != 0) {
               ARBShaderObjects.glDeleteObjectARB(var1.aFo());
               iS("del programRef");
            }

            var1.jO(0);
            var1.k(0);
            var1.iD(null);
            var1.c(null);
            var1.jP(0);
         }

         eFX = false;
         if (eFf != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(eFf);
            eFf = 0;
            iS("del dfb");
         }

         if (eFg != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(eFg);
            eFg = 0;
            iS("del sfb");
         }

         if (eIo != null) {
            GlStateManager.b(eIo);
            d(eIo);
            iS("del dfbDepthTextures");
         }

         if (eIn != null) {
            GlStateManager.b(eIn);
            d(eIn);
            iS("del dfbTextures");
         }

         if (eIq != null) {
            GlStateManager.b(eIq);
            d(eIq);
            iS("del shadow depth");
         }

         if (eIp != null) {
            GlStateManager.b(eIp);
            d(eIp);
            iS("del shadow color");
         }

         if (eIr != null) {
            d(eIr);
         }

         if (eHN != null) {
            eHN.aFe();
            eHN = null;
         }

         w.info("Uninit");
         eEG = 0;
         eES = false;
         eBf = false;
         iS("Shaders.uninit");
      }
   }

   public static void aGk() {
      eBn = 0;
   }

   public static void aGl() {
      eEH = true;
   }

   private static void aGm() {
      eBm = P.bjX;
      eBn = P.bjY;
      eBo = Math.round((float)eBm * eGl);
      eBp = Math.round((float)eBn * eGl);
      aGo();
   }

   private static void aGn() {
      eEH = false;
      eEI = Math.round((float)eEK * eGm);
      eEJ = Math.round((float)eEL * eGm);
      aGp();
   }

   private static void aGo() {
      if (eFf != 0) {
         EXTFramebufferObject.glDeleteFramebuffersEXT(eFf);
         GlStateManager.b(eIo);
         GlStateManager.b(eIn);
      }

      eFf = EXTFramebufferObject.glGenFramebuffersEXT();
      GL11.glGenTextures(eIo.clear().limit(eFa));
      GL11.glGenTextures(eIn.clear().limit(16));
      eIo.position(0);
      eIn.position(0);
      EXTFramebufferObject.glBindFramebufferEXT(36160, eFf);
      GL20.glDrawBuffers(0);
      GL11.glReadBuffer(0);

      for (int var0 = 0; var0 < eFa; var0++) {
         GlStateManager.ap(eIo.get(var0));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         GL11.glTexParameteri(3553, 34891, 6409);
         GL11.glTexImage2D(3553, 0, 6402, eBo, eBp, 0, 6402, 5126, (ByteBuffer)null);
      }

      EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, eIo.get(0), 0);
      GL20.glDrawBuffers(eIr);
      GL11.glReadBuffer(0);
      iS("FT d");

      for (int var2 = 0; var2 < eEZ; var2++) {
         GlStateManager.ap(eIv.jI(var2));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexImage2D(3553, 0, eFh[var2], eBo, eBp, 0, jW(eFh[var2]), 33639, (ByteBuffer)null);
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var2, 3553, eIv.jI(var2), 0);
         iS("FT c");
      }

      for (int var3 = 0; var3 < eEZ; var3++) {
         GlStateManager.ap(eIv.jJ(var3));
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexImage2D(3553, 0, eFh[var3], eBo, eBp, 0, jW(eFh[var3]), 33639, (ByteBuffer)null);
         iS("FT ca");
      }

      int var4 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
      if (var4 == 36058) {
         iU("[Shaders] Error: Failed framebuffer incomplete formats");

         for (int var1 = 0; var1 < eEZ; var1++) {
            GlStateManager.ap(eIv.jI(var1));
            GL11.glTexImage2D(3553, 0, 6408, eBo, eBp, 0, 32993, 33639, (ByteBuffer)null);
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var1, 3553, eIv.jI(var1), 0);
            iS("FT c");
         }

         var4 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         if (var4 == 36053) {
            w.info("complete");
         }
      }

      GlStateManager.ap(0);
      if (var4 != 36053) {
         iU("[Shaders] Error: Failed creating framebuffer! (Status " + var4 + ")");
      } else {
         w.info("Framebuffer created.");
      }
   }

   private static int jW(int var0) {
      switch (var0) {
         case 33333:
         case 33334:
         case 33339:
         case 33340:
         case 36208:
         case 36209:
         case 36226:
         case 36227:
            return 36251;
         default:
            return 32993;
      }
   }

   private static void aGp() {
      if (eFc != 0) {
         if (eFg != 0) {
            EXTFramebufferObject.glDeleteFramebuffersEXT(eFg);
            GlStateManager.b(eIq);
            GlStateManager.b(eIp);
         }

         eFg = EXTFramebufferObject.glGenFramebuffersEXT();
         EXTFramebufferObject.glBindFramebufferEXT(36160, eFg);
         GL11.glDrawBuffer(0);
         GL11.glReadBuffer(0);
         GL11.glGenTextures(eIq.clear().limit(eFc));
         GL11.glGenTextures(eIp.clear().limit(eFb));
         eIq.position(0);
         eIp.position(0);

         for (int var0 = 0; var0 < eFc; var0++) {
            GlStateManager.ap(eIq.get(var0));
            GL11.glTexParameterf(3553, 10242, 33071.0F);
            GL11.glTexParameterf(3553, 10243, 33071.0F);
            int var1 = eGf[var0] ? 9728 : 9729;
            GL11.glTexParameteri(3553, 10241, var1);
            GL11.glTexParameteri(3553, 10240, var1);
            if (eGd[var0]) {
               GL11.glTexParameteri(3553, 34892, 34894);
            }

            GL11.glTexImage2D(3553, 0, 6402, eEI, eEJ, 0, 6402, 5126, (ByteBuffer)null);
         }

         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, eIq.get(0), 0);
         iS("FT sd");

         for (int var2 = 0; var2 < eFb; var2++) {
            GlStateManager.ap(eIp.get(var2));
            GL11.glTexParameterf(3553, 10242, 33071.0F);
            GL11.glTexParameterf(3553, 10243, 33071.0F);
            int var4 = eGh[var2] ? 9728 : 9729;
            GL11.glTexParameteri(3553, 10241, var4);
            GL11.glTexParameteri(3553, 10240, var4);
            GL11.glTexImage2D(3553, 0, 6408, eEI, eEJ, 0, 32993, 33639, (ByteBuffer)null);
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var2, 3553, eIp.get(var2), 0);
            iS("FT sc");
         }

         GlStateManager.ap(0);
         if (eFb > 0) {
            GL20.glDrawBuffers(eIs);
         }

         int var3 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         if (var3 != 36053) {
            iU("[Shaders] Error: Failed creating shadow framebuffer! (Status " + var3 + ")");
         } else {
            w.info("Shadow framebuffer created.");
         }
      }
   }

   public static void a(net.minecraft.client.d var0, float var1, long var2) {
      iS("pre beginRender");
      u(P.bkd);
      P = var0;
      P.bkU.fb("init");
      bkr = P.bkr;
      if (!eBf) {
         try {
            init();
         } catch (IllegalStateException var11) {
            if (net.minecraft.src.a.fU(var11.getMessage()).equals("Function is not supported")) {
               iU("[Shaders] Error: " + var11.getMessage());
               var11.printStackTrace();
               iM("OFF");
               return;
            }
         }
      }

      if (P.bjX != eBm || P.bjY != eBn) {
         aGm();
      }

      if (eEH) {
         aGn();
      }

      dfv = P.bkd.getWorldTime();
      eBV = (dfv - eBU) % 24000L;
      if (eBV < 0L) {
         eBV += 24000L;
      }

      eBU = dfv;
      eBZ = P.bkd.awe();
      ccw++;
      if (ccw >= 720720) {
         ccw = 0;
      }

      bjD = System.currentTimeMillis();
      if (brq == 0L) {
         brq = bjD;
      }

      eCa = bjD - brq;
      brq = bjD;
      eCb = (float)eCa / 1000.0F;
      eCc = eCc + eCb;
      eCc %= 3600.0F;
      eCe = var0.bkd.ca(var1);
      float var4 = (float)eCa * 0.01F;
      float var5 = (float)Math.exp(Math.log(0.5) * (double)var4 / (double)(eCf < eCe ? eCh : eCg));
      eCf = eCf * var5 + eCe * (1.0F - var5);
      Entity var6 = P.Co();
      if (var6 != null) {
         eBw = var6 instanceof EntityLivingBase && ((EntityLivingBase)var6).WS();
         eCo = (float)var6.gX * var1 + (float)var6.cvD * (1.0F - var1);
         eCl = var6.af(var1);
         var5 = (float)eCa * 0.01F;
         float var7 = (float)Math.exp(Math.log(0.5) * (double)var5 / (double)eCi);
         eCm = eCm * var7 + (float)(eCl & 65535) * (1.0F - var7);
         eCn = eCn * var7 + (float)(eCl >> 16) * (1.0F - var7);
         Block var8 = ActiveRenderInfo.a(P.bkd, var6, var1);
         Material var9 = var8.xO();
         if (var9 == Material.bhT) {
            eCk = 1;
         } else if (var9 == Material.bhU) {
            eCk = 2;
         } else {
            eCk = 0;
         }

         if (P.bki != null) {
            eCu = 0.0F;
            if (P.bki.a(net.minecraft.potion.a.dkb)) {
               eCu = net.minecraft.src.a.BL().bkr.b(P.bki, var1);
            }

            eCv = 0.0F;
            if (P.bki.a(net.minecraft.potion.a.dka)) {
               int var10 = P.bki.b(net.minecraft.potion.a.dka).getDuration();
               eCv = net.minecraft.src.a.F((float)var10 / 20.0F, 0.0F, 1.0F);
            }
         }

         Vec3 var14 = P.bkd.i(var6, var1);
         var14 = net.optifine.s.b(var14, dIr, var6, var1);
         eBR = (float)var14.dDW;
         eBS = (float)var14.dDX;
         eBT = (float)var14.dDY;
      }

      eBq = true;
      eBs = false;
      eBu = false;
      eBy = false;
      eBz = false;
      eBA = false;
      eBB = false;
      aGq();
      eEy = eEB;
      eEz = eEC;
      eEA = eED;
      eIj.position(0);
      eIb.position(0);
      eIj.put(eIb);
      eIj.position(0);
      eIb.position(0);
      eIk.position(0);
      eId.position(0);
      eIk.put(eId);
      eIk.position(0);
      eId.position(0);
      iS("beginRender");
      aj.a(bkr, 0, var1, var2);
      P.bkU.akh();
      EXTFramebufferObject.glBindFramebufferEXT(36160, eFf);

      for (int var13 = 0; var13 < eEZ; var13++) {
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var13, 3553, eIv.jI(var13), 0);
      }

      iS("end beginRender");
   }

   private static void aGq() {
      if (eFc >= 1) {
         GlStateManager.cN(33988);
         GlStateManager.ap(eIq.get(0));
         if (eFc >= 2) {
            GlStateManager.cN(33989);
            GlStateManager.ap(eIq.get(1));
         }
      }

      GlStateManager.cN(33984);

      for (int var0 = 0; var0 < eEZ; var0++) {
         GlStateManager.ap(eIv.jI(var0));
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10241, 9729);
         GlStateManager.ap(eIv.jJ(var0));
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glTexParameteri(3553, 10241, 9729);
      }

      GlStateManager.ap(0);

      for (int var1 = 0; var1 < 4 && 4 + var1 < eEZ; var1++) {
         GlStateManager.cN(33991 + var1);
         GlStateManager.ap(eIv.jI(4 + var1));
      }

      GlStateManager.cN(33990);
      GlStateManager.ap(eIo.get(0));
      if (eFa >= 2) {
         GlStateManager.cN(33995);
         GlStateManager.ap(eIo.get(1));
         if (eFa >= 3) {
            GlStateManager.cN(33996);
            GlStateManager.ap(eIo.get(2));
         }
      }

      for (int var2 = 0; var2 < eFb; var2++) {
         GlStateManager.cN(33997 + var2);
         GlStateManager.ap(eIp.get(var2));
      }

      if (eHO) {
         GlStateManager.cN(33984 + eHN.aFb());
         GlStateManager.ap(eHN.aFd());
      }

      a(eHn);
      GlStateManager.cN(33984);
   }

   public static void u(World var0) {
      if (dIr != var0) {
         World var1 = dIr;
         dIr = var0;
         aK(P.Co());
         int var2 = v(var1);
         int var3 = v(var0);
         if (var3 != var2) {
            boolean var4 = eHm.contains(var2);
            boolean var5 = eHm.contains(var3);
            if (var4 || var5) {
               aGj();
            }
         }

         net.optifine.shaders.uniform.q.aJE();
      }
   }

   private static int v(World var0) {
      return var0 == null ? Integer.MIN_VALUE : var0.dGB.getDimensionId();
   }

   public static void b(int var0, float var1, long var2) {
      if (!eBu) {
         EXTFramebufferObject.glBindFramebufferEXT(36160, eFf);
         GL11.glViewport(0, 0, eBo, eBp);
         eFY = null;
         ak.a(eGc.Ow());
         e(eFq);
         iS("end beginRenderPass");
      }
   }

   public static void K(int var0, int var1, int var2, int var3) {
      GlStateManager.a(true, true, true, true);
      if (eBu) {
         GL11.glViewport(0, 0, eEI, eEJ);
      } else {
         GL11.glViewport(0, 0, eBo, eBp);
         EXTFramebufferObject.glBindFramebufferEXT(36160, eFf);
         eBt = true;
         GlStateManager.Kt();
         GlStateManager.Kq();
         c(eIt);
         e(eFq);
         iS("beginRenderPass");
      }
   }

   public static void jX(int var0) {
      eHF = var0;
      if (eCx) {
         a(eDB, var0);
      }
   }

   public static void N(float var0, float var1, float var2) {
      eHH = var0;
      eHI = var1;
      eHJ = var2;
      a(eDD, eHH, eHI, eHJ);
   }

   public static void n(float var0, float var1, float var2, float var3) {
      GlStateManager.c(var0, var1, var2, var3);
      eBO = var0;
      eBP = var1;
      eBQ = var2;
   }

   public static void aGr() {
      if (eBu) {
         iS("shadow clear pre");
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, eIq.get(0), 0);
         GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
         GL20.glDrawBuffers(eFm.aFq());
         iR("shadow clear");
         GL11.glClear(16640);
         iS("shadow clear");
      } else {
         iS("clear pre");
         if (eFi[0]) {
            Vector4f var0 = eFj[0];
            if (var0 != null) {
               GL11.glClearColor(var0.getX(), var0.getY(), var0.getZ(), var0.getW());
            }

            if (eIv.jL(0)) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, eIv.jJ(0), 0);
               GL20.glDrawBuffers(36064);
               GL11.glClear(16384);
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, eIv.jI(0), 0);
            }

            GL20.glDrawBuffers(36064);
            GL11.glClear(16384);
         }

         if (eFi[1]) {
            GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
            Vector4f var2 = eFj[1];
            if (var2 != null) {
               GL11.glClearColor(var2.getX(), var2.getY(), var2.getZ(), var2.getW());
            }

            if (eIv.jL(1)) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36065, 3553, eIv.jJ(1), 0);
               GL20.glDrawBuffers(36065);
               GL11.glClear(16384);
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36065, 3553, eIv.jI(1), 0);
            }

            GL20.glDrawBuffers(36065);
            GL11.glClear(16384);
         }

         for (int var3 = 2; var3 < eEZ; var3++) {
            if (eFi[var3]) {
               GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
               Vector4f var1 = eFj[var3];
               if (var1 != null) {
                  GL11.glClearColor(var1.getX(), var1.getY(), var1.getZ(), var1.getW());
               }

               if (eIv.jL(var3)) {
                  EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var3, 3553, eIv.jJ(var3), 0);
                  GL20.glDrawBuffers(36064 + var3);
                  GL11.glClear(16384);
                  EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var3, 3553, eIv.jI(var3), 0);
               }

               GL20.glDrawBuffers(36064 + var3);
               GL11.glClear(16384);
            }
         }

         c(eIr);
         iR("clear");
         iS("clear");
      }
   }

   public static void ci(float var0) {
      Entity var1 = P.Co();
      double var2 = var1.cvC + (var1.gW - var1.cvC) * (double)var0;
      double var4 = var1.cvD + (var1.gX - var1.cvD) * (double)var0;
      double var6 = var1.cvE + (var1.gY - var1.cvE) * (double)var0;
      aJ(var1);
      eEB = var2 - (double)eEE;
      eEC = var4;
      eED = var6 - (double)eEF;
      GL11.glGetFloat(2983, eIb.position(0));
      x.a(eIc.position(0), eIb.position(0), eHU, eHT);
      eIb.position(0);
      eIc.position(0);
      GL11.glGetFloat(2982, eId.position(0));
      x.a(eIe.position(0), eId.position(0), eHW, eHV);
      eId.position(0);
      eIe.position(0);
      iS("setCamera");
   }

   private static void aJ(Entity var0) {
      double var1 = Math.abs(eEB - eEy);
      double var3 = Math.abs(eED - eEA);
      double var5 = Math.abs(eEB);
      double var7 = Math.abs(eED);
      if (var1 > 1000.0 || var3 > 1000.0 || var5 > 1000000.0 || var7 > 1000000.0) {
         aK(var0);
      }
   }

   private static void aK(Entity var0) {
      if (var0 == null) {
         eEE = 0;
         eEF = 0;
      } else {
         eEE = (int)var0.gW / 1000 * 1000;
         eEF = (int)var0.gY / 1000 * 1000;
      }
   }

   public static void cj(float var0) {
      Entity var1 = P.Co();
      double var2 = var1.cvC + (var1.gW - var1.cvC) * (double)var0;
      double var4 = var1.cvD + (var1.gX - var1.cvD) * (double)var0;
      double var6 = var1.cvE + (var1.gY - var1.cvE) * (double)var0;
      aJ(var1);
      eEB = var2 - (double)eEE;
      eEC = var4;
      eED = var6 - (double)eEF;
      GL11.glGetFloat(2983, eIb.position(0));
      x.a(eIc.position(0), eIb.position(0), eHU, eHT);
      eIb.position(0);
      eIc.position(0);
      GL11.glGetFloat(2982, eId.position(0));
      x.a(eIe.position(0), eId.position(0), eHW, eHV);
      eId.position(0);
      eIe.position(0);
      GL11.glViewport(0, 0, eEI, eEJ);
      GL11.glMatrixMode(5889);
      GL11.glLoadIdentity();
      if (eEO) {
         GL11.glOrtho((double)(-eEN), (double)eEN, (double)(-eEN), (double)eEN, 0.05F, 256.0);
      } else {
         GLU.gluPerspective(eEM, (float)eEI / (float)eEJ, 0.05F, 256.0F);
      }

      GL11.glMatrixMode(5888);
      GL11.glLoadIdentity();
      GL11.glTranslatef(0.0F, 0.0F, -100.0F);
      GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
      eBW = P.bkd.bT(var0);
      eBX = eBW < 0.75F ? eBW + 0.25F : eBW - 0.75F;
      float var8 = eBW * -360.0F;
      float var9 = eHE > 0.0F ? var8 % eHE - eHE * 0.5F : 0.0F;
      if ((double)eBX <= 0.5) {
         GL11.glRotatef(var8 - var9, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(eHD, 1.0F, 0.0F, 0.0F);
         eBY = eBX;
      } else {
         GL11.glRotatef(var8 + 180.0F - var9, 0.0F, 0.0F, 1.0F);
         GL11.glRotatef(eHD, 1.0F, 0.0F, 0.0F);
         eBY = eBX - 0.5F;
      }

      if (eEO) {
         float var10 = eHK;
         float var11 = var10 / 2.0F;
         GL11.glTranslatef((float)var2 % var10 - var11, (float)var4 % var10 - var11, (float)var6 % var10 - var11);
      }

      float var17 = eBX * (float) (Math.PI * 2);
      float var18 = (float)Math.cos((double)var17);
      float var12 = (float)Math.sin((double)var17);
      float var13 = eHD * (float) (Math.PI * 2);
      float var14 = var18;
      float var15 = var12 * (float)Math.cos((double)var13);
      float var16 = var12 * (float)Math.sin((double)var13);
      if ((double)eBX > 0.5) {
         var14 = -var18;
         var15 = -var15;
         var16 = -var16;
      }

      eBJ[0] = var14;
      eBJ[1] = var15;
      eBJ[2] = var16;
      eBJ[3] = 0.0F;
      GL11.glGetFloat(2983, eIf.position(0));
      x.a(eIg.position(0), eIf.position(0), eHY, eHX);
      eIf.position(0);
      eIg.position(0);
      GL11.glGetFloat(2982, eIh.position(0));
      x.a(eIi.position(0), eIh.position(0), eIa, eHZ);
      eIh.position(0);
      eIi.position(0);
      a(eEc, false, eIb);
      a(eEd, false, eIc);
      a(eEb, false, eIj);
      a(eDZ, false, eId);
      a(eEa, false, eIe);
      a(eEe, false, eIk);
      a(eEf, false, eIf);
      a(eEg, false, eIg);
      a(eEh, false, eIh);
      a(eEi, false, eIi);
      P.aLB.cln = 1;
      iS("setCamera");
   }

   public static void aGs() {
      GL11.glRotatef(eHD * 1.0F, 0.0F, 0.0F, 1.0F);
      iS("preCelestialRotate");
   }

   public static void aGt() {
      FloatBuffer var0 = eIl;
      var0.clear();
      GL11.glGetFloat(2982, var0);
      var0.get(eBN, 0, 16);
      x.c(eBF, eBN, eBL);
      x.c(eBG, eBN, eBM);
      System.arraycopy(eBY == eBX ? eBF : eBG, 0, eBH, 0, 3);
      a(eDT, eBF[0], eBF[1], eBF[2]);
      a(eDU, eBG[0], eBG[1], eBG[2]);
      a(eDV, eBH[0], eBH[1], eBH[2]);
      if (eHr != null) {
         eHr.jR();
      }

      iS("postCelestialRotate");
   }

   public static void aGu() {
      FloatBuffer var0 = eIl;
      var0.clear();
      GL11.glGetFloat(2982, var0);
      var0.get(eBN, 0, 16);
      x.c(eBI, eBN, eBK);
      a(eDW, eBI[0], eBI[1], eBI[2]);
      if (eHr != null) {
         eHr.jR();
      }
   }

   public static void aGv() {
      if (eBk) {
         for (int var0 = 0; var0 < eEZ; var0++) {
            if ((eFZ & 1 << var0) != 0) {
               GlStateManager.cN(33984 + eHQ[var0]);
               GL11.glTexParameteri(3553, 10241, 9987);
               GL30.glGenerateMipmap(3553);
            }
         }

         GlStateManager.cN(33984);
      }
   }

   public static void aGw() {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      aGx();
      int var0 = eFU.aFt();
      if (var0 > 1) {
         for (int var1 = 1; var1 < var0; var1++) {
            eEx.km(var1);
            aGx();
         }

         eEx.km(0);
      }
   }

   private static void aGx() {
      if (!aHF()) {
         GL11.glBegin(5);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex3f(0.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 0.0F);
         GL11.glVertex3f(1.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(0.0F, 1.0F);
         GL11.glVertex3f(0.0F, 1.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 1.0F);
         GL11.glVertex3f(1.0F, 1.0F, 0.0F);
         GL11.glEnd();
      } else {
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex3f(0.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 0.0F);
         GL11.glVertex3f(1.0F, 0.0F, 0.0F);
         GL11.glTexCoord2f(1.0F, 1.0F);
         GL11.glVertex3f(1.0F, 1.0F, 0.0F);
         GL11.glTexCoord2f(0.0F, 1.0F);
         GL11.glVertex3f(0.0F, 1.0F, 0.0F);
         GL11.glEnd();
      }
   }

   public static void aGy() {
      if (!eBu) {
         boolean var0 = f(eFJ);
         if (eFX) {
            iS("pre-render Deferred");
            a(eFK, false);
            var0 = true;
         }

         if (var0) {
            aGq();

            for (int var1 = 0; var1 < eEZ; var1++) {
               EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var1, 3553, eIv.jI(var1), 0);
            }

            if (eFM.aFq() != null) {
               c(eFM.aFq());
            } else {
               c(eIr);
            }

            GlStateManager.cN(33984);
            P.Cc().a(TextureMap.cdc);
         }
      }
   }

   public static void aGz() {
      if (!eBu) {
         f(eFO);
         iS("pre-render CompositeFinal");
         a(eFP, true);
      }
   }

   private static boolean f(s var0) {
      boolean var1 = false;
      Boolean[] var2 = var0.aFx();

      for (int var3 = 0; var3 < eEZ; var3++) {
         if (net.minecraft.src.a.e(var2[var3])) {
            eIv.jK(var3);
            var1 = true;
         }
      }

      return var1;
   }

   private static void a(s[] var0, boolean var1) {
      if (!eBu) {
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glOrtho(0.0, 1.0, 0.0, 1.0, 0.0, 1.0);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Kz();
         GlStateManager.Kk();
         GlStateManager.ul();
         GlStateManager.Kq();
         GlStateManager.cJ(519);
         GlStateManager.ao(false);
         GlStateManager.Km();
         if (eFc >= 1) {
            GlStateManager.cN(33988);
            GlStateManager.ap(eIq.get(0));
            if (eFc >= 2) {
               GlStateManager.cN(33989);
               GlStateManager.ap(eIq.get(1));
            }
         }

         for (int var2 = 0; var2 < eEZ; var2++) {
            GlStateManager.cN(33984 + eHQ[var2]);
            GlStateManager.ap(eIv.jI(var2));
         }

         GlStateManager.cN(33990);
         GlStateManager.ap(eIo.get(0));
         if (eFa >= 2) {
            GlStateManager.cN(33995);
            GlStateManager.ap(eIo.get(1));
            if (eFa >= 3) {
               GlStateManager.cN(33996);
               GlStateManager.ap(eIo.get(2));
            }
         }

         for (int var5 = 0; var5 < eFb; var5++) {
            GlStateManager.cN(33997 + var5);
            GlStateManager.ap(eIp.get(var5));
         }

         if (eHO) {
            GlStateManager.cN(33984 + eHN.aFb());
            GlStateManager.ap(eHN.aFd());
         }

         if (var1) {
            a(eHo);
         } else {
            a(eHp);
         }

         GlStateManager.cN(33984);

         for (int var6 = 0; var6 < eEZ; var6++) {
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var6, 3553, eIv.jJ(var6), 0);
         }

         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, eIo.get(0), 0);
         GL20.glDrawBuffers(eIr);
         iS("pre-composite");

         for (int var7 = 0; var7 < var0.length; var7++) {
            s var3 = var0[var7];
            if (var3.getId() != 0) {
               e(var3);
               iS(var3.getName());
               if (eFZ != 0) {
                  aGv();
               }

               aGA();
               aGw();
               aGB();

               for (int var4 = 0; var4 < eEZ; var4++) {
                  if (var3.aFy()[var4]) {
                     eIv.jK(var4);
                     GlStateManager.cN(33984 + eHQ[var4]);
                     GlStateManager.ap(eIv.jI(var4));
                     EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064 + var4, 3553, eIv.jJ(var4), 0);
                  }
               }

               GlStateManager.cN(33984);
            }
         }

         iS("composite");
         if (var1) {
            aGC();
            eBs = true;
         }

         GlStateManager.Kl();
         GlStateManager.Kz();
         GlStateManager.uf();
         GlStateManager.uk();
         GlStateManager.cJ(515);
         GlStateManager.ao(true);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         e(eFl);
      }
   }

   private static void aGA() {
      net.optifine.shaders.config.i var0 = eFU.aFw();
      if (var0 != null) {
         int var1 = (int)((float)eBo * var0.aIr());
         int var2 = (int)((float)eBp * var0.aIs());
         int var3 = (int)((float)eBo * var0.aIq());
         int var4 = (int)((float)eBp * var0.aIq());
         GL11.glViewport(var1, var2, var3, var4);
      }
   }

   private static void aGB() {
      net.optifine.shaders.config.i var0 = eFU.aFw();
      if (var0 != null) {
         GL11.glViewport(0, 0, eBo, eBp);
      }
   }

   private static void aGC() {
      eBt = false;
      P.Bi().aA(true);
      OpenGlHelper.a(OpenGlHelper.bPO, OpenGlHelper.bPQ, 3553, P.Bi().cpE, 0);
      GL11.glViewport(0, 0, P.bjX, P.bjY);
      if (EntityRenderer.bMp) {
         boolean var0 = EntityRenderer.bMq != 0;
         GlStateManager.a(var0, !var0, !var0, true);
      }

      GlStateManager.ao(true);
      GL11.glClearColor(eBO, eBP, eBQ, 1.0F);
      GL11.glClear(16640);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Kz();
      GlStateManager.Kk();
      GlStateManager.ul();
      GlStateManager.Kq();
      GlStateManager.cJ(519);
      GlStateManager.ao(false);
      iS("pre-final");
      e(eFR);
      iS("final");
      if (eFZ != 0) {
         aGv();
      }

      aGw();
      iS("renderCompositeFinal");
   }

   public static void aCc() {
      if (eBu) {
         iS("shadow endRender");
      } else {
         if (!eBs) {
            aGz();
         }

         eBq = false;
         GlStateManager.a(true, true, true, true);
         e(eFl);
         RenderHelper.LR();
         iS("endRender end");
      }
   }

   public static void aGD() {
      eBr = true;
      eCx = true;
      c(eIr);
      e(eFt);
      bP(-2, 0);
   }

   public static void C(Vec3 var0) {
      eBR = (float)var0.dDW;
      eBS = (float)var0.dDX;
      eBT = (float)var0.dDY;
      a(eDE, eBR, eBS, eBT);
   }

   public static void aGE() {
      WorldRenderer var0 = Tessellator.LU().LV();
      float var1 = (float)(P.aLB.bRR * 16);
      double var2 = (double)var1 * 0.9238;
      double var4 = (double)var1 * 0.3826;
      double var6 = -var4;
      double var8 = -var2;
      double var10 = 16.0;
      double var12 = -eEC;
      var0.a(7, DefaultVertexFormats.cfc);
      var0.H(var6, var12, var8).Mj();
      var0.H(var6, 16.0, var8).Mj();
      var0.H(var8, 16.0, var6).Mj();
      var0.H(var8, var12, var6).Mj();
      var0.H(var8, var12, var6).Mj();
      var0.H(var8, 16.0, var6).Mj();
      var0.H(var8, 16.0, var4).Mj();
      var0.H(var8, var12, var4).Mj();
      var0.H(var8, var12, var4).Mj();
      var0.H(var8, 16.0, var4).Mj();
      var0.H(var6, 16.0, var2).Mj();
      var0.H(var6, var12, var2).Mj();
      var0.H(var6, var12, var2).Mj();
      var0.H(var6, 16.0, var2).Mj();
      var0.H(var4, 16.0, var2).Mj();
      var0.H(var4, var12, var2).Mj();
      var0.H(var4, var12, var2).Mj();
      var0.H(var4, 16.0, var2).Mj();
      var0.H(var2, 16.0, var4).Mj();
      var0.H(var2, var12, var4).Mj();
      var0.H(var2, var12, var4).Mj();
      var0.H(var2, 16.0, var4).Mj();
      var0.H(var2, 16.0, var6).Mj();
      var0.H(var2, var12, var6).Mj();
      var0.H(var2, var12, var6).Mj();
      var0.H(var2, 16.0, var6).Mj();
      var0.H(var4, 16.0, var8).Mj();
      var0.H(var4, var12, var8).Mj();
      var0.H(var4, var12, var8).Mj();
      var0.H(var4, 16.0, var8).Mj();
      var0.H(var6, 16.0, var8).Mj();
      var0.H(var6, var12, var8).Mj();
      Tessellator.LU().qu();
   }

   public static void aGF() {
      aGu();
      GL11.glColor3f(eHH, eHI, eHJ);
      aGE();
      GL11.glColor3f(eBR, eBS, eBT);
   }

   public static void aGG() {
      eBr = false;
      c(eIr);
      e(eCw ? eFr : eFq);
      aFF();
   }

   public static void aGH() {
      iS("beginUpdateChunks1");
      iR("beginUpdateChunks1");
      if (!eBu) {
         e(eFv);
      }

      iS("beginUpdateChunks2");
      iR("beginUpdateChunks2");
   }

   public static void aGI() {
      iS("endUpdateChunks1");
      iR("endUpdateChunks1");
      if (!eBu) {
         e(eFv);
      }

      iS("endUpdateChunks2");
      iR("endUpdateChunks2");
   }

   public static boolean b(net.minecraft.client.settings.a var0) {
      if (!eGG) {
         return true;
      } else {
         iS("shouldRenderClouds");
         return eBu ? eGj : var0.cjU > 0;
      }
   }

   public static void aGJ() {
      eCx = true;
      bP(-3, 0);
      e(eFu);
   }

   public static void aGK() {
      Ks();
      aFF();
      e(eCw ? eFr : eFq);
   }

   public static void aGL() {
      if (eBq) {
         e(eFD);
      }
   }

   public static void aL(Entity var0) {
      if (eBq) {
         e(eFD);
         aM(var0);
      }
   }

   public static void aM(Entity var0) {
      if (eCO.aJB()) {
         int var1 = net.optifine.util.k.aN(var0);
         int var2 = i.jH(var1);
         if (var2 >= 0) {
            var1 = var2;
         }

         eCO.km(var1);
      }
   }

   public static void aGM() {
      if (eBq && eFG.getId() != eFl.getId()) {
         e(eFG);
         GlStateManager.uf();
         GlStateManager.e(516, 0.0F);
         GlStateManager.R(770, 771);
      }
   }

   public static void aGN() {
      if (eBq && eFG.getId() != eFl.getId()) {
         e(eFD);
         GlStateManager.Kk();
      }
   }

   public static void aGO() {
      if (eBq) {
         aM(null);
         e(eCw ? eFr : eFq);
      }
   }

   public static void aGP() {
      if (eBq) {
         eBv = true;
      }
   }

   public static void aGQ() {
      if (eBq) {
         eBv = false;
      }
   }

   public static void o(float var0, float var1, float var2, float var3) {
      if (eBq && !eBu) {
         eCN.p(var0, var1, var2, var3);
      }
   }

   public static void aGR() {
      if (eBq) {
         ak.b(eGc);
         if (!eBu) {
            c(eIu);
         }
      }
   }

   public static void aGS() {
      if (eBq && !eBu) {
         c(eFD.aFq());
      }
   }

   public static void aGT() {
      if (eBq) {
         iS("beginBlockEntities");
         e(eFA);
      }
   }

   public static void i(net.minecraft.tileentity.d var0) {
      if (eBq) {
         iS("nextBlockEntity");
         e(eFA);
         j(var0);
      }
   }

   public static void j(net.minecraft.tileentity.d var0) {
      if (eCP.aJB()) {
         int var1 = k(var0);
         eCP.km(var1);
      }
   }

   private static int k(net.minecraft.tileentity.d var0) {
      if (var0 == null) {
         return -1;
      } else {
         Block var1 = var0.ahX();
         if (var1 == null) {
            return 0;
         } else {
            int var2 = Block.i(var1);
            int var3 = var0.zS();
            int var4 = b.bL(var2, var3);
            if (var4 >= 0) {
               var2 = var4;
            }

            return var2;
         }
      }
   }

   public static void aGU() {
      if (eBq) {
         iS("endBlockEntities");
         j(null);
         e(eCw ? eFr : eFq);
         ak.a(eGc.Ow());
      }
   }

   public static void aGV() {
      e(eFr);
   }

   public static void aGW() {
      e(eFq);
   }

   public static void aGX() {
      e(eFr);
   }

   public static void aGY() {
      if (!eBu && eCs) {
         eIm.clear();
         GL11.glReadPixels(eBo / 2, eBp / 2, 1, 1, 6402, 5126, eIm);
         eCp = eIm.get(0);
         float var0 = (float)eCa * 0.01F;
         float var1 = (float)Math.exp(Math.log(0.5) * (double)var0 / (double)eCr);
         eCq = eCq * var1 + eCp * (1.0F - var1);
      }
   }

   public static void aGZ() {
      if (!eBu) {
         if (eFa >= 3) {
            GlStateManager.cN(33996);
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, eBo, eBp);
            GlStateManager.cN(33984);
         }

         GlStateManager.Kq();
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         GlStateManager.uf();
         e(eFI);
      }
   }

   public static void aHa() {
      GlStateManager.ul();
      e(eFr);
   }

   public static void aHb() {
      if (eFa >= 2) {
         GlStateManager.cN(33995);
         iS("pre copy depth");
         GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, eBo, eBp);
         iS("copy depth");
         GlStateManager.cN(33984);
      }

      ak.a(eGc.Ow());
   }

   public static void aHc() {
      if (eBq) {
         if (!eBu) {
            aGy();
            e(eFM);
            GlStateManager.uk();
            GlStateManager.ao(true);
         } else {
            GlStateManager.ao(true);
         }
      }
   }

   public static void aHd() {
      if (eBq) {
         if (eBu) {
         }

         e(eCw ? eFr : eFq);
      }
   }

   public static void aHe() {
      if ((double)eGk != 1.0) {
         GL11.glScaled(1.0, 1.0, (double)eGk);
      }
   }

   public static void cR(boolean var0) {
      GL11.glMatrixMode(5888);
      GL11.glPushMatrix();
      GL11.glMatrixMode(5889);
      GL11.glPushMatrix();
      GL11.glMatrixMode(5888);
      if (var0) {
         e(eFN);
      } else {
         e(eFH);
      }

      iS("beginHand");
      iR("beginHand");
   }

   public static void aHf() {
      iS("pre endHand");
      iR("pre endHand");
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      GlStateManager.R(770, 771);
      iS("endHand");
   }

   public static void aHg() {
      GlStateManager.Km();
      GlStateManager.ul();
   }

   public static void aHh() {
   }

   public static void jY(int var0) {
      GL11.glEnable(var0);
      if (var0 == 3553) {
         Kz();
      } else if (var0 == 2912) {
         Kr();
      }
   }

   public static void jZ(int var0) {
      GL11.glDisable(var0);
      if (var0 == 3553) {
         KA();
      } else if (var0 == 2912) {
         Ks();
      }
   }

   public static void ka(int var0) {
      GL11.glEnable(var0);
      Kz();
   }

   public static void kb(int var0) {
      GL11.glDisable(var0);
      KA();
   }

   public static void kc(int var0) {
      GL11.glEnable(var0);
      Kr();
   }

   public static void kd(int var0) {
      GL11.glDisable(var0);
      Ks();
   }

   public static void Kz() {
      if (eBr) {
         e(eFt);
      } else if (eFU == eFp) {
         e(eCw ? eFr : eFq);
      }
   }

   public static void KA() {
      if (eBr) {
         e(eFs);
      } else if (eFU == eFq || eFU == eFr) {
         e(eFp);
      }
   }

   public static void aHi() {
      eFW.b(eFU);
      e(eFp);
   }

   public static void aHj() {
      e(eFW.aFA());
   }

   public static void Kr() {
      eCx = true;
      a(eDB, eHF);
      a(eDC, eHG);
   }

   public static void Ks() {
      eCx = false;
      a(eDB, 0);
   }

   public static void at(float var0) {
      eHG = var0;
      if (eCx) {
         a(eDC, var0);
      }
   }

   public static void bO(int var0, int var1) {
      GL11.glFogi(var0, var1);
      if (var0 == 2917) {
         eHF = var1;
         if (eCx) {
            a(eDB, eHF);
         }
      }
   }

   public static void JW() {
      eCw = true;
      if (eFU == eFq) {
         e(eFr);
      }
   }

   public static void JV() {
      eCw = false;
      if (eFU == eFr) {
         e(eFq);
      }
   }

   public static int aHk() {
      return eIA[ezy * 2];
   }

   public static int aHl() {
      return eIA[ezy * 2 + 1];
   }

   public static int ke(int var0) {
      eIA[ezy * 2] = eIA[ezy * 2] & 65535 | var0 << 16;
      return var0;
   }

   public static int kf(int var0) {
      eIA[ezy * 2 + 1] = eIA[ezy * 2 + 1] & -65536 | var0 & 65535;
      return var0;
   }

   public static void bP(int var0, int var1) {
      ezy++;
      eIA[ezy * 2] = var0 & 65535 | var1 << 16;
      eIA[ezy * 2 + 1] = 0;
   }

   public static void kg(int var0) {
      ezy++;
      eIA[ezy * 2] = var0 & 65535;
      eIA[ezy * 2 + 1] = 0;
   }

   public static void M(Block var0) {
      ezy++;
      int var1 = var0.xT();
      eIA[ezy * 2] = Block.aVt.z(var0) & 65535 | var1 << 16;
      eIA[ezy * 2 + 1] = 0;
   }

   public static void aFF() {
      eIA[ezy * 2] = 0;
      eIA[ezy * 2 + 1] = 0;
      ezy--;
   }

   public static void aHm() {
      P.bkU.akh();
   }

   public static String aHn() {
      return eGF == null ? null : (eGF instanceof ad ? null : eGF.getName());
   }

   public static InputStream iY(String var0) {
      return eGF == null ? null : eGF.iB(var0);
   }

   public static void aHo() {
      eGy += 2;
      eGy = eGy / 2 * 2;
      if (eGy > 4) {
         eGy = 0;
      }

      eGy = net.minecraft.src.a.A(eGy, 0, 4);
   }

   public static void aHp() {
      try {
         Class var0 = Class.forName("shadersmod.transform.SMCClassTransformer");
      } catch (Throwable var1) {
         return;
      }

      throw new RuntimeException("Shaders Mod detected. Please remove it, OptiFine has built-in support for shaders.");
   }

   public static void aCm() {
      aHq();
      if (eGG) {
         b.aCm();
         n.aCm();
         i.aCm();
      }
   }

   private static void aHq() {
      eHl = new HashMap<>();
      if (eGG) {
         ArrayList var0 = new ArrayList();
         String var1 = "/shaders/lang/";
         String var2 = "en_US";
         String var3 = ".lang";
         var0.add("/shaders/lang/en_US.lang");
         if (!net.minecraft.src.a.apt().cly.equals("en_US")) {
            var0.add("/shaders/lang/" + net.minecraft.src.a.apt().cly + ".lang");
         }

         try {
            for (String var5 : var0) {
               InputStream var6 = eGF.iB(var5);
               if (var6 != null) {
                  net.optifine.util.af var7 = new net.optifine.util.af();
                  aw.a(var6, var7);
                  var6.close();

                  for (Object var9 : var7.keySet()) {
                     String var10 = (String)var9;
                     String var11 = var7.getProperty(var10);
                     eHl.put(var10, var11);
                  }
               }
            }
         } catch (IOException var12) {
            var12.printStackTrace();
         }
      }
   }

   public static String ak(String var0, String var1) {
      String var2 = eHl.get(var0);
      return var2 == null ? var1 : var2;
   }

   public static boolean iZ(String var0) {
      if (var0 == null) {
         return false;
      } else if (var0.length() <= 0) {
         return false;
      } else {
         int var1 = var0.lastIndexOf("/");
         if (var1 >= 0) {
            var0 = var0.substring(var1 + 1);
         }

         s var2 = iH(var0);
         return var2 != null;
      }
   }

   public static s iH(String var0) {
      return eFk.iH(var0);
   }

   public static void bd(ItemStack var0) {
      eBD = bf(var0);
   }

   public static void be(ItemStack var0) {
      eBE = bf(var0);
   }

   public static boolean aHr() {
      return eBD;
   }

   public static boolean aHs() {
      return eBE;
   }

   public static boolean aHt() {
      return eBy && eBz;
   }

   private static boolean bf(ItemStack var0) {
      if (var0 == null) {
         return false;
      } else {
         Item var1 = var0.bP();
         if (var1 == null) {
            return false;
         } else if (!(var1 instanceof net.minecraft.item.af var2)) {
            return false;
         } else {
            Block var3 = var2.dg();
            if (var3 == null) {
               return false;
            } else {
               av var4 = var3.ya();
               return var4 == av.dBo;
            }
         }
      }
   }

   public static boolean aHu() {
      return eBA;
   }

   public static boolean aHv() {
      return !eBA && !eBB;
   }

   public static void k(boolean var0, boolean var1) {
      eBA = var0;
      eBB = var1;
   }

   public static void l(boolean var0, boolean var1) {
      eBy = var0;
      eBz = var1;
   }

   public static boolean aHw() {
      return eBy;
   }

   public static boolean aHx() {
      return eBz;
   }

   public static float aHy() {
      return eEP < 0.0F ? -1.0F : eEN * eEP;
   }

   public static void cS(boolean var0) {
      eBx = var0;
   }

   public static boolean aHz() {
      return eBx;
   }

   public static void aHA() {
      if (eBq) {
         e(eFB);
      }
   }

   public static void aHB() {
      if (eBq) {
         e(eFA);
      }
   }

   public static World aHC() {
      return dIr;
   }

   public static net.minecraft.util.b aHD() {
      return new net.minecraft.util.b(eEB, eEC, eED);
   }

   public static boolean aHE() {
      return eHr != null;
   }

   public static boolean aHF() {
      return !eCJ || eBg.GL_NV_geometry_shader4;
   }
}
