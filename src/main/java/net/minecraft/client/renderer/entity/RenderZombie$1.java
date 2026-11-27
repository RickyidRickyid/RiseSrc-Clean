package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.av;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

class RenderZombie$1 extends LayerBipedArmor {
   RenderZombie$1(RenderZombie var1, RendererLivingEntity var2) {
      super(var2);
   }

   @Override
   protected void NX() {
      this.caD = new av(0.5F, true);
      this.caE = new av(1.0F, true);
   }
}
