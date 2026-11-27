package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.al;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.ah;
import net.minecraft.util.ResourceLocation;

public class RenderSkeleton extends RenderBiped<ah> {
   private static final ResourceLocation bZG = new ResourceLocation("textures/entity/skeleton/skeleton.png");
   private static final ResourceLocation bZH = new ResourceLocation("textures/entity/skeleton/wither_skeleton.png");

   public RenderSkeleton(RenderManager var1) {
      super(var1, new al(), 0.5F);
      this.a(new LayerHeldItem(this));
      this.a(new RenderSkeleton$1(this, this));
   }

   protected void a(ah var1, float var2) {
      if (var1.aau() == 1) {
         GlStateManager.i(1.2F, 1.2F, 1.2F);
      }
   }

   @Override
   public void Od() {
      GlStateManager.j(0.09375F, 0.1875F, 0.0F);
   }

   protected ResourceLocation a(ah var1) {
      return var1.aau() == 1 ? bZH : bZG;
   }

   public static ResourceLocation Om() {
      return bZG;
   }
}
