package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import hackclient.rise.Event_fo;
import hackclient.rise.Event_fy;
import hackclient.rise.RiseFontRenderer;
import java.awt.Color;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.model.ap;
import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.f;
import net.minecraft.scoreboard.h;
import net.minecraft.scoreboard.l;
import net.minecraft.scoreboard.m;
import net.minecraft.src.a;
import net.minecraft.util.an;
import net.minecraft.util.bt;
import net.optifine.aq;
import net.optifine.entity.model.c;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase> extends Render<T> {
   private static final Logger cah = LogManager.getLogger();
   private static final DynamicTexture cai = new DynamicTexture(16, 16);
   public d caj;
   protected FloatBuffer cak = GLAllocation.cG(4);
   private static FloatBuffer cal = GLAllocation.cG(4);
   protected List<LayerRenderer<T>> cam = Lists.newArrayList();
   protected boolean bZh = false;
   public static float can = 64.0F;
   public static float cao = 32.0F;
   public EntityLivingBase cap;
   public float caq;
   public float car;
   public float cas;
   public float cat;
   public float cau;
   public float cav;
   public float caw;
   private boolean cax;
   private boolean cay;
   public static final boolean caz = Boolean.getBoolean("animate.model.living");
   public static boolean caA = false;

   public RendererLivingEntity(RenderManager var1, d var2, float var3) {
      super(var1);
      this.caj = var2;
      this.bXK = var3;
      this.cax = this.caj instanceof ap;
   }

   public static boolean f(Color var0) {
      GlStateManager.cN(OpenGlHelper.bQg);
      GlStateManager.Kz();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQg);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQm);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQg);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.Kz();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, OpenGlHelper.bQl);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQn);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQs, OpenGlHelper.bQn);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQv, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      cal.position(0);
      float var1 = (float)var0.getRed() / 255.0F;
      float var2 = (float)var0.getGreen() / 255.0F;
      float var3 = (float)var0.getBlue() / 255.0F;
      cal.put(var1);
      cal.put(var2);
      cal.put(var3);
      cal.put(1.0F);
      if (a.aps()) {
         ah.o(var1, var2, var3, 1.0F);
      }

      cal.flip();
      GL11.glTexEnv(8960, 8705, cal);
      GlStateManager.cN(OpenGlHelper.bQi);
      GlStateManager.Kz();
      GlStateManager.ap(cai.LX());
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQh);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      GlStateManager.cN(OpenGlHelper.bQg);
      return true;
   }

   public static void Op() {
      GlStateManager.cN(OpenGlHelper.bQg);
      GlStateManager.Kz();
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQg);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQm);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQg);
      GL11.glTexEnvi(8960, OpenGlHelper.bQy, OpenGlHelper.bQm);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.bQB, 770);
      GlStateManager.cN(OpenGlHelper.bQh);
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, 5890);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, 5890);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.cN(OpenGlHelper.bQi);
      GlStateManager.KA();
      GlStateManager.ap(0);
      GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
      GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
      GL11.glTexEnvi(8960, OpenGlHelper.bQq, 5890);
      GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
      GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
      GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
      GL11.glTexEnvi(8960, OpenGlHelper.bQx, 5890);
      GlStateManager.cN(OpenGlHelper.bQg);
      if (a.aps()) {
         ah.o(0.0F, 0.0F, 0.0F, 0.0F);
      }
   }

   public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean a(U var1) {
      return this.cam.add(var1);
   }

   protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean b(U var1) {
      return this.cam.remove(var1);
   }

   public d NW() {
      return this.caj;
   }

   protected float p(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   public void Od() {
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      if (!g.etZ.aEm() || !g.a(g.etZ, var1, this, var2, var4, var6)) {
         if (caz) {
            var1.cxT = 1.0F;
         }

         GlStateManager.KH();
         GlStateManager.Ku();
         this.caj.ko = this.f((T)var1, var9);
         this.caj.bBM = var1.isRiding();
         if (g.erR.aEm()) {
            this.caj.bBM = var1.isRiding() && var1.cva != null && g.b(var1.cva, g.erR);
         }

         this.caj.bBN = var1.Vl();

         try {
            float var10 = this.p(var1.cxZ, var1.cxY, var9);
            float var11 = this.p(var1.cya, var1.pp, var9);
            float var12 = var11 - var10;
            if (this.caj.bBM && var1.cva instanceof EntityLivingBase var13) {
               var10 = this.p(var13.cxZ, var13.cxY, var9);
               var12 = var11 - var10;
               float var14 = bt.bN(var12);
               if (var14 < -85.0F) {
                  var14 = -85.0F;
               }

               if (var14 >= 85.0F) {
                  var14 = 85.0F;
               }

               var10 = var11 - var14;
               if (var14 * var14 > 2500.0F) {
                  var10 += var14 * 0.2F;
               }

               var12 = var11 - var10;
            }

            float var24 = var1.cvj + (var1.po - var1.cvj) * var9;
            this.a((T)var1, var2, var4, var6);
            float var25 = this.d((T)var1, var9);
            this.b((T)var1, var25, var10, var9);
            GlStateManager.KE();
            GlStateManager.i(-1.0F, -1.0F, 1.0F);
            this.c((T)var1, var9);
            float var15 = 0.0625F;
            GlStateManager.j(0.0F, -1.5078125F, 0.0F);
            float var16 = var1.cxS + (var1.cxT - var1.cxS) * var9;
            float var17 = var1.cxU - var1.cxT * (1.0F - var9);
            if (var1.Vl()) {
               var17 *= 3.0F;
            }

            if (var16 > 1.0F) {
               var16 = 1.0F;
            }

            GlStateManager.uf();
            this.caj.a(var1, var17, var16, var9);
            this.caj.a(var17, var16, var25, var12, var24, 0.0625F, var1);
            if (c.bd()) {
               this.cap = var1;
               this.caq = var17;
               this.car = var16;
               this.cas = var25;
               this.cat = var12;
               this.cau = var24;
               this.cav = 0.0625F;
               this.caw = var9;
            }

            if (this.bZh) {
               boolean var26 = this.H((T)var1);
               this.a((T)var1, var17, var16, var25, var12, var24, 0.0625F, var9);
               if (var26) {
                  this.Oq();
               }
            } else {
               boolean var18 = var1.fX && this.e((T)var1, var9);
               if (aq.bd()) {
                  aq.aBY();
               }

               if (this.cax) {
                  GlStateManager.KH();
               }

               this.a((T)var1, var17, var16, var25, var12, var24, 0.0625F, var9);
               if (this.cax) {
                  GlStateManager.KI();
               }

               if (aq.bd()) {
                  if (aq.aBZ()) {
                     this.cax = true;
                     aq.aCa();
                     GlStateManager.KH();
                     this.a((T)var1, var17, var16, var25, var12, var24, 0.0625F, var9);
                     GlStateManager.KI();
                     aq.aCb();
                  }

                  aq.aCc();
               }

               Event_fo var19 = new Event_fo(false);
               hackclient.rise.a.a.e().d(var19);
               boolean var20 = var19.dy();
               if (var18 && !var20) {
                  this.Or();
               }

               GlStateManager.ao(true);
               if (var18 && var20) {
                  this.Or();
               }
            }

            if (c.bd()) {
               this.cap = null;
            }

            GlStateManager.KF();
         } catch (Exception var21) {
            cah.error("Couldn't render entity", (Throwable)var21);
         }

         GlStateManager.cN(OpenGlHelper.bQh);
         GlStateManager.Kz();
         GlStateManager.cN(OpenGlHelper.bQg);
         GlStateManager.Kt();
         GlStateManager.KI();
         if (!this.bZh) {
            super.a((T)var1, var2, var4, var6, var8, var9);
         }

         if (g.eub.aEm()) {
            g.a(g.eub, var1, this, var2, var4, var6);
         }
      }
   }

   protected boolean H(T var1) {
      int var2 = 16777215;
      if (var1 instanceof EntityPlayer) {
         h var3 = (h)var1.Wi();
         if (var3 != null) {
            String var4 = RiseFontRenderer.bT(var3.ale());
            if (var4.length() >= 2) {
               var2 = this.NZ().f(var4.charAt(1));
            }
         }
      }

      float var6 = (float)(var2 >> 16 & 0xFF) / 255.0F;
      float var7 = (float)(var2 >> 8 & 0xFF) / 255.0F;
      float var5 = (float)(var2 & 0xFF) / 255.0F;
      GlStateManager.Km();
      GlStateManager.cN(OpenGlHelper.bQg);
      GlStateManager.e(var6, var7, var5, 1.0F);
      GlStateManager.KA();
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.KA();
      GlStateManager.cN(OpenGlHelper.bQg);
      return true;
   }

   protected void Oq() {
      GlStateManager.Kl();
      GlStateManager.cN(OpenGlHelper.bQg);
      GlStateManager.Kz();
      GlStateManager.cN(OpenGlHelper.bQh);
      GlStateManager.Kz();
      GlStateManager.cN(OpenGlHelper.bQg);
   }

   protected void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      boolean var9 = !var1.isInvisible();
      boolean var10 = !var9 && !var1.p(net.minecraft.client.d.BL().bki);
      if (var9 || var10) {
         if (var10) {
            GlStateManager.KH();
            GlStateManager.e(1.0F, 1.0F, 1.0F, 0.15F);
            GlStateManager.ao(false);
            GlStateManager.uk();
            GlStateManager.R(770, 771);
            GlStateManager.e(516, 0.003921569F);
         }

         if (!this.O((T)var1)) {
            return;
         }

         GL11.glDisable(3008);
         Event_fy var11 = new Event_fy(
            var1, () -> this.caj.a(var1, var2, var3, var4, var5, var6, var7), () -> this.b((T)var1, var2, var3, var8, var4, var5, var6, var7)
         );
         GL11.glEnable(3008);
         hackclient.rise.a.a.e().d(var11);
         var11.dK().run();
         var11.dL().run();
         if (var10) {
            GlStateManager.ul();
            GlStateManager.e(516, 0.1F);
            GlStateManager.KI();
            GlStateManager.ao(true);
         }
      }
   }

   protected boolean e(T var1, float var2) {
      return this.a((T)var1, var2, true);
   }

   protected boolean a(T var1, float var2, boolean var3) {
      if (caA) {
         return false;
      } else {
         float var4 = var1.ag(var2);
         int var5 = this.b((T)var1, var4, var2);
         boolean var6 = (var5 >> 24 & 0xFF) > 0;
         boolean var7 = var1.cxN > 0 || var1.cxQ > 0;
         if (!var6 && !var7) {
            return false;
         } else if (!var6 && !var3) {
            return false;
         } else {
            GlStateManager.cN(OpenGlHelper.bQg);
            GlStateManager.Kz();
            GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
            GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
            GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQg);
            GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQm);
            GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
            GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQg);
            GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
            GlStateManager.cN(OpenGlHelper.bQh);
            GlStateManager.Kz();
            GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
            GL11.glTexEnvi(8960, OpenGlHelper.bQp, OpenGlHelper.bQl);
            GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQn);
            GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
            GL11.glTexEnvi(8960, OpenGlHelper.bQs, OpenGlHelper.bQn);
            GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQv, 770);
            GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
            GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQo);
            GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
            this.cak.position(0);
            if (var7) {
               this.cak.put(1.0F);
               this.cak.put(0.0F);
               this.cak.put(0.0F);
               this.cak.put(0.3F);
               if (a.aps()) {
                  ah.o(1.0F, 0.0F, 0.0F, 0.3F);
               }
            } else {
               float var8 = (float)(var5 >> 24 & 0xFF) / 255.0F;
               float var9 = (float)(var5 >> 16 & 0xFF) / 255.0F;
               float var10 = (float)(var5 >> 8 & 0xFF) / 255.0F;
               float var11 = (float)(var5 & 0xFF) / 255.0F;
               this.cak.put(var9);
               this.cak.put(var10);
               this.cak.put(var11);
               this.cak.put(1.0F - var8);
               if (a.aps()) {
                  ah.o(var9, var10, var11, 1.0F - var8);
               }
            }

            this.cak.flip();
            GL11.glTexEnv(8960, 8705, this.cak);
            GlStateManager.cN(OpenGlHelper.bQi);
            GlStateManager.Kz();
            GlStateManager.ap(cai.LX());
            GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
            GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
            GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQo);
            GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQh);
            GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
            GL11.glTexEnvi(8960, OpenGlHelper.bQw, 7681);
            GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQo);
            GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
            GlStateManager.cN(OpenGlHelper.bQg);
            return true;
         }
      }
   }

   protected void Or() {
      if (!caA) {
         GlStateManager.cN(OpenGlHelper.bQg);
         GlStateManager.Kz();
         GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
         GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQq, OpenGlHelper.bQg);
         GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQm);
         GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQx, OpenGlHelper.bQg);
         GL11.glTexEnvi(8960, OpenGlHelper.bQy, OpenGlHelper.bQm);
         GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
         GL11.glTexEnvi(8960, OpenGlHelper.bQB, 770);
         GlStateManager.cN(OpenGlHelper.bQh);
         GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
         GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQq, 5890);
         GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
         GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
         GL11.glTexEnvi(8960, OpenGlHelper.bQx, 5890);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.cN(OpenGlHelper.bQi);
         GlStateManager.KA();
         GlStateManager.ap(0);
         GL11.glTexEnvi(8960, 8704, OpenGlHelper.bQk);
         GL11.glTexEnvi(8960, OpenGlHelper.bQp, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQt, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQu, 768);
         GL11.glTexEnvi(8960, OpenGlHelper.bQq, 5890);
         GL11.glTexEnvi(8960, OpenGlHelper.bQr, OpenGlHelper.bQo);
         GL11.glTexEnvi(8960, OpenGlHelper.bQw, 8448);
         GL11.glTexEnvi(8960, OpenGlHelper.bQA, 770);
         GL11.glTexEnvi(8960, OpenGlHelper.bQx, 5890);
         GlStateManager.cN(OpenGlHelper.bQg);
         if (a.aps()) {
            ah.o(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }
   }

   protected void a(T var1, double var2, double var4, double var6) {
      GlStateManager.j((float)var2, (float)var4, (float)var6);
   }

   protected void b(T var1, float var2, float var3, float var4) {
      GlStateManager.d(180.0F - var3, 0.0F, 1.0F, 0.0F);
      if (var1.cxQ > 0) {
         float var5 = ((float)var1.cxQ + var4 - 1.0F) / 20.0F * 1.6F;
         var5 = bt.bK(var5);
         if (var5 > 1.0F) {
            var5 = 1.0F;
         }

         GlStateManager.d(var5 * this.G((T)var1), 0.0F, 0.0F, 1.0F);
      } else {
         String var7 = an.gg(var1.yH());
         if (var7 != null && (var7.equals("Dinnerbone") || var7.equals("Grumm")) && (!(var1 instanceof EntityPlayer) || ((EntityPlayer)var1).c(f.cMG))) {
            GlStateManager.j(0.0F, var1.height + 0.1F, 0.0F);
            GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
         }
      }
   }

   protected float f(T var1, float var2) {
      return var1.ba(var2);
   }

   protected float d(T var1, float var2) {
      return (float)var1.aUE + var2;
   }

   protected void b(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      for (LayerRenderer var10 : this.cam) {
         boolean var11 = var1.fX && this.a((T)var1, var4, var10.Ot());
         if (aq.bd()) {
            aq.aBY();
         }

         if (this.cay) {
            GlStateManager.KH();
         }

         var10.d(var1, var2, var3, var4, var5, var6, var7, var8);
         if (this.cay) {
            GlStateManager.KI();
         }

         if (aq.bd()) {
            if (aq.aBZ()) {
               this.cay = true;
               aq.aCa();
               GlStateManager.KH();
               var10.d(var1, var2, var3, var4, var5, var6, var7, var8);
               GlStateManager.KI();
               aq.aCb();
            }

            aq.aCc();
         }

         if (var11) {
            this.Or();
         }
      }
   }

   protected float G(T var1) {
      return 90.0F;
   }

   protected int b(T var1, float var2, float var3) {
      return 0;
   }

   protected void c(T var1, float var2) {
   }

   public void b(T var1, double var2, double var4, double var6) {
      if (!g.eud.aEm() || !g.a(g.eud, var1, this, var2, var4, var6)) {
         if (this.F((T)var1) && this.bXJ.bZb != null) {
            double var8 = var1.U(this.bXJ.bZb);
            float var10 = var1.isSneaking() ? cao : can;
            if (var8 < (double)(var10 * var10)) {
               String var11 = var1.yJ().getFormattedText();
               float var12 = 0.02666667F;
               GlStateManager.e(516, 0.1F);
               if (var1.isSneaking()) {
                  RiseFontRenderer var13 = this.NZ();
                  GlStateManager.KH();
                  GlStateManager.j((float)var2, (float)var4 + var1.height + 0.5F - (var1.Vl() ? var1.height / 2.0F : 0.0F), (float)var6);
                  GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                  GlStateManager.d(-this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
                  GlStateManager.d(this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
                  GlStateManager.i(-0.02666667F, -0.02666667F, 0.02666667F);
                  GlStateManager.j(0.0F, 9.374999F, 0.0F);
                  GlStateManager.Km();
                  GlStateManager.ao(false);
                  GlStateManager.uk();
                  GlStateManager.KA();
                  GlStateManager.h(770, 771, 1, 0);
                  int var14 = var13.bQ(var11) / 2;
                  Tessellator var15 = Tessellator.LU();
                  WorldRenderer var16 = var15.LV();
                  var16.a(7, DefaultVertexFormats.cfd);
                  var16.H((double)(-var14 - 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
                  var16.H((double)(-var14 - 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
                  var16.H((double)(var14 + 1), 8.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
                  var16.H((double)(var14 + 1), -1.0, 0.0).g(0.0F, 0.0F, 0.0F, 0.25F).Mj();
                  var15.qu();
                  GlStateManager.Kz();
                  GlStateManager.ao(true);
                  var13.a(var11, (double)(-var13.bQ(var11) / 2), 0.0, 553648127);
                  GlStateManager.Kl();
                  GlStateManager.ul();
                  GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.KI();
               } else {
                  this.a((T)var1, var2, var4 - (var1.Vl() ? (double)(var1.height / 2.0F) : 0.0), var6, var11, 0.02666667F, var8);
               }
            }
         }

         if (g.euf.aEm()) {
            g.a(g.euf, var1, this, var2, var4, var6);
         }
      }
   }

   protected boolean F(T var1) {
      net.minecraft.client.entity.c var2 = net.minecraft.client.d.BL().bki;
      if (var1 instanceof EntityPlayer && var1 != var2) {
         l var3 = var1.Wi();
         l var4 = var2.Wi();
         if (var3 != null) {
            m var5 = var3.ali();
            switch (var5) {
               case dnC:
                  return true;
               case dnD:
                  return false;
               case dnE:
                  return var4 == null || var3.b(var4);
               case dnF:
                  return var4 == null || !var3.b(var4);
               default:
                  return true;
            }
         }
      }

      return net.minecraft.client.d.BH() && var1 != this.bXJ.bZb && !var1.p(var2) && var1.cuY == null;
   }

   public void av(boolean var1) {
      this.bZh = var1;
   }

   public List<LayerRenderer<T>> Os() {
      return this.cam;
   }

   static {
      int[] var0 = cai.Oy();

      for (int var1 = 0; var1 < 256; var1++) {
         var0[var1] = -1;
      }

      cai.Ox();
   }
}
