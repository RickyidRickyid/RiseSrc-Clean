package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderEntity extends Render<Entity> {
   public RenderEntity(RenderManager var1) {
      super(var1);
   }

   @Override
   public void a(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      b(var1.Ve(), var2 - var1.cvC, var4 - var1.cvD, var6 - var1.cvE);
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   @Override
   protected ResourceLocation M(Entity var1) {
      return null;
   }
}
