package net.minecraft.client.settings;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.gui.ar;
import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.f;
import net.minecraft.network.play.client.y;
import net.minecraft.util.bt;
import net.optifine.ac;
import net.optifine.al;
import net.optifine.ao;
import net.optifine.aw;
import net.optifine.bb;
import net.optifine.bd;
import net.optifine.h;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import net.optifine.util.s;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

public class a {
   private static final Logger cjD = LogManager.getLogger();
   private static final Gson cjE = new Gson();
   private static final ParameterizedType cjF = new b();
   private static final String[] cjG = new String[]{"options.guiScale.auto", "options.guiScale.small", "options.guiScale.normal", "options.guiScale.large"};
   private static final String[] cjH = new String[]{"options.particles.all", "options.particles.decreased", "options.particles.minimal"};
   private static final String[] cjI = new String[]{"options.ao.off", "options.ao.min", "options.ao.max"};
   private static final String[] cjJ = new String[]{"options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high"};
   private static final String[] cjK = new String[]{
      "options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never"
   };
   private static final String[] cjL = new String[]{
      "options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods"
   };
   private static final String[] cjM = new String[]{"options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"};
   private static final String[] cjN = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public float cjO = 0.5F;
   public boolean cjP;
   public int bRR = -1;
   public boolean cjQ = true;
   public boolean cjR;
   public boolean cjS = true;
   public int cjT = 120;
   public int cjU = 2;
   public boolean bab = true;
   public int cjV = 2;
   public List<String> cgi = Lists.newArrayList();
   public List<String> cjW = Lists.newArrayList();
   public net.minecraft.entity.player.c cjX = net.minecraft.entity.player.c.cLX;
   public boolean cjY = true;
   public boolean cjZ = true;
   public boolean cka = true;
   public float ckb = 1.0F;
   public boolean ckc = true;
   public boolean ckd;
   public boolean cke = true;
   public boolean ckf = true;
   public boolean ckg = true;
   public boolean ckh = false;
   public boolean cki;
   public boolean ckj;
   public boolean ckk = true;
   private final Set<f> ckl = Sets.newHashSet(f.values());
   public boolean ckm;
   public int ckn;
   public int cko;
   public boolean ckp = true;
   public float ckq = 1.0F;
   public float ckr = 1.0F;
   public float cks = 0.44366196F;
   public float ckt = 1.0F;
   public boolean cku = true;
   public int ccH = 4;
   private final Map<SoundCategory, Float> ckv = Maps.newEnumMap(SoundCategory.class);
   public float ckw = 0.5F;
   public float ckx = 1.0F;
   public float cky = 1.0F;
   public float ckz = 0.5412844F;
   public float ckA = 0.31690142F;
   public int ckB = 1;
   public boolean ckC = true;
   public String ckD = "";
   public int ckE = 0;
   public int ckF = 0;
   public int ckG = 0;
   public boolean ckH = true;
   public boolean ckI = true;
   public boolean ckJ = true;
   public d ckK = new d("key.forward", 17, "key.categories.movement");
   public d ckL = new d("key.left", 30, "key.categories.movement");
   public d ckM = new d("key.back", 31, "key.categories.movement");
   public d ckN = new d("key.right", 32, "key.categories.movement");
   public d ckO = new d("key.jump", 57, "key.categories.movement");
   public d ckP = new d("key.sneak", 42, "key.categories.movement");
   public d ckQ = new d("key.sprint", 29, "key.categories.movement");
   public d ckR = new d("key.inventory", 18, "key.categories.inventory");
   public d ckS = new d("key.use", -99, "key.categories.gameplay");
   public d ckT = new d("key.drop", 16, "key.categories.gameplay");
   public d ckU = new d("key.attack", -100, "key.categories.gameplay");
   public d ckV = new d("key.pickItem", -98, "key.categories.gameplay");
   public d ckW = new d("key.chat", 20, "key.categories.multiplayer");
   public d ckX = new d("key.playerlist", 15, "key.categories.multiplayer");
   public d ckY = new d("key.command", 53, "key.categories.multiplayer");
   public d ckZ = new d("key.screenshot", 60, "key.categories.misc");
   public d cla = new d("key.togglePerspective", 63, "key.categories.misc");
   public d clb = new d("key.smoothCamera", 0, "key.categories.misc");
   public d clc = new d("key.fullscreen", 87, "key.categories.misc");
   public d cld = new d("key.spectatorOutlines", 0, "key.categories.misc");
   public d cle = new d("key.streamStartStop", 64, "key.categories.stream");
   public d clf = new d("key.streamPauseUnpause", 65, "key.categories.stream");
   public d clg = new d("key.streamCommercial", 0, "key.categories.stream");
   public d clh = new d("key.streamToggleMic", 0, "key.categories.stream");
   public d[] cli = new d[]{
      new d("key.hotbar.1", 2, "key.categories.inventory"),
      new d("key.hotbar.2", 3, "key.categories.inventory"),
      new d("key.hotbar.3", 4, "key.categories.inventory"),
      new d("key.hotbar.4", 5, "key.categories.inventory"),
      new d("key.hotbar.5", 6, "key.categories.inventory"),
      new d("key.hotbar.6", 7, "key.categories.inventory"),
      new d("key.hotbar.7", 8, "key.categories.inventory"),
      new d("key.hotbar.8", 9, "key.categories.inventory"),
      new d("key.hotbar.9", 10, "key.categories.inventory")
   };
   public d[] clj;
   protected net.minecraft.client.d P;
   private File clk;
   public net.minecraft.world.f cll;
   public boolean clm;
   public int cln;
   public boolean bNq;
   public boolean clo;
   public boolean clp;
   public String clq;
   public boolean clr;
   public boolean cls;
   public float clt;
   public float clu;
   public float clv;
   public int clw;
   public int clx;
   public String cly;
   public boolean clz;
   public int clA = 1;
   public float clB = 0.8F;
   public int clC = 0;
   public boolean clD = false;
   public boolean clE = false;
   public boolean clF = net.minecraft.src.a.apx();
   public boolean clG = net.minecraft.src.a.apx();
   public boolean clH = false;
   public boolean clI = false;
   public float clJ = 1.0F;
   public int clK = 0;
   public int clL = 1;
   public int clM = 0;
   public float clN = 0.0F;
   public int clO = 0;
   public int clP = 0;
   public int clQ = 0;
   public int clR = 3;
   public int clS = 4000;
   public boolean clT = false;
   public boolean clU = false;
   public boolean clV = false;
   public boolean clW = true;
   public boolean clX = true;
   public boolean clY = true;
   public boolean clZ = true;
   public int cma = 0;
   public int cmb = 1;
   public boolean cmc = false;
   public int cmd = 0;
   public boolean cme = false;
   public boolean cmf = false;
   public String cmg = "Default";
   public boolean cmh = true;
   public boolean cmi = true;
   public boolean cmj = true;
   public boolean cmk = true;
   public boolean cml = true;
   public boolean cmm = true;
   public boolean cmn = true;
   public int cmo = 2;
   public boolean cmp = true;
   public boolean cmq = false;
   public boolean cmr = true;
   public boolean cms = false;
   public boolean cmt = false;
   public int cmu = 0;
   public boolean cmv = true;
   public boolean cmw = true;
   public int cmx = 3;
   public boolean cmy = true;
   public boolean cmz = true;
   public boolean cmA = false;
   public int cmB = 1;
   public int cmC = 0;
   public int cmD = 0;
   public boolean cmE = true;
   public boolean cmF = true;
   public boolean cmG = true;
   public boolean cmH = true;
   public boolean cmI = true;
   public boolean cmJ = true;
   public boolean cmK = true;
   public boolean cmL = true;
   public boolean cmM = true;
   public boolean cmN = true;
   public boolean cmO = true;
   public boolean cmP = true;
   public boolean cmQ = true;
   public boolean cmR = true;
   public boolean cmS = true;
   public static final int cmT = 0;
   public static final int cmU = 1;
   public static final int cmV = 2;
   public static final int cmW = 3;
   public static final int cmX = 4;
   public static final int cmY = 0;
   public static final int cmZ = 1;
   public static final int cna = 2;
   public static final String cnb = "Default";
   private static final int[] cnc = new int[]{0, 1, 4, 2};
   private static final int[] cnd = new int[]{3, 1, 2};
   private static final String[] cne = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public d cnf;
   private File cng;

   public a(net.minecraft.client.d var1, File var2) {
      this.clj = (d[])ArrayUtils.addAll(
         new d[]{
            this.ckU,
            this.ckS,
            this.ckK,
            this.ckL,
            this.ckM,
            this.ckN,
            this.ckO,
            this.ckP,
            this.ckQ,
            this.ckT,
            this.ckR,
            this.ckW,
            this.ckX,
            this.ckV,
            this.ckY,
            this.ckZ,
            this.cla,
            this.clb,
            this.cle,
            this.clf,
            this.clg,
            this.clh,
            this.clc,
            this.cld
         },
         this.cli
      );
      this.cll = net.minecraft.world.f.dFj;
      this.clq = "";
      this.clt = 70.0F;
      this.cly = "en_US";
      this.clz = false;
      this.P = var1;
      this.clk = new File(var2, "options.txt");
      if (var1.Ch() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         c.cnm.aH(32.0F);
         long var3 = 1000000L;
         if (Runtime.getRuntime().maxMemory() >= 1500000000L) {
            c.cnm.aH(48.0F);
         }

         if (Runtime.getRuntime().maxMemory() >= 2500000000L) {
            c.cnm.aH(64.0F);
         }
      } else {
         c.cnm.aH(16.0F);
      }

      this.bRR = var1.Ch() ? 12 : 8;
      this.cng = new File(var2, "optionsof.txt");
      this.cjT = (int)c.cnp.RL();
      this.cnf = new d("of.key.zoom", 46, "key.categories.misc");
      this.clj = (d[])ArrayUtils.add(this.clj, this.cnf);
      s.a(this.clj, new d[]{this.cnf});
      this.bRR = 8;
      this.Rv();
      net.minecraft.src.a.a(this);
   }

   public a() {
      this.clj = (d[])ArrayUtils.addAll(
         new d[]{
            this.ckU,
            this.ckS,
            this.ckK,
            this.ckL,
            this.ckM,
            this.ckN,
            this.ckO,
            this.ckP,
            this.ckQ,
            this.ckT,
            this.ckR,
            this.ckW,
            this.ckX,
            this.ckV,
            this.ckY,
            this.ckZ,
            this.cla,
            this.clb,
            this.cle,
            this.clf,
            this.clg,
            this.clh,
            this.clc,
            this.cld
         },
         this.cli
      );
      this.cll = net.minecraft.world.f.dFj;
      this.clq = "";
      this.clt = 70.0F;
      this.cly = "en_US";
      this.clz = false;
   }

   public static String dY(int var0) {
      return var0 < 0
         ? I18n.b("key.mouseButton", var0 + 101)
         : (var0 < 256 ? Keyboard.getKeyName(var0) : String.format("%c", (char)(var0 - 256)).toUpperCase());
   }

   public static boolean a(d var0) {
      return var0.cO() != 0 && (var0.cO() < 0 ? Mouse.isButtonDown(var0.cO() + 100) : Keyboard.isKeyDown(var0.cO()));
   }

   public void a(d var1, int var2) {
      var1.eb(var2);
      this.Rw();
   }

   public void a(c var1, float var2) {
      this.b(var1, var2);
      switch (var1) {
         case cni:
            this.cjO = var2;
            break;
         case cnj:
            this.clt = var2;
            break;
         case cnk:
            this.clu = var2;
         case cnl:
         case cnn:
         case cno:
         case cnq:
         case cnr:
         case cns:
         case cnt:
         case cnu:
         case cnv:
         case cnw:
         case cnx:
         case cny:
         case cnA:
         case cnB:
         case cnC:
         case cnD:
         case cnE:
         case cnF:
         case cnL:
         default:
            break;
         case cnm:
            this.bRR = (int)var2;
            this.P.bke.LD();
            break;
         case cnp:
            this.cjT = (int)var2;
            this.cke = false;
            if (this.cjT <= 0) {
               this.cjT = (int)c.cnp.RL();
               this.cke = true;
            }

            this.RF();
            break;
         case cnz:
            this.ckb = var2;
            this.P.bky.Fk().FE();
            break;
         case cnG:
            this.ckq = var2;
            this.P.bky.Fk().FE();
            break;
         case cnH:
            this.ckr = var2;
            this.P.bky.Fk().FE();
            break;
         case cnI:
            this.ckt = var2;
            this.P.bky.Fk().FE();
            break;
         case cnJ:
            this.cks = var2;
            this.P.bky.Fk().FE();
            break;
         case cnK:
            int var3 = this.ccH;
            this.ccH = (int)var2;
            if ((float)var3 != var2) {
               this.P.Cg().dK(this.ccH);
               this.P.Cc().a(TextureMap.cdc);
               this.P.Cg().e(false, this.ccH > 0);
               this.P.BM();
            }
            break;
         case cnM:
            this.ckg = !this.ckg;
            this.P.bke.Lu();
      }
   }

   public void a(c var1, int var2) {
      this.e(var1);
      switch (var1) {
         case cnh:
            this.cjP = !this.cjP;
         case cni:
         case cnj:
         case cnk:
         case cnl:
         case cnm:
         case cnp:
         case cnz:
         case cnG:
         case cnH:
         case cnI:
         case cnJ:
         case cnK:
         default:
            break;
         case cnn:
            this.cjQ = !this.cjQ;
            break;
         case cno:
            if (!this.cjR && net.minecraft.src.a.aps()) {
               net.minecraft.src.a.X(aw.cf("of.message.an.shaders1"), aw.cf("of.message.an.shaders2"));
               return;
            }

            this.cjR = !this.cjR;
            this.P.Bl();
            break;
         case cnq:
            this.cjS = !this.cjS;
            break;
         case cnr:
            this.cjU = (this.cjU + var2) % 3;
            break;
         case cns:
            this.bab = !this.bab;
            this.RD();
            this.P.bke.Lu();
            break;
         case cnt:
            this.cjV = (this.cjV + var2) % 3;
            this.P.bke.Lu();
            break;
         case cnu:
            this.clw += var2;
            if (bp.isShiftKeyDown()) {
               this.clw = 0;
            }

            DisplayMode var3 = net.minecraft.src.a.apb();
            int var4 = var3.getWidth() / 320;
            int var5 = var3.getHeight() / 240;
            int var6 = Math.min(var4, var5);
            if (this.clw < 0) {
               this.clw = var6 - 1;
            }

            if (this.P.Bk() && this.clw % 2 != 0) {
               this.clw += var2;
            }

            if (this.clw < 0 || this.clw >= var6) {
               this.clw = 0;
            }
            break;
         case cnv:
            this.clx = (this.clx + var2) % 3;
            break;
         case cnw:
            this.cjX = net.minecraft.entity.player.c.fH((this.cjX.acQ() + var2) % 3);
            break;
         case cnx:
            this.cjY = !this.cjY;
            break;
         case cny:
            this.cjZ = !this.cjZ;
            break;
         case cnA:
            this.cka = !this.cka;
            break;
         case cnB:
            this.ckc = !this.ckc;
            break;
         case cnC:
            this.ckd = !this.ckd;
            if (this.P.BW() != this.ckd) {
               this.P.BB();
            }
            break;
         case cnD:
            this.cke = !this.cke;
            Display.setVSyncEnabled(this.cke);
            break;
         case cnE:
            this.ckf = !this.ckf;
            this.P.bke.Lu();
            break;
         case cnF:
            this.ckm = !this.ckm;
            break;
         case cnL:
            this.clz = !this.clz;
            this.P.fontRendererObj.D(this.P.Cf().Qb() || this.clz);
            break;
         case cnM:
            this.ckg = !this.ckg;
            this.P.bke.Lu();
            break;
         case cnN:
            this.ckh = !this.ckh;
            break;
         case cnO:
            this.ckI = !this.ckI;
            break;
         case cnP:
            this.ckJ = !this.ckJ;
      }

      this.Rw();
   }

