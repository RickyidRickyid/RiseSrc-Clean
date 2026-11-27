package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.crash.i;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.cl;
import net.optifine.bi;
import net.optifine.shaders.ah;
import net.optifine.util.ak;

public class TextureAtlasSprite {
   private final String cco;
   protected List<int[][]> ccp = Lists.newArrayList();
   protected int[][] ccq;
   private AnimationMetadataSection ccr;
   protected boolean cch;
   protected int ccj;
   protected int cck;
   protected int width;
   protected int height;
   private float ccs;
   private float cct;
   private float ccu;
   private float ccv;
   protected int ccw;
   protected int qJ;
   private static String ccx = "builtin/clock";
   private static String ccy = "builtin/compass";
   private int ccz = -1;
   public float ccA;
   public float ccB;
   public int ccC;
   public int ccD;
   public int ccE = -1;
   public TextureAtlasSprite ccF = null;
   public boolean ccG = false;
   public int ccH = 0;
   public TextureAtlasSprite ccI = null;
   public TextureAtlasSprite ccJ = null;
   public boolean ccK = false;
   public boolean cbT = false;
   public TextureAtlasSprite ccL = null;
   private int ccM = -1;
   private boolean ccN = false;

   private TextureAtlasSprite(String var1, boolean var2) {
      this.cco = var1;
      this.ccG = var2;
   }

   public TextureAtlasSprite(String var1) {
      this.cco = var1;
      if (a.Mq()) {
         this.ccF = new TextureAtlasSprite(this.OO() + ".spriteSingle", true);
      }
   }

   protected static TextureAtlasSprite j(ResourceLocation var0) {
      String var1 = var0.toString();
      return (TextureAtlasSprite)(ccx.equals(var1) ? new TextureClock(var1) : (ccy.equals(var1) ? new TextureCompass(var1) : new TextureAtlasSprite(var1)));
   }

   public static void dr(String var0) {
      ccx = var0;
   }

   public static void ds(String var0) {
      ccy = var0;
   }

   public void a(int var1, int var2, int var3, int var4, boolean var5) {
      this.ccj = var3;
      this.cck = var4;
      this.cch = var5;
      float var6 = (float)(0.01F / (double)var1);
      float var7 = (float)(0.01F / (double)var2);
      this.ccs = (float)var3 / (float)((double)var1) + var6;
      this.cct = (float)(var3 + this.width) / (float)((double)var1) - var6;
      this.ccu = (float)var4 / (float)var2 + var7;
      this.ccv = (float)(var4 + this.height) / (float)var2 - var7;
      this.ccA = Math.min(this.ccs, this.cct);
      this.ccB = Math.min(this.ccu, this.ccv);
      if (this.ccF != null) {
         this.ccF.a(this.width, this.height, 0, 0, false);
      }

      if (this.ccI != null) {
         this.ccI.f(this);
      }

      if (this.ccJ != null) {
         this.ccJ.f(this);
      }
   }

   public void f(TextureAtlasSprite var1) {
      this.ccj = var1.ccj;
      this.cck = var1.cck;
      this.width = var1.width;
      this.height = var1.height;
      this.cch = var1.cch;
      this.ccs = var1.ccs;
      this.cct = var1.cct;
      this.ccu = var1.ccu;
      this.ccv = var1.ccv;
      if (var1 != a.Rn().Pg()) {
         this.ccz = var1.ccz;
      }

      this.ccA = var1.ccA;
      this.ccB = var1.ccB;
      this.ccC = var1.ccC;
      this.ccD = var1.ccD;
      this.ccE = var1.ccE;
      this.ccH = var1.ccH;
      if (this.ccF != null) {
         this.ccF.a(this.width, this.height, 0, 0, false);
      }

      this.ccM = var1.ccM;
   }

   public int OG() {
      return this.ccj;
   }

   public int OH() {
      return this.cck;
   }

   public int OI() {
      return this.width;
   }

   public int OJ() {
      return this.height;
   }

   public float OK() {
      return this.ccs;
   }

   public float OL() {
      return this.cct;
   }

   public float ao(double var1) {
      float var3 = this.cct - this.ccs;
      return this.ccs + var3 * (float)var1 / 16.0F;
   }

