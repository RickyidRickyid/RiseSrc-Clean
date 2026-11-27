package hackclient.rise;

import com.google.gson.Gson;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.lang.Character.UnicodeScript;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.s;
import net.minecraft.util.v;
import org.json.JSONArray;
import org.json.JSONObject;

@gl
@gm(
   aliases = {"module.other.spotify.name"},
   description = "module.other.spotify.description",
   category = Category.RENDER
)
public class SpotifyModule extends gj {
   private final BooleanModeValue Yw = new BooleanModeValue("Music Service", this).add(new SubMode("Cider")).add(new SubMode("Spotify")).cr("Cider");
   public final DragValue Yx = new DragValue("Position", this, new Vector2d(200.0, 200.0));
   private final NumberValue Yy = new NumberValue("Refresh Ticks", this, 10, 1, 20, 1);
   private final BooleanValue Yz = new BooleanValue("Debug", this, false);
   private final BooleanValue YA = new BooleanValue("Show Lyrics (Spotify)", this, true);
   private final NumberValue YB = new NumberValue("Lyric Lines", this, 1, 1, 12, 1);
   private final BooleanModeValue YC = new BooleanModeValue("Lyrics Provider", this)
      .add(new SubMode("LRCLIB"))
      .add(new SubMode("TTML (Apple-style)"))
      .add(new SubMode("Enhanced LRC (word-timed)"))
      .add(new SubMode("Custom"))
      .cr("LRCLIB");
   private final StringValue YD = new StringValue(
      "Lyrics Endpoint URL", this, "", () -> !"Spotify".equals(this.Yw.xq().getName()) || "LRCLIB".equals(this.YC.xq().getName())
   );
   private final StringValue YE = new StringValue(
      "Lyrics Endpoint Header", this, "", () -> !"Spotify".equals(this.Yw.xq().getName()) || "LRCLIB".equals(this.YC.xq().getName())
   );
   private final BooleanValue YF = new BooleanValue("Karaoke Fill", this, true);
   private final NumberValue YG = new NumberValue("Karaoke Speed (x)", this, 1.25, 0.25, 3.0, 0.05);
   public String YH = "";
   public String YI = "Loading...";
   public String YJ = "Loading...";
   public String YK;
   public String YL = "1:43";
   public String YM = "2:56";
   public String YN;
   private String YO = "";
   public int YP = 1;
   public int YQ = 1;
   public int hV = 0;
   public int YR = -1;
   public gc YS = gc.ku;
   public static boolean YT = false;
   public final File YU = new File(agb.aKM, "data");
   private static final String YV = "spotify.json";
   private float YW = 0.0F;
   private final float YX = 105.0F;
   private boolean YY = false;
   private boolean YZ = false;
   private volatile boolean Za = false;
   private volatile boolean Zb = false;
   private volatile List<sr> Zc = new ArrayList<>();
   private volatile List<String> Zd = new ArrayList<>();
   private int Ze = -1;
   private long Zf = System.currentTimeMillis();
   private int Zg = -1;
   private long Zh = 0L;
   private long Zi = 0L;
   private static final int Zj = 260;
   private static final int Zk = 120;
   private static final int Zl = 0;
   private static final int Zm = 11;
   private static final int Zn = 13;
   private static final int Zo = 14;
   private float Zp = 0.0F;
   private float Zq = 0.0F;
   private long Zr = System.currentTimeMillis();
   private static final float Zs = 20.0F;
   private static final int Zt = 0;
   private float Zu;
   private float Zv;
   private float Zw;
   private boolean Zx = true;
   private static final float Zy = 25.0F;
   private static final float Zz = 6.5F;
   private long ZA = -1L;
   private float ZB = 0.0F;
   private static final int ZC = 520;
   private volatile boolean ZD = false;
   private Thread ZE;
   private volatile boolean ZF = false;
   private volatile String ZG = "";
   private volatile String ZH = "";
   private volatile long ZI = 0L;
   private volatile long ZJ = 0L;
   private final net.minecraft.client.d ZK = net.minecraft.client.d.BL();
   private static final int ZL = 4000;
   private static final int ZM = 6000;
   private static final String ZN = "RiseClient/SpotifyModule";
   private volatile String ZO = "";
   private volatile boolean ZP = false;
   private volatile BufferedImage ZQ = null;
   private volatile String ZR = "";
   private volatile long ZS = -1L;
   private volatile long ZT = 0L;
   private volatile long ZU = 0L;
   private volatile int ZV = 0;
   private static final long ZW = 1500L;
   private static final int ZX = 3;
   private volatile long ZY = -1L;
   private volatile long ZZ = -1L;
   private volatile String aaa = "";
   private float aab = 0.0F;
   private int aac = -1;
   private long aad = System.currentTimeMillis();
   private int aae = 0;
   private static final int aaf = 600;
   private static final float aag = 2.0F;
   private static final float aah = 6.0F;
   private static final int aai = 260;
   private static final float aaj = 8.0F;
   private long aak = 0L;
   private float aal = 0.0F;
   @EventLink
   public final dk<ft> aam = var1 -> {
      if (this.Yz.xq()) {
         ChatUtil.b("Song: " + this.YI);
      }

      int var2 = this.iz();
      int var3 = 0;
      if (this.Zb && this.Ze >= 0 && this.Ze < this.Zc.size()) {
         var3 = this.Zc.get(this.Ze).aay ? 60 : 90;
      }

      int var4 = var2 + var3;
      this.B(var4);
      this.YL = String.format("%d:%02d", var2 / 1000 / 60, var2 / 1000 % 60);
      this.YM = String.format("%d:%02d", this.YP / 1000 / 60, this.YP / 1000 % 60);
      boolean var5 = this.YA.xq() && this.Za;
      boolean var6 = var5 && this.Ze < 0;
      float var8 = var6 ? 18.0F : 18.0F;
      double var9 = this.Yx.aKs.getX() - 25.0;
      int var11;
      if (var5 && this.Ze >= 0 && var9 > 0.0) {
         byte var12 = 17;
         float var13 = 1.0F;
         var var14 = this.a(this.A(this.Ze), var9, var12, var13);
         var11 = Math.max(0, var14.size() - 1);
      } else {
         var11 = 0;
      }

      float var25 = var6 ? 56.0F : 65.0F;
      int var26 = Math.max(2, this.YB.xq().intValue());
      float var27 = this.im();
      int var15 = 0;
      if (var5) {
         int var16 = this.iu();
         int var17 = var26 + var11;
         var15 = Math.min(Math.max(1, var16), var17);
      }

      float var28 = var5 ? 14.0F + var27 * (float)var15 + var8 : 0.0F;
      float var29 = var25 + var28;
      long var18 = System.currentTimeMillis();
      if (this.Zx) {
         this.Zu = this.Zv = var29;
         this.Zx = false;
      }

      if (Math.abs(var29 - this.Zu) > 0.5F) {
         this.Zu = var29;
         this.ZA = var18;
         this.ZB = (float)this.a((int)(Math.abs(this.Zu - this.Zv) * 0.25F), 6, 22);
      }

      float var20 = (float)(var18 - this.Zr) / 1000.0F;
      this.Zr = var18;
      float var21 = 25.0F * (this.Zu - this.Zv) - 6.5F * this.Zw;
      this.Zw += var21 * var20;
      this.Zv = this.Zv + this.Zw * var20;
      this.Yx.o(new Vector2d(180.0, (double)this.Zv));
      double var22 = this.Yx.atb.getX() + 65.0;
      Color var24 = this.sj().so();
      this.b(gh.kW).c(() -> RenderUtil.c(this.Yx.atb.getX(), this.Yx.atb.getY(), this.Yx.aKs.getX(), this.Yx.aKs.getY(), 10.0, Color.BLACK));
      this.b(gh.kV).c(() -> {
         RenderUtil.a(this.Yx.atb.getX(), this.Yx.atb.getY(), this.Yx.aKs.getX(), this.Yx.aKs.getY(), 11.0, var24, var24, false);
         RenderUtil.a(var22, this.Yx.atb.getY() + 45.0, (double)var2 * 100.0 / (double)Math.max(1, this.YP), 6.0, 3.0, this.sj().sk(), this.sj().sl(), true);
      });
      this.b(gh.kX)
         .c(
            () -> {
               float var10 = 10.0F;
               if (this.ZA > 0L) {
                  float var11x = (float)(var18 - this.ZA) / 520.0F;
                  if (var11x < 1.0F) {
                     var10 += (1.0F - this.k(var11x)) * 2.0F;
                  }
               }

               double var10000 = this.Yx.atb.getX();
               double var10001 = this.Yx.atb.getY();
               double var10002 = this.Yx.aKs.getX();
               double var10003 = this.Yx.aKs.getY();
               double var10004 = (double)var10;
               this.sj();
               Color var10005 = aef.su();
               this.sj();
               RenderUtil.a(var10000, var10001, var10002, var10003, var10004, var10005, aef.su(), false);
               float var77 = this.d(this.YI, 20);
               float var12x = this.d(this.YJ, 16);
               this.YY = var77 > 105.0F;
               this.YZ = var12x > 105.0F;
               if (!this.YY && !this.YZ) {
                  this.YW = 0.0F;
               } else {
                  this.YW += 0.1F;
                  float var13x = Math.max(var77, var12x);
                  if (this.YW > var13x) {
                     this.YW = -100.0F;
                  }
               }

               this.a(this.YI, var22, this.Yx.atb.getY() + 15.0, 20, this.YY);
               this.a(this.YJ, var22, this.Yx.atb.getY() + 30.0, 16, this.YZ);
               this.iv();
               if (this.YR == -1 && this.YK != null && !this.YK.isEmpty()) {
                  this.a(this.YK, this.ZT);
               }

               if (this.YR != -1) {
                  RenderUtil.a(this.YR, (float)this.Yx.atb.getX() + 12.5F, (float)(this.Yx.atb.getY() + 10.0), 42.5F, 42.5F, Color.WHITE);
               }

               var10001 = this.Yx.atb.getY() + 45.0;
               var10002 = this.Yx.aKs.getX() - 75.0;
               this.sj();
               RenderUtil.c(var22, var10001, var10002, 6.0, 3.0, aef.su());
               RenderUtil.a(
                  var22,
                  this.Yx.atb.getY() + 45.0,
                  (double)var2 * (this.Yx.aKs.getX() - 75.0) / (double)Math.max(1, this.YP),
                  6.0,
                  3.0,
                  this.sj().k(new Vector2d(var22, 0.0)),
                  this.sj().k(new Vector2d(var22 + this.Yx.aKs.getX() - 150.0, 0.0)),
                  false
               );
               double var78 = var22 + this.Yx.aKs.getX() - 75.0;
               double var15x = (double)this.d(this.YM, 13);
               this.a(this.YL + " / ", var78 - var15x, this.Yx.atb.getY() + 38.5, 13, new Color(255, 255, 255, 128).getRGB());
               this.a(this.YM, var78, this.Yx.atb.getY() + 38.5, 13, new Color(255, 255, 255, 48).getRGB());
               if (var5) {
                  double var17x = this.Yx.atb.getX() + 12.5;
                  double var19 = this.Yx.atb.getX() + this.Yx.aKs.getX() - 12.5;
                  double var21x = var19 - var17x;
                  double var23 = this.Yx.atb.getY() + 10.0 + 42.5;
                  double var25x = this.Yx.atb.getY() + 45.0 + 6.0;
                  double var27x = Math.max(var23, var25x) + (double)(var6 ? 8.0F : 12.0F);
                  float var29x = 1.0F;
                  if (this.ZA > 0L) {
                     float var30 = (float)(var18 - this.ZA) / 520.0F;
                     if (var30 < 1.0F) {
                        var29x = this.k(Math.max(0.0F, Math.min(1.0F, var30)));
                     }
                  }

                  int var79 = (int)(128.0F * var29x);
                  this.a("Lyrics", (float)var17x, (double)((float)var27x), 12, new Color(255, 255, 255, var79).getRGB());
                  int var31 = this.iu();
                  int var32 = Math.max(2, this.YB.xq().intValue());
                  int var33 = Math.max(0, var31 - var32);
                  int var34 = Math.max(0, (var32 - 1) / 2);
                  int var35 = this.Ze >= 0 ? this.a(this.Ze - var34, 0, var33) : 0;
                  this.Zp = (float)var35;
                  float var36 = Math.min(1.0F, var20 * 20.0F);
                  this.Zq = this.Zq + (this.Zp - this.Zq) * var36;
                  int var37 = Math.max(0, Math.min(Math.max(0, var31 - 1), (int)Math.floor((double)this.Zq)));
                  float var38 = this.Zq - (float)var37;
                  float var39 = (float)(var27x + (double)(var6 ? 12.0F : 12.0F));
                  float var40 = this.im();
                  int var41 = var32 + var11;
                  double var42 = var17x;
                  double var44 = (double)(var39 - 2.0F);
                  double var46 = var21x;
                  double var48 = (double)(var40 * (float)var41 + 2.0F + 4.0F + (var6 ? 3.0F : 5.0F));
                  ajg.ii();
                  RenderUtil.g(var17x, var44, var21x, var48);
                  float var50 = var39 - var38 * var40;
                  int var51 = var32 + 2;
                  float var52 = this.iA();

                  for (int var53 = var37; var53 < var31 && var51 > 0; var53++) {
                     boolean var54 = this.Ze >= 0 && var53 == this.Ze;
                     boolean var55 = this.Zg >= 0 && var53 == this.Zg;
                     int var56 = var54 ? 14 : 13;
                     int var57 = var54 ? 17 : 16;
                     float var58 = (float)var56;
                     int var59 = 160;
                     float var60 = 0.0F;
                     if (var54) {
                        var58 = 13.0F + (float)(var57 - 13) * var52;
                        var59 = (int)(180.0F + 75.0F * var52);
                        var60 = (1.0F - var52) * 2.0F;
                     } else if (var55) {
                        var58 = 14.0F + -1.0F * var52;
                        var59 = (int)(255.0F - 95.0F * var52);
                        var60 = var52 * 2.0F;
                     }

                     var59 = this.a((int)((float)var59 * var29x), 0, 255);
                     String var61 = this.A(var53);
                     int var62 = Math.max(11, Math.round(var58));
                     float var63 = var58 / (float)Math.max(1, var62);
                     var var64 = this.a(var61, var21x, var62, var63);
                     if (var54) {
                        float var81 = 0.0F;

                        for (String var84 : var64) {
                           var81 += this.a(var84, var62, var63);
                        }

                        sr var85 = this.Zb && var53 < this.Zc.size() ? this.w(var53) : null;
                        float var83;
                        if (this.YF.xq() && var85 != null) {
                           var83 = this.a(var85, var53, var2, var62, var63, var81);
                        } else {
                           var83 = 0.0F;
                        }

                        float var68 = this.a(var53, var83, var81, var2);
                        float var69 = var68;

                        for (String var71 : var64) {
                           float var72 = this.a(var71, var62, var63);
                           float var73 = this.b(var71, var62, var63);
                           int var74 = new Color(255, 255, 255, Math.max(100, (int)(140.0F * Math.max(var52, 0.6F)))).getRGB();
                           this.a(var71, (float)var17x, var50 + var60, var62, var63, var74);
                           float var75 = Math.max(0.0F, Math.min(var69, var72));
                           if (var75 > 0.0F) {
                              int var76 = new Color(255, 255, 255, 255).getRGB();
                              RenderUtil.g(var17x, (double)(var50 + var60 - 2.0F), (double)var75, (double)(var73 + 4.0F));
                              this.a(var71, (float)var17x, var50 + var60, var62, var63, var76);
                              RenderUtil.g(var42, var44, var46, var48);
                           } else if (!this.YF.xq()) {
                              int var86 = new Color(255, 255, 255, 255).getRGB();
                              this.a(var71, (float)var17x, var50 + var60, var62, var63, var86);
                           }

                           var69 -= var72;
                           var50 += var73 + 2.0F;
                        }

                        var51--;
                     } else {
                        for (String var66 : var64) {
                           float var67 = this.b(var66, var62, var63);
                           this.a(var66, (float)var17x, var50 + var60, var62, var63, new Color(255, 255, 255, var59).getRGB());
                           var50 += var67 + 2.0F;
                        }

                        var51--;
                     }

                     if ((double)var50 > var44 + var48) {
                        break;
                     }
                  }

                  ajg.disable();
               }

               if (this.Yw.xq().getName().equals("Spotify") && (this.YH == null || this.YH.isEmpty()) && !this.ZF) {
               }
            }
         );
   };
   @EventLink
   public final dk<Event_ff> aan = var1 -> this.hV++;

