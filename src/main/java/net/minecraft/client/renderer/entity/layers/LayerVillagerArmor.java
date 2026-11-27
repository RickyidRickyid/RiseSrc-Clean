package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.aw;
import net.minecraft.client.renderer.entity.RendererLivingEntity;

public class LayerVillagerArmor extends LayerBipedArmor {
   public LayerVillagerArmor(RendererLivingEntity<?> var1) {
      super(var1);
   }

   @Override
   protected void NX() {
      this.caD = new aw(0.5F, 0.0F, true);
      this.caE = new aw(1.0F, 0.0F, true);
   }
}
