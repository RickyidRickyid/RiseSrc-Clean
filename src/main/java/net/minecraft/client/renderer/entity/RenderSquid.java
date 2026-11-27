package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.w;
import net.minecraft.util.ResourceLocation;

public class RenderSquid extends RenderLiving<w> {
   private static final ResourceLocation bZN = new ResourceLocation("textures/entity/squid.png");

   public RenderSquid(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
   }

   protected ResourceLocation a(w var1) {
      return bZN;
   }

   protected void a(w var1, float var2, float var3, float var4) {
      float var5 = var1.cKs + (var1.cKr - var1.cKs) * var4;
      float var6 = var1.cKu + (var1.cKt - var1.cKu) * var4;
      GlStateManager.j(0.0F, 0.5F, 0.0F);
      GlStateManager.d(180.0F - var3, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var5, 1.0F, 0.0F, 0.0F);
      GlStateManager.d(var6, 0.0F, 1.0F, 0.0F);
      GlStateManager.j(0.0F, -1.2F, 0.0F);
   }

   protected float a(w var1, float var2) {
      return var1.cKy + (var1.cKx - var1.cKy) * var2;
   }
}