   private File il() {
      return new File(this.YU, "spotify.json");
   }

   private Map<String, String> aS() {
      File var1 = this.il();
      Object var2 = new HashMap();
      if (var1.exists()) {
         try (FileReader var3 = new FileReader(var1)) {
            var2 = (Map)new Gson().fromJson(var3, Map.class);
         } catch (IOException var8) {
            var8.printStackTrace();
         }
      }

      return (Map<String, String>)var2;
   }

   private float im() {
      float var1 = this.e("Ay", 13) + 3.0F;
      float var2 = this.e("Ay", 17) + 0.0F;
      return Math.max(var1, var2);
   }

   private void in() {
      File var1 = this.il();
      long var2 = var1.exists() ? var1.lastModified() : 0L;
      if (var2 != this.ZI) {
         this.ZI = var2;
         String var4 = this.ZG;
         String var5 = this.ZH;
         var var6 = this.aS();
         this.ZG = String.valueOf(var6.getOrDefault("client_id", ""));
         this.ZH = String.valueOf(var6.getOrDefault("client_secret", ""));
         boolean var7 = !Objects.equals(var4, this.ZG) || !Objects.equals(var5, this.ZH);
         if (var7) {
            ChatUtil.b("Spotify credentials updated. Re-auth will be requested.");
            this.YH = "";
         }
      }
   }

   private boolean io() {
      return this.ZG != null && !this.ZG.isEmpty() && this.ZH != null && !this.ZH.isEmpty();
   }

   private void ip() {
      if ("Spotify".equals(this.Yw.xq().getName())) {
         if (!this.ZF) {
            boolean var1 = this.YH == null || this.YH.isEmpty() || this.ZJ > 0L;
            if (var1 && this.io()) {
               this.iy();
               this.ZJ = 0L;
            }
         }
      }
   }

   private float iq() {
      return this.e("Ay", 13) + 2.0F;
   }

