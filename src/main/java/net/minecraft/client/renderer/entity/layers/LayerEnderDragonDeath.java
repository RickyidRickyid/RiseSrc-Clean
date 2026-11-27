package net.minecraft.client.renderer.entity.layers;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.boss.b;

public class LayerEnderDragonDeath implements LayerRenderer<b> {
   public void a(b var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.cEG > 0) {
         Tessellator var9 = Tessellator.LU();
         WorldRenderer var10 = var9.LV();
         RenderHelper.LR();
         float var11 = ((float)var1.cEG + var4) / 200.0F;
         float var12 = 0.0F;
         if (var11 > 0.8F) {
            var12 = (var11 - 0.8F) / 0.2F;
         }

         Random var13 = new Random(432L);
         GlStateManager.KA();
         GlStateManager.cP(7425);
         GlStateManager.uk();
         GlStateManager.R(770, 1);
         GlStateManager.Kk();
         GlStateManager.Kt();
         GlStateManager.ao(false);
         GlStateManager.KH();
         GlStateManager.j(0.0F, -1.0F, -2.0F);

         for (int var14 = 0; (float)var14 < (var11 + var11 * var11) / 2.0F * 60.0F; var14++) {
            GlStateManager.d(var13.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(var13.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.d(var13.nextFloat() * 360.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.d(var13.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(var13.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.d(var13.nextFloat() * 360.0F + var11 * 90.0F, 0.0F, 0.0F, 1.0F);
            float var15 = var13.nextFloat() * 20.0F + 5.0F + var12 * 10.0F;
            float var16 = var13.nextFloat() * 2.0F + 1.0F + var12 * 2.0F;
            var10.a(6, DefaultVertexFormats.cfd);
            var10.H(0.0, 0.0, 0.0).s(255, 255, 255, (int)(255.0F * (1.0F - var12))).Mj();
            var10.H(-0.866 * (double)var16, (double)var15, (double)(-0.5F * var16)).s(255, 0, 255, 0).Mj();
            var10.H(0.866 * (double)var16, (double)var15, (double)(-0.5F * var16)).s(255, 0, 255, 0).Mj();
            var10.H(0.0, (double)var15, (double)(1.0F * var16)).s(255, 0, 255, 0).Mj();
            var10.H(-0.866 * (double)var16, (double)var15, (double)(-0.5F * var16)).s(255, 0, 255, 0).Mj();
            var9.qu();
         }

         GlStateManager.KI();
         GlStateManager.ao(true);
         GlStateManager.Ku();
         GlStateManager.ul();
         GlStateManager.cP(7424);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.Kz();
         GlStateManager.uf();
         RenderHelper.LS();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
