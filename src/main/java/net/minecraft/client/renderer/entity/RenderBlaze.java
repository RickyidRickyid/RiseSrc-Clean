package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.g;
import net.minecraft.entity.monster.a;
import net.minecraft.util.ResourceLocation;

public class RenderBlaze extends RenderLiving<a> {
   private static final ResourceLocation bXT = new ResourceLocation("textures/entity/blaze.png");

   public RenderBlaze(RenderManager var1) {
      super(var1, new g(), 0.5F);
   }

   protected ResourceLocation a(a var1) {
      return bXT;
   }
}
