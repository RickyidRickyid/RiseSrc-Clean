package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.entity.a;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;

public class LayerDeadmau5Head implements LayerRenderer<a> {
   private final RenderPlayer caY;

   public LayerDeadmau5Head(RenderPlayer var1) {
      this.caY = var1;
   }

   public void a(a var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.yH().equals("deadmau5") && var1.DO() && !var1.isInvisible()) {
         this.caY.a(var1.DP());

         for (int var9 = 0; var9 < 2; var9++) {
            float var10 = var1.cvh + (var1.pn - var1.cvh) * var4 - (var1.cxZ + (var1.cxY - var1.cxZ) * var4);
            float var11 = var1.cvj + (var1.po - var1.cvj) * var4;
            GlStateManager.KH();
            GlStateManager.d(var10, 0.0F, 1.0F, 0.0F);
            GlStateManager.d(var11, 1.0F, 0.0F, 0.0F);
            GlStateManager.j(0.375F * (float)(var9 * 2 - 1), 0.0F, 0.0F);
            GlStateManager.j(0.0F, -0.375F, 0.0F);
            GlStateManager.d(-var11, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(-var10, 0.0F, 1.0F, 0.0F);
            float var12 = 1.3333334F;
            GlStateManager.i(1.3333334F, 1.3333334F, 1.3333334F);
            this.caY.Ol().Y(0.0625F);
            GlStateManager.KI();
         }
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