   private boolean C(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (int var2 = 0; var2 < var1.length(); var2 += Character.charCount(var1.codePointAt(var2))) {
            int var3 = var1.codePointAt(var2);
            if (var3 > 127) {
               UnicodeScript var4 = UnicodeScript.of(var3);
               if (var4 != UnicodeScript.HAN
                  && var4 != UnicodeScript.CYRILLIC
                  && var4 != UnicodeScript.HIRAGANA
                  && var4 != UnicodeScript.KATAKANA
                  && var4 != UnicodeScript.HANGUL
                  && var4 != UnicodeScript.LATIN
                  && var4 != UnicodeScript.COMMON
                  && var4 != UnicodeScript.INHERITED) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private float v(int var1) {
      return (float)var1 / 9.0F;
   }

   private float d(String var1, int var2) {
      if (this.C(var1)) {
         RiseFontRenderer var3 = this.ZK.fontRendererObj;
         return (float)var3.bQ(var1) * this.v(var2);
      } else {
         return (float)gc.ku.a(var2, ge.kJ).bQ(var1);
      }
   }

   private float e(String var1, int var2) {
      if (this.C(var1)) {
         RiseFontRenderer var3 = this.ZK.fontRendererObj;
         return (float)RiseFontRenderer.aLi * this.v(var2);
      } else {
         return gc.ku.a(var2, ge.kJ).tZ();
      }
   }

   private void a(String var1, float var2, double var3, int var5, int var6) {
      if (this.C(var1)) {
         RiseFontRenderer var7 = this.ZK.fontRendererObj;
         GlStateManager.KH();
         GlStateManager.j(var2, (float)var3, 0.0F);
         float var8 = this.v(var5 - 2);
         GlStateManager.i(var8, var8, 1.0F);
         var7.b(var1, 0.0, 0.0, var6, true);
         GlStateManager.KI();
      } else {
         gc.ku.a(var5, ge.kJ).a(var1, (double)var2, (double)((float)var3), var6);
      }
   }

   private void a(String var1, double var2, double var4, int var6, int var7) {
      float var8 = this.d(var1, var6);
      this.a(var1, (float)(var2 - (double)var8), var4, var6, var7);
   }

   private void a(String var1, double var2, double var4, int var6, boolean var7) {
      float var8 = this.e(var1, var6);
      if (var7) {
         ajg.ii();
         RenderUtil.g(this.Yx.atb.getX() + 65.0, var4 - 2.0, 105.0, (double)(var8 + 2.0F));
         this.a(var1, (float)(var2 - (double)this.YW), var4, var6, new Color(255, 255, 255, var6 == 20 ? 255 : 128).getRGB());
         ajg.disable();
      } else {
         this.a(var1, (float)var2, var4, var6, new Color(255, 255, 255, var6 == 20 ? 255 : 128).getRGB());
      }
   }

   private float f(String var1, int var2) {
      return this.d(var1, var2);
   }

   private float g(String var1, int var2) {
      return this.e(var1, var2);
   }

   private float a(String var1, int var2, float var3) {
      return this.f(var1, var2) * var3;
   }

   private float b(String var1, int var2, float var3) {
      return this.g(var1, var2) * var3;
   }

   private List<String> a(String var1, double var2, int var4, float var5) {
      var var6 = new ArrayList();
      String[] var7 = var1.split(" ");
      String var8 = "";

      for (String var12 : var7) {
         String var13 = var8.isEmpty() ? var12 : var8 + " " + var12;
         if ((double)this.a(var13, var4, var5) <= var2) {
            var8 = var13;
         } else {
            if (!var8.isEmpty()) {
               var6.add(var8);
            }

            var8 = var12;
         }
      }

      if (!var8.isEmpty()) {
         var6.add(var8);
      }

      return var6;
   }

   private void a(String var1, float var2, float var3, int var4, float var5, int var6) {
      if (this.C(var1)) {
         RiseFontRenderer var7 = this.ZK.fontRendererObj;
         GlStateManager.KH();
         GlStateManager.j(var2, var3, 0.0F);
         float var8 = this.v(var4) * var5 / 1.5F;
         GlStateManager.i(var8, var8, 1.0F);
         var7.b(var1, 0.0, 0.0, var6, true);
         GlStateManager.KI();
      } else {
         GlStateManager.KH();
         GlStateManager.j(var2, var3, 0.0F);
         GlStateManager.i(var5, var5, 1.0F);
         gc.ku.a(var4, ge.kJ).a(var1, 0.0, 0.0, var6);
         GlStateManager.KI();
      }
   }

   private float a(int var1, int var2) {
      if (this.Zb && var1 >= 0 && var1 < this.Zc.size()) {
         int var3 = this.Zc.get(var1).aav;
         int var4 = var1 + 1 < this.Zc.size() ? this.Zc.get(var1 + 1).aav : this.YP;
         if (var4 <= var3) {
            return 1.0F;
         } else {
            float var5 = (float)(var2 - var3) / (float)(var4 - var3);
            if (var5 < 0.0F) {
               return 0.0F;
            } else {
               return var5 > 1.0F ? 1.0F : var5;
            }
         }
      } else {
         return -1.0F;
      }
   }

   private sr w(int var1) {
      if (this.Zb && var1 >= 0 && var1 < this.Zc.size()) {
         sr var2 = this.Zc.get(var1);
         if (var2.aax == null || var2.aax.isEmpty()) {
            int var3 = var1 + 1 < this.Zc.size() ? this.Zc.get(var1 + 1).aav : this.YP;
            var2.aax = this.a(var2.aaw, var2.aav, var3);
         }

         return var2;
      } else {
         return null;
      }
   }

   private float a(sr var1, int var2, int var3, int var4, float var5, float var6) {
      if (var1 == null) {
         return 0.0F;
      } else if (var1.aax != null && !var1.aax.isEmpty()) {
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var1.aax.size(); var8++) {
            st var9 = var1.aax.get(var8);
            float var10 = this.a(var9.aaB, var4, var5);
            if (var3 < var9.aaD) {
               if (var3 > var9.aaC) {
                  int var11 = Math.max(1, var9.aaD - var9.aaC);
                  float var12 = (float)(var3 - var9.aaC) / (float)var11;
                  var7 += var10 * Math.max(0.0F, Math.min(1.0F, var12));
               }
               break;
            }

            var7 += var10;
         }

         if (var7 < 0.0F) {
            var7 = 0.0F;
         }

         if (var7 > var6) {
            var7 = var6;
         }

         return var7;
      } else {
         return var6 * this.a(var2, var3);
      }
   }

   private float a(int var1, float var2, float var3, int var4) {
      long var5 = System.currentTimeMillis();
      if (var1 != this.aac) {
         this.aac = var1;
         this.aab = 0.0F;
         this.aad = var5;
         this.aae = var4;
         this.aak = var5 + 260L;
         this.aal = var2;
         return this.a(var2, 0.0F, var3);
      } else if (var4 + 600 < this.aae) {
         this.aab = this.a(var2, 0.0F, var3);
         this.aad = var5;
         this.aae = var4;
         this.aak = var5 + 260L;
         this.aal = var2;
         return this.aab;
      } else {
         float var7 = Math.max(0.0F, (float)(var5 - this.aad) / 1000.0F);
         this.aad = var5;
         if (var2 - this.aal > 6.0F) {
            this.aak = var5 + 260L;
         }

         this.aal = var2;
         float var8 = this.a(var1, var3) * this.YG.xq().floatValue();
         if (var5 < this.aak) {
            var8 *= 8.0F;
         }

         if (var2 > this.aab) {
            float var9 = var8 * var7;
            if (var2 - this.aab >= var3 * 0.25F) {
               this.aab = var2;
            } else if (var2 - this.aab <= 2.0F) {
               this.aab = var2;
            } else {
               this.aab = Math.min(var2, this.aab + Math.max(0.75F, var9));
            }
         }

         this.aab = this.a(this.aab, 0.0F, var3);
         this.aae = var4;
         return this.aab;
      }
   }

   private float a(int var1, float var2) {
      int var3 = this.x(var1);
      int var4 = this.y(var1);
      int var5 = Math.max(60, var4 - var3);
      return var2 * 1000.0F / (float)var5;
   }

   private int x(int var1) {
      if (this.Zb && var1 >= 0 && var1 < this.Zc.size()) {
         return this.Zc.get(var1).aav;
      } else {
         int var2 = Math.max(1, this.Zd.size());
         double var3 = (double)var1 / (double)var2;
         return (int)Math.round((double)this.YP * var3);
      }
   }

   private int y(int var1) {
      if (this.Zb) {
         return var1 + 1 < this.Zc.size() ? this.Zc.get(var1 + 1).aav : this.YP;
      } else {
         int var2 = Math.max(1, this.Zd.size());
         double var3 = (double)(var1 + 1) / (double)var2;
         return (int)Math.round((double)this.YP * var3);
      }
   }

   private float a(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public void ir() {
      try {
         long var1 = System.nanoTime();
         URL var3 = new URL("http://localhost:10767/api/v1/playback/now-playing");
         HttpURLConnection var4 = (HttpURLConnection)var3.openConnection();
         var4.setRequestMethod("GET");
         var4.setRequestProperty("Content-Type", "application/json");
         var4.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var4.setConnectTimeout(4000);
         var4.setReadTimeout(6000);

         try (Scanner var5 = new Scanner(var4.getInputStream()).useDelimiter("\\A")) {
            JSONObject var6 = new JSONObject(var5.hasNext() ? var5.next() : "");
            if (var6.getString("status").equals("ok")) {
               JSONObject var7 = var6.getJSONObject("info");
               this.YI = var7.getString("name");
               this.YJ = var7.getString("artistName");
               this.YP = var7.getInt("durationInMillis");
               this.YK = var7.getJSONObject("artwork").getString("url").replace("{w}x{h}", "600x600");
               this.YQ = (int)((double)this.YP - var7.getDouble("remainingTime") * 1000.0);
               long var8 = (System.nanoTime() - var1) / 1000000L;
               long var10 = Math.min(150L, Math.max(0L, var8 / 2L));
               this.Zf = System.currentTimeMillis() - var10;
            }
         }
      } catch (SocketException var14) {
         if (this.Yz.xq()) {
            ChatUtil.c("Cider connection issue: " + var14.getMessage());
         }
      } catch (Exception var15) {
      }
   }

   public void is() {
      try {
         long var1 = System.nanoTime();
         URL var3 = new URL("https://api.spotify.com/v1/me/player?market=US");
         HttpURLConnection var4 = (HttpURLConnection)var3.openConnection();
         var4.setRequestMethod("GET");
         var4.addRequestProperty("Authorization", "Bearer " + this.YH);
         var4.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var4.setConnectTimeout(4000);
         var4.setReadTimeout(6000);
         int var5 = var4.getResponseCode();
         long var6 = System.currentTimeMillis();
         long var8 = (System.nanoTime() - var1) / 1000000L;
         if (var5 == 200) {
            this.ZV = 0;
            this.ZU = var6;

            try (BufferedReader var10 = new BufferedReader(new InputStreamReader(var4.getInputStream()))) {
               JSONObject var11 = new JSONObject(var10.lines().reduce("", String::concat));
               if (var11.has("item")) {
                  JSONObject var12 = var11.getJSONObject("item");
                  this.YI = var12.getString("name");
                  this.YJ = var12.getJSONArray("artists")
                     .toList()
                     .stream()
                     .map(var0 -> ((Map)var0).get("name").toString())
                     .reduce((var0, var1x) -> var0 + ", " + var1x)
                     .orElse("");
                  this.YK = var12.getJSONObject("album").getJSONArray("images").getJSONObject(0).getString("url");
                  this.YP = var12.getInt("duration_ms");
                  this.YQ = var11.getInt("progress_ms");
                  long var13 = var11.optLong("timestamp", var6);
                  long var15 = Math.max(0L, var6 - var13);
                  long var17 = Math.max(0L, var8 / 2L);
                  long var19 = Math.min(300L, Math.max(var17, var15 / 2L));
                  this.Zf = var6 - var19;
                  String var21 = var12.optString("id", "");
                  boolean var22 = !var21.equals(this.YO);
                  boolean var23 = !this.Za || this.iu() == 0;
                  boolean var24 = this.YR == -1 && this.YK != null && !this.YK.isEmpty();
                  if (var22) {
                     this.YO = var21;
                     long var34 = ++this.ZT;
                     this.d(var34);
                     this.ZY = var34;
                     this.a(this.YI, this.YJ, this.YO, var34);
                     if (this.YK != null && !this.YK.isEmpty()) {
                        this.ZZ = var34;
                        this.aaa = this.YK;
                        this.a(this.YK, var34);
                     }
                  } else {
                     long var25 = this.ZT;
                     if (var23 && this.ZY != var25) {
                        this.ZY = var25;
                        this.a(this.YI, this.YJ, this.YO, var25);
                     }

                     if (var24 && (this.ZZ != var25 || !Objects.equals(this.aaa, this.YK))) {
                        this.ZZ = var25;
                        this.aaa = this.YK;
                        this.a(this.YK, var25);
                     }
                  }
               }
            }
         } else if (var5 == 204) {
            this.ZV++;
            long var31 = this.ZU == 0L ? Long.MAX_VALUE : var6 - this.ZU;
            boolean var32 = var31 >= 1500L && this.ZV >= 3;
            if (var32) {
               this.YJ = this.YI = "No data";
               this.YK = "";
               this.YQ = this.YP = 999;
               this.Za = false;
               this.Zc = new ArrayList<>();
               this.Zd = new ArrayList<>();
               this.YO = "";
               long var33 = ++this.ZT;
               this.d(var33);
            }
         } else if (var5 == 401) {
            this.ZJ = System.currentTimeMillis();
            this.YH = "";
         }
      } catch (SocketException var29) {
         if (this.Yz.xq()) {
            ChatUtil.c("Spotify connection issue: " + var29.getMessage());
         }
      } catch (Exception var30) {
         if (this.Yz.xq()) {
            var30.printStackTrace();
         }
      }
   }

   private void a(String var1, String var2, String var3, long var4) {
      this.Za = false;
      this.Zc = new ArrayList<>();
      this.Zd = new ArrayList<>();
      this.Zb = false;
      this.Ze = -1;
      this.Zg = -1;
      new Thread(() -> this.b(var1, var2, var3, var4), "LyricsFetch-" + var4).start();
   }

   private void b(String var1, String var2, String var3, long var4) {
      try {
         if (var4 != this.ZT) {
            return;
         }

         String var6 = var2.contains(",") ? var2.split(",")[0].trim() : var2.trim();
         if (!"LRCLIB".equals(this.YC.xq().getName())) {
            boolean var7 = this.a(var1, var2, var6, var3, var4);
            if (var7) {
               return;
            }
         }

         JSONObject var12 = this.a(var1, var6, this.YP);
         if (var12 == null) {
            JSONObject var8 = this.b(var1, var6, this.YP);
            if (var8 != null) {
               if (var8.optString("syncedLyrics", "").isEmpty() && var8.optString("plainLyrics", "").isEmpty()) {
                  var12 = this.a(var8.optString("trackName", var1), var8.optString("artistName", var6), this.YP);
               } else {
                  var12 = var8;
               }
            }
         }

         if (var12 != null) {
            String var13 = var12.optString("syncedLyrics", "");
            String var9 = var12.optString("plainLyrics", "");
            if (!var13.isEmpty()) {
               var var10 = this.N(var13);
               if (!var10.isEmpty()) {
                  if (var4 != this.ZT) {
                     return;
                  }

                  this.Zc = var10;
                  this.Zb = true;
                  this.Za = true;
                  this.Ze = this.it();
                  return;
               }
            }

            if (!var9.isEmpty()) {
               if (var4 != this.ZT) {
                  return;
               }

               this.Zd = Arrays.asList(var9.split("\\r?\\n"));
               this.Zb = false;
               this.Za = !this.Zd.isEmpty();
               this.Ze = this.it();
            }
         } else if (this.Yz.xq()) {
            ChatUtil.c("LRCLIB: no lyrics for " + var1 + " - " + var6);
         }
      } catch (Throwable var11) {
         if (this.Yz.xq()) {
            ChatUtil.c("Lyrics fetch error: " + var11.getClass().getSimpleName() + ": " + var11.getMessage());
         }
      }
   }

   private boolean a(String var1, String var2, String var3, String var4, long var5) {
      try {
         String var7 = this.YC.xq().getName();
         String var8 = this.YD.xq();
         if (var8 != null && !var8.trim().isEmpty()) {
            String var9 = this.a(var8, var1, var3, var2, var4);
            String var10 = this.YE.xq();
            String var11 = this.h(var9, var10);
            if (var11 == null) {
               return false;
            } else if (var5 != this.ZT) {
               return true;
            } else {
               String var12 = var11.trim();
               if (var12.startsWith("{")) {
                  JSONObject var19 = new JSONObject(var12);
                  String var14 = var19.optString("syncedLyrics", "");
                  String var15 = var19.optString("plainLyrics", "");
                  if (!var14.isEmpty()) {
                     var var16 = this.g(var7, var14);
                     if (!var16.isEmpty()) {
                        if (var5 != this.ZT) {
                           return true;
                        }

                        this.Zc = var16;
                        this.Zb = true;
                        this.Za = true;
                        this.Ze = this.it();
                        return true;
                     }
                  }

                  if (var15.isEmpty()) {
                     String var20 = var19.optString("lyrics", "");
                     if (!var20.isEmpty()) {
                        var var17 = this.g(var7, var20);
                        if (!var17.isEmpty()) {
                           if (var5 != this.ZT) {
                              return true;
                           }

                           this.Zc = var17;
                           this.Zb = true;
                           this.Za = true;
                           this.Ze = this.it();
                           return true;
                        }
                     }

                     return false;
                  } else if (var5 != this.ZT) {
                     return true;
                  } else {
                     this.Zd = Arrays.asList(var15.split("\\r?\\n"));
                     this.Zb = false;
                     this.Za = !this.Zd.isEmpty();
                     this.Ze = this.it();
                     return this.Za;
                  }
               } else {
                  var var13 = this.g(var7, var12);
                  if (var13.isEmpty()) {
                     return false;
                  } else if (var5 != this.ZT) {
                     return true;
                  } else {
                     this.Zc = var13;
                     this.Zb = true;
                     this.Za = true;
                     this.Ze = this.it();
                     return true;
                  }
               }
            }
         } else {
            return false;
         }
      } catch (Throwable var18) {
         if (this.Yz.xq()) {
            ChatUtil.c("Lyrics endpoint provider error: " + var18.getClass().getSimpleName() + ": " + var18.getMessage());
         }

         return false;
      }
   }

   private List<sr> g(String var1, String var2) {
      if (var2 == null) {
         return new ArrayList<>();
      } else {
         String var3 = var2.trim();
         if (var3.isEmpty()) {
            return new ArrayList<>();
         } else if ("Custom".equals(var1)) {
            return this.D(var3);
         } else if ("TTML (Apple-style)".equals(var1)) {
            return (List<sr>)(!this.E(var3) ? new ArrayList<>() : this.F(var3));
         } else {
            return "Enhanced LRC (word-timed)".equals(var1) ? this.N(var3) : this.D(var3);
         }
      }
   }

   private String a(String var1, String var2, String var3, String var4, String var5) {
      try {
         String var6 = var2 == null ? "" : var2;
         String var7 = var3 == null ? "" : var3;
         String var8 = var4 == null ? "" : var4;
         String var9 = var5 == null ? "" : var5;
         return var1.replace("{title}", URLEncoder.encode(var6, "UTF-8"))
            .replace("{artist}", URLEncoder.encode(var7, "UTF-8"))
            .replace("{artists}", URLEncoder.encode(var8, "UTF-8"))
            .replace("{spotifyId}", URLEncoder.encode(var9, "UTF-8"));
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String h(String var1, String var2) {
      HttpURLConnection var3 = null;
      boolean var22 = false /* VF: Semaphore variable */;

      Object var5;
      label222: {
         label223: {
            String var38;
            label224: {
               String var9;
               try {
                  var22 = true;
                  var3 = (HttpURLConnection)new URL(var1).openConnection();
                  var3.setRequestMethod("GET");
                  var3.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
                  var3.setConnectTimeout(4000);
                  var3.setReadTimeout(6000);
                  if (var2 != null) {
                     String var4 = var2.trim();
                     if (!var4.isEmpty()) {
                        int var35 = var4.indexOf(58);
                        if (var35 > 0 && var35 + 1 < var4.length()) {
                           var38 = var4.substring(0, var35).trim();
                           String var7 = var4.substring(var35 + 1).trim();
                           if (!var38.isEmpty() && !var7.isEmpty()) {
                              var3.setRequestProperty(var38, var7);
                           }
                        }
                     }
                  }

                  int var33 = var3.getResponseCode();
                  InputStream var36 = var33 >= 200 && var33 < 300 ? var3.getInputStream() : var3.getErrorStream();
                  if (var36 == null) {
                     var38 = null;
                     var22 = false;
                     break label224;
                  }

                  try (BufferedReader var37 = new BufferedReader(new InputStreamReader(var36))) {
                     StringBuilder var39 = new StringBuilder();

                     String var8;
                     while ((var8 = var37.readLine()) != null) {
                        var39.append(var8).append('\n');
                     }

                     var9 = var39.toString();
                  }

                  var22 = false;
               } catch (SocketException var30) {
                  if (this.Yz.xq()) {
                     ChatUtil.c("Custom lyrics connection issue: " + var30.getMessage());
                  }

                  var5 = null;
                  var22 = false;
                  break label223;
               } catch (Throwable var31) {
                  if (this.Yz.xq()) {
                     ChatUtil.c("Custom lyrics HTTP error: " + var31.getClass().getSimpleName() + ": " + var31.getMessage());
                  }

                  var5 = null;
                  var22 = false;
                  break label222;
               } finally {
                  if (var22) {
                     if (var3 != null) {
                        try {
                           var3.disconnect();
                        } catch (Throwable var23) {
                        }
                     }
                  }
               }

               if (var3 != null) {
                  try {
                     var3.disconnect();
                  } catch (Throwable var28) {
                  }
               }

               return var9;
            }

            if (var3 != null) {
               try {
                  var3.disconnect();
               } catch (Throwable var27) {
               }
            }

            return var38;
         }

         if (var3 != null) {
            try {
               var3.disconnect();
            } catch (Throwable var25) {
            }
         }

         return (String)var5;
      }

      if (var3 != null) {
         try {
            var3.disconnect();
         } catch (Throwable var24) {
         }
      }

      return (String)var5;
   }

   private List<sr> D(String var1) {
      if (var1 == null) {
         return new ArrayList<>();
      } else {
         String var2 = var1.trim();
         if (var2.isEmpty()) {
            return new ArrayList<>();
         } else {
            return this.E(var2) ? this.F(var2) : this.N(var2);
         }
      }
   }

   private boolean E(String var1) {
      String var2 = var1.trim();
      return var2.startsWith("<") && (var2.contains("<tt") || var2.contains("http://www.w3.org/ns/ttml"));
   }

   private List<sr> F(String var1) {
      var var2 = new ArrayList<sr>();
      if (var1 == null) {
         return var2;
      } else {
         Pattern var3 = Pattern.compile("(?is)<p\\b([^>]*)>(.*?)</p>");
         Matcher var4 = var3.matcher(var1);

         while (var4.find()) {
            String var5 = var4.group(1);
            String var6 = var4.group(2);
            Integer var7 = this.I(this.i(var5, "begin"));
            Integer var8 = this.I(this.i(var5, "end"));
            if (var7 != null) {
               var var9 = new ArrayList();
               boolean var10 = false;
               Pattern var11 = Pattern.compile("(?is)<span\\b([^>]*)>(.*?)</span>");
               Matcher var12 = var11.matcher(var6);
               StringBuilder var13 = new StringBuilder();

               while (var12.find()) {
                  String var14 = var12.group(1);
                  String var15 = var12.group(2);
                  String var16 = this.G(this.H(var15));
                  Integer var17 = this.I(this.i(var14, "begin"));
                  Integer var18 = this.I(this.i(var14, "end"));
                  if (var16 == null) {
                     var16 = "";
                  }

                  if (var13.length() > 0) {
                     char var19 = var13.charAt(var13.length() - 1);
                     if (!Character.isWhitespace(var19) && !var16.isEmpty() && !Character.isWhitespace(var16.charAt(0))) {
                        var13.append(' ');
                     }
                  }

                  var13.append(var16);
                  if (var17 != null) {
                     var10 = true;
                     st var26 = new st(var16.isEmpty() ? "" : var16, var17);
                     var26.aaD = var18 != null ? var18 : var17;
                     var9.add(var26);
                  }
               }

               String var23;
               if (var13.length() > 0) {
                  var23 = var13.toString().trim();
               } else {
                  var23 = this.G(this.H(var6)).trim();
               }

               if (var10 && !var9.isEmpty()) {
                  for (int var24 = 0; var24 < var9.size(); var24++) {
                     st var25 = (st)var9.get(var24);
                     if (var24 + 1 < var9.size()) {
                        var25.aaD = Math.max(var25.aaC, Math.min(var25.aaD, ((st)var9.get(var24 + 1)).aaC));
                        if (var25.aaD == var25.aaC) {
                           var25.aaD = ((st)var9.get(var24 + 1)).aaC;
                        }
                     } else if (var8 != null) {
                        var25.aaD = Math.max(var25.aaC, var8);
                     }
                  }
               }

               var2.add(new sr(var7, var23, var9, var10));
            }
         }

         var2.sort(Comparator.comparingInt(var0 -> var0.aav));

         for (int var20 = 0; var20 < var2.size(); var20++) {
            sr var21 = (sr)var2.get(var20);
            int var22 = var20 + 1 < var2.size() ? ((sr)var2.get(var20 + 1)).aav : this.YP;
            if (var21.aax == null || var21.aax.isEmpty()) {
               var21.aax = this.a(var21.aaw, var21.aav, var22);
            }
         }

         return var2;
      }
   }

   private String i(String var1, String var2) {
      if (var1 == null) {
         return null;
      } else {
         Pattern var3 = Pattern.compile("(?i)\\b" + Pattern.quote(var2) + "\\s*=\\s*\"([^\"]+)\"");
         Matcher var4 = var3.matcher(var1);
         return var4.find() ? var4.group(1) : null;
      }
   }

   private String G(String var1) {
      return var1 == null ? "" : var1.replaceAll("(?is)<[^>]+>", "");
   }

   private String H(String var1) {
      return var1 == null ? "" : var1.replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&apos;", "'");
   }

   private Integer I(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.trim();
         if (var2.isEmpty()) {
            return null;
         } else {
            try {
               if (var2.endsWith("s")) {
                  double var9 = Double.parseDouble(var2.substring(0, var2.length() - 1));
                  return (int)Math.round(var9 * 1000.0);
               } else {
                  String[] var3 = var2.split(":");
                  double var4;
                  if (var3.length == 3) {
                     int var6 = Integer.parseInt(var3[0]);
                     int var7 = Integer.parseInt(var3[1]);
                     var4 = Double.parseDouble(var3[2]) + (double)var7 * 60.0 + (double)var6 * 3600.0;
                  } else if (var3.length == 2) {
                     int var10 = Integer.parseInt(var3[0]);
                     var4 = Double.parseDouble(var3[1]) + (double)var10 * 60.0;
                  } else {
                     var4 = Double.parseDouble(var3[0]);
                  }

                  return (int)Math.round(var4 * 1000.0);
               }
            } catch (Throwable var8) {
               return null;
            }
         }
      }
   }

   private JSONObject a(String var1, String var2, int var3) {
      for (String var5 : this.J(var1)) {
         try {
            String var6 = "https://lrclib.net/api/get?track_name=" + URLEncoder.encode(var5, "UTF-8") + "&artist_name=" + URLEncoder.encode(var2, "UTF-8");
            if (var3 > 0) {
               var6 = var6 + "&duration=" + Math.max(1, Math.round((float)var3 / 1000.0F));
            }

            JSONObject var7 = this.L(var6);
            if (this.a(var7)) {
               return var7;
            }
         } catch (Exception var8) {
            if (this.Yz.xq()) {
               ChatUtil.c("LRCLIB exact lookup failed: " + var8.getClass().getSimpleName());
            }
         }
      }

      return null;
   }

   private JSONObject b(String var1, String var2, int var3) {
      JSONObject var4 = null;
      double var5 = Double.MAX_VALUE;

      for (String var8 : this.j(var1, var2)) {
         try {
            JSONArray var9 = this.M(var8);
            if (var9 != null) {
               for (int var10 = 0; var10 < var9.length(); var10++) {
                  JSONObject var11 = var9.optJSONObject(var10);
                  if (this.a(var11)) {
                     double var12 = this.a(var11, var1, var2, var3);
                     if (var12 < var5) {
                        var5 = var12;
                        var4 = var11;
                     }
                  }
               }
            }
         } catch (Exception var14) {
            if (this.Yz.xq()) {
               ChatUtil.c("LRCLIB search failed: " + var14.getClass().getSimpleName());
            }
         }
      }

      if (this.Yz.xq() && var4 != null) {
         ChatUtil.c(
            "LRCLIB matched: "
               + var4.optString("trackName", "?")
               + " - "
               + var4.optString("artistName", "?")
               + " score="
               + (double)Math.round(var5 * 100.0) / 100.0
         );
      }

      return var4;
   }

   private List<String> j(String var1, String var2) {
      var var3 = new ArrayList();

      try {
         for (String var5 : this.J(var1)) {
            var3.add("https://lrclib.net/api/search?track_name=" + URLEncoder.encode(var5, "UTF-8") + "&artist_name=" + URLEncoder.encode(var2, "UTF-8"));
         }

         var3.add("https://lrclib.net/api/search?q=" + URLEncoder.encode((var1 == null ? "" : var1) + " " + (var2 == null ? "" : var2), "UTF-8"));
      } catch (UnsupportedEncodingException var6) {
         if (this.Yz.xq()) {
            ChatUtil.c("LRCLIB URL encoding failed: " + var6.getMessage());
         }
      }

      return var3;
   }

   private List<String> J(String var1) {
      var var2 = new ArrayList();
      String var3 = var1 == null ? "" : var1.trim();
      this.a(var2, var3);
      String var4 = var3.replaceAll(
            "(?i)\\s*-\\s*(remaster(?:ed)?|\\d{4}\\s*remaster(?:ed)?|radio edit|single version|album version|explicit|clean|mono|stereo|live|sped up|slowed|nightcore).*$",
            ""
         )
         .replaceAll(
            "(?i)\\s*\\((?:[^)]*(remaster|remastered|radio edit|single version|album version|explicit|clean|mono|stereo|live|sped up|slowed|nightcore|feat\\.?|ft\\.)[^)]*)\\)",
            ""
         )
         .replaceAll(
            "(?i)\\s*\\[(?:[^]]*(remaster|remastered|radio edit|single version|album version|explicit|clean|mono|stereo|live|sped up|slowed|nightcore|feat\\.?|ft\\.)[^]]*)]",
            ""
         )
         .trim();
      this.a(var2, var4);
      return var2;
   }

   private void a(List<String> var1, String var2) {
      if (var2 != null) {
         String var3 = var2.trim();
         if (!var3.isEmpty()) {
            for (String var5 : var1) {
               if (var5.equalsIgnoreCase(var3)) {
                  return;
               }
            }

            var1.add(var3);
         }
      }
   }

   private boolean a(JSONObject var1) {
      return var1 != null && (!var1.optString("syncedLyrics", "").isEmpty() || !var1.optString("plainLyrics", "").isEmpty());
   }

   private double a(JSONObject var1, String var2, String var3, int var4) {
      double var5 = 0.0;
      String var7 = this.K(var2);
      String var8 = this.K(var3);
      String var9 = this.K(var1.optString("trackName", var1.optString("name", "")));
      String var10 = this.K(var1.optString("artistName", ""));
      if (!var9.equals(var7)) {
         var5 += !var9.contains(var7) && !var7.contains(var9) ? 20.0 : 6.0;
      }

      if (!var10.equals(var8)) {
         var5 += !var10.contains(var8) && !var8.contains(var10) ? 12.0 : 4.0;
      }

      if (var4 > 0 && var1.has("duration")) {
         double var11 = (double)var4 / 1000.0;
         var5 += Math.min(30.0, Math.abs(var1.optDouble("duration", var11) - var11) * 0.35);
      }

      if (!var1.optString("syncedLyrics", "").isEmpty()) {
         var5 -= 2.0;
      }

      return var5;
   }

   private String K(String var1) {
      return var1 == null
         ? ""
         : var1.toLowerCase(Locale.ROOT)
            .replaceAll("&", "and")
            .replaceAll("(?i)\\b(feat|ft)\\.?\\b.*", "")
            .replaceAll("[\\p{Punct}]", " ")
            .replaceAll("\\s+", " ")
            .trim();
   }

   private JSONObject L(String var1) {
      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(var1).openConnection();
         var2.setRequestMethod("GET");
         var2.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(6000);
         int var3 = var2.getResponseCode();
         if (var3 != 200) {
            if (this.Yz.xq()) {
               ChatUtil.c("LRCLIB object HTTP " + var3);
            }

            return null;
         } else {
            JSONObject var6;
            try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var2.getInputStream()))) {
               String var5 = var4.lines().reduce("", (var0, var1x) -> var0 + var1x);
               var6 = new JSONObject(var5);
            } finally {
               var2.disconnect();
            }

            return var6;
         }
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private JSONArray M(String var1) {
      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(var1).openConnection();
         var2.setRequestMethod("GET");
         var2.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(6000);
         int var3 = var2.getResponseCode();
         if (var3 != 200) {
            if (this.Yz.xq()) {
               ChatUtil.c("LRCLIB search HTTP " + var3);
            }

            return null;
         } else {
            JSONArray var6;
            try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var2.getInputStream()))) {
               String var5 = var4.lines().reduce("", (var0, var1x) -> var0 + var1x);
               var6 = new JSONArray(var5);
            } finally {
               var2.disconnect();
            }

            return var6;
         }
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private List<sr> N(String var1) {
      var var2 = new ArrayList<sr>();
      BufferedReader var3 = new BufferedReader(new StringReader(var1));
      Pattern var5 = Pattern.compile("\\[(\\d{1,2}):(\\d{1,2})(?:\\.(\\d{1,3}))?]");

      String var4;
      try {
         while ((var4 = var3.readLine()) != null) {
            Matcher var6 = var5.matcher(var4);
            String var7 = var4.replaceAll("\\[[^\\]]+]", "");
            var var8 = new ArrayList<Integer>();

            while (var6.find()) {
               int var9 = this.i(var6.group(1), 0);
               int var10 = this.i(var6.group(2), 0);
               int var11 = 0;
               if (var6.group(3) != null) {
                  String var12 = var6.group(3);
                  var11 = var12.length() == 2 ? this.i(var12, 0) * 10 : this.i(var12, 0);
               }

               int var24 = var9 * 60000 + var10 * 1000 + var11;
               var8.add(var24);
            }

            if (!var8.isEmpty()) {
               boolean var18 = var7.contains("<") && var7.contains(">");
               if (var18) {
                  ss var21 = this.h(var7.trim(), (Integer)var8.get(0));

                  for (int var26 : var8) {
                     sr var27 = new sr(var26, var21.aaz, this.f(var21.aaA), true);
                     var2.add(var27);
                     ChatUtil.c("Enhanced line parsed: [" + var26 + "ms] \"" + var27.aaw + "\" | words=" + var27.aax.size());
                  }
               } else {
                  String var20 = var7.trim();

                  for (int var25 : var8) {
                     sr var13 = new sr(var25, var20, new ArrayList<>(), false);
                     var2.add(var13);
                  }
               }
            }
         }
      } catch (IOException var14) {
      }

      for (int var15 = 0; var15 < var2.size(); var15++) {
         sr var16 = (sr)var2.get(var15);
         int var17 = var15 + 1 < var2.size() ? ((sr)var2.get(var15 + 1)).aav : this.YP;
         if (!var16.aax.isEmpty()) {
            for (int var19 = 0; var19 < var16.aax.size(); var19++) {
               if (var19 + 1 < var16.aax.size()) {
                  var16.aax.get(var19).aaD = var16.aax.get(var19 + 1).aaC;
               } else {
                  var16.aax.get(var19).aaD = var17;
               }
            }
         } else {
            var16.aax = this.a(var16.aaw, var16.aav, var17);
         }
      }

      var2.sort(Comparator.comparingInt(var0 -> var0.aav));
      return var2;
   }

