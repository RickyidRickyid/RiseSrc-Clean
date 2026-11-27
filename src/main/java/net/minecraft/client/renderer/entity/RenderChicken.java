package net.minecraft.client.renderer.entity;

import net.minecraft.entity.passive.d;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderChicken extends RenderLiving<d> {
   private static final ResourceLocation bXX = new ResourceLocation("textures/entity/chicken.png");

   public RenderChicken(RenderManager var1, net.minecraft.client.model.d var2, float var3) {
      super(var1, var2, var3);
   }

   protected ResourceLocation a(d var1) {
      return bXX;
   }

   protected float a(d var1, float var2) {
      float var3 = var1.cIY + (var1.cIV - var1.cIY) * var2;
      float var4 = var1.cIX + (var1.cIW - var1.cIX) * var2;
      return (bt.bx(var3) + 1.0F) * var4;
   }
}
