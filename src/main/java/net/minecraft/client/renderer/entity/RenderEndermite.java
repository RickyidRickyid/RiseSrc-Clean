package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.q;
import net.minecraft.entity.monster.j;
import net.minecraft.util.ResourceLocation;

public class RenderEndermite extends RenderLiving<j> {
   private static final ResourceLocation bYh = new ResourceLocation("textures/entity/endermite.png");

   public RenderEndermite(RenderManager var1) {
      super(var1, new q(), 0.3F);
   }

   protected float a(j var1) {
      return 180.0F;
   }

   protected ResourceLocation b(j var1) {
      return bYh;
   }
}
