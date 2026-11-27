package net.minecraft.util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class co {
   private static final Logger dDf = LogManager.getLogger();
   private static final DateFormat dDg = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
   private static IntBuffer fN;
   public static int[] fO;

   public static ba a(File var0, int var1, int var2, a var3) {
      return a(var0, null, var1, var2, var3);
   }

   public static ba a(File var0, String var1, int var2, int var3, a var4) {
      try {
         File var5 = new File(var0, "screenshots");
         var5.mkdir();
         net.minecraft.client.d var6 = net.minecraft.client.d.BL();
         int var7 = net.minecraft.src.a.apt().clw;
         ScaledResolution var8 = new ScaledResolution(var6);
         int var9 = var8.getScaleFactor();
         int var10 = net.minecraft.src.a.apR();
         boolean var11 = OpenGlHelper.Lk() && var10 > 1;
         if (var11) {
            net.minecraft.src.a.apt().clw = var9 * var10;
            s(var2 * var10, var3 * var10);
            GlStateManager.KH();
            GlStateManager.cQ(16640);
            var6.Bi().aA(true);
            var6.bkr.a(net.minecraft.src.a.caw, System.nanoTime());
         }

         if (OpenGlHelper.Lk()) {
            var2 = var4.cpy;
            var3 = var4.cpz;
         }

         int var12 = var2 * var3;
         if (fN == null || fN.capacity() < var12) {
            fN = BufferUtils.createIntBuffer(var12);
            fO = new int[var12];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         fN.clear();
         if (OpenGlHelper.Lk()) {
            GlStateManager.ap(var4.cpE);
            GL11.glGetTexImage(3553, 0, 32993, 33639, fN);
         } else {
            GL11.glReadPixels(0, 0, var2, var3, 32993, 33639, fN);
         }

         fN.get(fO);
         TextureUtil.b(fO, var2, var3);
         BufferedImage var13 = null;
         if (OpenGlHelper.Lk()) {
            var13 = new BufferedImage(var4.cpA, var4.cpB, 1);
            int var14 = var4.cpz - var4.cpB;

            for (int var15 = var14; var15 < var4.cpz; var15++) {
               for (int var16 = 0; var16 < var4.cpA; var16++) {
                  var13.setRGB(var16, var15 - var14, fO[var15 * var4.cpy + var16]);
               }
            }
         } else {
            var13 = new BufferedImage(var2, var3, 1);
            var13.setRGB(0, 0, var2, var3, fO, 0, var2);
         }

         if (var11) {
            var6.Bi().Sa();
            GlStateManager.KI();
            net.minecraft.src.a.apt().clw = var7;
            s(var2, var3);
         }

         File var19;
         if (var1 == null) {
            var19 = k(var5);
         } else {
            var19 = new File(var5, var1);
         }

         var19 = var19.getCanonicalFile();
         ImageIO.write(var13, "png", var19);
         s var21 = new s(var19.getName());
         var21.asb().a(new net.minecraft.event.a(net.minecraft.event.b.cNZ, var19.getAbsolutePath()));
         var21.asb().i(true);
         return new t("screenshot.success", var21);
      } catch (Exception var17) {
         dDf.warn("Couldn't save screenshot", (Throwable)var17);
         return new t("screenshot.failure", var17.getMessage());
      }
   }

   private static File k(File var0) {
      String var1 = dDg.format(new Date());
      int var2 = 1;

      while (true) {
         File var3 = new File(var0, var1 + (var2 == 1 ? "" : "_" + var2) + ".png");
         if (!var3.exists()) {
            return var3;
         }

         var2++;
      }
   }

   private static void s(int var0, int var1) {
      net.minecraft.client.d var2 = net.minecraft.client.d.BL();
      var2.bjX = Math.max(1, var0);
      var2.bjY = Math.max(1, var1);
      if (var2.bkp != null) {
         ScaledResolution var3 = new ScaledResolution(var2);
         var2.bkp.onResize(var2, var3.getScaledWidth(), var3.getScaledHeight());
      }

      BC();
   }

   private static void BC() {
      net.minecraft.client.d var0 = net.minecraft.client.d.BL();
      var0.Bi().ak(var0.bjX, var0.bjY);
      if (var0.bkr != null) {
         var0.bkr.N(var0.bjX, var0.bjY);
      }
   }
}
