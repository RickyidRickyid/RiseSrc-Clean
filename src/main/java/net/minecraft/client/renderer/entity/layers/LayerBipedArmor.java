package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.f;
import net.minecraft.client.renderer.entity.RendererLivingEntity;

public class LayerBipedArmor extends LayerArmorBase<f> {
   public LayerBipedArmor(RendererLivingEntity<?> var1) {
      super(var1);
   }

   @Override
   protected void NX() {
      this.caD = new f(0.5F);
      this.caE = new f(1.0F);
   }

   protected void a(f var1, int var2) {
      this.a(var1);
      switch (var2) {
         case 1:
            var1.bCd.bFj = true;
            var1.bCe.bFj = true;
            break;
         case 2:
            var1.bCa.bFj = true;
            var1.bCd.bFj = true;
            var1.bCe.bFj = true;
            break;
         case 3:
            var1.bCa.bFj = true;
            var1.bCb.bFj = true;
            var1.bCc.bFj = true;
            break;
         case 4:
            var1.bBY.bFj = true;
            var1.bBZ.bFj = true;
      }
   }

   protected void a(f var1) {
      var1.al(false);
   }
}
