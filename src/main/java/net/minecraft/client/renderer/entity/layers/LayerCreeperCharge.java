package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.entity.monster.d;
import net.minecraft.util.ResourceLocation;

public class LayerCreeperCharge implements LayerRenderer<d> {
   private static final ResourceLocation caU = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
   private final RenderCreeper caV;
   private final n caW = new n(2.0F);

   public LayerCreeperCharge(RenderCreeper var1) {
      this.caV = var1;
   }

   public void a(d var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.ZN()) {
         boolean var9 = var1.isInvisible();
         GlStateManager.ao(!var9);
         this.caV.a(caU);
         GlStateManager.cR(5890);
         GlStateManager.KG();
         float var10 = (float)var1.aUE + var4;
         GlStateManager.j(var10 * 0.01F, var10 * 0.01F, 0.0F);
         GlStateManager.cR(5888);
         GlStateManager.uk();
         float var11 = 0.5F;
         GlStateManager.e(0.5F, 0.5F, 0.5F, 1.0F);
         GlStateManager.Km();
         GlStateManager.R(1, 1);
         this.caW.a(this.caV.NW());
         this.caW.a(var1, var2, var3, var5, var6, var7, var8);
         GlStateManager.cR(5890);
         GlStateManager.KG();
         GlStateManager.cR(5888);
         GlStateManager.Kl();
         GlStateManager.ul();
         GlStateManager.ao(var9);
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
