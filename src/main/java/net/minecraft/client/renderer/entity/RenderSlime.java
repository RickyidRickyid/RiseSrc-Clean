package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerSlimeGel;
import net.minecraft.entity.monster.ai;
import net.minecraft.util.ResourceLocation;

public class RenderSlime extends RenderLiving<ai> {
   private static final ResourceLocation bZI = new ResourceLocation("textures/entity/slime/slime.png");

   public RenderSlime(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
      this.a(new LayerSlimeGel(this));
   }

   public void a(ai var1, double var2, double var4, double var6, float var8, float var9) {
      this.bXK = 0.25F * (float)var1.aav();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected void a(ai var1, float var2) {
      float var3 = (float)var1.aav();
      float var4 = (var1.cIp + (var1.cIo - var1.cIp) * var2) / (var3 * 0.5F + 1.0F);
      float var5 = 1.0F / (var4 + 1.0F);
      GlStateManager.i(var5 * var3, 1.0F / var5 * var3, var5 * var3);
   }

   protected ResourceLocation a(ai var1) {
      return bZI;
   }
}
