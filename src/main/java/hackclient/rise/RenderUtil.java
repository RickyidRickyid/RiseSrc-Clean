package hackclient.rise;

import java.awt.Color;
import lombok.Generated;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class RenderUtil implements aeh {
   private static final Frustum aTC = new Frustum();
   private static final RenderManager aTD = aHu.Cr();
   public static final int aTE = 22;

   public static Vector3d wI() {
      return new Vector3d(-RenderManager.bYY, -RenderManager.bYZ, -RenderManager.bZa);
   }

   public static void a(ResourceLocation var0, float var1, float var2, int var3, int var4, int var5, int var6, int var7, int var8, float var9, float var10) {
      net.minecraft.client.d var11 = net.minecraft.client.d.BL();
      var11.Cc().a(var0);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GlStateManager.Kp();
      GlStateManager.ao(false);
      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.uf();
      GlStateManager.KE();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      float var12 = (float)var3 / (float)var7;
      float var13 = (float)var4 / (float)var8;
      float var14 = (float)(var3 + var5) / (float)var7;
      float var15 = (float)(var4 + var6) / (float)var8;
      GL11.glBegin(7);
      GL11.glTexCoord2f(var12, var13);
      GL11.glVertex2f(var1, var2);
      GL11.glTexCoord2f(var12, var15);
      GL11.glVertex2f(var1, var2 + var10);
      GL11.glTexCoord2f(var14, var15);
      GL11.glVertex2f(var1 + var9, var2 + var10);
      GL11.glTexCoord2f(var14, var13);
      GL11.glVertex2f(var1 + var9, var2);
      GL11.glEnd();
      GlStateManager.ao(true);
      GlStateManager.Kq();
   }

   public static void kw_if() {
      GlStateManager.uk();
      GlStateManager.R(770, 771);
      GlStateManager.KA();
      GlStateManager.Ku();
      GlStateManager.Kk();
      GlStateManager.Kp();
   }

   public static void stop() {
      GlStateManager.Kq();
      GlStateManager.uf();
      GlStateManager.Kt();
      GlStateManager.Kz();
      GlStateManager.ul();
      GlStateManager.KJ();
   }

   public static void d(double var0, double var2, double var4, double var6, Color var8) {
      kw_if();
      if (var8 != null) {
         ajd.d(var8);
      }

      GL11.glBegin(7);
      GL11.glVertex2d(var0, var2);
      GL11.glVertex2d(var0 + var4, var2);
      GL11.glVertex2d(var0 + var4, var2 + var6);
      GL11.glVertex2d(var0, var2 + var6);
      GL11.glEnd();
      stop();
   }

   public static void E(EntityLivingBase var0) {
      a.a.e().d(new Event_er(var0));
      if (!aHu.bki.cxK || aHu.bki.cxL >= aHu.bki.WG() / 2 || aHu.bki.cxL < 0) {
         aHu.bki.cxL = -1;
         aHu.bki.cxK = true;
      }

      if (aHu.bki.cvA > 0.0F) {
         aHu.bki.F(var0);
      }
   }

   public static void rainbowRectangle(double var0, double var2, double var4, double var6) {
      kw_if();
      GL11.glBegin(7);

      for (double var8 = var0; var8 <= var0 + var4; var8 += 0.5) {
         e(Color.getHSBColor((float)((var8 - var0) / var4), 1.0F, 1.0F));
         GL11.glVertex2d(var8, var2);
         GL11.glVertex2d(var8 + 0.5, var2);
         GL11.glVertex2d(var8 + 0.5, var2 + var6);
         GL11.glVertex2d(var8, var2 + var6);
      }

      GL11.glEnd();
      stop();
   }

   public static void rectangle(double var0, double var2, double var4, double var6) {
      d(var0, var2, var4, var6, null);
   }

   public static void e(double var0, double var2, double var4, double var6, Color var8) {
      d(var0 - var4 / 2.0, var2 - var6 / 2.0, var4, var6, var8);
   }

   public static void centeredRectangle(double var0, double var2, double var4, double var6) {
      d(var0 - var4 / 2.0, var2 - var6 / 2.0, var4, var6, null);
   }

   public static void a(double var0, double var2, double var4, double var6, Color var8, Color var9) {
      kw_if();
      GlStateManager.e(516, 0.0F);
      GL11.glShadeModel(7425);
      GL11.glBegin(7);
      ajd.d(var8);
      GL11.glVertex2d(var0, var2);
      GL11.glVertex2d(var0 + var4, var2);
      ajd.d(var9);
      GL11.glVertex2d(var0 + var4, var2 + var6);
      GL11.glVertex2d(var0, var2 + var6);
      GL11.glEnd();
      GL11.glShadeModel(7424);
      stop();
   }

   public static void aC(int var0) {
      GL11.glBegin(var0);
   }

   public static void b(double var0, double var2, double var4, double var6, Color var8, Color var9) {
      var0 -= var4 / 2.0;
      var2 -= var6 / 2.0;
      a(var0, var2, var4, var6, var8, var9);
   }

   public static void c(double var0, double var2, double var4, double var6, Color var8, Color var9) {
      kw_if();
      GL11.glShadeModel(7425);
      GL11.glBegin(7);
      ajd.d(var8);
      GL11.glVertex2d(var0, var2);
      GL11.glVertex2d(var0, var2 + var6);
      ajd.d(var9);
      GL11.glVertex2d(var0 + var4, var2 + var6);
      GL11.glVertex2d(var0 + var4, var2);
      GL11.glEnd();
      GL11.glShadeModel(7424);
      stop();
   }

   public static void d(double var0, double var2, double var4, double var6, Color var8, Color var9) {
      c(var0 - var4 / 2.0, var2 - var6 / 2.0, var4, var6, var8, var9);
   }

   public static void a(ResourceLocation var0, float var1, float var2, float var3, float var4, Color var5) {
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GlStateManager.uk();
      GlStateManager.uf();
      GlStateManager.e(516, 0.0F);
      e(var5);
      OpenGlHelper.p(770, 771, 1, 0);
      aHu.Cc().a(var0);
      Gui.drawModalRectWithCustomSizedTexture(var1, var2, 0.0F, 0.0F, var3, var4, var3, var4);
      GlStateManager.KJ();
      GlStateManager.ul();
   }

   public static void a(int var0, float var1, float var2, float var3, float var4, Color var5) {
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GlStateManager.uk();
      GlStateManager.uf();
      GlStateManager.e(516, 0.0F);
      e(var5);
      OpenGlHelper.p(770, 771, 1, 0);
      aHu.Cc().dz(var0);
      Gui.drawModalRectWithCustomSizedTexture(var1, var2, 0.0F, 0.0F, var3, var4, var3, var4);
      GlStateManager.KJ();
      GlStateManager.ul();
   }

   public static void a(ResourceLocation var0, double var1, double var3, double var5, double var7, Color var9) {
      a(var0, (float)var1, (float)var3, (float)var5, (float)var7, var9);
   }

   public static void a(ResourceLocation var0, float var1, float var2, float var3, float var4) {
      a(var0, var1, var2, var3, var4, Color.WHITE);
   }

   public static void a(ResourceLocation var0, double var1, double var3, double var5, double var7) {
      a(var0, (float)var1, (float)var3, (float)var5, (float)var7);
   }

   public static void a(int var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      GlStateManager.e(516, 0.0F);
      GlStateManager.uk();
      GlStateManager.uf();

      for (float var13 = 0.0F; var13 <= (float)var0 / 2.0F; var13 += 0.5F) {
         c(
            var1 - (double)(var13 / 2.0F),
            var3 - (double)(var13 / 2.0F),
            var5 + (double)var13,
            var7 + (double)var13,
            var11,
            new Color(0, 0, 0, (int)Math.max(0.5, (var9 - (double)var13 * 1.2) / 5.5))
         );
      }
   }

   public static void f(double var0, double var2, double var4, double var6) {
      GL11.glColor4d(var0, var2, var4, var6);
   }

   public static void t(double var0, double var2, double var4) {
      f(var0, var2, var4, 1.0);
   }

   public static void e(Color var0) {
      if (var0 == null) {
         var0 = Color.white;
      }

      f(
         (double)((float)var0.getRed() / 255.0F),
         (double)((float)var0.getGreen() / 255.0F),
         (double)((float)var0.getBlue() / 255.0F),
         (double)((float)var0.getAlpha() / 255.0F)
      );
   }

   public static void e(Color var0, int var1) {
      if (var0 == null) {
         var0 = Color.white;
      }

      f((double)((float)var0.getRed() / 255.0F), (double)((float)var0.getGreen() / 255.0F), (double)((float)var0.getBlue() / 255.0F), 0.5);
   }

   public static void a(double var0, double var2, double var4, double var6, boolean var8, Color var9) {
      var4 /= 2.0;
      kw_if();
      if (var9 != null) {
         e(var9);
      }

      if (!var8) {
         GL11.glLineWidth(2.0F);
      }

      GL11.glEnable(2848);
      aC(var8 ? 6 : 3);

      for (double var10 = 0.0; var10 <= var6 / 4.0; var10++) {
         double var12 = var10 * 4.0 * (Math.PI * 2) / 360.0;
         GL11.glVertex2d(var0 + var4 * Math.cos(var12) + var4, var2 + var4 * Math.sin(var12) + var4);
      }

      wJ();
      GL11.glDisable(2848);
      stop();
   }

   public static void a(double var0, double var2, double var4, int var6, boolean var7) {
      a(var0, var2, var4, (double)var6, var7, null);
   }

   public static void a(double var0, double var2, double var4, int var6, Color var7) {
      a(var0, var2, var4, (double)var6, true, var7);
   }

   public static void a(double var0, double var2, double var4, int var6) {
      a(var0, var2, var4, (double)var6, true, null);
   }

   public static void a(double var0, double var2, double var4, int var6, boolean var7, Color var8) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, (double)var6, var7, var8);
   }

   public static void b(double var0, double var2, double var4, int var6, boolean var7) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, (double)var6, var7, null);
   }

   public static void b(double var0, double var2, double var4, int var6, Color var7) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, (double)var6, true, var7);
   }

   public static void b(double var0, double var2, double var4, int var6) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, (double)var6, true, null);
   }

   public static void a(double var0, double var2, double var4, boolean var6, Color var7) {
      a(var0, var2, var4, 3.0, var6, var7);
   }

   public static void b(double var0, double var2, double var4, boolean var6) {
      a(var0, var2, var4, 3, var6);
   }

   public static void a(double var0, double var2, double var4, Color var6) {
      a(var0, var2, var4, 3, var6);
   }

   public static void u(double var0, double var2, double var4) {
      a(var0, var2, var4, 3);
   }

   public static void b(double var0, double var2, double var4, boolean var6, Color var7) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, 3.0, var6, var7);
   }

   public static void c(double var0, double var2, double var4, boolean var6) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, 3, var6);
   }

   public static void b(double var0, double var2, double var4, Color var6) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, 3, var6);
   }

   public static void v(double var0, double var2, double var4) {
      var0 -= var4 / 2.0;
      var2 -= var4 / 2.0;
      a(var0, var2, var4, 3);
   }

   public static void a(double var0, double var2, int var4, ItemStack var5) {
      if (var5 != null) {
         GlStateManager.KH();
         GlStateManager.KE();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         RenderHelper.LT();
         aHu.Cs().b(var5, var4, var0, var2);
         GlStateManager.KF();
         GlStateManager.ul();
         RenderHelper.LR();
         GlStateManager.KI();
      }
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, Color var10, Color var11, boolean var12) {
      ajk.aTT.c(var0, var2, var4, var6, var8, var10, var11, var12);
   }

   public static void b(double var0, double var2, double var4, double var6, double var8, Color var10, Color var11, boolean var12) {
      ajk.aTY.c(var0, var2, var4, var6, var8, var10, var11, var12);
   }

   public static void a(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      Color var10,
      Color var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      ajk.aTY.a((float)var0, (float)var2, (float)var4, (float)var6, (float)var8, var10, var11, var12, var13, var14, var15, var16);
   }

   public static void a(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      Color var10,
      Color var11,
      Color var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17
   ) {
      ajk.aTZ.a((float)var0, (float)var2, (float)var4, (float)var6, (float)var8, var10, var11, var12, var13, var14, var15, var16, var17);
   }

   public static void b(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      Color var10,
      Color var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      ajk.aTT.c(var0, var2, var4, var6, var8, var10, var11, var12, var13, var14, var15, var16);
   }

   public static void c(double var0, double var2, double var4, double var6, double var8, Color var10) {
      ajk.aTS.d((double)((float)var0), (double)((float)var2), (double)((float)var4), (double)((float)var6), (double)((float)var8), var10);
   }

   public static void a(
      double var0, double var2, double var4, double var6, double var8, Color var10, boolean var11, boolean var12, boolean var13, boolean var14
   ) {
      ajk.aTS.a((float)var0, (float)var2, (float)var4, (float)var6, (float)var8, var10, var11, var12, var13, var14);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10, Color var12) {
      ajk.aTU.b(var0, var2, var4, var6, var8, var10, var12);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10, Color var12, Color var13) {
      ajk.aTV.b(var0, var2, var4, var6, var8, var10, var12, var13);
   }

   public static void wJ() {
      GL11.glEnd();
   }

   public static void c(double var0, double var2, double var4, Color var6) {
      c(var0 - var4, var2 - var4, var4 * 2.0, var4 * 2.0, var4, var6);
   }

   public static void f(double var0, double var2, double var4, double var6, Color var8) {
      ajd.d(var8);
      GL11.glBegin(7);
      GL11.glVertex2d(var0, var2);
      GL11.glVertex2d(var0 + var4, var2);
      GL11.glVertex2d(var0 + var4, var2 + var6);
      GL11.glVertex2d(var0, var2 + var6);
      GL11.glEnd();
   }

   public static void g(double var0, double var2, double var4, double var6) {
      ScaledResolution var8 = aHu.ka;
      double var9 = (double)var8.getScaleFactor();
      var2 = (double)var8.getScaledHeight() - var2;
      var0 *= var9;
      var2 *= var9;
      var4 *= var9;
      var6 *= var9;
      GL11.glEnable(3089);
      GL11.glScissor((int)var0, (int)(var2 - var6), (int)var4, (int)var6);
   }

   public static void wK() {
      GL11.glDisable(3089);
   }

   public static void a(double var0, double var2, double var4, double var6, double var8, double var10, Color var12, float var13) {
      aHu.Cr();
      var0 -= RenderManager.bYY;
      aHu.Cr();
      var6 -= RenderManager.bYY;
      aHu.Cr();
      var2 -= RenderManager.bYZ;
      aHu.Cr();
      var8 -= RenderManager.bYZ;
      aHu.Cr();
      var4 -= RenderManager.bZa;
      aHu.Cr();
      var10 -= RenderManager.bZa;
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glEnable(2848);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(var13);
      e(var12);
      GL11.glBegin(2);
      GL11.glVertex3d(var0, var2, var4);
      GL11.glVertex3d(var6, var8, var10);
      GL11.glEnd();
      GL11.glDisable(3042);
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
      e(Color.WHITE);
   }

   public static boolean y(Entity var0) {
      return f(var0.Ve()) || var0.cwf;
   }

   public static boolean f(AxisAlignedBB var0) {
      Entity var1 = aHu.Co();
      aTC.setPosition(var1.gW, var1.gX, var1.gY);
      return aTC.k(var0);
   }

   public static net.minecraft.client.shader.a a(net.minecraft.client.shader.a var0) {
      if (var0 != null && var0.cpA == aHu.bjX && var0.cpB == aHu.bjY) {
         return var0;
      } else {
         if (var0 != null) {
            var0.RW();
         }

         return new net.minecraft.client.shader.a(aHu.bjX, aHu.bjY, false);
      }
   }

   public static Vec3 w(double var0, double var2, double var4) {
      aHu.Cr();
      var0 -= RenderManager.bYY;
      aHu.Cr();
      var2 -= RenderManager.bYZ;
      aHu.Cr();
      var4 -= RenderManager.bZa;
      return new Vec3(var0, var2, var4);
   }

   public static void g(Vec3 var0) {
      GL11.glVertex3d(var0.dDW, var0.dDX, var0.dDY);
   }

   public static void g(AxisAlignedBB var0) {
      GL11.glBegin(7);
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dwX, var0.dxb, var0.dxc));
      wJ();
      GL11.glBegin(7);
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dwX, var0.dxb, var0.dxc));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      wJ();
      GL11.glBegin(7);
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dwX, var0.dxb, var0.dxc));
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dwX, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      wJ();
      GL11.glBegin(7);
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      wJ();
      GL11.glBegin(7);
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dwX, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      wJ();
      GL11.glBegin(7);
      g(w(var0.dwX, var0.dxb, var0.dxc));
      g(w(var0.dwX, var0.dwY, var0.dxc));
      g(w(var0.dwX, var0.dxb, var0.dwZ));
      g(w(var0.dwX, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dwZ));
      g(w(var0.dxa, var0.dwY, var0.dwZ));
      g(w(var0.dxa, var0.dxb, var0.dxc));
      g(w(var0.dxa, var0.dwY, var0.dxc));
      wJ();
   }

   @Generated
   private RenderUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
