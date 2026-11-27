package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.p;
import net.minecraft.util.ResourceLocation;

public class RenderGiantZombie extends RenderLiving<p> {
   private static final ResourceLocation bYs = new ResourceLocation("textures/entity/zombie/zombie.png");
   private final float bYt;

   public RenderGiantZombie(RenderManager var1, d var2, float var3, float var4) {
      super(var1, var2, var3 * var4);
      this.bYt = var4;
      this.a(new LayerHeldItem(this));
      this.a(new RenderGiantZombie$1(this, this));
   }

   @Override
   public void Od() {
      GlStateManager.j(0.0F, 0.1875F, 0.0F);
   }

   protected void a(p var1, float var2) {
      GlStateManager.i(this.bYt, this.bYt, this.bYt);
   }

   protected ResourceLocation a(p var1) {
      return bYs;
   }
}
