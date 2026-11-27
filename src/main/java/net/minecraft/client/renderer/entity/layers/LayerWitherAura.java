package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.at;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderWither;
import net.minecraft.entity.boss.d;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class LayerWitherAura implements LayerRenderer<d> {
   private static final ResourceLocation cbw = new ResourceLocation("textures/entity/wither/wither_armor.png");
   private final RenderWither cbx;
   private final at cby = new at(0.5F);

   public LayerWitherAura(RenderWither var1) {
      this.cbx = var1;
   }

   public void a(d var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.Yw()) {
         GlStateManager.ao(!var1.isInvisible());
         this.cbx.a(cbw);
         GlStateManager.cR(5890);
         GlStateManager.KG();
         float var9 = (float)var1.aUE + var4;
         float var10 = bt.bB(var9 * 0.02F) * 3.0F;
         float var11 = var9 * 0.01F;
         GlStateManager.j(var10, var11, 0.0F);
         GlStateManager.cR(5888);
         GlStateManager.uk();
         float var12 = 0.5F;
         GlStateManager.e(0.5F, 0.5F, 0.5F, 1.0F);
         GlStateManager.Km();
         GlStateManager.R(1, 1);
         this.cby.a(var1, var2, var3, var4);
         this.cby.a(this.cbx.NW());
         this.cby.a(var1, var2, var3, var5, var6, var7, var8);
         GlStateManager.cR(5890);
         GlStateManager.KG();
         GlStateManager.cR(5888);
         GlStateManager.Kl();
         GlStateManager.ul();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
