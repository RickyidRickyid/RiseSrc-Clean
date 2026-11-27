package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import hackclient.rise.aeh;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.optifine.ae;
import net.optifine.aq;
import net.optifine.bi;
import net.optifine.j;
import net.optifine.reflect.g;
import net.optifine.reflect.l;
import net.optifine.shaders.ak;
import net.optifine.util.i;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureMap extends AbstractTexture implements aeh, ITickableTextureObject {
   private static final boolean ccZ = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
   private static final Logger cda = LogManager.getLogger();
   public static final ResourceLocation cdb = new ResourceLocation("missingno");
   public static final ResourceLocation cdc = new ResourceLocation("textures/atlas/blocks.png");
   private final List<TextureAtlasSprite> cdd;
   private final Map<String, TextureAtlasSprite> cde;
   private final Map<String, TextureAtlasSprite> cdf;
   private final String cdg;
   private final IIconCreator cdh;
   private int ccH;
   private final TextureAtlasSprite cdi;
   private boolean cdj = false;
   private TextureAtlasSprite[] cdk = null;
   private int cdl = -1;
   private int cdm = -1;
   private int cdn = -1;
   private double cdo = -1.0;
   private double cdp = -1.0;
   private final i cdq = new i(0);
   public int cdr = 0;
   public int cds = 0;
   private int cdt;
   private int cdu;

   public TextureMap(String var1) {
      this(var1, null);
   }

   public TextureMap(String var1, boolean var2) {
      this(var1, null, var2);
   }

   public TextureMap(String var1, IIconCreator var2) {
      this(var1, var2, false);
   }

   public TextureMap(String var1, IIconCreator var2, boolean var3) {
      this.cdd = Lists.newArrayList();
      this.cde = Maps.newHashMap();
      this.cdf = Maps.newHashMap();
      this.cdi = new TextureAtlasSprite("missingno");
      this.cdg = var1;
      this.cdh = var2;
      this.cdj = var3 && ccZ;
   }

   private void Pe() {
      int var1 = this.Pk();
      int[] var2 = this.dL(var1);
      this.cdi.dE(var1);
      this.cdi.dF(var1);
      int[][] var3 = new int[this.ccH + 1][];
      var3[0] = var2;
      this.cdi.u(Lists.newArrayList(new int[][][]{var3}));
      this.cdi.dI(this.cdq.aJP());
   }

   @Override
   public void b(IResourceManager var1) {
      ak.eIR = var1;
      if (this.cdh != null) {
         this.a(var1, this.cdh);
      }
   }

   public void a(IResourceManager var1, IIconCreator var2) {
      this.cde.clear();
      this.cdq.aX();
      var2.a(this);
      if (this.ccH >= 4) {
         this.ccH = this.a(this.cde, var1);
         a.co("Mipmap levels: " + this.ccH);
      }

      this.Pe();
      this.Ov();
      this.c(var1);
   }

   public void c(IResourceManager var1) {
      ak.eIR = var1;
      a.fQ("Multitexture: " + a.Mq());
      if (a.Mq()) {
         for (TextureAtlasSprite var3 : this.cdf.values()) {
            var3.OZ();
         }
      }

      j.b(this);
      ae.b(this);
      net.optifine.a.b(this);
      int var31 = net.optifine.util.ak.BO();
      Stitcher var32 = new Stitcher(var31, var31, true, 0, this.ccH);
      this.cdf.clear();
      this.cdd.clear();
      int var4 = Integer.MAX_VALUE;
      g.a(g.esy, this);
      int var5 = this.Pk();
      this.cdl = var5;
      int var6 = 1 << this.ccH;
      int var7 = 0;
      int var8 = 0;

      for (Entry var10 : this.cde.entrySet()) {
         if (!this.cdj) {
            TextureAtlasSprite var34 = (TextureAtlasSprite)var10.getValue();
            ResourceLocation var36 = new ResourceLocation(var34.OO());
            ResourceLocation var40 = this.a(var36, 0);
            var34.a(this.cdq);
            if (var34.a(var1, var36)) {
               if (!var34.b(var1, var36)) {
                  var4 = Math.min(var4, Math.min(var34.OI(), var34.OJ()));
                  var32.e(var34);
                  a.fP("Custom loader (skipped): " + var34);
                  var8++;
               }

               a.fP("Custom loader: " + var34);
               var7++;
            } else {
               try {
                  IResource var43 = var1.v(var40);
                  BufferedImage[] var47 = new BufferedImage[1 + this.ccH];
                  var47[0] = TextureUtil.d(var43.getInputStream());
                  int var49 = var47[0].getWidth();
                  int var51 = var47[0].getHeight();
                  if (var49 < 1 || var51 < 1) {
                     a.warn("Invalid sprite size: " + var34);
                     continue;
                  }

                  if (var49 < var5 || this.ccH > 0) {
                     int var54 = this.ccH > 0 ? net.optifine.util.ak.cc(var49, var5) : net.optifine.util.ak.cd(var49, var5);
                     if (var54 != var49) {
                        if (!net.optifine.util.ak.hP(var49)) {
                           a.co("Scaled non power of 2: " + var34.OO() + ", " + var49 + " -> " + var54);
                        } else {
                           a.co("Scaled too small texture: " + var34.OO() + ", " + var49 + " -> " + var54);
                        }

                        int var56 = var51 * var54 / var49;
                        var47[0] = net.optifine.util.ak.a(var47[0], var54);
                     }
                  }

                  TextureMetadataSection var55 = var43.dA("texture");
                  if (var55 != null) {
                     List var57 = var55.QV();
                     if (!var57.isEmpty()) {
                        int var20 = var47[0].getWidth();
                        int var21 = var47[0].getHeight();
                        if (bt.hO(var20) != var20 || bt.hO(var21) != var21) {
                           throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                        }
                     }

                     for (int var60 : var57) {
                        if (var60 > 0 && var60 < var47.length - 1 && var47[var60] == null) {
                           ResourceLocation var22 = this.a(var36, var60);

                           try {
                              var47[var60] = TextureUtil.d(var1.v(var22).getInputStream());
                           } catch (IOException var28) {
                              cda.error("Unable to load miplevel {} from: {}", var60, var22, var28);
                           }
                        }
                     }
                  }

                  AnimationMetadataSection var58 = var43.dA("animation");
                  var34.a(var47, var58);
               } catch (RuntimeException var29) {
                  cda.error("Unable to parse metadata from " + var40, (Throwable)var29);
                  l.c(var40, var29.getMessage());
                  continue;
               } catch (IOException var30) {
                  cda.error("Using missing texture, unable to load " + var40 + ", " + var30.getClass().getName());
                  l.O(var40);
                  continue;
               }

               var4 = Math.min(var4, Math.min(var34.OI(), var34.OJ()));
               int var44 = Math.min(Integer.lowestOneBit(var34.OI()), Integer.lowestOneBit(var34.OJ()));
               if (var44 < var6) {
                  cda.warn("Texture {} with size {}x{} limits mip level from {} to {}", var40, var34.OI(), var34.OJ(), bt.hR(var6), bt.hR(var44));
                  var6 = var44;
               }

               var32.e(var34);
            }
            continue;
         }
         break;
      }

      if (var7 > 0) {
         a.fQ("Custom loader sprites: " + var7);
      }

      if (var8 > 0) {
         a.fQ("Custom loader sprites (skipped): " + var8);
      }

      int var33 = Math.min(var4, var6);
      int var11 = bt.hR(var33);
      if (var11 < 0) {
         var11 = 0;
      }

      if (var11 < this.ccH) {
         cda.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", this.cdg, this.ccH, var11, var33);
         this.ccH = var11;
      }

      for (TextureAtlasSprite var13 : this.cde.values()) {
         if (this.cdj) {
            break;
         }

         try {
            var13.dG(this.ccH);
         } catch (Throwable var27) {
            net.minecraft.crash.a var15 = net.minecraft.crash.a.a(var27, "Applying mipmap");
            net.minecraft.crash.i var16 = var15.eb("Sprite being mipmapped");
            var16.a("Sprite name", new TextureMap$1(this, var13));
            var16.a("Sprite size", new TextureMap$2(this, var13));
            var16.a("Sprite frames", new TextureMap$3(this, var13));
            var16.b("Mipmap levels", this.ccH);
            throw new cl(var15);
         }
      }

      this.cdi.dG(this.ccH);
      var32.e(this.cdi);
      this.cdj = false;

      try {
         var32.OB();
      } catch (StitcherException var26) {
         throw var26;
      }

      cda.info("Created: {}x{} {}-atlas", var32.Oz(), var32.OA(), this.cdg);
      if (a.aps()) {
         ak.a(this.LX(), this.ccH, var32.Oz(), var32.OA(), var32, this);
      } else {
         TextureUtil.t(this.LX(), this.ccH, var32.Oz(), var32.OA());
      }

      HashMap var35 = Maps.newHashMap(this.cde);

      for (TextureAtlasSprite var14 : var32.OC()) {
         if (a.aps()) {
            ak.ja(ak.l(var14).OO());
         }

         String var45 = var14.OO();
         var35.remove(var45);
         this.cdf.put(var45, var14);

         try {
            if (a.aps()) {
               ak.b(var14.dD(0), var14.OI(), var14.OJ(), var14.OG(), var14.OH(), false, false);
            } else {
               TextureUtil.a(var14.dD(0), var14.OI(), var14.OJ(), var14.OG(), var14.OH(), false, false);
            }
         } catch (Throwable var25) {
            net.minecraft.crash.a var17 = net.minecraft.crash.a.a(var25, "Stitching texture atlas");
            net.minecraft.crash.i var18 = var17.eb("Texture being stitched together");
            var18.b("Atlas path", this.cdg);
            var18.b("Sprite", var14);
            throw new cl(var17);
         }

         if (var14.OT()) {
            var14.dJ(this.cdd.size());
            this.cdd.add(var14);
         }
      }

      for (TextureAtlasSprite var41 : var35.values()) {
         var41.f(this.cdi);
      }

      a.co("Animated sprites: " + this.cdd.size());
      net.optifine.util.ak.jR();
      if (a.Mq()) {
         int var39 = var32.Oz();
         int var42 = var32.OA();

         for (TextureAtlasSprite var48 : var32.OC()) {
            var48.ccC = var39;
            var48.ccD = var42;
            var48.ccH = this.ccH;
            TextureAtlasSprite var50 = var48.ccF;
            if (var50 != null) {
               if (var50.OI() <= 0) {
                  var50.dE(var48.OI());
                  var50.dF(var48.OJ());
                  var50.a(var48.OI(), var48.OJ(), 0, 0, false);
                  var50.OS();
                  List var52 = var48.Pa();
                  var50.u(var52);
                  var50.a(var48.Pb());
               }

               var50.ccC = var39;
               var50.ccD = var42;
               var50.ccH = this.ccH;
               var50.dJ(var48.OW());
               var48.OY();
               boolean var53 = false;
               boolean var19 = true;

               try {
                  TextureUtil.a(var50.dD(0), var50.OI(), var50.OJ(), var50.OG(), var50.OH(), false, true);
               } catch (Exception var24) {
                  a.fQ("Error uploading sprite single: " + var50 + ", parent: " + var48);
                  var24.printStackTrace();
               }
            }
         }

         a.BL().Cc().a(cdc);
      }

      g.a(g.esz, this);
      this.ag(var32.Oz(), var32.OA());
      if (a.a(System.getProperty("saveTextureMap"), "true")) {
         a.fQ("Exporting texture map: " + this.cdg);
         net.optifine.util.ak.b("debug/" + this.cdg.replaceAll("/", "_"), this.LX(), this.ccH, var32.Oz(), var32.OA());
      }
   }

   public ResourceLocation m(ResourceLocation var1) {
      return this.a(var1, 0);
   }

   public ResourceLocation a(ResourceLocation var1, int var2) {
      return this.o(var1)
         ? new ResourceLocation(var1.aun(), var1.aum() + ".png")
         : (
            var2 == 0
               ? new ResourceLocation(var1.aun(), String.format("%s/%s%s", this.cdg, var1.aum(), ".png"))
               : new ResourceLocation(var1.aun(), String.format("%s/mipmaps/%s.%d%s", this.cdg, var1.aum(), var2, ".png"))
         );
   }

   public TextureAtlasSprite dt(String var1) {
      TextureAtlasSprite var2 = this.cdf.get(var1);
      if (var2 == null) {
         var2 = this.cdi;
      }

      return var2;
   }

   public void Pf() {
      if (a.aps()) {
         ak.eIO = this.Ow();
      }

      TextureUtil.ap(this.LX());
      boolean var1 = false;
      boolean var2 = false;
      int var3 = 0;

      for (TextureAtlasSprite var5 : this.cdd) {
         if (this.h(var5)) {
            var5.OP();
            if (var5.OX()) {
               var3++;
            }

            if (var5.ccI != null) {
               var1 = true;
            }

            if (var5.ccJ != null) {
               var2 = true;
            }
         }
      }

      if (a.Mq()) {
         for (TextureAtlasSprite var11 : this.cdd) {
            if (this.h(var11)) {
               TextureAtlasSprite var6 = var11.ccF;
               if (var6 != null) {
                  if (var11 == net.optifine.util.ak.eSn || var11 == net.optifine.util.ak.eSm) {
                     var6.ccw = var11.ccw;
                  }

                  var11.OY();
                  var6.OP();
                  if (var6.OX()) {
                     var3++;
                  }
               }
            }
         }

         TextureUtil.ap(this.LX());
      }

      if (a.aps()) {
         if (var1) {
            TextureUtil.ap(this.Ow().eyM);

            for (TextureAtlasSprite var12 : this.cdd) {
               if (var12.ccI != null && this.h(var12)) {
                  if (var12 == net.optifine.util.ak.eSn || var12 == net.optifine.util.ak.eSm) {
                     var12.ccI.ccw = var12.ccw;
                  }

                  var12.ccI.OP();
                  if (var12.ccI.OX()) {
                     var3++;
                  }
               }
            }
         }

         if (var2) {
            TextureUtil.ap(this.Ow().eyN);

            for (TextureAtlasSprite var13 : this.cdd) {
               if (var13.ccJ != null && this.h(var13)) {
                  if (var13 == net.optifine.util.ak.eSn || var13 == net.optifine.util.ak.eSm) {
                     var13.ccI.ccw = var13.ccw;
                  }

                  var13.ccJ.OP();
                  if (var13.ccJ.OX()) {
                     var3++;
                  }
               }
            }
         }

         if (var1 || var2) {
            TextureUtil.ap(this.LX());
         }
      }

      int var10 = a.BL().bkr.avc;
      if (var10 != this.cdu) {
         this.cdt = var3;
         this.cdu = var10;
      }

      if (bi.bd()) {
         bi.aCw();
      }

      if (a.aps()) {
         ak.eIO = null;
      }
   }

   public TextureAtlasSprite n(ResourceLocation var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         TextureAtlasSprite var2 = this.cde.get(var1.toString());
         if (var2 == null) {
            var2 = TextureAtlasSprite.j(var1);
            this.cde.put(var1.toString(), var2);
            var2.a(this.cdq);
            if (a.apo()) {
               this.a(var1, var2);
            }
         }

         return var2;
      }
   }

   @Override
   public void tick() {
      this.Pf();
   }

   public void dK(int var1) {
      this.ccH = var1;
   }

   public TextureAtlasSprite Pg() {
      return this.cdi;
   }

   public TextureAtlasSprite du(String var1) {
      return this.cde.get(var1);
   }

   public boolean a(String var1, TextureAtlasSprite var2) {
      if (!this.cde.containsKey(var1)) {
         this.cde.put(var1, var2);
         var2.a(this.cdq);
         return true;
      } else {
         return false;
      }
   }

   public boolean g(TextureAtlasSprite var1) {
      return this.a(var1.OO(), var1);
   }

   public String Ph() {
      return this.cdg;
   }

   public int Pi() {
      return this.ccH;
   }

   private boolean o(ResourceLocation var1) {
      String var2 = var1.aum();
      return this.dv(var2);
   }

   private boolean dv(String var1) {
      String var2 = var1.toLowerCase();
      return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
   }

   public TextureAtlasSprite dw(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return this.cde.get(var2.toString());
   }

   public TextureAtlasSprite p(ResourceLocation var1) {
      return this.cde.get(var1.toString());
   }

   private boolean h(TextureAtlasSprite var1) {
      if (!(var1 instanceof TextureCompass) && !(var1 instanceof TextureClock)) {
         return var1 == net.optifine.util.ak.eSd || var1 == net.optifine.util.ak.eSe
            ? a.aoj()
            : (
               var1 == net.optifine.util.ak.eSf || var1 == net.optifine.util.ak.eSg
                  ? a.aom()
                  : (
                     var1 == net.optifine.util.ak.eSi || var1 == net.optifine.util.ak.eSj
                        ? a.aoo()
                        : (var1 == net.optifine.util.ak.eSh ? a.aol() : var1 == net.optifine.util.ak.eSn || var1 == net.optifine.util.ak.eSm || a.apd())
                  )
            );
      } else {
         return a.ape();
      }
   }

   public int Pj() {
      return this.cdq.aIf();
   }

   private int a(Map var1, IResourceManager var2) {
      int var3 = this.a(var1, var2, 20);
      if (var3 < 16) {
         var3 = 16;
      }

      var3 = bt.hO(var3);
      if (var3 > 16) {
         a.co("Sprite size: " + var3);
      }

      int var4 = bt.hR(var3);
      if (var4 < 4) {
         var4 = 4;
      }

      return var4;
   }

   private int a(Map var1, IResourceManager var2, int var3) {
      HashMap var4 = new HashMap();

      for (Object var6 : var1.entrySet()) {
         Entry var7 = (Entry)var6;
         TextureAtlasSprite var8 = (TextureAtlasSprite)var7.getValue();
         ResourceLocation var9 = new ResourceLocation(var8.OO());
         ResourceLocation var10 = this.m(var9);
         if (!var8.a(var2, var9)) {
            try {
               IResource var11 = var2.v(var10);
               if (var11 != null) {
                  InputStream var12 = var11.getInputStream();
                  if (var12 != null) {
                     Dimension var13 = net.optifine.util.ak.d(var12, "png");
                     if (var13 != null) {
                        int var14 = var13.width;
                        int var15 = bt.hO(var14);
                        if (!var4.containsKey(var15)) {
                           var4.put(var15, 1);
                        } else {
                           int var16 = (Integer)var4.get(var15);
                           var4.put(var15, var16 + 1);
                        }
                     }
                  }
               }
            } catch (Exception var17) {
            }
         }
      }

      int var18 = 0;
      Set var19 = var4.keySet();
      TreeSet var20 = new TreeSet(var19);

      for (int var25 : var20) {
         int var21 = (Integer)var4.get(var25);
         var18 += var21;
      }

      int var24 = 16;
      int var26 = 0;
      int var22 = var18 * var3 / 100;

      for (int var28 : var20) {
         int var29 = (Integer)var4.get(var28);
         var26 += var29;
         if (var28 > var24) {
            var24 = var28;
         }

         if (var26 > var22) {
            return var24;
         }
      }

      return var24;
   }

   private int Pk() {
      int var1 = 1 << this.ccH;
      if (var1 < 8) {
         var1 = 8;
      }

      return var1;
   }

   private int[] dL(int var1) {
      BufferedImage var2 = new BufferedImage(16, 16, 2);
      var2.setRGB(0, 0, 16, 16, TextureUtil.cdB, 0, 16);
      BufferedImage var3 = net.optifine.util.ak.a(var2, var1);
      int[] var4 = new int[var1 * var1];
      var3.getRGB(0, 0, var1, var1, var4, 0, var1);
      return var4;
   }

   public boolean Pl() {
      int var1 = GlStateManager.KO();
      int var2 = this.LX();
      return var1 == var2;
   }

   private void ag(int var1, int var2) {
      this.cdm = -1;
      this.cdn = -1;
      this.cdk = null;
      if (this.cdl > 0) {
         this.cdm = var1 / this.cdl;
         this.cdn = var2 / this.cdl;
         this.cdk = new TextureAtlasSprite[this.cdm * this.cdn];
         this.cdo = 1.0 / (double)this.cdm;
         this.cdp = 1.0 / (double)this.cdn;

         for (TextureAtlasSprite var4 : this.cdf.values()) {
            double var5 = 0.5 / (double)var1;
            double var7 = 0.5 / (double)var2;
            double var9 = (double)Math.min(var4.OK(), var4.OL()) + var5;
            double var11 = (double)Math.min(var4.OM(), var4.ON()) + var7;
            double var13 = (double)Math.max(var4.OK(), var4.OL()) - var5;
            double var15 = (double)Math.max(var4.OM(), var4.ON()) - var7;
            int var17 = (int)(var9 / this.cdo);
            int var18 = (int)(var11 / this.cdp);
            int var19 = (int)(var13 / this.cdo);
            int var20 = (int)(var15 / this.cdp);

            for (int var21 = var17; var21 <= var19; var21++) {
               if (var21 >= 0 && var21 < this.cdm) {
                  for (int var22 = var18; var22 <= var20; var22++) {
                     if (var22 >= 0 && var22 < this.cdm) {
                        int var23 = var22 * this.cdm + var21;
                        this.cdk[var23] = var4;
                     } else {
                        a.warn("Invalid grid V: " + var22 + ", icon: " + var4.OO());
                     }
                  }
               } else {
                  a.warn("Invalid grid U: " + var21 + ", icon: " + var4.OO());
               }
            }
         }
      }
   }

   public TextureAtlasSprite t(double var1, double var3) {
      if (this.cdk == null) {
         return null;
      } else {
         int var5 = (int)(var1 / this.cdo);
         int var6 = (int)(var3 / this.cdp);
         int var7 = var6 * this.cdm + var5;
         return var7 >= 0 && var7 <= this.cdk.length ? this.cdk[var7] : null;
      }
   }

   private void a(ResourceLocation var1, TextureAtlasSprite var2) {
      String var3 = aq.aBX();
      if (var3 != null && !var1.aum().endsWith(var3)) {
         ResourceLocation var4 = new ResourceLocation(var1.aun(), var1.aum() + var3);
         ResourceLocation var5 = this.m(var4);
         if (a.F(var5)) {
            TextureAtlasSprite var6 = this.n(var4);
            var6.cbT = true;
            var2.ccL = var6;
         }
      }
   }

   public int Pm() {
      return this.cdd.size();
   }

   public int Pn() {
      return this.cdt;
   }
}
