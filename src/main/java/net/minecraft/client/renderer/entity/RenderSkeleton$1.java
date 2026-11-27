package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.al;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

class RenderSkeleton$1 extends LayerBipedArmor {
   RenderSkeleton$1(RenderSkeleton var1, RendererLivingEntity var2) {
      super(var2);
   }

   @Override
   protected void NX() {
      this.caD = new al(0.5F, true);
      this.caE = new al(1.0F, true);
   }
}
