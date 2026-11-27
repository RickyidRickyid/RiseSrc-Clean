package net.minecraft.client.gui;

import net.minecraft.block.material.MapColor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

class cy {
   private final net.minecraft.world.storage.f bxx;
   private final DynamicTexture bxy;
   final ResourceLocation bxz;
   private final int[] bxA;

   cy(cx var1, net.minecraft.world.storage.f var2) {
      this.bxB = var1;
      this.bxx = var2;
      this.bxy = new DynamicTexture(128, 128);
      this.bxA = this.bxy.Oy();
      this.bxz = var1.bxv.a("map/" + var2.dHj, this.bxy);

      for (int var3 = 0; var3 < this.bxA.length; var3++) {
         this.bxA[var3] = 0;
      }
   }

   void Hb() {
      for (int var1 = 0; var1 < 16384; var1++) {
         int var2 = this.bxx.dWB[var1] & 255;
         if (var2 / 4 == 0) {
            this.bxA[var1] = (var1 + var1 / 128 & 1) * 8 + 16 << 24;
         } else {
            this.bxA[var1] = MapColor.bgZ[var2 / 4].bu(var2 & 3);
         }
      }

      this.bxy.Ox();
   }

   void aj(boolean var1) {
      boolean var2 = false;
      boolean var3 = false;
      Tessellator var4 = Tessellator.LU();
      WorldRenderer var5 = var4.LV();
      float var6 = 0.0F;
      this.bxB.bxv.a(this.bxz);
      GlStateManager.uk();
      GlStateManager.h(1, 771, 0, 1);
      GlStateManager.Kk();
      var5.a(7, DefaultVertexFormats.cfe);
      var5.H(0.0, 128.0, -0.01F).s(0.0, 1.0).Mj();
      var5.H(128.0, 128.0, -0.01F).s(1.0, 1.0).Mj();
      var5.H(128.0, 0.0, -0.01F).s(1.0, 0.0).Mj();
      var5.H(0.0, 0.0, -0.01F).s(0.0, 0.0).Mj();
      var4.qu();
      GlStateManager.uf();
      GlStateManager.ul();
      this.bxB.bxv.a(cx.bxu);
      int var7 = 0;

      for (net.minecraft.util.dc var9 : this.bxx.dWE.values()) {
         if (!var1 || var9.auF() == 1) {
            GlStateManager.KH();
            GlStateManager.j(0.0F + (float)var9.auG() / 2.0F + 64.0F, 0.0F + (float)var9.auH() / 2.0F + 64.0F, -0.02F);
            GlStateManager.d((float)(var9.auI() * 360) / 16.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.i(4.0F, 4.0F, 3.0F);
            GlStateManager.j(-0.125F, 0.125F, 0.0F);
            byte var10 = var9.auF();
            float var11 = (float)(var10 % 4 + 0) / 4.0F;
            float var12 = (float)(var10 / 4 + 0) / 4.0F;
            float var13 = (float)(var10 % 4 + 1) / 4.0F;
            float var14 = (float)(var10 / 4 + 1) / 4.0F;
            var5.a(7, DefaultVertexFormats.cfe);
            float var15 = -0.001F;
            var5.H(-1.0, 1.0, (double)((float)var7 * -0.001F)).s((double)var11, (double)var12).Mj();
            var5.H(1.0, 1.0, (double)((float)var7 * -0.001F)).s((double)var13, (double)var12).Mj();
            var5.H(1.0, -1.0, (double)((float)var7 * -0.001F)).s((double)var13, (double)var14).Mj();
            var5.H(-1.0, -1.0, (double)((float)var7 * -0.001F)).s((double)var11, (double)var14).Mj();
            var4.qu();
            GlStateManager.KI();
            var7++;
         }
      }

      GlStateManager.KH();
      GlStateManager.j(0.0F, 0.0F, -0.04F);
      GlStateManager.i(1.0F, 1.0F, 1.0F);
      GlStateManager.KI();
   }
}
