package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.entity.passive.i;
import net.minecraft.util.ResourceLocation;

public class RenderMooshroom extends RenderLiving<i> {
   private static final ResourceLocation bZn = new ResourceLocation("textures/entity/cow/mooshroom.png");

   public RenderMooshroom(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
      this.a(new LayerMooshroomMushroom(this));
   }

   protected ResourceLocation a(i var1) {
      return bZn;
   }
}
