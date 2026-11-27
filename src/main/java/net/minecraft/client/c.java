package net.minecraft.client;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.be;
import net.minecraft.util.bz;
import net.optifine.ah;
import net.optifine.ai;
import net.optifine.reflect.g;

public class c implements be {
   private String jc = "";
   private final d bjB;
   private String bjC = "";
   private long bjD = d.BV();
   private boolean bjE;
   private final ScaledResolution bjF;
   private final net.minecraft.client.shader.a bjG;

   public c(d var1) {
      this.bjB = var1;
      this.bjF = new ScaledResolution(var1);
      this.bjG = new net.minecraft.client.shader.a(var1.bjX, var1.bjY, false);
      this.bjG.ec(9728);
   }

   @Override
   public void cx(String var1) {
      this.bjE = false;
      this.cz(var1);
   }

   @Override
   public void cy(String var1) {
      this.bjE = true;
      this.cz(var1);
   }

   private void cz(String var1) {
      this.bjC = var1;
      if (!this.bjB.bln) {
         if (!this.bjE) {
            throw new bz();
         }
      } else {
         GlStateManager.cQ(256);
         GlStateManager.cR(5889);
         GlStateManager.KG();
         if (OpenGlHelper.Lk()) {
            int var2 = this.bjF.getScaleFactor();
            GlStateManager.e(0.0, (double)(this.bjF.getScaledWidth() * var2), (double)(this.bjF.getScaledHeight() * var2), 0.0, 100.0, 300.0);
         } else {
            ScaledResolution var3 = new ScaledResolution(this.bjB);
            GlStateManager.e(0.0, var3.Hc(), var3.Hd(), 0.0, 100.0, 300.0);
         }

         GlStateManager.cR(5888);
         GlStateManager.KG();
         GlStateManager.j(0.0F, 0.0F, -200.0F);
      }
   }

   @Override
   public void cA(String var1) {
      if (!this.bjB.bln) {
         if (!this.bjE) {
            throw new bz();
         }
      } else {
         this.bjD = 0L;
         this.jc = var1;
         this.bv(-1);
         this.bjD = 0L;
      }
   }

   @Override
   public void bv(int var1) {
      if (!this.bjB.bln) {
         if (!this.bjE) {
            throw new bz();
         }
      } else {
         long var2 = d.BV();
         if (var2 - this.bjD >= 100L) {
            this.bjD = var2;
            ScaledResolution var4 = new ScaledResolution(this.bjB);
            int var5 = var4.getScaleFactor();
            int var6 = var4.getScaledWidth();
            int var7 = var4.getScaledHeight();
            if (OpenGlHelper.Lk()) {
               this.bjG.Sb();
            } else {
               GlStateManager.cQ(256);
            }

            this.bjG.aA(false);
            GlStateManager.cR(5889);
            GlStateManager.KG();
            GlStateManager.e(0.0, var4.Hc(), var4.Hd(), 0.0, 100.0, 300.0);
            GlStateManager.cR(5888);
            GlStateManager.KG();
            GlStateManager.j(0.0F, 0.0F, -200.0F);
            if (!OpenGlHelper.Lk()) {
               GlStateManager.cQ(16640);
            }

            boolean var8 = true;
            if (g.eri.aEm()) {
               Object var9 = g.g(g.erh);
               if (var9 != null) {
                  var8 = !g.b(var9, g.eri, var4);
               }
            }

            if (var8) {
               Tessellator var17 = Tessellator.LU();
               WorldRenderer var10 = var17.LV();
               ah var11 = ai.aBC();
               if (var11 != null) {
                  var11.bG(var4.getScaledWidth(), var4.getScaledHeight());
               } else {
                  this.bjB.Cc().a(Gui.optionsBackground);
                  float var12 = 32.0F;
                  var10.a(7, DefaultVertexFormats.cfg);
                  var10.H(0.0, (double)var7, 0.0).s(0.0, (double)((float)var7 / 32.0F)).s(64, 64, 64, 255).Mj();
                  var10.H((double)var6, (double)var7, 0.0).s((double)((float)var6 / 32.0F), (double)((float)var7 / 32.0F)).s(64, 64, 64, 255).Mj();
                  var10.H((double)var6, 0.0, 0.0).s((double)((float)var6 / 32.0F), 0.0).s(64, 64, 64, 255).Mj();
                  var10.H(0.0, 0.0, 0.0).s(0.0, 0.0).s(64, 64, 64, 255).Mj();
                  var17.qu();
               }

               if (var1 >= 0) {
                  byte var18 = 100;
                  byte var13 = 2;
                  int var14 = var6 / 2 - 50;
                  int var15 = var7 / 2 + 16;
                  GlStateManager.KA();
                  var10.a(7, DefaultVertexFormats.cfd);
                  var10.H((double)var14, (double)var15, 0.0).s(128, 128, 128, 255).Mj();
                  var10.H((double)var14, (double)(var15 + 2), 0.0).s(128, 128, 128, 255).Mj();
                  var10.H((double)(var14 + 100), (double)(var15 + 2), 0.0).s(128, 128, 128, 255).Mj();
                  var10.H((double)(var14 + 100), (double)var15, 0.0).s(128, 128, 128, 255).Mj();
                  var10.H((double)var14, (double)var15, 0.0).s(128, 255, 128, 255).Mj();
                  var10.H((double)var14, (double)(var15 + 2), 0.0).s(128, 255, 128, 255).Mj();
                  var10.H((double)(var14 + var1), (double)(var15 + 2), 0.0).s(128, 255, 128, 255).Mj();
                  var10.H((double)(var14 + var1), (double)var15, 0.0).s(128, 255, 128, 255).Mj();
                  var17.qu();
                  GlStateManager.Kz();
               }

               GlStateManager.uk();
               GlStateManager.h(770, 771, 1, 0);
               this.bjB
                  .fontRendererObj
                  .b(this.bjC, (double)((float)((var6 - this.bjB.fontRendererObj.bQ(this.bjC)) / 2)), (double)((float)(var7 / 2 - 4 - 16)), 16777215);
               this.bjB
                  .fontRendererObj
                  .b(this.jc, (double)((float)((var6 - this.bjB.fontRendererObj.bQ(this.jc)) / 2)), (double)((float)(var7 / 2 - 4 + 8)), 16777215);
            }

            this.bjG.Sa();
            if (OpenGlHelper.Lk()) {
               this.bjG.am(var6 * var5, var7 * var5);
            }

            this.bjB.Bq();

            try {
               Thread.yield();
            } catch (Exception var16) {
            }
         }
      }
   }

   @Override
   public void Ba() {
   }
}