   private ss h(String var1, int var2) {
      var var3 = new ArrayList<st>();
      StringBuilder var4 = new StringBuilder();
      int var5 = 0;
      int var6 = var2;
      boolean var7 = false;
      StringBuilder var8 = new StringBuilder();

      while (var5 < var1.length()) {
         char var9 = var1.charAt(var5);
         if (var9 == '<') {
            int var10 = var1.indexOf(62, var5);
            if (var10 > var5) {
               if (var8.length() > 0) {
                  String var11 = var8.toString();
                  var3.add(new st(var11, var6));
                  var4.append(var11);
                  var8.setLength(0);
               }

               String var14 = var1.substring(var5 + 1, var10);
               Integer var12 = this.O(var14);
               if (var12 != null) {
                  var6 = var12;
                  var7 = true;
               }

               var5 = var10 + 1;
               continue;
            }
         }

         var8.append(var9);
         var5++;
      }

      if (var8.length() > 0) {
         String var13 = var8.toString();
         var3.add(new st(var13, var6));
         var4.append(var13);
      }

      var3.removeIf(var0 -> var0.aaB == null || var0.aaB.isEmpty());
      if (!var7) {
         var3.clear();
      }

      return new ss(var4.toString(), var3);
   }

   private List<st> f(List<st> var1) {
      var var2 = new ArrayList();

      for (st var4 : var1) {
         var2.add(new st(var4.aaB, var4.aaC));
      }

      return var2;
   }

