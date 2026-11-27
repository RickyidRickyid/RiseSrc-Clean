package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.b;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;

class ArmorStandRenderer$1 extends LayerBipedArmor {
   ArmorStandRenderer$1(ArmorStandRenderer var1, RendererLivingEntity var2) {
      super(var2);
   }

   @Override
   protected void NX() {
      this.caD = new b(0.5F);
      this.caE = new b(1.0F);
   }
}
