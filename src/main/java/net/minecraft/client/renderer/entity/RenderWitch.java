package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.as;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItemWitch;
import net.minecraft.entity.monster.at;
import net.minecraft.util.ResourceLocation;

public class RenderWitch extends RenderLiving<at> {
   private static final ResourceLocation bZU = new ResourceLocation("textures/entity/witch.png");

   public RenderWitch(RenderManager var1) {
      super(var1, new as(0.0F), 0.5F);
      this.a(new LayerHeldItemWitch(this));
   }

   public void a(at var1, double var2, double var4, double var6, float var8, float var9) {
      ((as)this.caj).bGk = var1.VW() != null;
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(at var1) {
      return bZU;
   }

   @Override
   public void Od() {
      GlStateManager.j(0.0F, 0.1875F, 0.0F);
   }

   protected void a(at var1, float var2) {
      float var3 = 0.9375F;
      GlStateManager.i(0.9375F, 0.9375F, 0.9375F);
   }
}