   private Integer O(String var1) {
      try {
         String[] var2 = var1.split(":");
         if (var2.length != 2) {
            return null;
         } else {
            int var3 = Integer.parseInt(var2[0]);
            String[] var4 = var2[1].split("\\.");
            int var5 = Integer.parseInt(var4[0]);
            int var6 = 0;
            if (var4.length > 1) {
               String var7 = var4[1];
               var6 = var7.length() == 2 ? Integer.parseInt(var7) * 10 : Integer.parseInt(var7);
            }

            return var3 * 60000 + var5 * 1000 + var6;
         }
      } catch (Exception var8) {
         return null;
      }
   }

   private List<st> a(String var1, int var2, int var3) {
      var var4 = new ArrayList();
      if (var1 == null) {
         return var4;
      } else {
         int var5 = Math.max(0, var3 - var2);
         if (var5 == 0) {
            st var28 = new st(var1, var2);
            var28.aaD = var2;
            var4.add(var28);
            return var4;
         } else {
            var var6 = new ArrayList();
            var var7 = new ArrayList();
            StringBuilder var8 = new StringBuilder();
            int var9 = -1;

            for (int var10 = 0; var10 < var1.length(); var10++) {
               char var11 = var1.charAt(var10);
               boolean var12 = Character.isWhitespace(var11);
               boolean var13 = !var12 && (Character.isLetterOrDigit(var11) || var11 == '\'' || var11 == 8217);
               int var14 = var12 ? 0 : (var13 ? 1 : 2);
               if (var14 != var9 && var9 != -1) {
                  var6.add(var8.toString());
                  var7.add(var9);
                  var8.setLength(0);
               }

               var8.append(var11);
               var9 = var14;
            }

            if (var8.length() > 0) {
               var6.add(var8.toString());
               var7.add(var9);
            }

            if (var6.isEmpty()) {
               st var30 = new st(var1, var2);
               var30.aaD = var3;
               var4.add(var30);
               return var4;
            } else {
               int var29 = -1;

               for (int var31 = var6.size() - 1; var31 >= 0; var31--) {
                  if ((Integer)var7.get(var31) == 1) {
                     var29 = var31;
                     break;
                  }
               }

               if (var29 < 0) {
                  st var33 = new st(var1, var2);
                  var33.aaD = var3;
                  var4.add(var33);
                  return var4;
               } else {
                  var var32 = new ArrayList();
                  var var34 = new ArrayList();

                  for (int var35 = 0; var35 < var29; var35++) {
                     var32.add((String)var6.get(var35));
                     var34.add((Integer)var7.get(var35));
                  }

                  StringBuilder var36 = new StringBuilder();

                  for (int var37 = var29; var37 < var6.size(); var37++) {
                     var36.append((String)var6.get(var37));
                  }

                  var32.add(var36.toString());
                  var34.add(1);
                  int var38 = var32.size();
                  double[] var39 = new double[var38];
                  double var40 = 0.0;

                  for (int var16 = 0; var16 < var38; var16++) {
                     String var17 = (String)var32.get(var16);
                     int var18 = (Integer)var34.get(var16);
                     double var19;
                     if (var18 != 1) {
                        if (var18 == 2) {
                           var19 = this.Q(var17);
                        } else {
                           var19 = Math.max(0.12, 0.1 * (double)var17.length());
                        }
                     } else {
                        String var21 = var17.replaceAll("[^\\p{L}\\p{M}\\p{Nd}'’]+", "");
                        int var22 = this.P(var21);
                        double var23 = 0.0;

                        for (int var25 = 0; var25 < var17.length(); var25++) {
                           char var26 = var17.charAt(var25);
                           if (!Character.isWhitespace(var26)) {
                              boolean var27 = Character.isUpperCase(var26);
                              var23 += 1.0 + (var27 ? 0.1 : 0.0);
                           }
                        }

                        var19 = Math.max(1.0, 0.6 * (double)Math.max(1, var22) + 0.4 * Math.max(1.0, var23));
                        if (var21.matches(".*([aAeEiIoOuUyY])\\1{2,}.*")) {
                           var19 += 0.6;
                        }

                        if (var21.length() >= 3 && var21.equals(var21.toUpperCase())) {
                           var19 += 0.5;
                        }
                     }

                     if (var16 == var38 - 1) {
                        var19 *= 1.45;
                     }

                     var39[var16] = var19;
                     var40 += var19;
                  }

                  if (var40 <= 0.0) {
                     Arrays.fill(var39, 1.0);
                     var40 = (double)var38;
                  }

                  int[] var41 = new int[var38];

                  for (int var42 = 0; var42 < var38; var42++) {
                     int var44 = (Integer)var34.get(var42);
                     if (var44 == 1) {
                        var41[var42] = 45;
                     } else if (var44 == 2) {
                        var41[var42] = 60;
                     } else {
                        var41[var42] = Math.min(40, 10 * Math.max(1, ((String)var32.get(var42)).length()));
                     }
                  }

                  int var43 = Math.min(Math.max(100, (int)Math.round(0.22 * (double)var5)), var5);
                  var41[var38 - 1] = Math.max(var41[var38 - 1], var43);
                  double[] var45 = new double[var38];

                  for (int var46 = 0; var46 < var38; var46++) {
                     var45[var46] = (double)var5 * (var39[var46] / var40);
                  }

                  int[] var47 = new int[var38];
                  int var20 = 0;
                  double[] var48 = new double[var38];

                  for (int var49 = 0; var49 < var38; var49++) {
                     int var53 = (int)Math.floor(var45[var49]);
                     if (var53 < var41[var49]) {
                        var53 = var41[var49];
                     }

                     var47[var49] = var53;
                     var20 += var53;
                     var48[var49] = var45[var49] - Math.floor(var45[var49]);
                  }

                  if (var20 > var5) {
                     int var50 = var20 - var5;
                     Integer[] var54 = new Integer[var38];

                     for (int var24 = 0; var24 < var38; var24++) {
                        var54[var24] = var24;
                     }

                     Arrays.sort(var54, new sp(this, var38, var47, var41, var34));
                     Integer[] var58 = var54;
                     int var63 = var54.length;

                     for (int var65 = 0; var65 < var63; var65++) {
                        for (int var68 = var58[var65]; var50 > 0 && var47[var68] > var41[var68]; var50--) {
                           var47[var68]--;
                        }

                        if (var50 == 0) {
                           break;
                        }
                     }
                  } else if (var20 < var5) {
                     int var51 = var5 - var20;
                     Integer[] var55 = new Integer[var38];

                     for (int var59 = 0; var59 < var38; var59++) {
                        var55[var59] = var59;
                     }

                     Arrays.sort(var55, new sq(this, var38, var48, var34));

                     for (int var60 = 0; var51-- > 0; var60++) {
                        var47[var55[var60 % var38]]++;
                     }
                  }

                  int var52 = 0;

                  for (int var66 : var47) {
                     var52 += var66;
                  }

                  if (var52 != var5) {
                     var47[var38 - 1] = var47[var38 - 1] + (var5 - var52);
                  }

                  int var57 = var2;

                  for (int var62 = 0; var62 < var38; var62++) {
                     int var67 = var62 == var38 - 1 ? var3 : Math.min(var3, var57 + Math.max(1, var47[var62]));
                     st var69 = new st((String)var32.get(var62), var57);
                     var69.aaD = var67;
                     var4.add(var69);
                     var57 = var67;
                  }

                  return var4;
               }
            }
         }
      }
   }

