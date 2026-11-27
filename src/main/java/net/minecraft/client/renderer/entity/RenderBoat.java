package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.model.h;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.b;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderBoat extends Render<b> {
   private static final ResourceLocation bXU = new ResourceLocation("textures/entity/boat.png");
   protected d bXV = new h();

   public RenderBoat(RenderManager var1) {
      super(var1);
      this.bXK = 0.5F;
   }

   public void a(b var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4 + 0.25F, (float)var6);
      GlStateManager.d(180.0F - var8, 0.0F, 1.0F, 0.0F);
      float var10 = (float)var1.YN() - var9;
      float var11 = var1.YM() - var9;
      if (var11 < 0.0F) {
         var11 = 0.0F;
      }

      if (var10 > 0.0F) {
         GlStateManager.d(bt.bx(var10) * var10 * var11 / 10.0F * (float)var1.YO(), 1.0F, 0.0F, 0.0F);
      }

      float var12 = 0.75F;
      GlStateManager.i(0.75F, 0.75F, 0.75F);
      GlStateManager.i(1.3333334F, 1.3333334F, 1.3333334F);
      this.O(var1);
      GlStateManager.i(-1.0F, -1.0F, 1.0F);
      this.bXV.a(var1, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(b var1) {
      return bXU;
   }
}
