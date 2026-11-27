package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.c;
import net.minecraft.util.ResourceLocation;

public class RenderCaveSpider extends RenderSpider<c> {
   private static final ResourceLocation bXW = new ResourceLocation("textures/entity/spider/cave_spider.png");

   public RenderCaveSpider(RenderManager var1) {
      super(var1);
      this.bXK *= 0.7F;
   }

   protected void a(c var1, float var2) {
      GlStateManager.i(0.7F, 0.7F, 0.7F);
   }

   protected ResourceLocation a(c var1) {
      return bXW;
   }
}
