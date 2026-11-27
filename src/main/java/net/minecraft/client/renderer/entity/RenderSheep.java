package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.entity.layers.LayerSheepWool;
import net.minecraft.entity.passive.u;
import net.minecraft.util.ResourceLocation;

public class RenderSheep extends RenderLiving<u> {
   private static final ResourceLocation bZE = new ResourceLocation("textures/entity/sheep/sheep.png");

   public RenderSheep(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
      this.a(new LayerSheepWool(this));
   }

   protected ResourceLocation a(u var1) {
      return bZE;
   }
}
