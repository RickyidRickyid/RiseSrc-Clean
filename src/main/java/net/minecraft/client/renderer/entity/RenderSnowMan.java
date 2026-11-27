package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.entity.layers.LayerSnowmanHead;
import net.minecraft.entity.monster.ao;
import net.minecraft.util.ResourceLocation;

public class RenderSnowMan extends RenderLiving<ao> {
   private static final ResourceLocation bZJ = new ResourceLocation("textures/entity/snowman.png");

   public RenderSnowMan(RenderManager var1) {
      super(var1, new net.minecraft.client.model.ao(), 0.5F);
      this.a(new LayerSnowmanHead(this));
   }

   protected ResourceLocation a(ao var1) {
      return bZJ;
   }

   public net.minecraft.client.model.ao On() {
      return (net.minecraft.client.model.ao)super.NW();
   }
}
