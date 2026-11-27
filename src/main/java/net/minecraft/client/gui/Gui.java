package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class Gui {
   public static final ResourceLocation optionsBackground = new ResourceLocation("textures/gui/options_background.png");
   public static final ResourceLocation statIcons = new ResourceLocation("textures/gui/container/stats_icons.png");
   public static final ResourceLocation icons = new ResourceLocation("textures/gui/icons.png");
   public static float zLevel;

   protected void drawHorizontalLine(int var1, int var2, int var3, int var4) {
      if (var2 < var1) {
         int var5 = var1;
         var1 = var2;
         var2 = var5;
      }

      drawRect(var1, var3, var2 + 1, var3 + 1, var4);
   }

   protected void drawVerticalLine(int var1, int var2, int var3, int var4) {
      if (var3 < var2) {
         int var5 = var2;
         var2 = var3;
         var3 = var5;
      }

      drawRect(var1, var2 + 1, var1 + 1, var3, var4);
   }

   public static void drawRect(double var0, double var2, double var4, double var6, int var8) {
      if (var0 < var4) {
         double var9 = var0;
         var0 = var4;
         var4 = var9;
      }

      if (var2 < var6) {
         double var15 = var2;
         var2 = var6;
         var6 = var15;
      }

      float var16 = (float)(var8 >> 24 & 0xFF) / 255.0F;
      float var10 = (float)(var8 >> 16 & 0xFF) / 255.0F;
      float var11 = (float)(var8 >> 8 & 0xFF) / 255.0F;
      float var12 = (float)(var8 & 0xFF) / 255.0F;
      Tessellator var13 = Tessellator.LU();
      WorldRenderer var14 = var13.LV();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(var10, var11, var12, var16);
      var14.a(7, DefaultVertexFormats.cfc);
      var14.H(var0, var6, 0.0).Mj();
      var14.H(var4, var6, 0.0).Mj();
      var14.H(var4, var2, 0.0).Mj();
      var14.H(var0, var2, 0.0).Mj();
      var13.qu();
      GlStateManager.Kz();
      GlStateManager.ul();
   }

   public static void drawRect(int var0, int var1, int var2, int var3, int var4) {
      drawRect((float)var0, (float)var1, (float)var2, (float)var3, var4);
   }

   public static void drawRect(float var0, float var1, float var2, float var3, int var4) {
      if (var0 < var2) {
         float var5 = var0;
         var0 = var2;
         var2 = var5;
      }

      if (var1 < var3) {
         float var11 = var1;
         var1 = var3;
         var3 = var11;
      }

      float var12 = (float)(var4 >> 24 & 0xFF) / 255.0F;
      float var6 = (float)(var4 >> 16 & 0xFF) / 255.0F;
      float var7 = (float)(var4 >> 8 & 0xFF) / 255.0F;
      float var8 = (float)(var4 & 0xFF) / 255.0F;
      Tessellator var9 = Tessellator.LU();
      WorldRenderer var10 = var9.LV();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(var6, var7, var8, var12);
      var10.a(7, DefaultVertexFormats.cfc);
      var10.H((double)var0, (double)var3, 0.0).Mj();
      var10.H((double)var2, (double)var3, 0.0).Mj();
      var10.H((double)var2, (double)var1, 0.0).Mj();
      var10.H((double)var0, (double)var1, 0.0).Mj();
      var9.qu();
      GlStateManager.Kz();
      GlStateManager.ul();
   }

   protected void drawGradientRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = (float)(var5 >> 24 & 0xFF) / 255.0F;
      float var8 = (float)(var5 >> 16 & 0xFF) / 255.0F;
      float var9 = (float)(var5 >> 8 & 0xFF) / 255.0F;
      float var10 = (float)(var5 & 0xFF) / 255.0F;
      float var11 = (float)(var6 >> 24 & 0xFF) / 255.0F;
      float var12 = (float)(var6 >> 16 & 0xFF) / 255.0F;
      float var13 = (float)(var6 >> 8 & 0xFF) / 255.0F;
      float var14 = (float)(var6 & 0xFF) / 255.0F;
      GlStateManager.KA();
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.cP(7425);
      Tessellator var15 = Tessellator.LU();
      WorldRenderer var16 = var15.LV();
      var16.a(7, DefaultVertexFormats.cfd);
      var16.H((double)var3, (double)var2, (double)zLevel).g(var8, var9, var10, var7).Mj();
      var16.H((double)var1, (double)var2, (double)zLevel).g(var8, var9, var10, var7).Mj();
      var16.H((double)var1, (double)var4, (double)zLevel).g(var12, var13, var14, var11).Mj();
      var16.H((double)var3, (double)var4, (double)zLevel).g(var12, var13, var14, var11).Mj();
      var15.qu();
      GlStateManager.cP(7424);
      GlStateManager.ul();
      GlStateManager.uf();
      GlStateManager.Kz();
   }

   public void drawCenteredString(RiseFontRenderer var1, String var2, int var3, int var4, int var5) {
      var1.b(var2, (double)((float)(var3 - var1.bQ(var2) / 2)), (double)((float)var4), var5);
   }

   public void drawString(RiseFontRenderer var1, String var2, int var3, int var4, int var5) {
      var1.b(var2, (double)((float)var3), (double)((float)var4), var5);
   }

   public void drawTexturedModalRect(float var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.00390625F;
      Tessellator var9 = Tessellator.LU();
      WorldRenderer var10 = var9.LV();
      var10.a(7, DefaultVertexFormats.cfe);
      var10.H((double)(var1 + 0.0F), (double)(var2 + var6), (double)zLevel)
         .s((double)((float)var3 * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + (float)var5), (double)(var2 + var6), (double)zLevel)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + (float)var5), (double)var2, (double)zLevel)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)var4 * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + 0.0F), (double)var2, (double)zLevel).s((double)((float)var3 * 0.00390625F), (double)((float)var4 * 0.00390625F)).Mj();
      var9.qu();
   }

   public void drawTexturedModalRect(float var1, float var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.00390625F;
      Tessellator var9 = Tessellator.LU();
      WorldRenderer var10 = var9.LV();
      var10.a(7, DefaultVertexFormats.cfe);
      var10.H((double)(var1 + 0.0F), (double)(var2 + (float)var6), (double)zLevel)
         .s((double)((float)var3 * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + (float)var5), (double)(var2 + (float)var6), (double)zLevel)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)(var4 + var6) * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + (float)var5), (double)(var2 + 0.0F), (double)zLevel)
         .s((double)((float)(var3 + var5) * 0.00390625F), (double)((float)var4 * 0.00390625F))
         .Mj();
      var10.H((double)(var1 + 0.0F), (double)(var2 + 0.0F), (double)zLevel).s((double)((float)var3 * 0.00390625F), (double)((float)var4 * 0.00390625F)).Mj();
      var9.qu();
   }

   public void drawTexturedModalRect(int var1, int var2, TextureAtlasSprite var3, int var4, int var5) {
      Tessellator var6 = Tessellator.LU();
      WorldRenderer var7 = var6.LV();
      var7.a(7, DefaultVertexFormats.cfe);
      var7.H((double)var1, (double)(var2 + var5), (double)zLevel).s((double)var3.OK(), (double)var3.ON()).Mj();
      var7.H((double)(var1 + var4), (double)(var2 + var5), (double)zLevel).s((double)var3.OL(), (double)var3.ON()).Mj();
      var7.H((double)(var1 + var4), (double)var2, (double)zLevel).s((double)var3.OL(), (double)var3.OM()).Mj();
      var7.H((double)var1, (double)var2, (double)zLevel).s((double)var3.OK(), (double)var3.OM()).Mj();
      var6.qu();
   }

   public static void drawModalRectWithCustomSizedTexture(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 1.0F / var6;
      float var9 = 1.0F / var7;
      Tessellator var10 = Tessellator.LU();
      WorldRenderer var11 = var10.LV();
      var11.a(7, DefaultVertexFormats.cfe);
      var11.H((double)var0, (double)(var1 + var5), 0.0).s((double)(var2 * var8), (double)((var3 + var5) * var9)).Mj();
      var11.H((double)(var0 + var4), (double)(var1 + var5), 0.0).s((double)((var2 + var4) * var8), (double)((var3 + var5) * var9)).Mj();
      var11.H((double)(var0 + var4), (double)var1, 0.0).s((double)((var2 + var4) * var8), (double)(var3 * var9)).Mj();
      var11.H((double)var0, (double)var1, 0.0).s((double)(var2 * var8), (double)(var3 * var9)).Mj();
      var10.qu();
   }

   public static void drawScaledCustomSizeModalRect(
      double var0, double var2, float var4, float var5, float var6, float var7, double var8, double var10, float var12, float var13
   ) {
      float var14 = 1.0F / var12;
      float var15 = 1.0F / var13;
      Tessellator var16 = Tessellator.LU();
      WorldRenderer var17 = var16.LV();
      var17.a(7, DefaultVertexFormats.cfe);
      var17.H(var0, var2 + var10, 0.0).s((double)(var4 * var14), (double)((var5 + var7) * var15)).Mj();
      var17.H(var0 + var8, var2 + var10, 0.0).s((double)((var4 + var6) * var14), (double)((var5 + var7) * var15)).Mj();
      var17.H(var0 + var8, var2, 0.0).s((double)((var4 + var6) * var14), (double)(var5 * var15)).Mj();
      var17.H(var0, var2, 0.0).s((double)(var4 * var14), (double)(var5 * var15)).Mj();
      var16.qu();
   }
}
