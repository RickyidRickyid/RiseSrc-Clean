package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.z;
import net.minecraft.util.ResourceLocation;

public class RenderMagmaCube extends RenderLiving<z> {
   private static final ResourceLocation bYT = new ResourceLocation("textures/entity/slime/magmacube.png");

   public RenderMagmaCube(RenderManager var1) {
      super(var1, new net.minecraft.client.model.z(), 0.25F);
   }

   protected ResourceLocation a(z var1) {
      return bYT;
   }

   protected void a(z var1, float var2) {
      int var3 = var1.aav();
      float var4 = (var1.cIp + (var1.cIo - var1.cIp) * var2) / ((float)var3 * 0.5F + 1.0F);
      float var5 = 1.0F / (var4 + 1.0F);
      float var6 = (float)var3;
      GlStateManager.i(var5 * var6, 1.0F / var5 * var6, var5 * var6);
   }
}
