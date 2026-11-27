package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.p;
import net.minecraft.util.ResourceLocation;

public class RenderBiped<T extends p> extends RenderLiving<T> {
   private static final ResourceLocation bXQ = new ResourceLocation("textures/entity/steve.png");
   protected f bXR;
   protected float bXS;

   public RenderBiped(RenderManager var1, f var2, float var3) {
      this(var1, var2, var3, 1.0F);
      this.a(new LayerHeldItem(this));
   }

   public RenderBiped(RenderManager var1, f var2, float var3, float var4) {
      super(var1, var2, var3);
      this.bXR = var2;
      this.bXS = var4;
      this.a(new LayerCustomHead(var2.bBY));
   }

   protected ResourceLocation a(T var1) {
      return bXQ;
   }

   @Override
   public void Od() {
      GlStateManager.j(0.0F, 0.1875F, 0.0F);
   }
}
