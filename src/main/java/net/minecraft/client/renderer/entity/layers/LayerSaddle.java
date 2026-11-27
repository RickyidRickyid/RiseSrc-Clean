package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ac;
import net.minecraft.client.renderer.entity.RenderPig;
import net.minecraft.entity.passive.k;
import net.minecraft.util.ResourceLocation;

public class LayerSaddle implements LayerRenderer<k> {
   private static final ResourceLocation cbl = new ResourceLocation("textures/entity/pig/pig_saddle.png");
   private final RenderPig cbm;
   private final ac cbn = new ac(0.5F);

   public LayerSaddle(RenderPig var1) {
      this.cbm = var1;
   }

   public void a(k var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.abC()) {
         this.cbm.a(cbl);
         this.cbn.a(this.cbm.NW());
         this.cbn.a(var1, var2, var3, var5, var6, var7, var8);
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