   public float a(c var1) {
      float var2 = this.d(var1);
      return var2 != Float.MAX_VALUE
         ? var2
         : (
            var1 == c.cnj
               ? this.clt
               : (
                  var1 == c.cnk
                     ? this.clu
                     : (
                        var1 == c.cnl
                           ? this.clv
                           : (
                              var1 == c.cni
                                 ? this.cjO
                                 : (
                                    var1 == c.cnz
                                       ? this.ckb
                                       : (
                                          var1 == c.cnI
                                             ? this.ckt
                                             : (
                                                var1 == c.cnJ
                                                   ? this.cks
                                                   : (
                                                      var1 == c.cnG
                                                         ? this.ckq
                                                         : (
                                                            var1 == c.cnH
                                                               ? this.ckr
                                                               : (
                                                                  var1 == c.cnp
                                                                     ? (float)this.cjT
                                                                     : (var1 == c.cnK ? (float)this.ccH : (var1 == c.cnm ? (float)this.bRR : 0.0F))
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

   public boolean b(c var1) {
      switch (var1) {
         case cnh:
            return this.cjP;
         case cni:
         case cnj:
         case cnk:
         case cnl:
         case cnm:
         case cnp:
         case cnr:
         case cns:
         case cnt:
         case cnu:
         case cnv:
         case cnw:
         case cnz:
         case cnG:
         case cnH:
         case cnI:
         case cnJ:
         case cnK:
         default:
            return false;
         case cnn:
            return this.cjQ;
         case cno:
            return this.cjR;
         case cnq:
            return this.cjS;
         case cnx:
            return this.cjY;
         case cny:
            return this.cjZ;
         case cnA:
            return this.cka;
         case cnB:
            return this.ckc;
         case cnC:
            return this.ckd;
         case cnD:
            return this.cke;
         case cnE:
            return this.ckf;
         case cnF:
            return this.ckm;
         case cnL:
            return this.clz;
         case cnM:
            return this.ckg;
         case cnN:
            return this.ckh;
         case cnO:
            return this.ckI;
         case cnP:
            return this.ckJ;
      }
   }

   private static String b(String[] var0, int var1) {
      if (var1 < 0 || var1 >= var0.length) {
         var1 = 0;
      }

      return I18n.b(var0[var1]);
   }

   public String c(c var1) {
      String var2 = this.f(var1);
      if (var2 != null) {
         return var2;
      } else {
         String var3 = I18n.b(var1.RK()) + ": ";
         if (!var1.RH()) {
            if (var1.RI()) {
               boolean var6 = this.b(var1);
               return var6 ? var3 + I18n.b("options.on") : var3 + I18n.b("options.off");
            } else {
               switch (var1) {
                  case cnr:
                     return var3 + b(cjN, this.cjU);
                  case cns:
                     if (this.bab) {
                        return var3 + I18n.b("options.graphics.fancy");
                     }

                     return var3 + I18n.b("options.graphics.fast");
                  case cnt:
                     return var3 + b(cjI, this.cjV);
                  case cnu:
                     return this.clw >= cjG.length ? var3 + this.clw + "x" : var3 + b(cjG, this.clw);
                  case cnv:
                     return var3 + b(cjH, this.clx);
                  case cnw:
                     return var3 + I18n.b(this.cjX.acR());
                  default:
                     return var3;
               }
            }
         } else {
            float var4 = this.a(var1);
            float var5 = var1.aI(var4);
            return var1 == c.cnK && (double)var4 >= 4.0
               ? var3 + aw.cf("of.general.max")
               : (
                  var1 == c.cni
                     ? (
                        var5 == 0.0F
                           ? var3 + I18n.b("options.sensitivity.min")
                           : (var5 == 1.0F ? var3 + I18n.b("options.sensitivity.max") : var3 + (int)(var5 * 200.0F) + "%")
                     )
                     : (
                        var1 == c.cnj
                           ? (var4 == 70.0F ? var3 + I18n.b("options.fov.min") : (var4 == 110.0F ? var3 + I18n.b("options.fov.max") : var3 + (int)var4))
                           : (
                              var1 == c.cnp
                                 ? (var4 == var1.cpp ? var3 + I18n.b("options.framerateLimit.max") : var3 + (int)var4 + " fps")
                                 : (
                                    var1 == c.cnr
                                       ? (var4 == var1.cpo ? var3 + I18n.b("options.cloudHeight.min") : var3 + ((int)var4 + 128))
                                       : (
                                          var1 == c.cnk
                                             ? (
                                                var5 == 0.0F
                                                   ? var3 + I18n.b("options.gamma.min")
                                                   : (var5 == 1.0F ? var3 + I18n.b("options.gamma.max") : var3 + "+" + (int)(var5 * 100.0F) + "%")
                                             )
                                             : (
                                                var1 == c.cnl
                                                   ? var3 + (int)(var5 * 400.0F) + "%"
                                                   : (
                                                      var1 == c.cnz
                                                         ? var3 + (int)(var5 * 90.0F + 10.0F) + "%"
                                                         : (
                                                            var1 == c.cnJ
                                                               ? var3 + ar.U(var5) + "px"
                                                               : (
                                                                  var1 == c.cnI
                                                                     ? var3 + ar.U(var5) + "px"
                                                                     : (
                                                                        var1 == c.cnH
                                                                           ? var3 + ar.T(var5) + "px"
                                                                           : (
                                                                              var1 == c.cnm
                                                                                 ? var3 + (int)var4 + " chunks"
                                                                                 : (
                                                                                    var1 == c.cnK
                                                                                       ? (var4 == 0.0F ? var3 + I18n.b("options.off") : var3 + (int)var4)
                                                                                       : (
                                                                                          var5 == 0.0F
                                                                                             ? var3 + I18n.b("options.off")
                                                                                             : var3 + (int)(var5 * 100.0F) + "%"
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
      }
   }

   public void Rv() {
      FileInputStream var1 = null;

      label1014: {
         try {
            if (this.clk.exists()) {
               BufferedReader var2 = new BufferedReader(new InputStreamReader(var1 = new FileInputStream(this.clk)));
               this.ckv.clear();

               String var3;
               while ((var3 = var2.readLine()) != null) {
                  try {
                     String[] var4;
                     label1000: {
                        label999: {
                           label998: {
                              label997: {
                                 label996: {
                                    label995: {
                                       label994: {
                                          label993: {
                                             label992: {
                                                label991: {
                                                   label990: {
                                                      label989: {
                                                         label988: {
                                                            label987: {
                                                               label986: {
                                                                  label985: {
                                                                     label984: {
                                                                        label983: {
                                                                           label982: {
                                                                              label981: {
                                                                                 label980: {
                                                                                    label979: {
                                                                                       label978: {
                                                                                          label977: {
                                                                                             label976: {
                                                                                                label975: {
                                                                                                   label974: {
                                                                                                      label973: {
                                                                                                         label972: {
                                                                                                            label971: {
                                                                                                               label970: {
                                                                                                                  label969: {
                                                                                                                     label968: {
                                                                                                                        label967: {
                                                                                                                           label966: {
                                                                                                                              label965: {
                                                                                                                                 label964: {
                                                                                                                                    label963: {
                                                                                                                                       label962: {
                                                                                                                                          label961: {
                                                                                                                                             label960: {
                                                                                                                                                label959: {
                                                                                                                                                   label958: {
                                                                                                                                                      label957: {
                                                                                                                                                         label956: {
                                                                                                                                                            label955: {
                                                                                                                                                               label954: {
                                                                                                                                                                  label953: {
                                                                                                                                                                     label1029: {
                                                                                                                                                                        label950: {
                                                                                                                                                                           label1020: {
                                                                                                                                                                              label948: {
                                                                                                                                                                                 label947: {
                                                                                                                                                                                    label946: {
                                                                                                                                                                                       label945: {
                                                                                                                                                                                          label1021: {
                                                                                                                                                                                             label1022: {
                                                                                                                                                                                                label1023: {
                                                                                                                                                                                                   var4 = var3.split(
                                                                                                                                                                                                      ":"
                                                                                                                                                                                                   );
                                                                                                                                                                                                   String var5 = var4[0];
                                                                                                                                                                                                   byte var6 = -1;
                                                                                                                                                                                                   label941:
                                                                                                                                                                                                   switch (var5.hashCode()) {
                                                                                                                                                                                                      case -2143205160:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "heldItemTooltips"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 35;
                                                                                                                                                                                                         break label972;
                                                                                                                                                                                                      case -2122556696:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatColors"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 21;
                                                                                                                                                                                                         break label985;
                                                                                                                                                                                                      case -2090642316:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "fancyGraphics"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 13;
                                                                                                                                                                                                         break label987;
                                                                                                                                                                                                      case -1971813238:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatVisibility"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 20;
                                                                                                                                                                                                         break label986;
                                                                                                                                                                                                      case -1800314195:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "particles"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 7;
                                                                                                                                                                                                         break label992;
                                                                                                                                                                                                      case -1706953621:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "touchscreen"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 32;
                                                                                                                                                                                                         break label975;
                                                                                                                                                                                                      case -1566622805:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "renderDistance"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 5;
                                                                                                                                                                                                         break label994;
                                                                                                                                                                                                      case -1520086769:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "hideServerAddress"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 29;
                                                                                                                                                                                                         break label978;
                                                                                                                                                                                                      case -1519015775:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamMicVolume"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 43;
                                                                                                                                                                                                         break label964;
                                                                                                                                                                                                      case -1453826967:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "anaglyph3d"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 9;
                                                                                                                                                                                                         break label990;
                                                                                                                                                                                                      case -1437150130:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "enableVsync"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 27;
                                                                                                                                                                                                         break label948;
                                                                                                                                                                                                      case -1429865185:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "pauseOnLostFocus"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 31;
                                                                                                                                                                                                         break label976;
                                                                                                                                                                                                      case -1329654577:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "guiScale"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 6;
                                                                                                                                                                                                         break label993;
                                                                                                                                                                                                      case -1311423191:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamChatEnabled"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 50;
                                                                                                                                                                                                         break label958;
                                                                                                                                                                                                      case -1287369853:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "reducedDebugInfo"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 55;
                                                                                                                                                                                                         break label953;
                                                                                                                                                                                                      case -1265372959:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "forceUnicodeFont"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 53;
                                                                                                                                                                                                         break label955;
                                                                                                                                                                                                      case -1195039430:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamKbps"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 45;
                                                                                                                                                                                                         break label962;
                                                                                                                                                                                                      case -1081162523:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "maxFps"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 10;
                                                                                                                                                                                                         break label1022;
                                                                                                                                                                                                      case -1028943853:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "overrideHeight"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 33;
                                                                                                                                                                                                         break label974;
                                                                                                                                                                                                      case -914814519:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamSystemVolume"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 44;
                                                                                                                                                                                                         break label963;
                                                                                                                                                                                                      case -836057028:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "useVbo"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 28;
                                                                                                                                                                                                         break label979;
                                                                                                                                                                                                      case -714144393:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "showInventoryAchievementHint"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 40;
                                                                                                                                                                                                         break label967;
                                                                                                                                                                                                      case -482244531:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamMicToggleBehavior"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 52;
                                                                                                                                                                                                         break label956;
                                                                                                                                                                                                      case -335607177:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamSendMetadata"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 48;
                                                                                                                                                                                                         break label959;
                                                                                                                                                                                                      case -315648695:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamFps"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 46;
                                                                                                                                                                                                         break label961;
                                                                                                                                                                                                      case -291790662:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "mouseSensitivity"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         boolean var51 = false;
                                                                                                                                                                                                         break label999;
                                                                                                                                                                                                      case -240516666:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamCompression"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 47;
                                                                                                                                                                                                         break label960;
                                                                                                                                                                                                      case -230491182:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "saturation"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 3;
                                                                                                                                                                                                         break label996;
                                                                                                                                                                                                      case -145392764:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamPreferredServer"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 49;
                                                                                                                                                                                                         break label1020;
                                                                                                                                                                                                      case -79674293:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "useNativeTransport"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 56;
                                                                                                                                                                                                         break label1029;
                                                                                                                                                                                                      case 3118:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "ao"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 14;
                                                                                                                                                                                                         break;
                                                                                                                                                                                                      case 101581:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "fov"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         boolean var45 = true;
                                                                                                                                                                                                         break label998;
                                                                                                                                                                                                      case 3314158:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "lang"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 19;
                                                                                                                                                                                                         break label947;
                                                                                                                                                                                                      case 52054522:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "bobView"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 8;
                                                                                                                                                                                                         break label991;
                                                                                                                                                                                                      case 98120615:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "gamma"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 2;
                                                                                                                                                                                                         break label997;
                                                                                                                                                                                                      case 110066619:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "fullscreen"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 26;
                                                                                                                                                                                                         break label980;
                                                                                                                                                                                                      case 276303380:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "renderClouds"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 15;
                                                                                                                                                                                                         break label1023;
                                                                                                                                                                                                      case 299371396:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "realmsNotifications"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 58;
                                                                                                                                                                                                      default:
                                                                                                                                                                                                         switch (var6) {
                                                                                                                                                                                                            case 0:
                                                                                                                                                                                                               break label999;
                                                                                                                                                                                                            case 1:
                                                                                                                                                                                                               break label998;
                                                                                                                                                                                                            case 2:
                                                                                                                                                                                                               break label997;
                                                                                                                                                                                                            case 3:
                                                                                                                                                                                                               break label996;
                                                                                                                                                                                                            case 4:
                                                                                                                                                                                                               break label995;
                                                                                                                                                                                                            case 5:
                                                                                                                                                                                                               break label994;
                                                                                                                                                                                                            case 6:
                                                                                                                                                                                                               break label993;
                                                                                                                                                                                                            case 7:
                                                                                                                                                                                                               break label992;
                                                                                                                                                                                                            case 8:
                                                                                                                                                                                                               break label991;
                                                                                                                                                                                                            case 9:
                                                                                                                                                                                                               break label990;
                                                                                                                                                                                                            case 10:
                                                                                                                                                                                                               break label1022;
                                                                                                                                                                                                            case 11:
                                                                                                                                                                                                               break label989;
                                                                                                                                                                                                            case 12:
                                                                                                                                                                                                               break label988;
                                                                                                                                                                                                            case 13:
                                                                                                                                                                                                               break label987;
                                                                                                                                                                                                            case 14:
                                                                                                                                                                                                               break label941;
                                                                                                                                                                                                            case 15:
                                                                                                                                                                                                               break label1023;
                                                                                                                                                                                                            case 16:
                                                                                                                                                                                                               break label1021;
                                                                                                                                                                                                            case 17:
                                                                                                                                                                                                               break label945;
                                                                                                                                                                                                            case 18:
                                                                                                                                                                                                               break label946;
                                                                                                                                                                                                            case 19:
                                                                                                                                                                                                               break label947;
                                                                                                                                                                                                            case 20:
                                                                                                                                                                                                               break label986;
                                                                                                                                                                                                            case 21:
                                                                                                                                                                                                               break label985;
                                                                                                                                                                                                            case 22:
                                                                                                                                                                                                               break label984;
                                                                                                                                                                                                            case 23:
                                                                                                                                                                                                               break label983;
                                                                                                                                                                                                            case 24:
                                                                                                                                                                                                               break label982;
                                                                                                                                                                                                            case 25:
                                                                                                                                                                                                               break label981;
                                                                                                                                                                                                            case 26:
                                                                                                                                                                                                               break label980;
                                                                                                                                                                                                            case 27:
                                                                                                                                                                                                               break label948;
                                                                                                                                                                                                            case 28:
                                                                                                                                                                                                               break label979;
                                                                                                                                                                                                            case 29:
                                                                                                                                                                                                               break label978;
                                                                                                                                                                                                            case 30:
                                                                                                                                                                                                               break label977;
                                                                                                                                                                                                            case 31:
                                                                                                                                                                                                               break label976;
                                                                                                                                                                                                            case 32:
                                                                                                                                                                                                               break label975;
                                                                                                                                                                                                            case 33:
                                                                                                                                                                                                               break label974;
                                                                                                                                                                                                            case 34:
                                                                                                                                                                                                               break label973;
                                                                                                                                                                                                            case 35:
                                                                                                                                                                                                               break label972;
                                                                                                                                                                                                            case 36:
                                                                                                                                                                                                               break label971;
                                                                                                                                                                                                            case 37:
                                                                                                                                                                                                               break label970;
                                                                                                                                                                                                            case 38:
                                                                                                                                                                                                               break label969;
                                                                                                                                                                                                            case 39:
                                                                                                                                                                                                               break label968;
                                                                                                                                                                                                            case 40:
                                                                                                                                                                                                               break label967;
                                                                                                                                                                                                            case 41:
                                                                                                                                                                                                               break label966;
                                                                                                                                                                                                            case 42:
                                                                                                                                                                                                               break label965;
                                                                                                                                                                                                            case 43:
                                                                                                                                                                                                               break label964;
                                                                                                                                                                                                            case 44:
                                                                                                                                                                                                               break label963;
                                                                                                                                                                                                            case 45:
                                                                                                                                                                                                               break label962;
                                                                                                                                                                                                            case 46:
                                                                                                                                                                                                               break label961;
                                                                                                                                                                                                            case 47:
                                                                                                                                                                                                               break label960;
                                                                                                                                                                                                            case 48:
                                                                                                                                                                                                               break label959;
                                                                                                                                                                                                            case 49:
                                                                                                                                                                                                               break label1020;
                                                                                                                                                                                                            case 50:
                                                                                                                                                                                                               break label958;
                                                                                                                                                                                                            case 51:
                                                                                                                                                                                                               break label957;
                                                                                                                                                                                                            case 52:
                                                                                                                                                                                                               break label956;
                                                                                                                                                                                                            case 53:
                                                                                                                                                                                                               break label955;
                                                                                                                                                                                                            case 54:
                                                                                                                                                                                                               break label954;
                                                                                                                                                                                                            case 55:
                                                                                                                                                                                                               break label953;
                                                                                                                                                                                                            case 56:
                                                                                                                                                                                                               break label1029;
                                                                                                                                                                                                            case 57:
                                                                                                                                                                                                               break label950;
                                                                                                                                                                                                            case 58:
                                                                                                                                                                                                               this.ckJ = var4[1]
                                                                                                                                                                                                                  .equals(
                                                                                                                                                                                                                     "true"
                                                                                                                                                                                                                  );
                                                                                                                                                                                                            default:
                                                                                                                                                                                                               break label1000;
                                                                                                                                                                                                         }
                                                                                                                                                                                                      case 300221218:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "invertYMouse"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 4;
                                                                                                                                                                                                         break label995;
                                                                                                                                                                                                      case 385354963:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "incompatibleResourcePacks"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 17;
                                                                                                                                                                                                         break label945;
                                                                                                                                                                                                      case 559280970:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "allowBlockAlternatives"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 54;
                                                                                                                                                                                                         break label954;
                                                                                                                                                                                                      case 703465875:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatOpacity"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 24;
                                                                                                                                                                                                         break label982;
                                                                                                                                                                                                      case 794879557:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "advancedItemTooltips"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 30;
                                                                                                                                                                                                         break label977;
                                                                                                                                                                                                      case 923612165:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatLinksPrompt"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 23;
                                                                                                                                                                                                         break label983;
                                                                                                                                                                                                      case 937085424:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "entityShadows"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 57;
                                                                                                                                                                                                         break label950;
                                                                                                                                                                                                      case 965182988:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "resourcePacks"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 16;
                                                                                                                                                                                                         break label1021;
                                                                                                                                                                                                      case 985469912:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatHeightFocused"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 36;
                                                                                                                                                                                                         break label971;
                                                                                                                                                                                                      case 1128606358:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "fboEnable"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 11;
                                                                                                                                                                                                         break label989;
                                                                                                                                                                                                      case 1205073236:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamBytesPerPixel"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 42;
                                                                                                                                                                                                         break label965;
                                                                                                                                                                                                      case 1535410911:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatHeightUnfocused"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 37;
                                                                                                                                                                                                         break label970;
                                                                                                                                                                                                      case 1602233153:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatLinks"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 22;
                                                                                                                                                                                                         break label984;
                                                                                                                                                                                                      case 1608506578:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatScale"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 38;
                                                                                                                                                                                                         break label969;
                                                                                                                                                                                                      case 1612382542:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "chatWidth"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 39;
                                                                                                                                                                                                         break label968;
                                                                                                                                                                                                      case 1647847959:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "mipmapLevels"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 41;
                                                                                                                                                                                                         break label966;
                                                                                                                                                                                                      case 1829500859:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "difficulty"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 12;
                                                                                                                                                                                                         break label988;
                                                                                                                                                                                                      case 1925899641:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "lastServer"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 18;
                                                                                                                                                                                                         break label946;
                                                                                                                                                                                                      case 2025225275:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "streamChatUserFilter"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 51;
                                                                                                                                                                                                         break label957;
                                                                                                                                                                                                      case 2058985818:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "overrideWidth"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 34;
                                                                                                                                                                                                         break label973;
                                                                                                                                                                                                      case 2093873951:
                                                                                                                                                                                                         if (!var5.equals(
                                                                                                                                                                                                            "snooperEnabled"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var6 = 25;
                                                                                                                                                                                                         break label981;
                                                                                                                                                                                                   }

                                                                                                                                                                                                   label701: {
                                                                                                                                                                                                      String var80 = var4[1];
                                                                                                                                                                                                      byte var86 = -1;
                                                                                                                                                                                                      switch (var80.hashCode()) {
                                                                                                                                                                                                         case 3569038:
                                                                                                                                                                                                            if (var80.equals(
                                                                                                                                                                                                               "true"
                                                                                                                                                                                                            )
                                                                                                                                                                                                               )
                                                                                                                                                                                                             {
                                                                                                                                                                                                               boolean var87 = false;
                                                                                                                                                                                                               break label701;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            break;
                                                                                                                                                                                                         case 97196323:
                                                                                                                                                                                                            if (!var80.equals(
                                                                                                                                                                                                               "false"
                                                                                                                                                                                                            )
                                                                                                                                                                                                               )
                                                                                                                                                                                                             {
                                                                                                                                                                                                               break;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var86 = 1;
                                                                                                                                                                                                         default:
                                                                                                                                                                                                            switch (var86) {
                                                                                                                                                                                                               case 0:
                                                                                                                                                                                                                  break label701;
                                                                                                                                                                                                               case 1:
                                                                                                                                                                                                                  this.cjV = 0;
                                                                                                                                                                                                                  break label1000;
                                                                                                                                                                                                            }
                                                                                                                                                                                                      }

                                                                                                                                                                                                      this.cjV = Integer.parseInt(
                                                                                                                                                                                                         var4[1]
                                                                                                                                                                                                      );
                                                                                                                                                                                                      break label1000;
                                                                                                                                                                                                   }

                                                                                                                                                                                                   this.cjV = 2;
                                                                                                                                                                                                   break label1000;
                                                                                                                                                                                                }

                                                                                                                                                                                                label689: {
                                                                                                                                                                                                   String var7 = var4[1];
                                                                                                                                                                                                   byte var8 = -1;
                                                                                                                                                                                                   label688:
                                                                                                                                                                                                   switch (var7.hashCode()) {
                                                                                                                                                                                                      case 3135580:
                                                                                                                                                                                                         if (!var7.equals(
                                                                                                                                                                                                            "fast"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         var8 = 2;
                                                                                                                                                                                                      default:
                                                                                                                                                                                                         switch (var8) {
                                                                                                                                                                                                            case 0:
                                                                                                                                                                                                               break label689;
                                                                                                                                                                                                            case 1:
                                                                                                                                                                                                               break label688;
                                                                                                                                                                                                            case 2:
                                                                                                                                                                                                               this.cjU = 1;
                                                                                                                                                                                                            default:
                                                                                                                                                                                                               break label1000;
                                                                                                                                                                                                         }
                                                                                                                                                                                                      case 3569038:
                                                                                                                                                                                                         if (!var7.equals(
                                                                                                                                                                                                            "true"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         boolean var85 = false;
                                                                                                                                                                                                         break label689;
                                                                                                                                                                                                      case 97196323:
                                                                                                                                                                                                         if (!var7.equals(
                                                                                                                                                                                                            "false"
                                                                                                                                                                                                         )
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            break label1000;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         boolean var84 = true;
                                                                                                                                                                                                   }

                                                                                                                                                                                                   this.cjU = 0;
                                                                                                                                                                                                   break label1000;
                                                                                                                                                                                                }

                                                                                                                                                                                                this.cjU = 2;
                                                                                                                                                                                                break label1000;
                                                                                                                                                                                             }

                                                                                                                                                                                             this.cjT = Integer.parseInt(
                                                                                                                                                                                                var4[1]
                                                                                                                                                                                             );
                                                                                                                                                                                             if (this.cke
                                                                                                                                                                                                )
                                                                                                                                                                                              {
                                                                                                                                                                                                this.cjT = (int)c.cnp
                                                                                                                                                                                                   .RL();
                                                                                                                                                                                             }

                                                                                                                                                                                             if (this.cjT
                                                                                                                                                                                                <= 0
                                                                                                                                                                                                )
                                                                                                                                                                                              {
                                                                                                                                                                                                this.cjT = (int)c.cnp
                                                                                                                                                                                                   .RL();
                                                                                                                                                                                             }
                                                                                                                                                                                             break label1000;
                                                                                                                                                                                          }

                                                                                                                                                                                          this.cgi = (List<String>)cjE.fromJson(
                                                                                                                                                                                             var3.substring(
                                                                                                                                                                                                var3.indexOf(
                                                                                                                                                                                                      58
                                                                                                                                                                                                   )
                                                                                                                                                                                                   + 1
                                                                                                                                                                                             ),
                                                                                                                                                                                             cjF
                                                                                                                                                                                          );
                                                                                                                                                                                          if (this.cgi
                                                                                                                                                                                             == null
                                                                                                                                                                                             )
                                                                                                                                                                                           {
                                                                                                                                                                                             this.cgi = Lists.newArrayList();
                                                                                                                                                                                          }
                                                                                                                                                                                          break label1000;
                                                                                                                                                                                       }

                                                                                                                                                                                       this.cjW = (List<String>)cjE.fromJson(
                                                                                                                                                                                          var3.substring(
                                                                                                                                                                                             var3.indexOf(
                                                                                                                                                                                                   58
                                                                                                                                                                                                )
                                                                                                                                                                                                + 1
                                                                                                                                                                                          ),
                                                                                                                                                                                          cjF
                                                                                                                                                                                       );
                                                                                                                                                                                       if (this.cjW
                                                                                                                                                                                          == null
                                                                                                                                                                                          )
                                                                                                                                                                                        {
                                                                                                                                                                                          this.cjW = Lists.newArrayList();
                                                                                                                                                                                       }
                                                                                                                                                                                       break label1000;
                                                                                                                                                                                    }

                                                                                                                                                                                    if (var4.length
                                                                                                                                                                                       >= 2
                                                                                                                                                                                       )
                                                                                                                                                                                     {
                                                                                                                                                                                       this.clq = var3.substring(
                                                                                                                                                                                          var3.indexOf(
                                                                                                                                                                                                58
                                                                                                                                                                                             )
                                                                                                                                                                                             + 1
                                                                                                                                                                                       );
                                                                                                                                                                                    }
                                                                                                                                                                                    break label1000;
                                                                                                                                                                                 }

                                                                                                                                                                                 if (var4.length
                                                                                                                                                                                    >= 2
                                                                                                                                                                                    )
                                                                                                                                                                                  {
                                                                                                                                                                                    this.cly = var4[1];
                                                                                                                                                                                 }
                                                                                                                                                                                 break label1000;
                                                                                                                                                                              }

                                                                                                                                                                              this.cke = var4[1]
                                                                                                                                                                                 .equals(
                                                                                                                                                                                    "true"
                                                                                                                                                                                 );
                                                                                                                                                                              if (this.cke
                                                                                                                                                                                 )
                                                                                                                                                                               {
                                                                                                                                                                                 this.cjT = (int)c.cnp
                                                                                                                                                                                    .RL();
                                                                                                                                                                              }

                                                                                                                                                                              this.RF();
                                                                                                                                                                              break label1000;
                                                                                                                                                                           }

                                                                                                                                                                           if (var4.length
                                                                                                                                                                              >= 2
                                                                                                                                                                              )
                                                                                                                                                                            {
                                                                                                                                                                              this.ckD = var3.substring(
                                                                                                                                                                                 var3.indexOf(
                                                                                                                                                                                       58
                                                                                                                                                                                    )
                                                                                                                                                                                    + 1
                                                                                                                                                                              );
                                                                                                                                                                           }
                                                                                                                                                                           break label1000;
                                                                                                                                                                        }

                                                                                                                                                                        this.ckI = var4[1]
                                                                                                                                                                           .equals(
                                                                                                                                                                              "true"
                                                                                                                                                                           );
                                                                                                                                                                        break label1000;
                                                                                                                                                                     }

                                                                                                                                                                     this.ckH = var4[1]
                                                                                                                                                                        .equals(
                                                                                                                                                                           "true"
                                                                                                                                                                        );
                                                                                                                                                                     break label1000;
                                                                                                                                                                  }

                                                                                                                                                                  this.ckh = var4[1]
                                                                                                                                                                     .equals(
                                                                                                                                                                        "true"
                                                                                                                                                                     );
                                                                                                                                                                  break label1000;
                                                                                                                                                               }

                                                                                                                                                               this.ckg = var4[1]
                                                                                                                                                                  .equals(
                                                                                                                                                                     "true"
                                                                                                                                                                  );
                                                                                                                                                               break label1000;
                                                                                                                                                            }

                                                                                                                                                            this.clz = var4[1]
                                                                                                                                                               .equals(
                                                                                                                                                                  "true"
                                                                                                                                                               );
                                                                                                                                                            break label1000;
                                                                                                                                                         }

                                                                                                                                                         this.ckG = Integer.parseInt(
                                                                                                                                                            var4[1]
                                                                                                                                                         );
                                                                                                                                                         break label1000;
                                                                                                                                                      }

                                                                                                                                                      this.ckF = Integer.parseInt(
                                                                                                                                                         var4[1]
                                                                                                                                                      );
                                                                                                                                                      break label1000;
                                                                                                                                                   }

                                                                                                                                                   this.ckE = Integer.parseInt(
                                                                                                                                                      var4[1]
                                                                                                                                                   );
                                                                                                                                                   break label1000;
                                                                                                                                                }

                                                                                                                                                this.ckC = var4[1]
                                                                                                                                                   .equals(
                                                                                                                                                      "true"
                                                                                                                                                   );
                                                                                                                                                break label1000;
                                                                                                                                             }

                                                                                                                                             this.ckB = Integer.parseInt(
                                                                                                                                                var4[1]
                                                                                                                                             );
                                                                                                                                             break label1000;
                                                                                                                                          }

                                                                                                                                          this.ckA = this.dE(
                                                                                                                                             var4[1]
                                                                                                                                          );
                                                                                                                                          break label1000;
                                                                                                                                       }

                                                                                                                                       this.ckz = this.dE(
                                                                                                                                          var4[1]
                                                                                                                                       );
                                                                                                                                       break label1000;
                                                                                                                                    }

                                                                                                                                    this.cky = this.dE(var4[1]);
                                                                                                                                    break label1000;
                                                                                                                                 }

                                                                                                                                 this.ckx = this.dE(var4[1]);
                                                                                                                                 break label1000;
                                                                                                                              }

                                                                                                                              this.ckw = this.dE(var4[1]);
                                                                                                                              break label1000;
                                                                                                                           }

                                                                                                                           this.ccH = Integer.parseInt(var4[1]);
                                                                                                                           break label1000;
                                                                                                                        }

                                                                                                                        this.cku = var4[1].equals("true");
                                                                                                                        break label1000;
                                                                                                                     }

                                                                                                                     this.ckr = this.dE(var4[1]);
                                                                                                                     break label1000;
                                                                                                                  }

                                                                                                                  this.ckq = this.dE(var4[1]);
                                                                                                                  break label1000;
                                                                                                               }

                                                                                                               this.cks = this.dE(var4[1]);
                                                                                                               break label1000;
                                                                                                            }

                                                                                                            this.ckt = this.dE(var4[1]);
                                                                                                            break label1000;
                                                                                                         }

                                                                                                         this.ckp = var4[1].equals("true");
                                                                                                         break label1000;
                                                                                                      }

                                                                                                      this.ckn = Integer.parseInt(var4[1]);
                                                                                                      break label1000;
                                                                                                   }

                                                                                                   this.cko = Integer.parseInt(var4[1]);
                                                                                                   break label1000;
                                                                                                }

                                                                                                this.ckm = var4[1].equals("true");
                                                                                                break label1000;
                                                                                             }

                                                                                             this.ckk = var4[1].equals("true");
                                                                                             break label1000;
                                                                                          }

                                                                                          this.ckj = var4[1].equals("true");
                                                                                          break label1000;
                                                                                       }

                                                                                       this.cki = var4[1].equals("true");
                                                                                       break label1000;
                                                                                    }

                                                                                    this.ckf = var4[1].equals("true");
                                                                                    break label1000;
                                                                                 }

                                                                                 this.ckd = var4[1].equals("true");
                                                                                 break label1000;
                                                                              }

                                                                              this.ckc = var4[1].equals("true");
                                                                              break label1000;
                                                                           }

                                                                           this.ckb = this.dE(var4[1]);
                                                                           break label1000;
                                                                        }

                                                                        this.cka = var4[1].equals("true");
                                                                        break label1000;
                                                                     }

                                                                     this.cjZ = var4[1].equals("true");
                                                                     break label1000;
                                                                  }

                                                                  this.cjY = var4[1].equals("true");
                                                                  break label1000;
                                                               }

                                                               this.cjX = net.minecraft.entity.player.c.fH(Integer.parseInt(var4[1]));
                                                               break label1000;
                                                            }

                                                            this.bab = var4[1].equals("true");
                                                            this.RD();
                                                            break label1000;
                                                         }

                                                         this.cll = net.minecraft.world.f.ib(Integer.parseInt(var4[1]));
                                                         break label1000;
                                                      }

                                                      this.cjS = var4[1].equals("true");
                                                      break label1000;
                                                   }

                                                   this.cjR = var4[1].equals("true");
                                                   break label1000;
                                                }

                                                this.cjQ = var4[1].equals("true");
                                                break label1000;
                                             }

                                             this.clx = Integer.parseInt(var4[1]);
                                             break label1000;
                                          }

                                          this.clw = Integer.parseInt(var4[1]);
                                          break label1000;
                                       }

                                       this.bRR = Integer.parseInt(var4[1]);
                                       break label1000;
                                    }

                                    this.cjP = var4[1].equals("true");
                                    break label1000;
                                 }

                                 this.clv = this.dE(var4[1]);
                                 break label1000;
                              }

                              this.clu = this.dE(var4[1]);
                              break label1000;
                           }

                           this.clt = this.dE(var4[1]) * 40.0F + 70.0F;
                           break label1000;
                        }

                        this.cjO = this.dE(var4[1]);
                     }

                     for (d var88 : this.clj) {
                        if (var4[0].equals("key_" + var88.RU())) {
                           var88.eb(Integer.parseInt(var4[1]));
                        }
                     }

                     for (SoundCategory var89 : SoundCategory.values()) {
                        if (var4[0].equals("soundCategory_" + var89.Df())) {
                           this.ckv.put(var89, this.dE(var4[1]));
                        }
                     }

                     for (f var90 : f.values()) {
                        if (var4[0].equals("modelPart_" + var90.adn())) {
                           this.a(var90, var4[1].equals("true"));
                        }
                     }
                  } catch (Exception var13) {
                     cjD.warn("Skipping bad option: " + var3);
                     var13.printStackTrace();
                  }
               }

               d.RO();
               var2.close();
               break label1014;
            }
         } catch (Exception var14) {
            cjD.error("Failed to load options", (Throwable)var14);
            break label1014;
         } finally {
            IOUtils.closeQuietly(var1);
         }

         return;
      }

      this.RB();
   }

   private float dE(String var1) {
      return var1.equals("true") ? 1.0F : (var1.equals("false") ? 0.0F : Float.parseFloat(var1));
   }

   public void Rw() {
      if (g.erg.aEm()) {
         Object var1 = g.g(g.erh);
         if (var1 != null && g.b(var1, g.erj)) {
            return;
         }
      }

      try {
         PrintWriter var7 = new PrintWriter(new FileWriter(this.clk));
         var7.println("invertYMouse:" + this.cjP);
         var7.println("mouseSensitivity:" + this.cjO);
         var7.println("fov:" + (this.clt - 70.0F) / 40.0F);
         var7.println("gamma:" + this.clu);
         var7.println("saturation:" + this.clv);
         var7.println("renderDistance:" + this.bRR);
         var7.println("guiScale:" + this.clw);
         var7.println("particles:" + this.clx);
         var7.println("bobView:" + this.cjQ);
         var7.println("anaglyph3d:" + this.cjR);
         var7.println("maxFps:" + this.cjT);
         var7.println("fboEnable:" + this.cjS);
         var7.println("difficulty:" + this.cll.avL());
         var7.println("fancyGraphics:" + this.bab);
         var7.println("ao:" + this.cjV);
         switch (this.cjU) {
            case 0:
               var7.println("renderClouds:false");
               break;
            case 1:
               var7.println("renderClouds:fast");
               break;
            case 2:
               var7.println("renderClouds:true");
         }

         var7.println("resourcePacks:" + cjE.toJson(this.cgi));
         var7.println("incompatibleResourcePacks:" + cjE.toJson(this.cjW));
         var7.println("lastServer:" + this.clq);
         var7.println("lang:" + this.cly);
         var7.println("chatVisibility:" + this.cjX.acQ());
         var7.println("chatColors:" + this.cjY);
         var7.println("chatLinks:" + this.cjZ);
         var7.println("chatLinksPrompt:" + this.cka);
         var7.println("chatOpacity:" + this.ckb);
         var7.println("snooperEnabled:" + this.ckc);
         var7.println("fullscreen:" + this.ckd);
         var7.println("enableVsync:" + this.cke);
         var7.println("useVbo:" + this.ckf);
         var7.println("hideServerAddress:" + this.cki);
         var7.println("advancedItemTooltips:" + this.ckj);
         var7.println("pauseOnLostFocus:" + this.ckk);
         var7.println("touchscreen:" + this.ckm);
         var7.println("overrideWidth:" + this.ckn);
         var7.println("overrideHeight:" + this.cko);
         var7.println("heldItemTooltips:" + this.ckp);
         var7.println("chatHeightFocused:" + this.ckt);
         var7.println("chatHeightUnfocused:" + this.cks);
         var7.println("chatScale:" + this.ckq);
         var7.println("chatWidth:" + this.ckr);
         var7.println("showInventoryAchievementHint:" + this.cku);
         var7.println("mipmapLevels:" + this.ccH);
         var7.println("streamBytesPerPixel:" + this.ckw);
         var7.println("streamMicVolume:" + this.ckx);
         var7.println("streamSystemVolume:" + this.cky);
         var7.println("streamKbps:" + this.ckz);
         var7.println("streamFps:" + this.ckA);
         var7.println("streamCompression:" + this.ckB);
         var7.println("streamSendMetadata:" + this.ckC);
         var7.println("streamPreferredServer:" + this.ckD);
         var7.println("streamChatEnabled:" + this.ckE);
         var7.println("streamChatUserFilter:" + this.ckF);
         var7.println("streamMicToggleBehavior:" + this.ckG);
         var7.println("forceUnicodeFont:" + this.clz);
         var7.println("allowBlockAlternatives:" + this.ckg);
         var7.println("reducedDebugInfo:" + this.ckh);
         var7.println("useNativeTransport:" + this.ckH);
         var7.println("entityShadows:" + this.ckI);
         var7.println("realmsNotifications:" + this.ckJ);

         for (d var5 : this.clj) {
            var7.println("key_" + var5.RU() + ":" + var5.cO());
         }

         for (SoundCategory var14 : SoundCategory.values()) {
            var7.println("soundCategory_" + var14.Df() + ":" + this.d(var14));
         }

         for (f var15 : f.values()) {
            var7.println("modelPart_" + var15.adn() + ":" + this.ckl.contains(var15));
         }

         var7.close();
      } catch (Exception var6) {
         cjD.error("Failed to save options", (Throwable)var6);
      }

      this.RC();
      this.Rx();
   }

   public float d(SoundCategory var1) {
      return this.ckv.getOrDefault(var1, 1.0F);
   }

   public void a(SoundCategory var1, float var2) {
      this.P.Cj().a(var1, var2);
      this.ckv.put(var1, var2);
   }

   public void Rx() {
      if (this.P.bki != null) {
         int var1 = 0;

         for (f var3 : this.ckl) {
            var1 |= var3.adl();
         }

         this.P.bki.bnB.u(new y(this.cly, this.bRR, this.cjX, this.cjY, var1));
      }
   }

   public Set<f> Ry() {
      return ImmutableSet.copyOf(this.ckl);
   }

   public void a(f var1, boolean var2) {
      if (var2) {
         this.ckl.add(var1);
      } else {
         this.ckl.remove(var1);
      }

      this.Rx();
   }

   public void b(f var1) {
      if (!this.Ry().contains(var1)) {
         this.ckl.add(var1);
      } else {
         this.ckl.remove(var1);
      }

      this.Rx();
   }

   public int Rz() {
      return this.bRR >= 4 ? this.cjU : 0;
   }

   public boolean RA() {
      return this.ckH;
   }

   private void b(c var1, float var2) {
      switch (var1) {
         case cnS:
            int var10 = (int)var2;
            this.clC = net.minecraft.src.a.A(var10, 0, 3);
            this.P.Bl();
            break;
         case cnV:
            this.clN = var2;
            this.P.bke.LF();
            break;
         case coc:
            this.clJ = var2;
            this.P.bke.Lu();
            break;
         case coE:
            int var11 = (int)var2 - 1;
            String[] var12 = net.minecraft.src.a.apc();
            if (var11 < 0 || var11 >= var12.length) {
               this.cmg = "Default";
               return;
            }

            this.cmg = var12[var11];
            break;
         case coO:
            int var3 = (int)var2;
            if (var3 > 0 && net.minecraft.src.a.aps()) {
               net.minecraft.src.a.X(aw.cf("of.message.aa.shaders1"), aw.cf("of.message.aa.shaders2"));
               return;
            }

            int[] var4 = new int[]{0, 2, 4, 6, 8, 12, 16};
            this.clK = 0;

            for (int var8 : var4) {
               if (var3 >= var8) {
                  this.clK = var8;
               }
            }

            this.clK = net.minecraft.src.a.A(this.clK, 0, 16);
            break;
         case coP:
            int var5 = (int)var2;
            if (var5 > 1 && net.minecraft.src.a.aps()) {
               net.minecraft.src.a.X(aw.cf("of.message.af.shaders1"), aw.cf("of.message.af.shaders2"));
               return;
            }

            this.clL = net.minecraft.src.a.A(this.clL, 1, 16);
            this.P.Bl();
      }
   }

   private float d(c var1) {
      switch (var1) {
         case cnp:
            return (float)this.cjT == c.cnp.RL() && this.cke ? 0.0F : (float)this.cjT;
         case cnS:
            return (float)this.clC;
         case cnV:
            return this.clN;
         case coc:
            return this.clJ;
         case coE:
            if (this.cmg.equals("Default")) {
               return 0.0F;
            }

            List var2 = Arrays.asList(net.minecraft.src.a.apc());
            int var3 = var2.indexOf(this.cmg);
            return var3 < 0 ? 0.0F : (float)(var3 + 1);
         case coO:
            return (float)this.clK;
         case coP:
            return (float)this.clL;
         default:
            return Float.MAX_VALUE;
      }
   }

   private void e(c var1) {
      switch (var1) {
         case cnQ:
            switch (this.clA) {
               case 1:
                  this.clA = 2;
                  if (!net.minecraft.src.a.anD()) {
                     this.clA = 3;
                  }

                  return;
               case 2:
                  this.clA = 3;
                  return;
               default:
                  this.clA = 1;
                  return;
            }
         case cnR:
            this.clB += 0.2F;
            if (this.clB > 0.81F) {
               this.clB = 0.2F;
            }
         case cnS:
         case cnV:
         case coc:
         case coE:
         case coO:
         case coP:
         default:
            break;
         case cnT:
            this.clE = !this.clE;
            break;
         case cnU:
            this.clM++;
            if (this.clM > 3) {
               this.clM = 0;
            }

            this.RD();
            this.P.bke.LF();
            break;
         case cnW:
            this.clO = a(this.clO, cnc);
            this.P.bke.Lu();
            break;
         case cnX:
            this.clP++;
            if (this.clP > 3) {
               this.clP = 0;
            }
            break;
         case cnY:
            this.cmC++;
            if (this.cmC == 1) {
               this.cmC++;
            }

            if (this.cmC > 2) {
               this.cmC = 0;
            }
            break;
         case cnZ:
            this.cmD++;
            if (this.cmD == 1) {
               this.cmD++;
            }

            if (this.cmD > 2) {
               this.cmD = 0;
            }
            break;
         case coa:
            this.cmE = !this.cmE;
            break;
         case cob:
            this.cmF = !this.cmF;
            break;
         case cod:
            this.clT = !this.clT;
            break;
         case coe:
            this.clV = !this.clV;
            break;
         case cof:
            short var2 = 900;
            this.clS = Math.max(this.clS / 900 * 900, 900);
            this.clS *= 2;
            if (this.clS > 28800) {
               this.clS = 900;
            }
            break;
         case cog:
            this.clR++;
            if (this.clR > 3) {
               this.clR = 1;
            }

            this.P.bke.Lu();
            break;
         case coh:
            this.cmG = !this.cmG;
            break;
         case coi:
            this.cmH = !this.cmH;
            break;
         case coj:
            this.cmI = !this.cmI;
            break;
         case cok:
            this.cmJ = !this.cmJ;
            break;
         case col:
            this.clW = !this.clW;
            break;
         case com:
            this.clX = !this.clX;
            break;
         case conn:
            this.clY = !this.clY;
            break;
         case coo:
            this.clZ = !this.clZ;
            break;
         case cop:
            this.cma++;
            if (this.cma > 2) {
               this.cma = 0;
            }
            break;
         case coq:
            this.cmb++;
            if (this.cmb > 5) {
               this.cmb = 1;
            }
            break;
         case cor:
            this.cmc = !this.cmc;
            break;
         case cos:
            this.cmd++;
            if (this.cmd > 2) {
               this.cmd = 0;
            }
            break;
         case cot:
            this.cme = !this.cme;
            this.RG();
            break;
         case cou:
            this.clF = !this.clF;
            net.minecraft.src.a.anM();
            break;
         case cov:
            this.cmK = !this.cmK;
            break;
         case cow:
            this.cmL = !this.cmL;
            break;
         case cox:
            this.cmM = !this.cmM;
            break;
         case coy:
            this.cmN = !this.cmN;
            break;
         case coz:
            this.cmO = !this.cmO;
            break;
         case coA:
            this.cmP = !this.cmP;
            break;
         case coB:
            this.clU = !this.clU;
            break;
         case coC:
            this.cmQ = !this.cmQ;
            break;
         case coD:
            this.cmf = !this.cmf;
            this.P.bke.Lu();
            break;
         case coF:
            this.cmR = !this.cmR;
            break;
         case coG:
            this.cmh = !this.cmh;
            net.optifine.s.aBm();
            this.P.bke.Lu();
            break;
         case coH:
            this.cmi = !this.cmi;
            bd.jR();
            break;
         case coI:
            this.cmj = !this.cmj;
            net.optifine.s.aBm();
            this.P.bke.Lu();
            break;
         case coJ:
            this.cmk = !this.cmk;
            this.P.fontRendererObj.a(net.minecraft.src.a.Cd());
            this.P.bko.a(net.minecraft.src.a.Cd());
            break;
         case coK:
            this.cml = !this.cml;
            net.optifine.s.jR();
            this.P.bke.Lu();
            break;
         case coL:
            this.cmn = !this.cmn;
            break;
         case coM:
            this.cmo++;
            if (this.cmo > 3) {
               this.cmo = 1;
            }

            if (this.cmo == 2) {
               this.P.bke.Lu();
            } else {
               this.P.Bl();
            }
            break;
         case coNN:
            this.cmp = !this.cmp;
            this.P.Bl();
            break;
         case coQ:
            this.cmS = !this.cmS;
            break;
         case coR:
            this.cmq = !this.cmq;
            bb.jR();
            this.P.bke.Lu();
            break;
         case coS:
            this.cmr = !this.cmr;
            this.P.Bl();
            break;
         case coT:
            this.ckp = !this.ckp;
            break;
         case coU:
            this.clQ++;
            if (this.clQ > 2) {
               this.clQ = 0;
            }
            break;
         case coV:
            this.clG = !this.clG;
            break;
         case coW:
            this.cmm = !this.cmm;
            al.jR();
            break;
         case coX:
            this.cms = !this.cms;
            bt.dCp = this.cms;
            break;
         case coY:
            if (!this.cmt && net.minecraft.src.a.aps()) {
               net.minecraft.src.a.X(aw.cf("of.message.fr.shaders1"), aw.cf("of.message.fr.shaders2"));
               return;
            }

            this.cmt = !this.cmt;
            if (this.cmt) {
               this.P.bkr.JP();
            }

            net.minecraft.src.a.BC();
            break;
         case coZ:
            switch (this.cmu) {
               case 0:
                  this.cmu = 1;
                  break;
               case 1:
                  this.cmu = 2;
                  break;
               default:
                  this.cmu = 0;
            }

            this.P.bke.Lu();
            break;
         case cpa:
            this.cmv = !this.cmv;
            break;
         case cpb:
            this.cmx = a(this.cmx, cnd);
            ao.d(this.P.bke);
            break;
         case cpc:
            this.cmw = !this.cmw;
            this.P.Bl();
            break;
         case cpd:
            this.cmy = !this.cmy;
            this.P.Bl();
            break;
         case cpe:
            this.ckj = !this.ckj;
            break;
         case cpf:
            this.cmB++;
            if (this.cmB > 4) {
               this.cmB = 1;
            }

            if (!OpenGlHelper.Lk()) {
               this.cmB = 1;
            }
            break;
         case cpg:
            this.cmz = !this.cmz;
            ac.jR();
            break;
         case cph:
            this.clH = !this.clH;
            this.P.bke.Lu();
            break;
         case cpi:
            this.cmA = !this.cmA;
            break;
         case cpj:
            this.clI = !this.clI;
            this.P.bke.Lu();
      }
   }

   private String f(c var1) {
      String var2 = I18n.b(var1.RK()) + ": ";
      switch (var1) {
         case cnm:
            int var3 = (int)this.a(var1);
            String var4 = I18n.b("options.renderDistance.tiny");
            byte var5 = 2;
            if (var3 >= 4) {
               var4 = I18n.b("options.renderDistance.short");
               var5 = 4;
            }

            if (var3 >= 8) {
               var4 = I18n.b("options.renderDistance.normal");
               var5 = 8;
            }

            if (var3 >= 16) {
               var4 = I18n.b("options.renderDistance.far");
               var5 = 16;
            }

            if (var3 >= 32) {
               var4 = aw.cf("of.options.renderDistance.extreme");
               var5 = 32;
            }

            if (var3 >= 48) {
               var4 = aw.cf("of.options.renderDistance.insane");
               var5 = 48;
            }

            if (var3 >= 64) {
               var4 = aw.cf("of.options.renderDistance.ludicrous");
               var5 = 64;
            }

            int var6 = this.bRR - var5;
            String var7 = var4;
            if (var6 > 0) {
               var7 = var4 + "+";
            }

            return var2 + var3 + " " + var7;
         case cnn:
         case cno:
         case cnq:
         case cnr:
         case cns:
         case cnt:
         case cnu:
         case cnv:
         case cnw:
         case cnx:
         case cny:
         case cnz:
         case cnA:
         case cnB:
         case cnC:
         case cnD:
         case cnE:
         case cnF:
         case cnG:
         case cnH:
         case cnI:
         case cnJ:
         case cnK:
         case cnL:
         case cnM:
         case cnN:
         case cnO:
         case cnP:
         case cnV:
         case coc:
         default:
            return null;
         case cnp:
            float var11 = this.a(var1);
            return var11 == 0.0F
               ? var2 + aw.cf("of.options.framerateLimit.vsync")
               : (var11 == var1.cpp ? var2 + I18n.b("options.framerateLimit.max") : var2 + (int)var11 + " fps");
         case cnQ:
            switch (this.clA) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               default:
                  return var2 + aw.aCo();
            }
         case cnR:
            return var2 + this.clB;
         case cnS:
            switch (this.clC) {
               case 0:
                  return var2 + aw.cf("of.options.mipmap.nearest");
               case 1:
                  return var2 + aw.cf("of.options.mipmap.linear");
               case 2:
                  return var2 + aw.cf("of.options.mipmap.bilinear");
               case 3:
                  return var2 + aw.cf("of.options.mipmap.trilinear");
               default:
                  return var2 + "of.options.mipmap.nearest";
            }
         case cnT:
            return this.clE ? var2 + aw.aCn() : var2 + aw.aCo();
         case cnU:
            switch (this.clM) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               case 3:
                  return var2 + aw.aCo();
               default:
                  return var2 + aw.aCr();
            }
         case cnW:
            switch (this.clO) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               case 3:
               default:
                  return var2 + aw.aCr();
               case 4:
                  return var2 + aw.cf("of.general.smart");
            }
         case cnX:
            switch (this.clP) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               case 3:
                  return var2 + aw.aCo();
               default:
                  return var2 + aw.aCr();
            }
         case cnY:
            switch (this.cmC) {
               case 1:
                  return var2 + aw.cf("of.options.animation.dynamic");
               case 2:
                  return var2 + aw.aCo();
               default:
                  return var2 + aw.aCn();
            }
         case cnZ:
            switch (this.cmD) {
               case 1:
                  return var2 + aw.cf("of.options.animation.dynamic");
               case 2:
                  return var2 + aw.aCo();
               default:
                  return var2 + aw.aCn();
            }
         case coa:
            return this.cmE ? var2 + aw.aCn() : var2 + aw.aCo();
         case cob:
            return this.cmF ? var2 + aw.aCn() : var2 + aw.aCo();
         case cod:
            return this.clT ? var2 + aw.aCn() : var2 + aw.aCo();
         case coe:
            return this.clV ? var2 + aw.aCn() : var2 + aw.aCo();
         case cof:
            short var8 = 900;
            return this.clS <= 900
               ? var2 + aw.cf("of.options.save.45s")
               : (
                  this.clS <= 1800
                     ? var2 + aw.cf("of.options.save.90s")
                     : (
                        this.clS <= 3600
                           ? var2 + aw.cf("of.options.save.3min")
                           : (
                              this.clS <= 7200
                                 ? var2 + aw.cf("of.options.save.6min")
                                 : (this.clS <= 14400 ? var2 + aw.cf("of.options.save.12min") : var2 + aw.cf("of.options.save.24min"))
                           )
                     )
               );
         case cog:
            switch (this.clR) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               default:
                  return var2 + aw.aCo();
            }
         case coh:
            return this.cmG ? var2 + aw.aCn() : var2 + aw.aCo();
         case coi:
            return this.cmH ? var2 + aw.aCn() : var2 + aw.aCo();
         case coj:
            return this.cmI ? var2 + aw.aCn() : var2 + aw.aCo();
         case cok:
            return this.cmJ ? var2 + aw.aCn() : var2 + aw.aCo();
         case col:
            return this.clW ? var2 + aw.aCn() : var2 + aw.aCo();
         case com:
            return this.clX ? var2 + aw.aCn() : var2 + aw.aCo();
         case conn:
            return this.clY ? var2 + aw.aCn() : var2 + aw.aCo();
         case coo:
            return this.clZ ? var2 + aw.aCn() : var2 + aw.aCo();
         case cop:
            switch (this.cma) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               default:
                  return var2 + aw.aCr();
            }
         case coq:
            return var2 + this.cmb;
         case cor:
            return this.cmc ? var2 + aw.aCn() : var2 + aw.aCo();
         case cos:
            return this.cmd == 1 ? var2 + aw.cf("of.options.time.dayOnly") : (this.cmd == 2 ? var2 + aw.cf("of.options.time.nightOnly") : var2 + aw.aCr());
         case cot:
            return this.cme ? var2 + aw.aCn() : var2 + aw.aCo();
         case cou:
            return this.clF ? var2 + aw.aCn() : var2 + aw.aCo();
         case cov:
            return this.cmK ? var2 + aw.aCn() : var2 + aw.aCo();
         case cow:
            return this.cmL ? var2 + aw.aCn() : var2 + aw.aCo();
         case cox:
            return this.cmM ? var2 + aw.aCn() : var2 + aw.aCo();
         case coy:
            return this.cmN ? var2 + aw.aCn() : var2 + aw.aCo();
         case coz:
            return this.cmO ? var2 + aw.aCn() : var2 + aw.aCo();
         case coA:
            return this.cmP ? var2 + aw.aCn() : var2 + aw.aCo();
         case coB:
            return this.clU ? var2 + aw.aCn() : var2 + aw.aCo();
         case coC:
            return this.cmQ ? var2 + aw.aCn() : var2 + aw.aCo();
         case coD:
            return this.cmf ? var2 + aw.aCn() : var2 + aw.aCo();
         case coE:
            return this.cmg.equals("Default") ? var2 + aw.aCr() : var2 + this.cmg;
         case coF:
            return this.cmR ? var2 + aw.aCn() : var2 + aw.aCo();
         case coG:
            return this.cmh ? var2 + aw.aCn() : var2 + aw.aCo();
         case coH:
            return this.cmi ? var2 + aw.aCn() : var2 + aw.aCo();
         case coI:
            return this.cmj ? var2 + aw.aCn() : var2 + aw.aCo();
         case coJ:
            return this.cmk ? var2 + aw.aCn() : var2 + aw.aCo();
         case coK:
            return this.cml ? var2 + aw.aCn() : var2 + aw.aCo();
         case coL:
            return this.cmn ? var2 + aw.aCn() : var2 + aw.aCo();
         case coM:
            switch (this.cmo) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               default:
                  return var2 + aw.aCo();
            }
         case coNN:
            return this.cmp ? var2 + aw.aCn() : var2 + aw.aCo();
         case coO:
            String var9 = "";
            if (this.clK != net.minecraft.src.a.aoT()) {
               var9 = " (" + aw.cf("of.general.restart") + ")";
            }

            return this.clK == 0 ? var2 + aw.aCo() + var9 : var2 + this.clK + var9;
         case coP:
            return this.clL == 1 ? var2 + aw.aCo() : var2 + this.clL;
         case coQ:
            return this.cmS ? var2 + aw.aCn() : var2 + aw.aCo();
         case coR:
            return this.cmq ? var2 + aw.aCn() : var2 + aw.aCo();
         case coS:
            return this.cmr ? var2 + aw.aCn() : var2 + aw.aCo();
         case coT:
            return this.ckp ? var2 + aw.aCn() : var2 + aw.aCo();
         case coU:
            switch (this.clQ) {
               case 1:
                  return var2 + aw.aCp();
               case 2:
                  return var2 + aw.aCq();
               default:
                  return var2 + aw.aCr();
            }
         case coV:
            return this.clG ? var2 + aw.aCn() : var2 + aw.aCo();
         case coW:
            return this.cmm ? var2 + aw.aCn() : var2 + aw.aCo();
         case coX:
            return this.cms ? var2 + aw.aCn() : var2 + aw.aCo();
         case coY:
            return this.cmt ? var2 + aw.aCn() : var2 + aw.aCo();
         case coZ:
            return this.cmu == 1 ? var2 + aw.aCp() : (this.cmu == 2 ? var2 + aw.aCq() : var2 + aw.aCr());
         case cpa:
            return this.cmv ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpb:
            int var10 = c(this.cmx, cnd);
            return var2 + b(cne, var10);
         case cpc:
            return this.cmw ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpd:
            return this.cmy ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpe:
            return this.ckj ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpf:
            return this.cmB <= 1 ? var2 + aw.aCr() : var2 + this.cmB + "x";
         case cpg:
            return this.cmz ? var2 + aw.aCn() : var2 + aw.aCo();
         case cph:
            return this.clH ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpi:
            return this.cmA ? var2 + aw.aCn() : var2 + aw.aCo();
         case cpj:
            return this.clI ? var2 + aw.aCn() : var2 + aw.aCo();
      }
   }

   public void RB() {
      try {
         File var1 = this.cng;
         if (!var1.exists()) {
            var1 = this.clk;
         }

         if (!var1.exists()) {
            return;
         }

         BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8));

         String var3;
         while ((var3 = var2.readLine()) != null) {
            try {
               String[] var4;
               var4 = var3.split(":");
               label615:
               if (var4.length >= 2) {
                  label613: {
                     label612: {
                        label611: {
                           label610: {
                              label609: {
                                 label608: {
                                    label607: {
                                       label606: {
                                          label605: {
                                             label604: {
                                                label603: {
                                                   label602: {
                                                      label601: {
                                                         label600: {
                                                            label599: {
                                                               label598: {
                                                                  label597: {
                                                                     label596: {
                                                                        label595: {
                                                                           label594: {
                                                                              label593: {
                                                                                 label592: {
                                                                                    label591: {
                                                                                       label590: {
                                                                                          label589: {
                                                                                             label588: {
                                                                                                label587: {
                                                                                                   label586: {
                                                                                                      label585: {
                                                                                                         label584: {
                                                                                                            label583: {
                                                                                                               label582: {
                                                                                                                  label581: {
                                                                                                                     label580: {
                                                                                                                        label579: {
                                                                                                                           label578: {
                                                                                                                              label577: {
                                                                                                                                 label576: {
                                                                                                                                    label575: {
                                                                                                                                       label574: {
                                                                                                                                          label573: {
                                                                                                                                             label572: {
                                                                                                                                                label571: {
                                                                                                                                                   label570: {
                                                                                                                                                      label569: {
                                                                                                                                                         label568: {
                                                                                                                                                            label567: {
                                                                                                                                                               label566: {
                                                                                                                                                                  label565: {
                                                                                                                                                                     label564: {
                                                                                                                                                                        label563: {
                                                                                                                                                                           label562: {
                                                                                                                                                                              label561: {
                                                                                                                                                                                 label560: {
                                                                                                                                                                                    label559: {
                                                                                                                                                                                       label558: {
                                                                                                                                                                                          label557: {
                                                                                                                                                                                             label556: {
                                                                                                                                                                                                label555: {
                                                                                                                                                                                                   label554: {
                                                                                                                                                                                                      label553: {
                                                                                                                                                                                                         label552: {
                                                                                                                                                                                                            label551: {
                                                                                                                                                                                                               label550: {
                                                                                                                                                                                                                  label549: {
                                                                                                                                                                                                                     label548: {
                                                                                                                                                                                                                        label547: {
                                                                                                                                                                                                                           label546: {
                                                                                                                                                                                                                              label545: {
                                                                                                                                                                                                                                 label625: {
                                                                                                                                                                                                                                    String var5 = var4[0];
                                                                                                                                                                                                                                    byte var6 = -1;
                                                                                                                                                                                                                                    label543:
                                                                                                                                                                                                                                    switch (var5.hashCode()) {
                                                                                                                                                                                                                                       case -1949002027:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofShowFps"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 31;
                                                                                                                                                                                                                                          break label583;
                                                                                                                                                                                                                                       case -1826911980:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofChunkUpdates"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 40;
                                                                                                                                                                                                                                          break label574;
                                                                                                                                                                                                                                       case -1764170347:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofClouds"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 8;
                                                                                                                                                                                                                                          break label606;
                                                                                                                                                                                                                                       case -1749960935:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofMipmapType"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 3;
                                                                                                                                                                                                                                          break label611;
                                                                                                                                                                                                                                       case -1713736918:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofNaturalTextures"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 56;
                                                                                                                                                                                                                                          break label558;
                                                                                                                                                                                                                                       case -1643387354:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofEmissiveTextures"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 57;
                                                                                                                                                                                                                                          break label557;
                                                                                                                                                                                                                                       case -1578958442:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSunMoon"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 38;
                                                                                                                                                                                                                                          break label576;
                                                                                                                                                                                                                                       case -1565928246:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofStars"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 37;
                                                                                                                                                                                                                                          break label577;
                                                                                                                                                                                                                                       case -1565060866:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofTrees"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 10;
                                                                                                                                                                                                                                          break label604;
                                                                                                                                                                                                                                       case -1416056957:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofPotionParticles"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 24;
                                                                                                                                                                                                                                          break label590;
                                                                                                                                                                                                                                       case -1306867766:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofConnectedTextures"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 34;
                                                                                                                                                                                                                                          break label580;
                                                                                                                                                                                                                                       case -1263863111:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedFlame"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 19;
                                                                                                                                                                                                                                          break label595;
                                                                                                                                                                                                                                       case -1251814155:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedSmoke"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 20;
                                                                                                                                                                                                                                          break label594;
                                                                                                                                                                                                                                       case -1248472931:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedWater"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 13;
                                                                                                                                                                                                                                          break label601;
                                                                                                                                                                                                                                       case -1142101031:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomSky"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 54;
                                                                                                                                                                                                                                          break label560;
                                                                                                                                                                                                                                       case -1045741856:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomGuis"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 66;
                                                                                                                                                                                                                                          break label548;
                                                                                                                                                                                                                                       case -1020392949:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofRain"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 12;
                                                                                                                                                                                                                                          break label602;
                                                                                                                                                                                                                                       case -1020325564:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofTime"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 42;
                                                                                                                                                                                                                                          break label572;
                                                                                                                                                                                                                                       case -977416851:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAaLevel"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 44;
                                                                                                                                                                                                                                          break label570;
                                                                                                                                                                                                                                       case -952543520:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofProfiler"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 46;
                                                                                                                                                                                                                                          break label568;
                                                                                                                                                                                                                                       case -937791443:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSmoothWorld"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 6;
                                                                                                                                                                                                                                          break label608;
                                                                                                                                                                                                                                       case -851321587:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofWaterParticles"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 22;
                                                                                                                                                                                                                                          break label592;
                                                                                                                                                                                                                                       case -834271096:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAfLevel"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 45;
                                                                                                                                                                                                                                          break label569;
                                                                                                                                                                                                                                       case -682419639:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFastRender"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 70;
                                                                                                                                                                                                                                          break label625;
                                                                                                                                                                                                                                       case -602330353:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFireworkParticles"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 25;
                                                                                                                                                                                                                                          break label589;
                                                                                                                                                                                                                                       case -576608737:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAoLevel"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 7;
                                                                                                                                                                                                                                          break label607;
                                                                                                                                                                                                                                       case -533240630:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofBetterSnow"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 47;
                                                                                                                                                                                                                                          break label567;
                                                                                                                                                                                                                                       case -516845837:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofOcclusionFancy"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 4;
                                                                                                                                                                                                                                          break label610;
                                                                                                                                                                                                                                       case -447919036:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSmoothFps"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 5;
                                                                                                                                                                                                                                          break label609;
                                                                                                                                                                                                                                       case -409625791:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFogType"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          boolean var50 = true;
                                                                                                                                                                                                                                          break label612;
                                                                                                                                                                                                                                       case -390148750:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedTextures"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 28;
                                                                                                                                                                                                                                          break label586;
                                                                                                                                                                                                                                       case -388423956:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofShowCapes"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 55;
                                                                                                                                                                                                                                          break label559;
                                                                                                                                                                                                                                       case -344352823:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAlternateBlocks"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 62;
                                                                                                                                                                                                                                          break label552;
                                                                                                                                                                                                                                       case -314874509:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAutoSaveTicks"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 32;
                                                                                                                                                                                                                                          break label582;
                                                                                                                                                                                                                                       case -235475546:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedPortal"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 16;
                                                                                                                                                                                                                                          break label598;
                                                                                                                                                                                                                                       case -204419071:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofClearWater"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 43;
                                                                                                                                                                                                                                          break label571;
                                                                                                                                                                                                                                       case -181580062:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofVoidParticles"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 21;
                                                                                                                                                                                                                                          break label593;
                                                                                                                                                                                                                                       case -180076223:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSmartAnimations"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 60;
                                                                                                                                                                                                                                          break label554;
                                                                                                                                                                                                                                       case -154341074:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedRedstone"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 17;
                                                                                                                                                                                                                                          break label597;
                                                                                                                                                                                                                                       case -55544904:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomColors"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 52;
                                                                                                                                                                                                                                          break label562;
                                                                                                                                                                                                                                       case -55194328:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofTranslucentBlocks"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 71;
                                                                                                                                                                                                                                       default:
                                                                                                                                                                                                                                          switch (var6) {
                                                                                                                                                                                                                                             case 0:
                                                                                                                                                                                                                                                break label613;
                                                                                                                                                                                                                                             case 1:
                                                                                                                                                                                                                                                break label612;
                                                                                                                                                                                                                                             case 2:
                                                                                                                                                                                                                                                break label543;
                                                                                                                                                                                                                                             case 3:
                                                                                                                                                                                                                                                break label611;
                                                                                                                                                                                                                                             case 4:
                                                                                                                                                                                                                                                break label610;
                                                                                                                                                                                                                                             case 5:
                                                                                                                                                                                                                                                break label609;
                                                                                                                                                                                                                                             case 6:
                                                                                                                                                                                                                                                break label608;
                                                                                                                                                                                                                                             case 7:
                                                                                                                                                                                                                                                break label607;
                                                                                                                                                                                                                                             case 8:
                                                                                                                                                                                                                                                break label606;
                                                                                                                                                                                                                                             case 9:
                                                                                                                                                                                                                                                break label605;
                                                                                                                                                                                                                                             case 10:
                                                                                                                                                                                                                                                break label604;
                                                                                                                                                                                                                                             case 11:
                                                                                                                                                                                                                                                break label603;
                                                                                                                                                                                                                                             case 12:
                                                                                                                                                                                                                                                break label602;
                                                                                                                                                                                                                                             case 13:
                                                                                                                                                                                                                                                break label601;
                                                                                                                                                                                                                                             case 14:
                                                                                                                                                                                                                                                break label600;
                                                                                                                                                                                                                                             case 15:
                                                                                                                                                                                                                                                break label599;
                                                                                                                                                                                                                                             case 16:
                                                                                                                                                                                                                                                break label598;
                                                                                                                                                                                                                                             case 17:
                                                                                                                                                                                                                                                break label597;
                                                                                                                                                                                                                                             case 18:
                                                                                                                                                                                                                                                break label596;
                                                                                                                                                                                                                                             case 19:
                                                                                                                                                                                                                                                break label595;
                                                                                                                                                                                                                                             case 20:
                                                                                                                                                                                                                                                break label594;
                                                                                                                                                                                                                                             case 21:
                                                                                                                                                                                                                                                break label593;
                                                                                                                                                                                                                                             case 22:
                                                                                                                                                                                                                                                break label592;
                                                                                                                                                                                                                                             case 23:
                                                                                                                                                                                                                                                break label591;
                                                                                                                                                                                                                                             case 24:
                                                                                                                                                                                                                                                break label590;
                                                                                                                                                                                                                                             case 25:
                                                                                                                                                                                                                                                break label589;
                                                                                                                                                                                                                                             case 26:
                                                                                                                                                                                                                                                break label588;
                                                                                                                                                                                                                                             case 27:
                                                                                                                                                                                                                                                break label587;
                                                                                                                                                                                                                                             case 28:
                                                                                                                                                                                                                                                break label586;
                                                                                                                                                                                                                                             case 29:
                                                                                                                                                                                                                                                break label585;
                                                                                                                                                                                                                                             case 30:
                                                                                                                                                                                                                                                break label584;
                                                                                                                                                                                                                                             case 31:
                                                                                                                                                                                                                                                break label583;
                                                                                                                                                                                                                                             case 32:
                                                                                                                                                                                                                                                break label582;
                                                                                                                                                                                                                                             case 33:
                                                                                                                                                                                                                                                break label581;
                                                                                                                                                                                                                                             case 34:
                                                                                                                                                                                                                                                break label580;
                                                                                                                                                                                                                                             case 35:
                                                                                                                                                                                                                                                break label579;
                                                                                                                                                                                                                                             case 36:
                                                                                                                                                                                                                                                break label578;
                                                                                                                                                                                                                                             case 37:
                                                                                                                                                                                                                                                break label577;
                                                                                                                                                                                                                                             case 38:
                                                                                                                                                                                                                                                break label576;
                                                                                                                                                                                                                                             case 39:
                                                                                                                                                                                                                                                break label575;
                                                                                                                                                                                                                                             case 40:
                                                                                                                                                                                                                                                break label574;
                                                                                                                                                                                                                                             case 41:
                                                                                                                                                                                                                                                break label573;
                                                                                                                                                                                                                                             case 42:
                                                                                                                                                                                                                                                break label572;
                                                                                                                                                                                                                                             case 43:
                                                                                                                                                                                                                                                break label571;
                                                                                                                                                                                                                                             case 44:
                                                                                                                                                                                                                                                break label570;
                                                                                                                                                                                                                                             case 45:
                                                                                                                                                                                                                                                break label569;
                                                                                                                                                                                                                                             case 46:
                                                                                                                                                                                                                                                break label568;
                                                                                                                                                                                                                                             case 47:
                                                                                                                                                                                                                                                break label567;
                                                                                                                                                                                                                                             case 48:
                                                                                                                                                                                                                                                break label566;
                                                                                                                                                                                                                                             case 49:
                                                                                                                                                                                                                                                break label565;
                                                                                                                                                                                                                                             case 50:
                                                                                                                                                                                                                                                break label564;
                                                                                                                                                                                                                                             case 51:
                                                                                                                                                                                                                                                break label563;
                                                                                                                                                                                                                                             case 52:
                                                                                                                                                                                                                                                break label562;
                                                                                                                                                                                                                                             case 53:
                                                                                                                                                                                                                                                break label561;
                                                                                                                                                                                                                                             case 54:
                                                                                                                                                                                                                                                break label560;
                                                                                                                                                                                                                                             case 55:
                                                                                                                                                                                                                                                break label559;
                                                                                                                                                                                                                                             case 56:
                                                                                                                                                                                                                                                break label558;
                                                                                                                                                                                                                                             case 57:
                                                                                                                                                                                                                                                break label557;
                                                                                                                                                                                                                                             case 58:
                                                                                                                                                                                                                                                break label556;
                                                                                                                                                                                                                                             case 59:
                                                                                                                                                                                                                                                break label555;
                                                                                                                                                                                                                                             case 60:
                                                                                                                                                                                                                                                break label554;
                                                                                                                                                                                                                                             case 61:
                                                                                                                                                                                                                                                break label553;
                                                                                                                                                                                                                                             case 62:
                                                                                                                                                                                                                                                break label552;
                                                                                                                                                                                                                                             case 63:
                                                                                                                                                                                                                                                break label551;
                                                                                                                                                                                                                                             case 64:
                                                                                                                                                                                                                                                break label550;
                                                                                                                                                                                                                                             case 65:
                                                                                                                                                                                                                                                break label549;
                                                                                                                                                                                                                                             case 66:
                                                                                                                                                                                                                                                break label548;
                                                                                                                                                                                                                                             case 67:
                                                                                                                                                                                                                                                break label547;
                                                                                                                                                                                                                                             case 68:
                                                                                                                                                                                                                                                break label546;
                                                                                                                                                                                                                                             case 69:
                                                                                                                                                                                                                                                break label545;
                                                                                                                                                                                                                                             case 70:
                                                                                                                                                                                                                                                break label625;
                                                                                                                                                                                                                                             case 71:
                                                                                                                                                                                                                                                this.cmu = Integer.parseInt(
                                                                                                                                                                                                                                                   var4[1]
                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                                this.cmu = net.minecraft.src.a.A(
                                                                                                                                                                                                                                                   this.cmu,
                                                                                                                                                                                                                                                   0,
                                                                                                                                                                                                                                                   2
                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                             default:
                                                                                                                                                                                                                                                break label615;
                                                                                                                                                                                                                                          }
                                                                                                                                                                                                                                       case 14822482:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofRainSplash"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 29;
                                                                                                                                                                                                                                          break label585;
                                                                                                                                                                                                                                       case 105632714:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSky"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 36;
                                                                                                                                                                                                                                          break label578;
                                                                                                                                                                                                                                       case 185415995:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFogStart"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 2;
                                                                                                                                                                                                                                          break;
                                                                                                                                                                                                                                       case 250880325:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofDynamicFov"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 61;
                                                                                                                                                                                                                                          break label553;
                                                                                                                                                                                                                                       case 258889019:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedTerrain"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 27;
                                                                                                                                                                                                                                          break label587;
                                                                                                                                                                                                                                       case 371201226:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofPortalParticles"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 23;
                                                                                                                                                                                                                                          break label591;
                                                                                                                                                                                                                                       case 386394776:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSmoothBiomes"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 50;
                                                                                                                                                                                                                                          break label564;
                                                                                                                                                                                                                                       case 443006807:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofDroppedItems"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 11;
                                                                                                                                                                                                                                          break label603;
                                                                                                                                                                                                                                       case 638433103:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofBetterGrass"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 33;
                                                                                                                                                                                                                                          break label581;
                                                                                                                                                                                                                                       case 801100018:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofRenderRegions"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 59;
                                                                                                                                                                                                                                          break label555;
                                                                                                                                                                                                                                       case 835229608:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofRenderDistanceChunks"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          boolean var29 = false;
                                                                                                                                                                                                                                          break label613;
                                                                                                                                                                                                                                       case 898557605:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofDynamicLights"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 63;
                                                                                                                                                                                                                                          break label551;
                                                                                                                                                                                                                                       case 986092057:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofDrippingWaterLava"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 26;
                                                                                                                                                                                                                                          break label588;
                                                                                                                                                                                                                                       case 1018130555:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFastMath"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 69;
                                                                                                                                                                                                                                          break label545;
                                                                                                                                                                                                                                       case 1067606512:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedFire"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 15;
                                                                                                                                                                                                                                          break label599;
                                                                                                                                                                                                                                       case 1067777690:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedLava"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 14;
                                                                                                                                                                                                                                          break label600;
                                                                                                                                                                                                                                       case 1083837502:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofScreenshotSize"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 64;
                                                                                                                                                                                                                                          break label550;
                                                                                                                                                                                                                                       case 1224593547:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofChunkUpdatesDynamic"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 41;
                                                                                                                                                                                                                                          break label573;
                                                                                                                                                                                                                                       case 1295029297:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofVignette"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 39;
                                                                                                                                                                                                                                          break label575;
                                                                                                                                                                                                                                       case 1363867765:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofLagometer"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 30;
                                                                                                                                                                                                                                          break label584;
                                                                                                                                                                                                                                       case 1383538460:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCloudsHeight"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 9;
                                                                                                                                                                                                                                          break label605;
                                                                                                                                                                                                                                       case 1443692569:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofSwampColors"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 48;
                                                                                                                                                                                                                                          break label566;
                                                                                                                                                                                                                                       case 1455172021:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofFullscreenMode"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 68;
                                                                                                                                                                                                                                          break label546;
                                                                                                                                                                                                                                       case 1502138909:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofWeather"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 35;
                                                                                                                                                                                                                                          break label579;
                                                                                                                                                                                                                                       case 1603302235:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofRandomEntities"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 49;
                                                                                                                                                                                                                                          break label565;
                                                                                                                                                                                                                                       case 1691378805:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomEntityModels"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 65;
                                                                                                                                                                                                                                          break label549;
                                                                                                                                                                                                                                       case 1733734980:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofShowGlErrors"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 67;
                                                                                                                                                                                                                                          break label547;
                                                                                                                                                                                                                                       case 1940643516:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomFonts"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 51;
                                                                                                                                                                                                                                          break label563;
                                                                                                                                                                                                                                       case 1943554168:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofCustomItems"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 53;
                                                                                                                                                                                                                                          break label561;
                                                                                                                                                                                                                                       case 2141326235:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofAnimatedExplosion"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 18;
                                                                                                                                                                                                                                          break label596;
                                                                                                                                                                                                                                       case 2143768474:
                                                                                                                                                                                                                                          if (!var5.equals(
                                                                                                                                                                                                                                             "ofLazyChunkLoading"
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                             break label615;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          var6 = 58;
                                                                                                                                                                                                                                          break label556;
                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                    this.clB = Float.parseFloat(
                                                                                                                                                                                                                                       var4[1]
                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                                    if (this.clB
                                                                                                                                                                                                                                       < 0.2F
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                     {
                                                                                                                                                                                                                                       this.clB = 0.2F;
                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                    if (this.clB
                                                                                                                                                                                                                                       > 0.81F
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                     {
                                                                                                                                                                                                                                       this.clB = 0.8F;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    break label615;
                                                                                                                                                                                                                                 }

                                                                                                                                                                                                                                 this.cmt = Boolean.parseBoolean(
                                                                                                                                                                                                                                    var4[1]
                                                                                                                                                                                                                                 );
                                                                                                                                                                                                                                 break label615;
                                                                                                                                                                                                                              }

                                                                                                                                                                                                                              this.cms = Boolean.parseBoolean(
                                                                                                                                                                                                                                 var4[1]
                                                                                                                                                                                                                              );
                                                                                                                                                                                                                              bt.dCp = this.cms;
                                                                                                                                                                                                                              break label615;
                                                                                                                                                                                                                           }

                                                                                                                                                                                                                           this.cmg = var4[1];
                                                                                                                                                                                                                           break label615;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        this.cmA = Boolean.parseBoolean(
                                                                                                                                                                                                                           var4[1]
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        break label615;
                                                                                                                                                                                                                     }

                                                                                                                                                                                                                     this.cmz = Boolean.parseBoolean(
                                                                                                                                                                                                                        var4[1]
                                                                                                                                                                                                                     );
                                                                                                                                                                                                                     break label615;
                                                                                                                                                                                                                  }

                                                                                                                                                                                                                  this.cmy = Boolean.parseBoolean(
                                                                                                                                                                                                                     var4[1]
                                                                                                                                                                                                                  );
                                                                                                                                                                                                                  break label615;
                                                                                                                                                                                                               }

                                                                                                                                                                                                               this.cmB = Integer.parseInt(
                                                                                                                                                                                                                  var4[1]
                                                                                                                                                                                                               );
                                                                                                                                                                                                               this.cmB = net.minecraft.src.a.A(
                                                                                                                                                                                                                  this.cmB,
                                                                                                                                                                                                                  1,
                                                                                                                                                                                                                  4
                                                                                                                                                                                                               );
                                                                                                                                                                                                               break label615;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            this.cmx = Integer.parseInt(
                                                                                                                                                                                                               var4[1]
                                                                                                                                                                                                            );
                                                                                                                                                                                                            this.cmx = b(
                                                                                                                                                                                                               this.cmx,
                                                                                                                                                                                                               cnd
                                                                                                                                                                                                            );
                                                                                                                                                                                                            break label615;
                                                                                                                                                                                                         }

                                                                                                                                                                                                         this.cmw = Boolean.parseBoolean(
                                                                                                                                                                                                            var4[1]
                                                                                                                                                                                                         );
                                                                                                                                                                                                         break label615;
                                                                                                                                                                                                      }

                                                                                                                                                                                                      this.cmv = Boolean.parseBoolean(
                                                                                                                                                                                                         var4[1]
                                                                                                                                                                                                      );
                                                                                                                                                                                                      break label615;
                                                                                                                                                                                                   }

                                                                                                                                                                                                   this.clI = Boolean.parseBoolean(
                                                                                                                                                                                                      var4[1]
                                                                                                                                                                                                   );
                                                                                                                                                                                                   break label615;
                                                                                                                                                                                                }

                                                                                                                                                                                                this.clH = Boolean.parseBoolean(
                                                                                                                                                                                                   var4[1]
                                                                                                                                                                                                );
                                                                                                                                                                                                break label615;
                                                                                                                                                                                             }

                                                                                                                                                                                             this.clG = Boolean.parseBoolean(
                                                                                                                                                                                                var4[1]
                                                                                                                                                                                             );
                                                                                                                                                                                             break label615;
                                                                                                                                                                                          }

                                                                                                                                                                                          this.cmr = Boolean.parseBoolean(
                                                                                                                                                                                             var4[1]
                                                                                                                                                                                          );
                                                                                                                                                                                          break label615;
                                                                                                                                                                                       }

                                                                                                                                                                                       this.cmq = Boolean.parseBoolean(
                                                                                                                                                                                          var4[1]
                                                                                                                                                                                       );
                                                                                                                                                                                       break label615;
                                                                                                                                                                                    }

                                                                                                                                                                                    this.cmn = Boolean.parseBoolean(
                                                                                                                                                                                       var4[1]
                                                                                                                                                                                    );
                                                                                                                                                                                    break label615;
                                                                                                                                                                                 }

                                                                                                                                                                                 this.cmm = Boolean.parseBoolean(
                                                                                                                                                                                    var4[1]
                                                                                                                                                                                 );
                                                                                                                                                                                 break label615;
                                                                                                                                                                              }

                                                                                                                                                                              this.cmp = Boolean.parseBoolean(
                                                                                                                                                                                 var4[1]
                                                                                                                                                                              );
                                                                                                                                                                              break label615;
                                                                                                                                                                           }

                                                                                                                                                                           this.cml = Boolean.parseBoolean(
                                                                                                                                                                              var4[1]
                                                                                                                                                                           );
                                                                                                                                                                           break label615;
                                                                                                                                                                        }

                                                                                                                                                                        this.cmk = Boolean.parseBoolean(
                                                                                                                                                                           var4[1]
                                                                                                                                                                        );
                                                                                                                                                                        break label615;
                                                                                                                                                                     }

                                                                                                                                                                     this.cmj = Boolean.parseBoolean(
                                                                                                                                                                        var4[1]
                                                                                                                                                                     );
                                                                                                                                                                     break label615;
                                                                                                                                                                  }

                                                                                                                                                                  this.cmi = Boolean.parseBoolean(
                                                                                                                                                                     var4[1]
                                                                                                                                                                  );
                                                                                                                                                                  break label615;
                                                                                                                                                               }

                                                                                                                                                               this.cmh = Boolean.parseBoolean(
                                                                                                                                                                  var4[1]
                                                                                                                                                               );
                                                                                                                                                               break label615;
                                                                                                                                                            }

                                                                                                                                                            this.cmf = Boolean.parseBoolean(
                                                                                                                                                               var4[1]
                                                                                                                                                            );
                                                                                                                                                            break label615;
                                                                                                                                                         }

                                                                                                                                                         this.clU = Boolean.parseBoolean(
                                                                                                                                                            var4[1]
                                                                                                                                                         );
                                                                                                                                                         break label615;
                                                                                                                                                      }

                                                                                                                                                      this.clL = Integer.parseInt(
                                                                                                                                                         var4[1]
                                                                                                                                                      );
                                                                                                                                                      this.clL = net.minecraft.src.a.A(
                                                                                                                                                         this.clL,
                                                                                                                                                         1,
                                                                                                                                                         16
                                                                                                                                                      );
                                                                                                                                                      break label615;
                                                                                                                                                   }

                                                                                                                                                   this.clK = Integer.parseInt(
                                                                                                                                                      var4[1]
                                                                                                                                                   );
                                                                                                                                                   this.clK = net.minecraft.src.a.A(
                                                                                                                                                      this.clK,
                                                                                                                                                      0,
                                                                                                                                                      16
                                                                                                                                                   );
                                                                                                                                                   break label615;
                                                                                                                                                }

                                                                                                                                                this.cme = Boolean.parseBoolean(
                                                                                                                                                   var4[1]
                                                                                                                                                );
                                                                                                                                                this.RG();
                                                                                                                                                break label615;
                                                                                                                                             }

                                                                                                                                             this.cmd = Integer.parseInt(
                                                                                                                                                var4[1]
                                                                                                                                             );
                                                                                                                                             this.cmd = net.minecraft.src.a.A(
                                                                                                                                                this.cmd, 0, 2
                                                                                                                                             );
                                                                                                                                             break label615;
                                                                                                                                          }

                                                                                                                                          this.cmc = Boolean.parseBoolean(
                                                                                                                                             var4[1]
                                                                                                                                          );
                                                                                                                                          break label615;
                                                                                                                                       }

                                                                                                                                       this.cmb = Integer.parseInt(
                                                                                                                                          var4[1]
                                                                                                                                       );
                                                                                                                                       this.cmb = net.minecraft.src.a.A(
                                                                                                                                          this.cmb, 1, 5
                                                                                                                                       );
                                                                                                                                       break label615;
                                                                                                                                    }

                                                                                                                                    this.cma = Integer.parseInt(
                                                                                                                                       var4[1]
                                                                                                                                    );
                                                                                                                                    this.cma = net.minecraft.src.a.A(
                                                                                                                                       this.cma, 0, 2
                                                                                                                                    );
                                                                                                                                    break label615;
                                                                                                                                 }

                                                                                                                                 this.clZ = Boolean.parseBoolean(
                                                                                                                                    var4[1]
                                                                                                                                 );
                                                                                                                                 break label615;
                                                                                                                              }

                                                                                                                              this.clY = Boolean.parseBoolean(
                                                                                                                                 var4[1]
                                                                                                                              );
                                                                                                                              break label615;
                                                                                                                           }

                                                                                                                           this.clX = Boolean.parseBoolean(
                                                                                                                              var4[1]
                                                                                                                           );
                                                                                                                           break label615;
                                                                                                                        }

                                                                                                                        this.clW = Boolean.parseBoolean(var4[1]);
                                                                                                                        break label615;
                                                                                                                     }

                                                                                                                     this.cmo = Integer.parseInt(var4[1]);
                                                                                                                     this.cmo = net.minecraft.src.a.A(
                                                                                                                        this.cmo, 1, 3
                                                                                                                     );
                                                                                                                     break label615;
                                                                                                                  }

                                                                                                                  this.clR = Integer.parseInt(var4[1]);
                                                                                                                  this.clR = net.minecraft.src.a.A(
                                                                                                                     this.clR, 1, 3
                                                                                                                  );
                                                                                                                  break label615;
                                                                                                               }

                                                                                                               this.clS = Integer.parseInt(var4[1]);
                                                                                                               this.clS = net.minecraft.src.a.A(
                                                                                                                  this.clS, 40, 40000
                                                                                                               );
                                                                                                               break label615;
                                                                                                            }

                                                                                                            this.clV = Boolean.parseBoolean(var4[1]);
                                                                                                            break label615;
                                                                                                         }

                                                                                                         this.clT = Boolean.parseBoolean(var4[1]);
                                                                                                         break label615;
                                                                                                      }

                                                                                                      this.cmM = Boolean.parseBoolean(var4[1]);
                                                                                                      break label615;
                                                                                                   }

                                                                                                   this.cmS = Boolean.parseBoolean(var4[1]);
                                                                                                   break label615;
                                                                                                }

                                                                                                this.cmR = Boolean.parseBoolean(var4[1]);
                                                                                                break label615;
                                                                                             }

                                                                                             this.cmQ = Boolean.parseBoolean(var4[1]);
                                                                                             break label615;
                                                                                          }

                                                                                          this.cmP = Boolean.parseBoolean(var4[1]);
                                                                                          break label615;
                                                                                       }

                                                                                       this.cmO = Boolean.parseBoolean(var4[1]);
                                                                                       break label615;
                                                                                    }

                                                                                    this.cmN = Boolean.parseBoolean(var4[1]);
                                                                                    break label615;
                                                                                 }

                                                                                 this.cmL = Boolean.parseBoolean(var4[1]);
                                                                                 break label615;
                                                                              }

                                                                              this.cmK = Boolean.parseBoolean(var4[1]);
                                                                              break label615;
                                                                           }

                                                                           this.cmJ = Boolean.parseBoolean(var4[1]);
                                                                           break label615;
                                                                        }

                                                                        this.cmI = Boolean.parseBoolean(var4[1]);
                                                                        break label615;
                                                                     }

                                                                     this.cmH = Boolean.parseBoolean(var4[1]);
                                                                     break label615;
                                                                  }

                                                                  this.cmG = Boolean.parseBoolean(var4[1]);
                                                                  break label615;
                                                               }

                                                               this.cmF = Boolean.parseBoolean(var4[1]);
                                                               break label615;
                                                            }

                                                            this.cmE = Boolean.parseBoolean(var4[1]);
                                                            break label615;
                                                         }

                                                         this.cmD = Integer.parseInt(var4[1]);
                                                         this.cmD = net.minecraft.src.a.A(this.cmD, 0, 2);
                                                         break label615;
                                                      }

                                                      this.cmC = Integer.parseInt(var4[1]);
                                                      this.cmC = net.minecraft.src.a.A(this.cmC, 0, 2);
                                                      break label615;
                                                   }

                                                   this.clP = Integer.parseInt(var4[1]);
                                                   this.clP = net.minecraft.src.a.A(this.clP, 0, 3);
                                                   break label615;
                                                }

                                                this.clQ = Integer.parseInt(var4[1]);
                                                this.clQ = net.minecraft.src.a.A(this.clQ, 0, 2);
                                                break label615;
                                             }

                                             this.clO = Integer.parseInt(var4[1]);
                                             this.clO = b(this.clO, cnc);
                                             break label615;
                                          }

                                          this.clN = Float.parseFloat(var4[1]);
                                          this.clN = net.minecraft.src.a.F(this.clN, 0.0F, 1.0F);
                                          break label615;
                                       }

                                       this.clM = Integer.parseInt(var4[1]);
                                       this.clM = net.minecraft.src.a.A(this.clM, 0, 3);
                                       this.RD();
                                       break label615;
                                    }

                                    this.clJ = Float.parseFloat(var4[1]);
                                    this.clJ = net.minecraft.src.a.F(this.clJ, 0.0F, 1.0F);
                                    break label615;
                                 }

                                 this.clF = Boolean.parseBoolean(var4[1]);
                                 break label615;
                              }

                              this.clE = Boolean.parseBoolean(var4[1]);
                              break label615;
                           }

                           this.clD = Boolean.parseBoolean(var4[1]);
                           break label615;
                        }

                        this.clC = Integer.parseInt(var4[1]);
                        this.clC = net.minecraft.src.a.A(this.clC, 0, 3);
                        break label615;
                     }

                     this.clA = Integer.parseInt(var4[1]);
                     this.clA = net.minecraft.src.a.A(this.clA, 1, 3);
                     break label615;
                  }

                  this.bRR = Integer.parseInt(var4[1]);
                  this.bRR = net.minecraft.src.a.A(this.bRR, 2, 1024);
               }

               if (var4[0].equals("key_" + this.cnf.RU())) {
                  this.cnf.eb(Integer.parseInt(var4[1]));
               }
            } catch (Exception var7) {
               net.minecraft.src.a.fQ("Skipping bad option: " + var3);
               var7.printStackTrace();
            }
         }

         s.a(this.clj, new d[]{this.cnf});
         d.RO();
         var2.close();
      } catch (Exception var8) {
         net.minecraft.src.a.warn("Failed to load options");
         var8.printStackTrace();
      }
   }

   public void RC() {
      try {
         PrintWriter var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.cng), StandardCharsets.UTF_8));
         var1.println("ofFogType:" + this.clA);
         var1.println("ofFogStart:" + this.clB);
         var1.println("ofMipmapType:" + this.clC);
         var1.println("ofOcclusionFancy:" + this.clD);
         var1.println("ofSmoothFps:" + this.clE);
         var1.println("ofSmoothWorld:" + this.clF);
         var1.println("ofAoLevel:" + this.clJ);
         var1.println("ofClouds:" + this.clM);
         var1.println("ofCloudsHeight:" + this.clN);
         var1.println("ofTrees:" + this.clO);
         var1.println("ofDroppedItems:" + this.clQ);
         var1.println("ofRain:" + this.clP);
         var1.println("ofAnimatedWater:" + this.cmC);
         var1.println("ofAnimatedLava:" + this.cmD);
         var1.println("ofAnimatedFire:" + this.cmE);
         var1.println("ofAnimatedPortal:" + this.cmF);
         var1.println("ofAnimatedRedstone:" + this.cmG);
         var1.println("ofAnimatedExplosion:" + this.cmH);
         var1.println("ofAnimatedFlame:" + this.cmI);
         var1.println("ofAnimatedSmoke:" + this.cmJ);
         var1.println("ofVoidParticles:" + this.cmK);
         var1.println("ofWaterParticles:" + this.cmL);
         var1.println("ofPortalParticles:" + this.cmN);
         var1.println("ofPotionParticles:" + this.cmO);
         var1.println("ofFireworkParticles:" + this.cmP);
         var1.println("ofDrippingWaterLava:" + this.cmQ);
         var1.println("ofAnimatedTerrain:" + this.cmR);
         var1.println("ofAnimatedTextures:" + this.cmS);
         var1.println("ofRainSplash:" + this.cmM);
         var1.println("ofLagometer:" + this.clT);
         var1.println("ofShowFps:" + this.clV);
         var1.println("ofAutoSaveTicks:" + this.clS);
         var1.println("ofBetterGrass:" + this.clR);
         var1.println("ofConnectedTextures:" + this.cmo);
         var1.println("ofWeather:" + this.clW);
         var1.println("ofSky:" + this.clX);
         var1.println("ofStars:" + this.clY);
         var1.println("ofSunMoon:" + this.clZ);
         var1.println("ofVignette:" + this.cma);
         var1.println("ofChunkUpdates:" + this.cmb);
         var1.println("ofChunkUpdatesDynamic:" + this.cmc);
         var1.println("ofTime:" + this.cmd);
         var1.println("ofClearWater:" + this.cme);
         var1.println("ofAaLevel:" + this.clK);
         var1.println("ofAfLevel:" + this.clL);
         var1.println("ofProfiler:" + this.clU);
         var1.println("ofBetterSnow:" + this.cmf);
         var1.println("ofSwampColors:" + this.cmh);
         var1.println("ofRandomEntities:" + this.cmi);
         var1.println("ofSmoothBiomes:" + this.cmj);
         var1.println("ofCustomFonts:" + this.cmk);
         var1.println("ofCustomColors:" + this.cml);
         var1.println("ofCustomItems:" + this.cmp);
         var1.println("ofCustomSky:" + this.cmm);
         var1.println("ofShowCapes:" + this.cmn);
         var1.println("ofNaturalTextures:" + this.cmq);
         var1.println("ofEmissiveTextures:" + this.cmr);
         var1.println("ofLazyChunkLoading:" + this.clG);
         var1.println("ofRenderRegions:" + this.clH);
         var1.println("ofSmartAnimations:" + this.clI);
         var1.println("ofDynamicFov:" + this.cmv);
         var1.println("ofAlternateBlocks:" + this.cmw);
         var1.println("ofDynamicLights:" + this.cmx);
         var1.println("ofScreenshotSize:" + this.cmB);
         var1.println("ofCustomEntityModels:" + this.cmy);
         var1.println("ofCustomGuis:" + this.cmz);
         var1.println("ofShowGlErrors:" + this.cmA);
         var1.println("ofFullscreenMode:" + this.cmg);
         var1.println("ofFastMath:" + this.cms);
         var1.println("ofFastRender:" + this.cmt);
         var1.println("ofTranslucentBlocks:" + this.cmu);
         var1.println("key_" + this.cnf.RU() + ":" + this.cnf.cO());
         var1.close();
      } catch (Exception var2) {
         net.minecraft.src.a.warn("Failed to save options");
         var2.printStackTrace();
      }
   }

   private void RD() {
      switch (this.clM) {
         case 1:
            this.cjU = 1;
            break;
         case 2:
            this.cjU = 2;
            break;
         case 3:
            this.cjU = 0;
            break;
         default:
            if (this.bab) {
               this.cjU = 2;
            } else {
               this.cjU = 1;
            }
      }
   }

   public void RE() {
      this.bRR = 8;
      this.cjQ = true;
      this.cjR = false;
      this.cjT = (int)c.cnp.RL();
      this.cke = false;
      this.RF();
      this.ccH = 4;
      this.bab = true;
      this.cjV = 2;
      this.cjU = 2;
      this.clt = 70.0F;
      this.clu = 0.0F;
      this.clw = 2;
      this.clx = 0;
      this.ckp = true;
      this.ckf = false;
      this.clz = false;
      this.clA = 1;
      this.clB = 0.8F;
      this.clC = 0;
      this.clD = false;
      this.clI = false;
      this.clE = false;
      net.minecraft.src.a.apw();
      this.clF = net.minecraft.src.a.apx();
      this.clG = false;
      this.clH = false;
      this.cms = false;
      this.cmt = false;
      this.cmu = 0;
      this.cmv = true;
      this.cmw = true;
      this.cmx = 3;
      this.cmB = 1;
      this.cmy = true;
      this.cmz = true;
      this.cmA = false;
      this.clJ = 1.0F;
      this.clK = 0;
      this.clL = 1;
      this.clM = 0;
      this.clN = 0.0F;
      this.clO = 0;
      this.clP = 0;
      this.clR = 3;
      this.clS = 4000;
      this.clT = false;
      this.clV = false;
      this.clU = false;
      this.clW = true;
      this.clX = true;
      this.clY = true;
      this.clZ = true;
      this.cma = 0;
      this.cmb = 1;
      this.cmc = false;
      this.cmd = 0;
      this.cme = false;
      this.cmf = false;
      this.cmg = "Default";
      this.cmh = true;
      this.cmi = true;
      this.cmj = true;
      this.cmk = true;
      this.cml = true;
      this.cmp = true;
      this.cmm = true;
      this.cmn = true;
      this.cmo = 2;
      this.cmq = false;
      this.cmr = true;
      this.cmC = 0;
      this.cmD = 0;
      this.cmE = true;
      this.cmF = true;
      this.cmG = true;
      this.cmH = true;
      this.cmI = true;
      this.cmJ = true;
      this.cmK = true;
      this.cmL = true;
      this.cmM = true;
      this.cmN = true;
      this.cmO = true;
      this.cmP = true;
      this.cmQ = true;
      this.cmR = true;
      this.cmS = true;
      ah.iM("OFF");
      ah.eGy = 0;
      ah.aGj();
      ah.aFK();
      this.RG();
      this.P.Bl();
      this.Rw();
   }

   public void RF() {
      try {
         Display.setVSyncEnabled(this.cke);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   private void RG() {
      if (net.minecraft.src.a.BR()) {
         net.minecraft.src.a.drz = true;
      }

      h.a(this, this.P.bkd);
   }

   public void ay(boolean var1) {
      int var2 = var1 ? 0 : 2;
      this.cmC = var2;
      this.cmD = var2;
      this.cmE = var1;
      this.cmF = var1;
      this.cmG = var1;
      this.cmH = var1;
      this.cmI = var1;
      this.cmJ = var1;
      this.cmK = var1;
      this.cmL = var1;
      this.cmM = var1;
      this.cmN = var1;
      this.cmO = var1;
      this.cmP = var1;
      this.clx = var1 ? 0 : 2;
      this.cmQ = var1;
      this.cmR = var1;
      this.cmS = var1;
   }

   private static int a(int var0, int[] var1) {
      int var2 = c(var0, var1);
      if (var2 < 0) {
         return var1[0];
      } else {
         if (++var2 >= var1.length) {
            var2 = 0;
         }

         return var1[var2];
      }
   }

   private static int b(int var0, int[] var1) {
      int var2 = c(var0, var1);
      return var2 < 0 ? var1[0] : var0;
   }

   private static int c(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return var2;
         }
      }

      return -1;
   }
}