   private int P(String var1) {
      if (var1 == null) {
         return 1;
      } else {
         String var2 = var1.toLowerCase(Locale.ROOT).replaceAll("[^a-zA-Z]", "");
         if (var2.isEmpty()) {
            return 1;
         } else {
            String var3 = var2.replaceAll("(?i)[^aeiouy]+", " ").trim();
            int var4 = var3.isEmpty() ? 0 : var3.split("\\s+").length;
            if (var2.endsWith("e") && var4 > 1) {
               var4--;
            }

            return Math.max(1, var4);
         }
      }
   }

   private double Q(String var1) {
      int var3 = var1.length();
      if (var1.matches("\\.+")) {
         return 0.9 + 0.15 * (double)(var3 - 1);
      } else if (var1.matches("[!?]+")) {
         return 0.8 + 0.1 * (double)(var3 - 1);
      } else if (var1.matches("[,;:]+")) {
         return 0.55 + 0.08 * (double)(var3 - 1);
      } else if (var1.matches("[—–-]+")) {
         return 0.55 + 0.05 * (double)(var3 - 1);
      } else {
         return var1.matches("[()\\[\\]\"“”]+") ? 0.35 : 0.3;
      }
   }

   private int i(String var1, int var2) {
      try {
         return Integer.parseInt(var1);
      } catch (Exception var3) {
         return var2;
      }
   }

