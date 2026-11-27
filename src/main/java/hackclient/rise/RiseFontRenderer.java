package hackclient.rise;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.ResourceLocation;
import net.optifine.s;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class RiseFontRenderer extends agm implements IResourceManagerReloadListener {
   private static final ResourceLocation[] aLg = new ResourceLocation[256];
   private final int[] aLh = new int[256];
   public static int aLi = 9;
   public Random aLj = new Random();
   private final byte[] aLk = new byte[65536];
   private final int[] aLl = new int[32];
   private ResourceLocation aLm;
   private final TextureManager aLn;
   private float aLo;
   private float aLp;
   private boolean aLq;
   private boolean aLr;
   private float aLs;
   private float aLt;
   private float aLu;
   private float arW;
   private int aLv;
   private boolean aLw;
   private boolean aLx;
   private boolean aLy;
   private boolean aLz;
   private boolean aLA;
   public net.minecraft.client.settings.a aLB;
   public ResourceLocation aLC;
   public float aLD = 1.0F;
   private final float[] aLE = new float[256];
   private boolean aLF = false;
   private final net.optifine.render.f aLG = new net.optifine.render.f();

   public RiseFontRenderer(net.minecraft.client.settings.a var1, ResourceLocation var2, TextureManager var3, boolean var4) {
      this.aLB = var1;
      this.aLC = var2;
      this.aLm = var2;
      this.aLn = var3;
      this.aLq = var4;
      this.aLm = net.optifine.util.l.R(this.aLC);
      this.a(this.aLm);

      for (int var5 = 0; var5 < 32; var5++) {
         int var6 = (var5 >> 3 & 1) * 85;
         int var7 = (var5 >> 2 & 1) * 170 + var6;
         int var8 = (var5 >> 1 & 1) * 170 + var6;
         int var9 = (var5 & 1) * 170 + var6;
         if (var5 == 6) {
            var7 += 85;
         }

         if (var1.cjR) {
            int var10 = (var7 * 30 + var8 * 59 + var9 * 11) / 100;
            int var11 = (var7 * 30 + var8 * 70) / 100;
            int var12 = (var7 * 30 + var9 * 70) / 100;
            var7 = var10;
            var8 = var11;
            var9 = var12;
         }

         if (var5 >= 16) {
            var7 /= 4;
            var8 /= 4;
            var9 /= 4;
         }

         this.aLl[var5] = (var7 & 0xFF) << 16 | (var8 & 0xFF) << 8 | var9 & 0xFF;
      }

      this.ub();
   }

   @Override
   public void a(IResourceManager var1) {
      this.aLm = net.optifine.util.l.R(this.aLC);

      for (int var2 = 0; var2 < aLg.length; var2++) {
         aLg[var2] = null;
      }

      this.ua();
      this.ub();
   }

   private void ua() {
      BufferedImage var1;
      try {
         var1 = TextureUtil.d(this.b(this.aLm));
      } catch (Exception var21) {
         throw new RuntimeException(var21);
      }

      Properties var2 = net.optifine.util.l.Q(this.aLm);
      this.aLF = net.optifine.util.l.b(var2, "blend", false);
      int var3 = var1.getWidth();
      int var4 = var1.getHeight();
      int var5 = var3 / 16;
      int var6 = var4 / 16;
      float var7 = (float)var3 / 128.0F;
      float var8 = net.minecraft.src.a.F(var7, 1.0F, 2.0F);
      this.aLD = 1.0F / var8;
      float var9 = net.optifine.util.l.a(var2, "offsetBold", -1.0F);
      if (var9 >= 0.0F) {
         this.aLD = var9;
      }

      int[] var10 = new int[var3 * var4];
      var1.getRGB(0, 0, var3, var4, var10, 0, var3);

      for (int var11 = 0; var11 < 256; var11++) {
         int var12 = var11 % 16;
         int var13 = var11 / 16;
         int var14 = 0;

         for (var14 = var5 - 1; var14 >= 0; var14--) {
            int var15 = var12 * var5 + var14;
            boolean var16 = true;

            for (int var17 = 0; var17 < var6 && var16; var17++) {
               int var18 = (var13 * var6 + var17) * var3;
               int var19 = var10[var15 + var18];
               int var20 = var19 >> 24 & 0xFF;
               if (var20 > 16) {
                  var16 = false;
                  break;
               }
            }

            if (!var16) {
               break;
            }
         }

         if (var11 == 65) {
            var11 = var11;
         }

         if (var11 == 32) {
            if (var5 <= 8) {
               var14 = (int)(2.0F * var7);
            } else {
               var14 = (int)(1.5F * var7);
            }
         }

         this.aLE[var11] = (float)(var14 + 1) / var7 + 1.0F;
      }

      net.optifine.util.l.a(var2, this.aLE);

      for (int var22 = 0; var22 < this.aLh.length; var22++) {
         this.aLh[var22] = Math.round(this.aLE[var22]);
      }
   }

   private void ub() {
      InputStream var1 = null;

      try {
         var1 = this.b(new ResourceLocation("font/glyph_sizes.bin"));
         var1.read(this.aLk);
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      } finally {
         IOUtils.closeQuietly(var1);
      }
   }

   private float a(char var1, boolean var2) {
      if (var1 != ' ' && var1 != 160) {
         int var3 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         return var3 != -1 && !this.aLq ? this.g(var3, var2) : this.b(var1, var2);
      } else {
         return !this.aLq ? this.aLE[var1] : 4.0F;
      }
   }

   private float g(int var1, boolean var2) {
      int var3 = var1 % 16 * 8;
      int var4 = var1 / 16 * 8;
      int var5 = var2 ? 1 : 0;
      this.a(this.aLm);
      float var6 = this.aLE[var1];
      GL11.glBegin(5);
      GL11.glTexCoord2f((float)var3 / 128.0F, (float)var4 / 128.0F);
      GL11.glVertex3f(this.aLo + (float)var5, this.aLp, 0.0F);
      GL11.glTexCoord2f((float)var3 / 128.0F, ((float)var4 + 7.99F) / 128.0F);
      GL11.glVertex3f(this.aLo - (float)var5, this.aLp + 7.99F, 0.0F);
      GL11.glTexCoord2f(((float)var3 + 7.99F - 1.0F) / 128.0F, (float)var4 / 128.0F);
      GL11.glVertex3f(this.aLo + 7.99F - 1.0F + (float)var5, this.aLp, 0.0F);
      GL11.glTexCoord2f(((float)var3 + 7.99F - 1.0F) / 128.0F, ((float)var4 + 7.99F) / 128.0F);
      GL11.glVertex3f(this.aLo + 7.99F - 1.0F - (float)var5, this.aLp + 7.99F, 0.0F);
      GL11.glEnd();
      return var6;
   }

   private ResourceLocation an(int var1) {
      if (aLg[var1] == null) {
         aLg[var1] = new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", var1));
         aLg[var1] = net.optifine.util.l.R(aLg[var1]);
      }

      return aLg[var1];
   }

   private void ao(int var1) {
      this.a(this.an(var1));
   }

   private float b(char var1, boolean var2) {
      if (this.aLk[var1] == 0) {
         return 0.0F;
      } else {
         int var3 = var1 / 256;
         this.ao(var3);
         int var4 = this.aLk[var1] >>> 4;
         int var5 = this.aLk[var1] & 15;
         float var6 = (float)var4;
         float var7 = (float)(var5 + 1);
         float var8 = (float)(var1 % 16 * 16) + var6;
         float var9 = (float)((var1 & 255) / 16 * 16);
         float var10 = var7 - var6 - 0.02F;
         float var11 = var2 ? 1.0F : 0.0F;
         GL11.glBegin(5);
         GL11.glTexCoord2f(var8 / 256.0F, var9 / 256.0F);
         GL11.glVertex3f(this.aLo + var11, this.aLp, 0.0F);
         GL11.glTexCoord2f(var8 / 256.0F, (var9 + 15.98F) / 256.0F);
         GL11.glVertex3f(this.aLo - var11, this.aLp + 7.99F, 0.0F);
         GL11.glTexCoord2f((var8 + var10) / 256.0F, var9 / 256.0F);
         GL11.glVertex3f(this.aLo + var10 / 2.0F + var11, this.aLp, 0.0F);
         GL11.glTexCoord2f((var8 + var10) / 256.0F, (var9 + 15.98F) / 256.0F);
         GL11.glVertex3f(this.aLo + var10 / 2.0F - var11, this.aLp + 7.99F, 0.0F);
         GL11.glEnd();
         return (var7 - var6) / 2.0F + 1.0F;
      }
   }

   @Override
   public int b(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2, var4, var6, true);
   }

   @Override
   public int a(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2, var4, var6, false);
   }

   @Override
   public int b(String var1, double var2, double var4, int var6, boolean var7) {
      var4--;
      this.uf();
      if (this.aLF) {
         GlStateManager.b(this.aLG);
         GlStateManager.uk();
         GlStateManager.R(770, 771);
      }

      this.uc();
      int var10;
      if (var7) {
         var10 = this.a(var1, (float)var2 + 1.0F, (float)var4 + 1.0F, var6, true);
         var10 = Math.max(var10, this.a(var1, (float)var2, (float)var4, var6, false));
      } else {
         var10 = this.a(var1, (float)var2, (float)var4, var6, false);
      }

      if (this.aLF) {
         GlStateManager.c(this.aLG);
      }

      return var10;
   }

   private String bR(String var1) {
      try {
         Bidi var2 = new Bidi(new ArabicShaping(8).shape(var1), 127);
         var2.setReorderingMode(0);
         return var2.writeReordered(2);
      } catch (ArabicShapingException var3) {
         return var1;
      }
   }

   private void uc() {
      this.aLw = false;
      this.aLx = false;
      this.aLy = false;
      this.aLz = false;
      this.aLA = false;
   }

   private void f(String var1, boolean var2) {
      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 == 167 && var3 + 1 < var1.length()) {
            int var8 = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(var1.charAt(var3 + 1)));
            if (var8 < 16) {
               this.aLw = false;
               this.aLx = false;
               this.aLA = false;
               this.aLz = false;
               this.aLy = false;
               if (var8 < 0) {
                  var8 = 15;
               }

               if (var2) {
                  var8 += 16;
               }

               int var9 = this.aLl[var8];
               if (net.minecraft.src.a.api()) {
                  var9 = s.bD(var8, var9);
               }

               this.aLv = var9;
               this.a((float)(var9 >> 16) / 255.0F, (float)(var9 >> 8 & 0xFF) / 255.0F, (float)(var9 & 0xFF) / 255.0F, this.arW);
            } else if (var8 == 17) {
               this.aLx = true;
            } else if (var8 == 21) {
               this.aLw = false;
               this.aLx = false;
               this.aLA = false;
               this.aLz = false;
               this.aLy = false;
               this.a(this.aLs, this.aLt, this.aLu, this.arW);
            }

            var3++;
         } else {
            float var5 = !this.aLq ? this.aLD : 0.5F;
            boolean var6 = (var4 == 0 || this.aLq) && var2;
            if (var6) {
               this.aLo -= var5;
               this.aLp -= var5;
            }

            float var7 = this.a(var4, this.aLy);
            if (var6) {
               this.aLo += var5;
               this.aLp += var5;
            }

            if (this.aLx) {
               this.aLo += var5;
               if (var6) {
                  this.aLo -= var5;
                  this.aLp -= var5;
               }

               this.a(var4, this.aLy);
               this.aLo -= var5;
               if (var6) {
                  this.aLo += var5;
                  this.aLp += var5;
               }

               var7 += var5;
            }

            this.y(var7);
         }
      }
   }

   protected void y(float var1) {
      if (this.aLz) {
         Tessellator var2 = Tessellator.LU();
         WorldRenderer var3 = var2.LV();
         GlStateManager.KA();
         var3.a(7, DefaultVertexFormats.cfc);
         int var4 = this.aLz ? -1 : 0;
         var3.H((double)(this.aLo + (float)var4), (double)(this.aLp + (float)aLi), 0.0).Mj();
         var3.H((double)(this.aLo + var1), (double)(this.aLp + (float)aLi), 0.0).Mj();
         var3.H((double)(this.aLo + var1), (double)(this.aLp + (float)aLi - 1.0F), 0.0).Mj();
         var3.H((double)(this.aLo + (float)var4), (double)(this.aLp + (float)aLi - 1.0F), 0.0).Mj();
         var2.qu();
         GlStateManager.Kz();
      }

      this.aLo += var1;
   }

   private int a(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.aLr) {
         int var7 = this.bQ(this.bR(var1));
         var2 = var2 + var4 - var7;
      }

      return this.a(var1, (float)var2, (float)var3, var5, var6);
   }

   private int a(String var1, float var2, float var3, int var4, boolean var5) {
      if (var1 == null) {
         return 0;
      } else {
         if (this.aLr) {
            var1 = this.bR(var1);
         }

         if ((var4 & -67108864) == 0) {
            var4 |= -16777216;
         }

         if (var5) {
            var4 = (var4 & 16579836) >> 2 | var4 & 0xFF000000;
         }

         this.aLs = (float)(var4 >> 16 & 0xFF) / 255.0F;
         this.aLt = (float)(var4 >> 8 & 0xFF) / 255.0F;
         this.aLu = (float)(var4 & 0xFF) / 255.0F;
         this.arW = (float)(var4 >> 24 & 0xFF) / 255.0F;
         this.a(this.aLs, this.aLt, this.aLu, this.arW);
         this.aLo = var2;
         this.aLp = var3;
         this.f(var1, var5);
         return (int)this.aLo;
      }
   }

   @Override
   public int bQ(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         float var2 = 0.0F;
         boolean var3 = false;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            float var6 = this.c(var5);
            if (var6 < 0.0F && var4 < var1.length() - 1) {
               var5 = var1.charAt(++var4);
               if (var5 == 'l' || var5 == 'L') {
                  var3 = true;
               } else if (var5 == 'r' || var5 == 'R') {
                  var3 = false;
               }

               var6 = 0.0F;
            }

            var2 += var6;
            if (var3 && var6 > 0.0F) {
               var2 += this.aLq ? 1.0F : this.aLD;
            }
         }

         return Math.round(var2);
      }
   }

   @Override
   public int c(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2 - (double)(this.bQ(var1) >> 1), var4, var6, false);
   }

   @Override
   public int d(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2 - (double)this.bQ(var1), var4, var6, false);
   }

   @Override
   public float tZ() {
      return (float)aLi;
   }

   @Override
   public void a(char var1, int var2, int var3, Color var4) {
      this.b(String.valueOf(var1), (double)var2, (double)var3, var4.getRGB());
   }

   public int b(char var1) {
      return Math.round(this.c(var1));
   }

   private float c(char var1) {
      if (var1 == 167) {
         return -1.0F;
      } else if (var1 != ' ' && var1 != 160) {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var1 > 0 && var2 != -1 && !this.aLq) {
            return this.aLE[var2];
         } else if (this.aLk[var1] != 0) {
            int var3 = this.aLk[var1] >>> 4;
            int var4 = this.aLk[var1] & 15;
            if (var4 > 7) {
               var4 = 15;
               var3 = 0;
            }

            var4++;
            return (float)((var4 - var3) / 2 + 1);
         } else {
            return 0.0F;
         }
      } else {
         return this.aLE[32];
      }
   }

   public String k(String var1, int var2) {
      return this.a(var1, var2, false);
   }

   public String a(String var1, int var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      float var5 = 0.0F;
      int var6 = var3 ? var1.length() - 1 : 0;
      int var7 = var3 ? -1 : 1;
      boolean var8 = false;
      boolean var9 = false;

      for (int var10 = var6; var10 >= 0 && var10 < var1.length() && var5 < (float)var2; var10 += var7) {
         char var11 = var1.charAt(var10);
         float var12 = this.c(var11);
         if (var8) {
            var8 = false;
            if (var11 == 'l' || var11 == 'L') {
               var9 = true;
            } else if (var11 == 'r' || var11 == 'R') {
               var9 = false;
            }
         } else if (var12 < 0.0F) {
            var8 = true;
         } else {
            var5 += var12;
            if (var9) {
               var5++;
            }
         }

         if (var5 > (float)var2) {
            break;
         }

         if (var3) {
            var4.insert(0, var11);
         } else {
            var4.append(var11);
         }
      }

      return var4.toString();
   }

   private String bS(String var1) {
      while (var1 != null && var1.endsWith("\n")) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      return var1;
   }

   public void a(String var1, int var2, int var3, int var4, int var5) {
      if (this.aLF) {
         GlStateManager.b(this.aLG);
         GlStateManager.uk();
         GlStateManager.R(770, 771);
      }

      this.uc();
      this.aLv = var5;
      var1 = this.bS(var1);
      this.a(var1, var2, var3, var4, false);
      if (this.aLF) {
         GlStateManager.c(this.aLG);
      }
   }

   private void a(String var1, int var2, int var3, int var4, boolean var5) {
      for (String var7 : this.m(var1, var4)) {
         this.a(var7, var2, var3, var4, this.aLv, var5);
         var3 += aLi;
      }
   }

   public int l(String var1, int var2) {
      return aLi * this.m(var1, var2).size();
   }

   public void D(boolean var1) {
      this.aLq = var1;
   }

   public boolean ud() {
      return this.aLq;
   }

   public void E(boolean var1) {
      this.aLr = var1;
   }

   public List<String> m(String var1, int var2) {
      return Arrays.asList(this.n(var1, var2).split("\n"));
   }

   String n(String var1, int var2) {
      if (var1.length() <= 1) {
         return var1;
      } else {
         int var3 = this.o(var1, var2);
         if (var1.length() <= var3) {
            return var1;
         } else {
            String var4 = var1.substring(0, var3);
            char var5 = var1.charAt(var3);
            boolean var6 = var5 == ' ' || var5 == '\n';
            String var7 = bT(var4) + var1.substring(var3 + (var6 ? 1 : 0));
            return var4 + "\n" + this.n(var7, var2);
         }
      }
   }

   private int o(String var1, int var2) {
      int var3 = var1.length();
      float var4 = 0.0F;
      int var5 = 0;
      int var6 = -1;

      for (boolean var7 = false; var5 < var3; var5++) {
         char var8 = var1.charAt(var5);
         switch (var8) {
            case '\n':
               var5--;
               break;
            case ' ':
               var6 = var5;
            default:
               var4 += (float)this.b(var8);
               if (var7) {
                  var4++;
               }
               break;
            case '§':
               if (var5 < var3 - 1) {
                  char var9 = var1.charAt(++var5);
                  if (var9 == 'l' || var9 == 'L') {
                     var7 = true;
                  } else if (var9 == 'r' || var9 == 'R' || d(var9)) {
                     var7 = false;
                  }
               }
         }

         if (var8 == '\n') {
            var6 = ++var5;
            break;
         }

         if (Math.round(var4) > var2) {
            break;
         }
      }

      return var5 != var3 && var6 != -1 && var6 < var5 ? var6 : var5;
   }

   private static boolean d(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F';
   }

   private static boolean e(char var0) {
      return var0 >= 'k' && var0 <= 'o' || var0 >= 'K' && var0 <= 'O' || var0 == 'r' || var0 == 'R';
   }

   public static String bT(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = -1;
      int var3 = var0.length();

      while ((var2 = var0.indexOf(167, var2 + 1)) != -1) {
         if (var2 < var3 - 1) {
            char var4 = var0.charAt(var2 + 1);
            if (d(var4)) {
               var1 = new StringBuilder("§" + var4);
            } else if (e(var4)) {
               var1.append("§").append(var4);
            }
         }
      }

      return var1.toString();
   }

   public boolean ue() {
      return this.aLr;
   }

   public int f(char var1) {
      int var2 = "0123456789abcdef".indexOf(var1);
      if (var2 >= 0 && var2 < this.aLl.length) {
         int var3 = this.aLl[var2];
         if (net.minecraft.src.a.api()) {
            var3 = s.bD(var2, var3);
         }

         return var3;
      } else {
         return 16777215;
      }
   }

   protected void a(float var1, float var2, float var3, float var4) {
      GlStateManager.e(var1, var2, var3, var4);
   }

   protected void uf() {
      GlStateManager.uf();
   }

   protected void a(ResourceLocation var1) {
      this.aLn.a(var1);
   }

   protected InputStream b(ResourceLocation var1) {
      return net.minecraft.client.d.BL().Cd().v(var1).getInputStream();
   }
}
