package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.entity.monster.e;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.ah;

public class LayerEndermanEyes implements LayerRenderer<e> {
   private static final ResourceLocation cbb = new ResourceLocation("textures/entity/enderman/enderman_eyes.png");
   private final RenderEnderman cbc;

   public LayerEndermanEyes(RenderEnderman var1) {
      this.cbc = var1;
   }

   public void a(e var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.cbc.a(cbb);
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.R(1, 1);
      GlStateManager.Km();
      GlStateManager.ao(!var1.isInvisible());
      char var9 = '\uf0f0';
      char var10 = '\uf0f0';
      boolean var11 = false;
      OpenGlHelper.a(OpenGlHelper.bQh, 61680.0F, 0.0F);
      GlStateManager.Kl();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      if (a.aps()) {
         ah.aGM();
      }

      a.aoD().bSC = true;
      this.cbc.NW().a(var1, var2, var3, var5, var6, var7, var8);
      a.aoD().bSC = false;
      if (a.aps()) {
         ah.aGN();
      }

      this.cbc.a(var1, var4);
      GlStateManager.ao(true);
      GlStateManager.ul();
      GlStateManager.uf();
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