   public float OM() {
      return this.ccu;
   }

   public float ON() {
      return this.ccv;
   }

   public float ap(double var1) {
      float var3 = this.ccv - this.ccu;
      return this.ccu + var3 * ((float)var1 / 16.0F);
   }

   public String OO() {
      return this.cco;
   }

   public void OP() {
      if (this.ccr != null) {
         this.ccN = !bi.bd() || bi.jo(this.ccM);
         this.qJ++;
         if (this.qJ >= this.ccr.dV(this.ccw)) {
            int var1 = this.ccr.dX(this.ccw);
            int var2 = this.ccr.OR() == 0 ? this.ccp.size() : this.ccr.OR();
            this.ccw = (this.ccw + 1) % var2;
            this.qJ = 0;
            int var3 = this.ccr.dX(this.ccw);
            boolean var4 = false;
            boolean var5 = this.ccG;
            if (!this.ccN) {
               return;
            }

            if (var1 != var3 && var3 >= 0 && var3 < this.ccp.size()) {
               TextureUtil.a(this.ccp.get(var3), this.width, this.height, this.ccj, this.cck, false, var5);
            }
         } else if (this.ccr.QM()) {
            if (!this.ccN) {
               return;
            }

            this.OQ();
         }
      }
   }

   private void OQ() {
      double var1 = 1.0 - (double)this.qJ / (double)this.ccr.dV(this.ccw);
      int var3 = this.ccr.dX(this.ccw);
      int var4 = this.ccr.OR() == 0 ? this.ccp.size() : this.ccr.OR();
      int var5 = this.ccr.dX((this.ccw + 1) % var4);
      if (var3 != var5 && var5 >= 0 && var5 < this.ccp.size()) {
         int[][] var6 = this.ccp.get(var3);
         int[][] var7 = this.ccp.get(var5);
         if (this.ccq == null || this.ccq.length != var6.length) {
            this.ccq = new int[var6.length][];
         }

         for (int var8 = 0; var8 < var6.length; var8++) {
            if (this.ccq[var8] == null) {
               this.ccq[var8] = new int[var6[var8].length];
            }

            if (var8 < var7.length && var7[var8].length == var6[var8].length) {
               for (int var9 = 0; var9 < var6[var8].length; var9++) {
                  int var10 = var6[var8][var9];
                  int var11 = var7[var8][var9];
                  int var12 = (int)((double)((var10 & 0xFF0000) >> 16) * var1 + (double)((var11 & 0xFF0000) >> 16) * (1.0 - var1));
                  int var13 = (int)((double)((var10 & 0xFF00) >> 8) * var1 + (double)((var11 & 0xFF00) >> 8) * (1.0 - var1));
                  int var14 = (int)((double)(var10 & 0xFF) * var1 + (double)(var11 & 0xFF) * (1.0 - var1));
                  this.ccq[var8][var9] = var10 & 0xFF000000 | var12 << 16 | var13 << 8 | var14;
               }
            }
         }

         TextureUtil.a(this.ccq, this.width, this.height, this.ccj, this.cck, false, false);
      }
   }

   public int[][] dD(int var1) {
      return this.ccp.get(var1);
   }

   public int OR() {
      return this.ccp.size();
   }

   public void dE(int var1) {
      this.width = var1;
      if (this.ccF != null) {
         this.ccF.dE(this.width);
      }
   }

   public void dF(int var1) {
      this.height = var1;
      if (this.ccF != null) {
         this.ccF.dF(this.height);
      }
   }

