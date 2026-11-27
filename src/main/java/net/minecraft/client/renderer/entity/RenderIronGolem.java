package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerIronGolemFlower;
import net.minecraft.entity.monster.w;
import net.minecraft.util.ResourceLocation;

public class RenderIronGolem extends RenderLiving<w> {
   private static final ResourceLocation bYE = new ResourceLocation("textures/entity/iron_golem.png");

   public RenderIronGolem(RenderManager var1) {
      super(var1, new net.minecraft.client.model.w(), 0.5F);
      this.a(new LayerIronGolemFlower(this));
   }

   protected ResourceLocation a(w var1) {
      return bYE;
   }

   protected void a(w var1, float var2, float var3, float var4) {
      super.b(var1, var2, var3, var4);
      if ((double)var1.cxT >= 0.01) {
         float var5 = 13.0F;
         float var6 = var1.cxU - var1.cxT * (1.0F - var4) + 6.0F;
         float var7 = (Math.abs(var6 % 13.0F - 6.5F) - 3.25F) / 3.25F;
         GlStateManager.d(6.5F * var7, 0.0F, 0.0F, 1.0F);
      }
   }
}
