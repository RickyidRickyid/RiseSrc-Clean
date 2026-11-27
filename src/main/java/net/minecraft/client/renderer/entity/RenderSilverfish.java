package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ak;
import net.minecraft.entity.monster.ae;
import net.minecraft.util.ResourceLocation;

public class RenderSilverfish extends RenderLiving<ae> {
   private static final ResourceLocation bZF = new ResourceLocation("textures/entity/silverfish.png");

   public RenderSilverfish(RenderManager var1) {
      super(var1, new ak(), 0.3F);
   }

   protected float a(ae var1) {
      return 180.0F;
   }

   protected ResourceLocation b(ae var1) {
      return bZF;
   }
}
