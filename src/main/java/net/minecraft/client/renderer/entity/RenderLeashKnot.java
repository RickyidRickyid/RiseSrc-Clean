package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.y;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.m;
import net.minecraft.util.ResourceLocation;

public class RenderLeashKnot extends Render<m> {
   private static final ResourceLocation bYR = new ResourceLocation("textures/entity/lead_knot.png");
   private final y bYS = new y();

   public RenderLeashKnot(RenderManager var1) {
      super(var1);
   }

   public void a(m var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.Ku();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      float var10 = 0.0625F;
      GlStateManager.KE();
      GlStateManager.i(-1.0F, -1.0F, 1.0F);
      GlStateManager.uf();
      this.O(var1);
      this.bYS.a(var1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(m var1) {
      return bYR;
   }
}
