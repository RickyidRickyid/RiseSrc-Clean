package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.entity.layers.LayerSaddle;
import net.minecraft.entity.passive.k;
import net.minecraft.util.ResourceLocation;

public class RenderPig extends RenderLiving<k> {
   private static final ResourceLocation bZt = new ResourceLocation("textures/entity/pig/pig.png");

   public RenderPig(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
      this.a(new LayerSaddle(this));
   }

   protected ResourceLocation a(k var1) {
      return bZt;
   }
}
