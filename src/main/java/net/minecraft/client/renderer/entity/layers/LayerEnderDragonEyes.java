package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.entity.boss.b;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.ah;

public class LayerEnderDragonEyes implements LayerRenderer<b> {
   private static final ResourceLocation caZ = new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png");
   private final RenderDragon cba;

   public LayerEnderDragonEyes(RenderDragon var1) {
      this.cba = var1;
   }

   public void a(b var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.cba.a(caZ);
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.R(1, 1);
      GlStateManager.Km();
      GlStateManager.cJ(514);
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
      this.cba.NW().a(var1, var2, var3, var5, var6, var7, var8);
      a.aoD().bSC = false;
      if (a.aps()) {
         ah.aGN();
      }

      this.cba.a(var1, var4);
      GlStateManager.ul();
      GlStateManager.uf();
      GlStateManager.cJ(515);
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
