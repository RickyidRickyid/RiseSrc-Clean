package hackclient.rise;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.lang.Character.UnicodeScript;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class agp extends agm {
   private static final String aLK = "ABCDEFGHOKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
   private static final String aLL = "0123456789abcdefklmnor";
   private static final Color aLM = new Color(255, 255, 255, 0);
   private static final float aLN = 0.5F;
   private static final float aLO = 2.0F;
   private static final char aLP = '§';
   private static final int[] aLQ = new int[32];
   private static final int aLR = 256;
   private static final int aLS = 65535;
   private static final int aLT = 4;
   private static final int aLU = 255;
   private final Font aLV;
   private final boolean aLW;
   private final float aLX;
   private final ago[] aLY = new ago[256];
   private final ago[] aLZ = new ago[65535];
   private final ago[] aMa = new ago[256];
   private boolean aMb = true;
   private boolean aMc = false;
   private agr aMd;
   private agr aMe;
   private agr aMf;
   private agr aMg;

   public void a(agr var1) {
      this.aMd = var1;
   }

   public void b(agr var1) {
      this.aMe = var1;
   }

   public void c(agr var1) {
      this.aMf = var1;
   }

   public void d(agr var1) {
      this.aMg = var1;
   }

   public agp(Font var1, boolean var2, boolean var3, boolean var4) {
      ui();
      this.aMb = var3;
      this.aLV = var1;
      this.aLW = var2;
      this.aLX = (float)(
         var1.getStringBounds("ABCDEFGHOKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", new FontRenderContext(new AffineTransform(), var3, var2)).getHeight()
            / 2.0
      );
      this.a(this.aLY, 0);
      this.a(this.aMa, 1);
      this.aMc = var4;
      if (this.aMc) {
         this.a(this.aLZ, 0);
      }
   }

   public agp(Font var1, boolean var2, boolean var3) {
      ui();
      this.aMb = var3;
      this.aLV = var1;
      this.aLW = var2;
      this.aLX = (float)(
         var1.getStringBounds("ABCDEFGHOKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", new FontRenderContext(new AffineTransform(), var3, var2)).getHeight()
            / 2.0
      );
      this.a(this.aLY, 0);
      this.a(this.aMa, 1);
   }

   public agp(Font var1, boolean var2) {
      ui();
      this.aLV = var1;
      this.aLW = var2;
      this.aLX = (float)(
         var1.getStringBounds("ABCDEFGHOKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", new FontRenderContext(new AffineTransform(), true, var2)).getHeight()
            / 2.0
      );
      this.a(this.aLY, 0);
      this.a(this.aMa, 1);
   }

   public static void ui() {
      for (int var0 = 0; var0 < 32; var0++) {
         int var1 = (var0 >> 3 & 1) * 85;
         int var2 = (var0 >> 2 & 1) * 170 + var1;
         int var3 = (var0 >> 1 & 1) * 170 + var1;
         int var4 = (var0 & 1) * 170 + var1;
         if (var0 == 6) {
            var2 += 85;
         }

         if (var0 >= 16) {
            var2 /= 4;
            var3 /= 4;
            var4 /= 4;
         }

         aLQ[var0] = (var2 & 0xFF) << 16 | (var3 & 0xFF) << 8 | var4 & 0xFF;
      }
   }

   public void a(ago[] var1, int var2) {
      Font var3 = this.aLV.deriveFont(var2);
      BufferedImage var4 = new BufferedImage(1, 1, 2);
      Graphics2D var5 = (Graphics2D)var4.getGraphics();
      FontMetrics var6 = var5.getFontMetrics(var3);

      for (int var7 = 0; var7 < var1.length; var7++) {
         char var8 = (char)var7;
         Rectangle2D var9 = var6.getStringBounds(var8 + "", var5);
         BufferedImage var10 = new BufferedImage(net.minecraft.util.bt.bM((float)var9.getWidth()) + 8, net.minecraft.util.bt.bM((float)var9.getHeight()), 2);
         Graphics2D var11 = (Graphics2D)var10.getGraphics();
         var11.setFont(var3);
         int var12 = var10.getWidth();
         int var13 = var10.getHeight();
         var11.setColor(aLM);
         var11.fillRect(0, 0, var12, var13);
         this.a(var11);
         var11.drawString(var8 + "", 4, var3.getSize());
         int var14 = GL11.glGenTextures();
         this.a(var14, var10, var12, var13);
         var1[var7] = new ago(var14, (float)var12, (float)var13);
      }
   }

   public void a(Graphics2D var1) {
      var1.setColor(Color.WHITE);
      if (this.aMb) {
         var1.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var1.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      }

      var1.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      var1.setRenderingHint(
         RenderingHints.KEY_FRACTIONALMETRICS, this.aLW ? RenderingHints.VALUE_FRACTIONALMETRICS_ON : RenderingHints.VALUE_FRACTIONALMETRICS_OFF
      );
   }

   public void a(int var1, BufferedImage var2, int var3, int var4) {
      int[] var5 = var2.getRGB(0, 0, var3, var4, new int[var3 * var4], 0, var3);
      ByteBuffer var6 = BufferUtils.createByteBuffer(var3 * var4 * 4);

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = var5[var8 + var7 * var3];
            var6.put((byte)(var9 >> 16 & 0xFF));
            var6.put((byte)(var9 >> 8 & 0xFF));
            var6.put((byte)(var9 & 0xFF));
            var6.put((byte)(var9 >> 24 & 0xFF));
         }
      }

      var6.flip();
      GlStateManager.ap(var1);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexImage2D(3553, 0, 6408, var3, var4, 0, 6408, 5121, var6);
   }

   @Override
   public int a(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2, var4, var6, false);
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
   public int b(String var1, double var2, double var4, int var6) {
      return this.b(var1, var2, var4, var6, false);
   }

   public void a(String var1, float var2, float var3, int var4) {
      this.b(var1, (double)(var2 - (float)(this.bQ(var1) >> 1)), (double)var3, var4, false);
   }

   @Override
   public int b(String var1, double var2, double var4, int var6, boolean var7) {
      if (var1 == null) {
         return 0;
      } else if (bU(var1)) {
         return net.minecraft.client.d.BL().fontRendererObj.b(var1, var2, var4, var6, var7);
      } else {
         ago[] var8 = this.aMc ? this.aLZ : this.aLY;
         GL11.glPushMatrix();
         GL11.glPushAttrib(1048575);
         GL11.glEnable(3553);
         GL11.glEnable(3042);
         GL11.glBlendFunc(770, 771);
         GL11.glScalef(0.5F, 0.5F, 0.5F);
         var2 -= 2.0;
         var4 -= 2.0;
         var2 *= 2.0;
         var4 *= 2.0;
         var4 -= (double)(this.aLX / 5.0F);
         double var11 = var2;
         ajd.aA(var7 ? Color.white.getRGB() : var6);
         var1 = var1.replaceAll("§l", "");

         try {
            char[] var13 = var1.toCharArray();
            int var14 = (int)(this.tZ() * 2.0F);

            for (int var16 = 0; var16 < var13.length; var16++) {
               char var17 = var13[var16];
               if (var17 == '\n') {
                  var2 = var11;
                  var4 += (double)var14;
               } else if (var17 == 167 && var16 + 1 < var13.length) {
                  int var18 = "0123456789abcdefklmnor".indexOf(var13[++var16]);
                  if (var18 >= 0 && var18 < aLQ.length) {
                     ajd.d(new Color(aLQ[var18]));
                  }
               } else if (var17 >= 0 && var17 < var8.length) {
                  ago var19 = var8[var17];
                  if (var19 == null) {
                     if (this.aMd != null && g(var17)) {
                        this.aMd.a(var17, (float)var2, (float)var4);
                        var2 += (double)this.aMd.j(var17);
                     } else if (this.aMf != null && h(var17)) {
                        this.aMf.a(var17, (float)var2, (float)var4);
                        var2 += (double)this.aMf.j(var17);
                     } else if (this.aMg != null && i(var17)) {
                        this.aMg.a(var17, (float)var2, (float)var4);
                        var2 += (double)this.aMg.j(var17);
                     } else if (this.aMe != null) {
                        this.aMe.a(var17, (float)var2, (float)var4);
                        var2 += (double)this.aMe.j(var17);
                     }
                  } else {
                     float var20 = var19.uh();
                     var19.e((float)var2, (float)var4);
                     var2 += (double)(var20 - 8.0F);
                  }
               } else if (this.aMd != null && g(var17)) {
                  this.aMd.a(var17, (float)var2, (float)var4);
                  var2 += (double)this.aMd.j(var17);
               } else if (this.aMf != null && h(var17)) {
                  this.aMf.a(var17, (float)var2, (float)var4);
                  var2 += (double)this.aMf.j(var17);
               } else if (this.aMg != null && i(var17)) {
                  this.aMg.a(var17, (float)var2, (float)var4);
                  var2 += (double)this.aMg.j(var17);
               } else if (this.aMe != null) {
                  this.aMe.a(var17, (float)var2, (float)var4);
                  var2 += (double)this.aMe.j(var17);
               }
            }
         } catch (Exception var21) {
            var21.printStackTrace();
         }

         GL11.glDisable(3042);
         GL11.glDisable(3553);
         GlStateManager.ap(0);
         GL11.glPopAttrib();
         GL11.glPopMatrix();
         return (int)(var2 - var2);
      }
   }

   @Override
   public void a(char var1, int var2, int var3, Color var4) {
      ago[] var5 = this.aMc ? this.aLZ : this.aLY;
      if (var1 < var5.length && var5[var1] != null) {
         ago var6 = var5[var1];
         GlStateManager.e((float)var4.getRed() / 255.0F, (float)var4.getGreen() / 255.0F, (float)var4.getBlue() / 255.0F, (float)var4.getAlpha() / 255.0F);
         var6.e((float)var2, (float)var3);
      }
   }

   @Override
   public int bQ(String var1) {
      var1 = var1.replaceAll("§l", "");
      if (bU(var1)) {
         return net.minecraft.client.d.BL().fontRendererObj.bQ(var1);
      } else {
         ago[] var2 = this.aMc ? this.aLZ : this.aLY;
         int var3 = var1.length();
         int var4 = 0;

         for (int var5 = 0; var5 < var3; var5++) {
            char var6 = var1.charAt(var5);
            if (var6 == 167) {
               var5++;
            } else if (var6 >= 0 && var6 < var2.length) {
               ago var8 = var2[var6];
               if (var8 == null) {
                  if (this.aMd != null && g(var6)) {
                     var4 = (int)((float)var4 + this.aMd.j(var6));
                  } else if (this.aMf != null && h(var6)) {
                     var4 = (int)((float)var4 + this.aMf.j(var6));
                  } else if (this.aMg != null && i(var6)) {
                     var4 = (int)((float)var4 + this.aMg.j(var6));
                  } else if (this.aMe != null) {
                     var4 = (int)((float)var4 + this.aMe.j(var6));
                  }
               } else {
                  var4 = (int)((float)var4 + (var8.uh() - 8.0F));
               }
            } else if (this.aMd != null && g(var6)) {
               var4 = (int)((float)var4 + this.aMd.j(var6));
            } else if (this.aMf != null && h(var6)) {
               var4 = (int)((float)var4 + this.aMf.j(var6));
            } else if (this.aMg != null && i(var6)) {
               var4 = (int)((float)var4 + this.aMg.j(var6));
            } else if (this.aMe != null) {
               var4 = (int)((float)var4 + this.aMe.j(var6));
            }
         }

         return var4 / 2;
      }
   }

   @Override
   public float tZ() {
      return this.aLX;
   }

   private static boolean g(char var0) {
      if (UnicodeScript.of(var0) == UnicodeScript.HAN) {
         return true;
      } else if (var0 >= 12288 && var0 <= 12351) {
         return true;
      } else {
         return var0 >= '\uff00' && var0 <= '\uffef'
            ? true
            : var0 == 8226 || var0 == 183 || var0 == 8230 || var0 == 8211 || var0 == 8212 || var0 >= 8216 && var0 <= 8223;
      }
   }

   private static boolean h(char var0) {
      if (var0 >= 12352 && var0 <= 12447) {
         return true;
      } else if (var0 >= 12448 && var0 <= 12543) {
         return true;
      } else {
         return var0 >= 12784 && var0 <= 12799 ? true : var0 >= '･' && var0 <= 'ﾟ';
      }
   }

   private static boolean i(char var0) {
      if (var0 >= 4352 && var0 <= 4607) {
         return true;
      } else if (var0 >= 12592 && var0 <= 12687) {
         return true;
      } else if (var0 >= '가' && var0 <= '\ud7af') {
         return true;
      } else {
         return var0 >= 'ꥠ' && var0 <= '\ua97f' ? true : var0 >= 'ힰ' && var0 <= '\ud7ff';
      }
   }

   private static boolean bU(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         for (int var1 = 0; var1 < var0.length(); var1 += Character.charCount(var0.codePointAt(var1))) {
            int var2 = var0.codePointAt(var1);
            if (var2 > 127 && !g((char)var2) && !h((char)var2) && !i((char)var2)) {
               UnicodeScript var3 = UnicodeScript.of(var2);
               if (var3 != UnicodeScript.CYRILLIC && var3 != UnicodeScript.LATIN && var3 != UnicodeScript.COMMON && var3 != UnicodeScript.INHERITED) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
