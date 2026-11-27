package hackclient.rise;

import java.awt.Color;
import org.lwjgl.opengl.GL11;

public final class ajd {
   private ajd() {
   }

   public static void aA(int var0) {
      float var1 = (float)(var0 >> 24 & 0xFF) / 255.0F;
      float var2 = (float)(var0 >> 16 & 0xFF) / 255.0F;
      float var3 = (float)(var0 >> 8 & 0xFF) / 255.0F;
      float var4 = (float)(var0 & 0xFF) / 255.0F;
      GL11.glColor4f(var2, var3, var4, var1);
   }

   public static void d(Color var0) {
      GL11.glColor4f((float)var0.getRed() / 255.0F, (float)var0.getGreen() / 255.0F, (float)var0.getBlue() / 255.0F, (float)var0.getAlpha() / 255.0F);
   }

   public static Color a(Color var0, float var1) {
      return new Color(
         Math.max((int)((float)var0.getRed() * var1), 0),
         Math.max((int)((float)var0.getGreen() * var1), 0),
         Math.max((int)((float)var0.getBlue() * var1), 0),
         var0.getAlpha()
      );
   }

   public static Color b(Color var0, float var1) {
      int var2 = var0.getRed();
      int var3 = var0.getGreen();
      int var4 = var0.getBlue();
      int var5 = var0.getAlpha();
      int var6 = (int)(1.0F / (1.0F - var1));
      if (var2 == 0 && var3 == 0 && var4 == 0) {
         return new Color(var6, var6, var6, var5);
      } else {
         if (var2 > 0 && var2 < var6) {
            var2 = var6;
         }

         if (var3 > 0 && var3 < var6) {
            var3 = var6;
         }

         if (var4 > 0 && var4 < var6) {
            var4 = var6;
         }

         return new Color(Math.min((int)((float)var2 / var1), 255), Math.min((int)((float)var3 / var1), 255), Math.min((int)((float)var4 / var1), 255), var5);
      }
   }

   public static Color a(Color var0, int var1) {
      return new Color(var1, var0.getGreen(), var0.getBlue());
   }

   public static Color b(Color var0, int var1) {
      return new Color(var0.getRed(), var1, var0.getBlue());
   }

   public static Color c(Color var0, int var1) {
      return new Color(var0.getRed(), var0.getGreen(), var1);
   }

   public static Color d(Color var0, int var1) {
      return var1 == var0.getAlpha() ? var0 : new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), (int)ahr.c(0.0, 255.0, (double)var1));
   }

   public static Color a(Color var0, Color var1, double var2) {
      double var4 = 1.0 - var2;
      int var6 = (int)((double)var0.getRed() * var2 + (double)var1.getRed() * var4);
      int var7 = (int)((double)var0.getGreen() * var2 + (double)var1.getGreen() * var4);
      int var8 = (int)((double)var0.getBlue() * var2 + (double)var1.getBlue() * var4);
      return new Color(var6, var7, var8);
   }

   public static double l(Vector2d var0) {
      return Math.sin((double)System.currentTimeMillis() / 600.0 + var0.getX() * 0.005 + var0.getY() * 0.06) * 0.5 + 0.5;
   }

   public static Color aB(int var0) {
      double var1 = Math.ceil((double)(System.currentTimeMillis() + (long)var0) / 10.0);
      var1 %= 360.0;
      return Color.getHSBColor((float)(var1 / 360.0), 0.6F, 1.0F);
   }

   public static void a(agm var0, String var1, double var2, double var4, boolean var6) {
      float var7 = 0.0F;
      aee var8 = a.a.k();

      for (int var9 = 0; var9 < var1.length(); var9++) {
         String var10 = String.valueOf(var1.charAt(var9));
         Color var11 = a(var8.sj().sk(), var8.sj().sl(), Math.sin((double)var9 * 0.095) * 0.5 + 0.5);
         if (var6) {
            var0.b(var10, var2 + (double)var7, var4, var11.getRGB());
         } else {
            var0.a(var10, var2 + (double)var7, var4, var11.getRGB());
         }

         var7 += (float)var0.bQ(var10) + 0.5F;
      }
   }

   public static void a(agm var0, String var1, double var2, double var4) {
      a(var0, var1, var2, var4, true);
   }
}
