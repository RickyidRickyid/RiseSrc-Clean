package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.entity.monster.ap;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.ah;

public class LayerSpiderEyes implements LayerRenderer<ap> {
   private static final ResourceLocation cbu = new ResourceLocation("textures/entity/spider_eyes.png");
   private final RenderSpider cbv;

   public LayerSpiderEyes(RenderSpider var1) {
      this.cbv = var1;
   }

   public void a(ap var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.cbv.a(cbu);
      GlStateManager.uk();
      GlStateManager.Kk();
      GlStateManager.R(1, 1);
      GlStateManager.ao(!var1.isInvisible());
      int var9 = 61680;
      int var10 = var9 % 65536;
      int var11 = var9 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var10 / 1.0F, (float)var11 / 1.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      if (a.aps()) {
         ah.aGM();
      }

      a.aoD().bSC = true;
      this.cbv.NW().a(var1, var2, var3, var5, var6, var7, var8);
      a.aoD().bSC = false;
      if (a.aps()) {
         ah.aGN();
      }

      var9 = var1.af(var4);
      var10 = var9 % 65536;
      var11 = var9 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var10 / 1.0F, (float)var11 / 1.0F);
      this.cbv.a(var1, var4);
      GlStateManager.ul();
      GlStateManager.uf();
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
