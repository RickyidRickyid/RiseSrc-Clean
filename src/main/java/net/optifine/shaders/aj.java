package net.optifine.shaders;

import java.nio.IntBuffer;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.av;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class aj {
   private static final ResourceLocation eIF = new ResourceLocation("textures/entity/end_portal.png");

   public static void a(ICamera var0, double var1, double var3, double var5) {
      var0.setPosition(var1, var3, var5);
   }

   public static void a(RenderGlobal var0, Entity var1, double var2, ICamera var4, int var5, boolean var6) {
      var0.a(var1, var2, var4, var5, var6);
   }

   public static void aHG() {
      if (ah.eBq) {
         ah.eCx = true;
         ah.e(ah.eFv);
      }
   }

   public static void aHH() {
      if (ah.eBq) {
         ah.e(ah.eFv);
      }
   }

   public static void aHI() {
      if (ah.eBq) {
         ah.e(ah.eFv);
      }
   }

   public static void aHJ() {
      if (ah.eBq) {
         ah.e(ah.eFr);
      }
   }

   public static void aHK() {
      if (ah.eBq) {
         if (ah.eFa >= 2) {
            GlStateManager.cN(33995);
            ah.iS("pre copy depth");
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, ah.eBo, ah.eBp);
            ah.iS("copy depth");
            GlStateManager.cN(33984);
         }

         ah.e(ah.eFM);
      }
   }

   public static void aHL() {
      if (ah.eBq) {
         ah.e(ah.eFr);
      }
   }

   public static void a(EntityRenderer var0, float var1, int var2) {
      if (!ah.eBu) {
         boolean var3 = ah.aHr();
         boolean var4 = ah.aHs();
         if (!var3 || !var4) {
            ah.aGY();
            ah.cR(false);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            ah.k(var3, var4);
            var0.a(var1, var2, true, false, false);
            ah.aHf();
            ah.l(!var3, !var4);
            ah.k(false, false);
         }
      }
   }

   public static void b(EntityRenderer var0, float var1, int var2) {
      if (!ah.eBu && !ah.aHt()) {
         ah.aGY();
         GlStateManager.uk();
         ah.cR(true);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         ah.k(ah.aHw(), ah.aHx());
         var0.a(var1, var2, true, false, true);
         ah.aHf();
         ah.l(true, true);
         ah.k(false, false);
      }
   }

   public static void a(ItemRenderer var0, float var1, boolean var2) {
      ah.cS(true);
      GlStateManager.ao(true);
      if (var2) {
         GlStateManager.cJ(519);
         GL11.glPushMatrix();
         IntBuffer var3 = ah.eFY;
         ah.c(ah.eIt);
         ah.eBC = true;
         var0.ay(var1);
         ah.eBC = false;
         ah.c(var3);
         GL11.glPopMatrix();
      }

      GlStateManager.cJ(515);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      var0.ay(var1);
      ah.cS(false);
   }

   public static void c(EntityRenderer var0, float var1, int var2) {
      if (!ah.eBu) {
         ah.aHg();
         var0.a(var1, var2, false, true, false);
         ah.aHh();
      }
   }

   public static void aHM() {
      if (ah.eBq) {
         ah.e(ah.eFz);
         if (ah.eFz.getId() == ah.eFv.getId()) {
            ah.c(ah.eIu);
            GlStateManager.ao(false);
         }
      }
   }

   public static void aHN() {
      if (ah.eBq) {
         GlStateManager.ao(true);
         ah.e(ah.eFr);
      }
   }

   public static void a(EntityRenderer var0, int var1, float var2, long var3) {
      if (ah.eFc > 0 && --ah.eEQ <= 0) {
         net.minecraft.client.d var5 = net.minecraft.client.d.BL();
         var5.bkU.fd("shadow pass");
         RenderGlobal var6 = var5.bke;
         ah.eBu = true;
         ah.eEQ = ah.eEG;
         ah.eER = var5.aLB.cln;
         var5.aLB.cln = 1;
         ah.iS("pre shadow");
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPushMatrix();
         var5.bkU.fd("shadow clear");
         EXTFramebufferObject.glBindFramebufferEXT(36160, ah.eFg);
         ah.iS("shadow bind sfb");
         var5.bkU.fd("shadow camera");
         var0.b(var2, 2);
         ah.cj(var2);
         ah.iS("shadow camera");
         ah.e(ah.eFm);
         GL20.glDrawBuffers(ah.eIs);
         ah.iS("shadow drawbuffers");
         GL11.glReadBuffer(0);
         ah.iS("shadow readbuffer");
         EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36096, 3553, ah.eIq.get(0), 0);
         if (ah.eFb != 0) {
            EXTFramebufferObject.glFramebufferTexture2DEXT(36160, 36064, 3553, ah.eIp.get(0), 0);
         }

         ah.iR("shadow fb");
         GL11.glClearColor(1.0F, 1.0F, 1.0F, 1.0F);
         GL11.glClear(ah.eFb != 0 ? 16640 : 256);
         ah.iS("shadow clear");
         var5.bkU.fd("shadow frustum");
         ClippingHelper var7 = c.NU();
         var5.bkU.fd("shadow culling");
         Frustum var8 = new Frustum(var7);
         Entity var9 = var5.Co();
         double var10 = var9.cvC + (var9.gW - var9.cvC) * (double)var2;
         double var12 = var9.cvD + (var9.gX - var9.cvD) * (double)var2;
         double var14 = var9.cvE + (var9.gY - var9.cvE) * (double)var2;
         var8.setPosition(var10, var12, var14);
         GlStateManager.cP(7425);
         GlStateManager.Kq();
         GlStateManager.cJ(515);
         GlStateManager.ao(true);
         GlStateManager.a(true, true, true, true);
         GlStateManager.Ku();
         var5.bkU.fd("shadow prepareterrain");
         var5.Cc().a(TextureMap.cdc);
         var5.bkU.fd("shadow setupterrain");
         int var16 = 0;
         var16 = var0.avc++;
         var6.a(var9, (double)var2, var8, var16, var5.bki.DL());
         var5.bkU.fd("shadow updatechunks");
         var5.bkU.fd("shadow terrain");
         GlStateManager.cR(5888);
         GlStateManager.KH();
         GlStateManager.Kk();
         var6.a(av.dBl, (double)var2, 2, var9);
         ah.iS("shadow terrain solid");
         GlStateManager.uf();
         var6.a(av.dBm, (double)var2, 2, var9);
         ah.iS("shadow terrain cutoutmipped");
         var5.Cc().k(TextureMap.cdc).f(false, false);
         var6.a(av.dBn, (double)var2, 2, var9);
         ah.iS("shadow terrain cutout");
         var5.Cc().k(TextureMap.cdc).Ou();
         GlStateManager.cP(7424);
         GlStateManager.e(516, 0.1F);
         GlStateManager.cR(5888);
         GlStateManager.KI();
         GlStateManager.KH();
         var5.bkU.fd("shadow entities");
         if (net.optifine.reflect.g.esF.aEm()) {
            net.optifine.reflect.g.a(net.optifine.reflect.g.esF, 0);
         }

         var6.a(var9, var8, var2);
         ah.iS("shadow entities");
         GlStateManager.cR(5888);
         GlStateManager.KI();
         GlStateManager.ao(true);
         GlStateManager.ul();
         GlStateManager.Kt();
         GlStateManager.h(770, 771, 1, 0);
         GlStateManager.e(516, 0.1F);
         if (ah.eFc >= 2) {
            GlStateManager.cN(33989);
            ah.iS("pre copy shadow depth");
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, ah.eEI, ah.eEJ);
            ah.iS("copy shadow depth");
            GlStateManager.cN(33984);
         }

         GlStateManager.ul();
         GlStateManager.ao(true);
         var5.Cc().a(TextureMap.cdc);
         GlStateManager.cP(7425);
         ah.iS("shadow pre-translucent");
         GL20.glDrawBuffers(ah.eIs);
         ah.iS("shadow drawbuffers pre-translucent");
         ah.iR("shadow pre-translucent");
         if (ah.aFX()) {
            var5.bkU.fd("shadow translucent");
            var6.a(av.dBo, (double)var2, 2, var9);
            ah.iS("shadow translucent");
         }

         if (net.optifine.reflect.g.esF.aEm()) {
            RenderHelper.LS();
            net.optifine.reflect.g.g(net.optifine.reflect.g.esF, 1);
            var6.a(var9, var8, var2);
            net.optifine.reflect.g.g(net.optifine.reflect.g.esF, -1);
            RenderHelper.LR();
            ah.iS("shadow entities 1");
         }

         GlStateManager.cP(7424);
         GlStateManager.ao(true);
         GlStateManager.Kt();
         GlStateManager.ul();
         GL11.glFlush();
         ah.iS("shadow flush");
         ah.eBu = false;
         var5.aLB.cln = ah.eER;
         var5.bkU.fd("shadow postprocess");
         if (ah.eBk) {
            if (ah.eFc >= 1) {
               if (ah.eGe[0]) {
                  GlStateManager.cN(33988);
                  GlStateManager.ap(ah.eIq.get(0));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, ah.eGf[0] ? 9984 : 9987);
               }

               if (ah.eFc >= 2 && ah.eGe[1]) {
                  GlStateManager.cN(33989);
                  GlStateManager.ap(ah.eIq.get(1));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, ah.eGf[1] ? 9984 : 9987);
               }

               GlStateManager.cN(33984);
            }

            if (ah.eFb >= 1) {
               if (ah.eGg[0]) {
                  GlStateManager.cN(33997);
                  GlStateManager.ap(ah.eIp.get(0));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, ah.eGh[0] ? 9984 : 9987);
               }

               if (ah.eFb >= 2 && ah.eGg[1]) {
                  GlStateManager.cN(33998);
                  GlStateManager.ap(ah.eIp.get(1));
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, ah.eGh[1] ? 9984 : 9987);
               }

               GlStateManager.cN(33984);
            }
         }

         ah.iS("shadow postprocess");
         EXTFramebufferObject.glBindFramebufferEXT(36160, ah.eFf);
         GL11.glViewport(0, 0, ah.eBo, ah.eBp);
         ah.eFY = null;
         var5.Cc().a(TextureMap.cdc);
         ah.e(ah.eFv);
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         ah.iS("shadow end");
      }
   }

   public static void m(av var0) {
      if (ah.l(var0)) {
         GlStateManager.Ku();
      }

      if (OpenGlHelper.Lh()) {
         GL11.glEnableClientState(32885);
         GL20.glEnableVertexAttribArray(ah.eCz);
         GL20.glEnableVertexAttribArray(ah.eCA);
         GL20.glEnableVertexAttribArray(ah.eCy);
      }
   }

   public static void n(av var0) {
      if (OpenGlHelper.Lh()) {
         GL11.glDisableClientState(32885);
         GL20.glDisableVertexAttribArray(ah.eCz);
         GL20.glDisableVertexAttribArray(ah.eCA);
         GL20.glDisableVertexAttribArray(ah.eCy);
      }

      if (ah.l(var0)) {
         GlStateManager.Kt();
      }
   }

   public static void aHO() {
      byte var0 = 14;
      GL11.glVertexPointer(3, 5126, 56, 0L);
      GL11.glColorPointer(4, 5121, 56, 12L);
      GL11.glTexCoordPointer(2, 5126, 56, 16L);
      OpenGlHelper.df(OpenGlHelper.bQh);
      GL11.glTexCoordPointer(2, 5122, 56, 24L);
      OpenGlHelper.df(OpenGlHelper.bQg);
      GL11.glNormalPointer(5120, 56, 28L);
      GL20.glVertexAttribPointer(ah.eCz, 2, 5126, false, 56, 32L);
      GL20.glVertexAttribPointer(ah.eCA, 4, 5122, false, 56, 40L);
      GL20.glVertexAttribPointer(ah.eCy, 3, 5122, false, 56, 48L);
   }

   public static void aHP() {
      ah.e(ah.eFB);
   }

   public static void aHQ() {
   }

   public static void aHR() {
   }

   public static void aHS() {
   }

   public static void aHT() {
      GlStateManager.ul();
   }

   public static void aHU() {
      ah.e(ah.eFF);
   }

   public static void aHV() {
      if (ah.eBq) {
         if (ah.aHz() && ah.aHv()) {
            ah.e(ah.eFH);
         } else {
            ah.e(ah.eFD);
         }
      } else {
         ah.e(ah.eFl);
      }
   }

   public static boolean a(net.minecraft.tileentity.v var0, double var1, double var3, double var5, float var7, int var8, float var9) {
      if (!ah.eBu && ah.eFU.getId() == 0) {
         return false;
      } else {
         GlStateManager.Km();
         net.minecraft.src.a.Cc().a(eIF);
         Tessellator var10 = Tessellator.LU();
         WorldRenderer var11 = var10.LV();
         var11.a(7, DefaultVertexFormats.ceT);
         float var12 = 0.5F;
         float var13 = 0.075F;
         float var14 = 0.15F;
         float var15 = 0.2F;
         float var16 = 0.0F;
         float var17 = 0.2F;
         float var18 = (float)(System.currentTimeMillis() % 100000L) / 100000.0F;
         short var19 = 240;
         var11.H(var1, var3 + (double)var9, var5 + 1.0).g(0.075F, 0.15F, 0.2F, 1.0F).s((double)(0.0F + var18), (double)(0.0F + var18)).ac(240, 240).Mj();
         var11.H(var1 + 1.0, var3 + (double)var9, var5 + 1.0).g(0.075F, 0.15F, 0.2F, 1.0F).s((double)(0.0F + var18), (double)(0.2F + var18)).ac(240, 240).Mj();
         var11.H(var1 + 1.0, var3 + (double)var9, var5).g(0.075F, 0.15F, 0.2F, 1.0F).s((double)(0.2F + var18), (double)(0.2F + var18)).ac(240, 240).Mj();
         var11.H(var1, var3 + (double)var9, var5).g(0.075F, 0.15F, 0.2F, 1.0F).s((double)(0.2F + var18), (double)(0.0F + var18)).ac(240, 240).Mj();
         var10.qu();
         GlStateManager.Kl();
         return true;
      }
   }
}