   public void a(BufferedImage[] var1, AnimationMetadataSection var2) {
      this.OU();
      int var3 = var1[0].getWidth();
      int var4 = var1[0].getHeight();
      this.width = var3;
      this.height = var4;
      if (this.ccF != null) {
         this.ccF.width = this.width;
         this.ccF.height = this.height;
      }

      int[][] var5 = new int[var1.length][];

      for (int var6 = 0; var6 < var1.length; var6++) {
         BufferedImage var7 = var1[var6];
         if (var7 != null) {
            if (this.width >> var6 != var7.getWidth()) {
               var7 = ak.a(var7, this.width >> var6);
            }

            if (var6 > 0 && (var7.getWidth() != var3 >> var6 || var7.getHeight() != var4 >> var6)) {
               throw new RuntimeException(
                  String.format(
                     "Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", var6, var7.getWidth(), var7.getHeight(), var3 >> var6, var4 >> var6
                  )
               );
            }

            var5[var6] = new int[var7.getWidth() * var7.getHeight()];
            var7.getRGB(0, 0, var7.getWidth(), var7.getHeight(), var5[var6], 0, var7.getWidth());
         }
      }

      if (var2 == null) {
         if (var4 != var3) {
            throw new RuntimeException("broken aspect ratio and not an animation");
         }

         this.ccp.add(var5);
      } else {
         int var11 = var4 / var3;
         int var13 = var3;
         int var8 = var3;
         this.height = this.width;
         if (var2.OR() > 0) {
            for (int var10 : var2.QN()) {
               if (var10 >= var11) {
                  throw new RuntimeException("invalid frameindex " + var10);
               }

               this.dH(var10);
               this.ccp.set(var10, a(var5, var13, var8, var10));
            }

            this.ccr = var2;
         } else {
            ArrayList var16 = Lists.newArrayList();

            for (int var18 = 0; var18 < var11; var18++) {
               this.ccp.add(a(var5, var13, var8, var18));
               var16.add(new AnimationFrame(var18, -1));
            }

            this.ccr = new AnimationMetadataSection(var16, this.width, this.height, var2.QI(), var2.QM());
         }
      }

      if (!this.ccK) {
         if (a.aps()) {
            this.Pc();
         }

         for (int var12 = 0; var12 < this.ccp.size(); var12++) {
            int[][] var14 = this.ccp.get(var12);
            if (var14 != null && !this.cco.startsWith("minecraft:blocks/leaves_")) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  int[] var17 = var14[var15];
                  this.h(var17);
               }
            }
         }

