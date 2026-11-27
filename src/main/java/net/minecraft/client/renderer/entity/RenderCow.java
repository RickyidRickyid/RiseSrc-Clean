package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.entity.passive.e;
import net.minecraft.util.ResourceLocation;

public class RenderCow extends RenderLiving<e> {
   private static final ResourceLocation bXY = new ResourceLocation("textures/entity/cow/cow.png");

   public RenderCow(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
   }

   protected ResourceLocation a(e var1) {
      return bXY;
   }
}
