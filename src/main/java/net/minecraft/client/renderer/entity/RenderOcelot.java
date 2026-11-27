package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.j;
import net.minecraft.util.ResourceLocation;

public class RenderOcelot extends RenderLiving<j> {
   private static final ResourceLocation bZo = new ResourceLocation("textures/entity/cat/black.png");
   private static final ResourceLocation bZp = new ResourceLocation("textures/entity/cat/ocelot.png");
   private static final ResourceLocation bZq = new ResourceLocation("textures/entity/cat/red.png");
   private static final ResourceLocation bZr = new ResourceLocation("textures/entity/cat/siamese.png");

   public RenderOcelot(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
   }

   protected ResourceLocation a(j var1) {
      switch (var1.abA()) {
         case 0:
         default:
            return bZp;
         case 1:
            return bZo;
         case 2:
            return bZq;
         case 3:
            return bZr;
      }
   }

   protected void a(j var1, float var2) {
      super.c(var1, var2);
      if (var1.abX()) {
         GlStateManager.i(0.8F, 0.8F, 0.8F);
      }
   }
}