         if (this.ccF != null) {
            this.ccF.a(var1, var2);
         }
      }
   }

   public void dG(int var1) {
      ArrayList var2 = Lists.newArrayList();

      for (int var3 = 0; var3 < this.ccp.size(); var3++) {
         int[][] var4 = this.ccp.get(var3);
         if (var4 != null) {
            try {
               var2.add(TextureUtil.a(var1, this.width, var4));
            } catch (Throwable var8) {
               net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var8, "Generating mipmaps for frame");
               i var7 = var6.eb("Frame being iterated");
               var7.b("Frame index", var3);
               var7.a("Frame sizes", new TextureAtlasSprite$1(this, var4));
               throw new cl(var6);
            }
         }
      }

      this.u(var2);
      if (this.ccF != null) {
         this.ccF.dG(var1);
      }
   }

   private void dH(int var1) {
      if (this.ccp.size() <= var1) {
         for (int var2 = this.ccp.size(); var2 <= var1; var2++) {
            this.ccp.add(null);
         }
      }

      if (this.ccF != null) {
         this.ccF.dH(var1);
      }
   }

   private static int[][] a(int[][] var0, int var1, int var2, int var3) {
      int[][] var4 = new int[var0.length][];

      for (int var5 = 0; var5 < var0.length; var5++) {
         int[] var6 = var0[var5];
         if (var6 != null) {
            var4[var5] = new int[(var1 >> var5) * (var2 >> var5)];
            System.arraycopy(var6, var3 * var4[var5].length, var4[var5], 0, var4[var5].length);
         }
      }

      return var4;
   }

   public void OS() {
      this.ccp.clear();
      if (this.ccF != null) {
         this.ccF.OS();
      }
   }

   public boolean OT() {
      return this.ccr != null;
   }

   public void u(List<int[][]> var1) {
      this.ccp = var1;
      if (this.ccF != null) {
         this.ccF.u(var1);
      }
   }

   private void OU() {
      this.ccr = null;
      this.u(Lists.newArrayList());
      this.ccw = 0;
      this.qJ = 0;
      if (this.ccF != null) {
         this.ccF.OU();
      }
   }

   @Override
   public String toString() {
      return "TextureAtlasSprite{name='"
         + this.cco
         + "', frameCount="
         + this.ccp.size()
         + ", rotated="
         + this.cch
         + ", x="
         + this.ccj
         + ", y="
         + this.cck
         + ", height="
         + this.height
         + ", width="
         + this.width
         + ", u0="
         + this.ccs
         + ", u1="
         + this.cct
         + ", v0="
         + this.ccu
         + ", v1="
         + this.ccv
         + "}";
   }

   public boolean a(IResourceManager var1, ResourceLocation var2) {
      return false;
   }

   public boolean b(IResourceManager var1, ResourceLocation var2) {
      return true;
   }

   public int OV() {
      return this.ccz;
   }

   public void dI(int var1) {
      this.ccz = var1;
   }

   public void a(net.optifine.util.i var1) {
      if (this.ccz < 0) {
         this.ccz = var1.aJP();
      }
   }

   public int OW() {
      return this.ccM;
   }

   public void dJ(int var1) {
      this.ccM = var1;
      if (this.ccI != null) {
         this.ccI.dJ(var1);
      }

      if (this.ccJ != null) {
         this.ccJ.dJ(var1);
      }
   }

   public boolean OX() {
      return this.ccN;
   }

   private void h(int[] var1) {
      if (var1 != null) {
         long var2 = 0L;
         long var4 = 0L;
         long var6 = 0L;
         long var8 = 0L;

         for (int var10 = 0; var10 < var1.length; var10++) {
            int var11 = var1[var10];
            int var12 = var11 >> 24 & 0xFF;
            if (var12 >= 16) {
               int var13 = var11 >> 16 & 0xFF;
               int var14 = var11 >> 8 & 0xFF;
               int var15 = var11 & 0xFF;
               var2 += (long)var13;
               var4 += (long)var14;
               var6 += (long)var15;
               var8++;
            }
         }

         if (var8 > 0L) {
            int var17 = (int)(var2 / var8);
            int var18 = (int)(var4 / var8);
            int var19 = (int)(var6 / var8);
            int var20 = var17 << 16 | var18 << 8 | var19;

            for (int var21 = 0; var21 < var1.length; var21++) {
               int var22 = var1[var21];
               int var16 = var22 >> 24 & 0xFF;
               if (var16 <= 16) {
                  var1[var21] = var20;
               }
            }
         }
      }
   }

   public double aD(float var1) {
      float var2 = this.cct - this.ccs;
      return (double)((var1 - this.ccs) / var2 * 16.0F);
   }

   public double aE(float var1) {
      float var2 = this.ccv - this.ccu;
      return (double)((var1 - this.ccu) / var2 * 16.0F);
   }

   public void OY() {
      if (this.ccE < 0) {
         this.ccE = TextureUtil.Po();
         TextureUtil.t(this.ccE, this.ccH, this.width, this.height);
         ak.aKk();
      }

      ak.ap(this.ccE);
   }

   public void OZ() {
      if (this.ccE >= 0) {
         TextureUtil.cO(this.ccE);
         this.ccE = -1;
      }
   }

   public float aF(float var1) {
      var1 -= this.ccA;
      float var2 = (float)this.ccC / (float)this.width;
      return var1 * var2;
   }

   public float aG(float var1) {
      var1 -= this.ccB;
      float var2 = (float)this.ccD / (float)this.height;
      return var1 * var2;
   }

   public List<int[][]> Pa() {
      return new ArrayList<>(this.ccp);
   }

   public AnimationMetadataSection Pb() {
      return this.ccr;
   }

   public void a(AnimationMetadataSection var1) {
      this.ccr = var1;
   }

   private void Pc() {
      if (ah.eGu) {
         String var1 = this.cco + "_n";
         ResourceLocation var2 = new ResourceLocation(var1);
         var2 = a.Rn().m(var2);
         if (a.F(var2)) {
            this.ccI = new TextureAtlasSprite(var1);
            this.ccI.ccK = true;
            this.ccI.f(this);
            this.ccI.dG(this.ccH);
         }
      }

      if (ah.eGv) {
         String var3 = this.cco + "_s";
         ResourceLocation var5 = new ResourceLocation(var3);
         var5 = a.Rn().m(var5);
         if (a.F(var5)) {
            this.ccJ = new TextureAtlasSprite(var3);
            this.ccJ.ccK = true;
            this.ccJ.f(this);
            this.ccJ.dG(this.ccH);
         }
      }
   }
}