   private int z(int var1) {
      if (!this.Za) {
         return -1;
      } else if (this.Zb && !this.Zc.isEmpty()) {
         if (var1 < this.Zc.get(0).aav + 0) {
            return -1;
         } else {
            int var6 = 0;
            int var3 = this.Zc.size() - 1;
            int var4 = -1;

            while (var6 <= var3) {
               int var5 = var6 + var3 >>> 1;
               if (this.Zc.get(var5).aav <= var1) {
                  var4 = var5;
                  var6 = var5 + 1;
               } else {
                  var3 = var5 - 1;
               }
            }

            return var4;
         }
      } else if (!this.Zb && !this.Zd.isEmpty() && this.YP > 0) {
         int var2 = (int)Math.floor((double)var1 / (double)this.YP * (double)this.Zd.size());
         return Math.max(0, Math.min(this.Zd.size() - 1, var2));
      } else {
         return -1;
      }
   }

   private int it() {
      return this.z(this.YQ);
   }

   private int iu() {
      return this.Zb ? this.Zc.size() : this.Zd.size();
   }

   private String A(int var1) {
      if (this.Zb) {
         return var1 >= 0 && var1 < this.Zc.size() ? this.Zc.get(var1).aaw : "";
      } else {
         return var1 >= 0 && var1 < this.Zd.size() ? this.Zd.get(var1) : "";
      }
   }

   private String R(String var1) {
      var var2 = this.aS();
      String var3 = (String)var2.get("client_id");
      String var4 = (String)var2.get("client_secret");
      if (var3 == null) {
         var3 = "";
      }

      if (var4 == null) {
         var4 = "";
      }

      Object var6;
      try {
         URL var5 = new URL("https://accounts.spotify.com/api/token");
         HttpURLConnection var27 = (HttpURLConnection)var5.openConnection();
         var27.setRequestMethod("POST");
         var27.setDoOutput(true);
         var27.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         var27.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var27.setRequestProperty("Authorization", "Basic " + Base64.getEncoder().encodeToString((var3 + ":" + var4).getBytes()));
         var27.setConnectTimeout(4000);
         var27.setReadTimeout(6000);

         try (OutputStream var7 = var27.getOutputStream()) {
            var7.write(("grant_type=authorization_code&code=" + var1 + "&redirect_uri=http://127.0.0.1:8888/callback").getBytes());
         }

         try (BufferedReader var28 = new BufferedReader(new InputStreamReader(var27.getInputStream()))) {
            String var8 = var28.lines().reduce("", String::concat);
            String var9 = var8.split("\"access_token\":\"")[1].split("\"")[0];
            this.YH = var9;
            return this.YH;
         }
      } catch (SocketException var23) {
         if (this.Yz.xq()) {
            ChatUtil.c("Spotify token connection issue: " + var23.getMessage());
         }

         return null;
      } catch (Exception var24) {
         if (this.Yz.xq()) {
            var24.printStackTrace();
         }

         var6 = null;
      } finally {
         this.ZF = false;
      }

      return (String)var6;
   }

