package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.s;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.k;
import net.minecraft.util.ResourceLocation;

public class RenderGhast extends RenderLiving<k> {
   private static final ResourceLocation bYq = new ResourceLocation("textures/entity/ghast/ghast.png");
   private static final ResourceLocation bYr = new ResourceLocation("textures/entity/ghast/ghast_shooting.png");

   public RenderGhast(RenderManager var1) {
      super(var1, new s(), 0.5F);
   }

   protected ResourceLocation a(k var1) {
      return var1.ZW() ? bYr : bYq;
   }

   protected void a(k var1, float var2) {
      float var3 = 1.0F;
      float var4 = 4.5F;
      float var5 = 4.5F;
      GlStateManager.i(4.5F, 4.5F, 4.5F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
