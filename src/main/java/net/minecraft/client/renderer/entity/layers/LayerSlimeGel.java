package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.an;
import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.entity.monster.ai;

public class LayerSlimeGel implements LayerRenderer<ai> {
   private final RenderSlime cbr;
   private final d cbs = new an(0);

   public LayerSlimeGel(RenderSlime var1) {
      this.cbr = var1;
   }

   public void a(ai var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!var1.isInvisible()) {
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.KC();
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         this.cbs.a(this.cbr.NW());
         this.cbs.a(var1, var2, var3, var5, var6, var7, var8);
         GlStateManager.ul();
         GlStateManager.KD();
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