   private void startServer() {
      try {
      ServerSocket var1 = new ServerSocket();
      var1.setReuseAddress(true);
      var1.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 8888));
      var1.setSoTimeout(500);

      try (ServerSocket var2 = var1) {
         while (this.ZF) {
            Socket var3 = null;

            try {
               var3 = var2.accept();
            } catch (SocketTimeoutException var15) {
               continue;
            }

            try {
               Socket var4 = var3;

               label140: {
                  try (BufferedReader var5 = new BufferedReader(new InputStreamReader(var3.getInputStream()))) {
                     var4.setSoTimeout(6000);
                     String var6 = null;

                     String var7;
                     while ((var7 = var5.readLine()) != null && !var7.isEmpty()) {
                        if (var7.startsWith("GET") && var7.contains("code=")) {
                           var6 = var7.split("code=")[1].split(" ")[0];
                           break;
                        }
                     }

                     try (OutputStream var8 = var4.getOutputStream()) {
                        String var9 = "HTTP/1.1 200 OK\r\nContent-Type: text/html\r\nContent-Length: 107\r\n\r\n<html><body><h2>Authorization successful!</h2><p>You can now re-enable the Music Player module.</p></body></html>";
                        var8.write(var9.getBytes());
                     } catch (SocketException var17) {
                        if (this.Yz.xq()) {
                           ChatUtil.c("Auth callback connection issue: " + var17.getMessage());
                        }
                     }

                     if (var6 != null) {
                        this.R(var6);
                        break label140;
                     }
                  } catch (Throwable var19) {
                     if (var3 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var12) {
                           var19.addSuppressed(var12);
                        }
                     }

                     throw var19;
                  }

                  if (var3 != null) {
                     var3.close();
                  }
                  continue;
               }

               if (var3 != null) {
                  var3.close();
               }
               break;
            } catch (SocketException var20) {
               if (this.Yz.xq()) {
                  ChatUtil.c("Auth callback connection issue: " + var20.getMessage());
               }
            } catch (Throwable var21) {
               if (this.Yz.xq()) {
                  var21.printStackTrace();
               }
            }
         }
      }
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public int S(String var1) {
      try {
         BufferedImage var2 = this.T(var1);
         return var2 == null ? -1 : TextureUtil.a(TextureUtil.Po(), var2, true, false);
      } catch (Exception var3) {
         return -1;
      }
   }

   private BufferedImage T(String var1) {
      try {
         URLConnection var2 = new URL(var1).openConnection();
         var2.setRequestProperty("User-Agent", "RiseClient/SpotifyModule");
         var2.setConnectTimeout(4000);
         var2.setReadTimeout(6000);

         BufferedImage var4;
         try (InputStream var3 = var2.getInputStream()) {
            var4 = ImageIO.read(var3);
         }

         return var4;
      } catch (Throwable var8) {
         if (this.Yz.xq()) {
            ChatUtil.c("Artwork fetch issue: " + var8.getClass().getSimpleName() + ": " + var8.getMessage());
         }

         return null;
      }
   }

   private void a(String var1, long var2) {
      if (var1 != null && !var1.isEmpty()) {
         if (var2 == this.ZT) {
            if (!this.ZP || !Objects.equals(var1, this.ZO)) {
               if (this.ZQ == null || !Objects.equals(var1, this.ZR) || this.ZS != var2) {
                  this.ZO = var1;
                  this.ZP = true;
                  new Thread(() -> {
                     try {
                        BufferedImage var4 = this.T(var1);
                        if (var4 != null && var2 == this.ZT) {
                           this.ZR = var1;
                           this.ZS = var2;
                           this.ZQ = var4;
                        }
                     } finally {
                        this.ZP = false;
                     }
                  }, "SpotifyArtworkFetch-" + var2).start();
               }
            }
         }
      }
   }

   private void iv() {
      BufferedImage var1 = this.ZQ;
      if (var1 != null) {
         if (this.ZS == this.ZT && this.YK != null && !this.YK.isEmpty() && Objects.equals(this.YK, this.ZR)) {
            try {
               this.YR = TextureUtil.a(TextureUtil.Po(), var1, true, false);
            } catch (Throwable var6) {
               if (this.Yz.xq()) {
                  ChatUtil.c("Artwork upload issue: " + var6.getClass().getSimpleName() + ": " + var6.getMessage());
               }
            } finally {
               this.ZQ = null;
               this.ZR = "";
               this.ZS = -1L;
            }
         } else {
            this.ZQ = null;
            this.ZR = "";
            this.ZS = -1L;
         }
      }
   }

   private void d(long var1) {
      this.YR = -1;
      this.ZQ = null;
      this.ZR = "";
      this.ZS = -1L;
      this.ZY = -1L;
      this.ZZ = -1L;
      this.aaa = "";
   }

   private void iw() {
      if (!this.ZD) {
         this.ZD = true;
         this.ZE = new Thread(() -> {
            while (this.ZD) {
               try {
                  this.in();
                  this.ip();
                  String var1 = this.Yw.xq().getName();
                  if ("Cider".equals(var1)) {
                     this.ir();
                  } else if (this.YH != null && !this.YH.isEmpty()) {
                     this.is();
                  }
               } catch (Throwable var3) {
                  var3.printStackTrace();
               }

               long var5 = Math.max(25L, (long)this.Yy.xq().intValue() * 50L);

               try {
                  Thread.sleep(var5);
               } catch (InterruptedException var4) {
                  break;
               }
            }
         }, "SpotifyPoller");
         this.ZE.setDaemon(true);
         this.ZE.start();
      }
   }

   private void ix() {
      this.ZD = false;
      if (this.ZE != null) {
         try {
            this.ZE.interrupt();
         } catch (Throwable var1) {
         }

         this.ZE = null;
      }
   }

   public void iy() {
      if (!this.ZF) {
         this.ZF = true;
         new Thread(() -> {
            try {
               this.startServer();
            } catch (Exception var2x) {
               var2x.printStackTrace();
               this.ZF = false;
            }
         }, "SpotifyAuthServer").start();

         try {
            this.in();
            if (!this.io()) {
               ChatUtil.b("Spotify client ID/secret missing. Use .spotify (clientid) / .spotify (clientsecret). Redirect URI: http://127.0.0.1:8888/callback");
            }

            Desktop.getDesktop()
               .browse(
                  new URI(
                     "https://accounts.spotify.com/authorize?response_type=code&client_id="
                        + URLEncoder.encode(this.ZG, "UTF-8")
                        + "&redirect_uri="
                        + URLEncoder.encode("http://127.0.0.1:8888/callback", "UTF-8")
                        + "&scope="
                        + URLEncoder.encode("user-read-playback-state", "UTF-8")
                  )
               );
         } catch (Exception var2) {
            var2.printStackTrace();
            this.ZF = false;
         }
      }
   }

   @Override
   public void onEnable() {
      ChatUtil.b(
         "do .spotify (clientid) for the client ID and .spotify (clientsecret) for the client secret and use http://127.0.0.1:8888/callback instead of localhost"
      );
      String var1 = "Tutorial:";
      s var2 = new s(var1 + " ");
      s var3 = new s("https://youtu.be/-wbsOmDxBqk");
      v var4 = new v().a(new net.minecraft.event.a(net.minecraft.event.b.cNY, "https://youtu.be/-wbsOmDxBqk")).i(true).b(this.sj().sr());
      var3.a(var4);
      var2.n(var3);
      this.ZK.bki.a(var2);
      this.in();
      String var5 = this.Yw.xq().getName();
      if ("Spotify".equals(var5)) {
         if (!this.io()) {
            ChatUtil.b("Spotify: Missing client credentials. Set them before connecting.");
         } else if (this.YH.isEmpty()) {
            this.iy();
         }
      }

      if ("Cider".equals(var5)) {
         this.ir();
      } else if (!this.YH.isEmpty()) {
         this.is();
      }

      this.YN = this.YI;
      this.YR = -1;
      this.iv();
      if (this.YK != null && !this.YK.isEmpty()) {
         this.a(this.YK, this.ZT);
      }

      this.iw();
   }

   @Override
   public void onDisable() {
      this.ix();
   }

   private int iz() {
      long var1 = System.currentTimeMillis() - this.Zf;
      int var3 = this.YQ + (int)var1;
      if (var3 < 0) {
         var3 = 0;
      }

      if (this.YP > 0 && var3 > this.YP) {
         var3 = this.YP;
      }

      return var3;
   }

   private float k(float var1) {
      if (var1 <= 0.0F) {
         return 0.0F;
      } else if (var1 >= 1.0F) {
         return 1.0F;
      } else {
         float var2 = 1.0F - var1;
         return 1.0F - var2 * var2 * var2;
      }
   }

   private float iA() {
      float var1 = (float)(System.currentTimeMillis() - this.Zh) / 260.0F;
      return this.k(Math.min(1.0F, Math.max(0.0F, var1)));
   }

   private void B(int var1) {
      if (this.Za) {
         int var2 = this.z(var1);
         if (var2 < 0 && this.Ze >= 0 && this.Zb && !this.Zc.isEmpty()) {
            int var3 = this.Zc.get(0).aav + 0;
            if (var1 >= var3) {
               return;
            }
         }

         if (this.Ze < 0 || var2 < 0 || var2 >= this.Ze || System.currentTimeMillis() - this.Zi >= 120L) {
            if (var2 != this.Ze) {
               long var6 = System.currentTimeMillis();
               boolean var5 = this.Ze < 0 || var2 > this.Ze;
               this.Zg = this.Ze;
               this.Ze = var2;
               this.Zh = var5 ? var6 + 0L : var6;
               this.Zi = var6;
               this.aac = -1;
               this.aab = 0.0F;
               this.aak = var6 + 260L;
            }
         }
      }
   }

   private int a(int var1, int var2, int var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
