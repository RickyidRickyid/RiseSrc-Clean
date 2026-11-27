package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RenderSnowball<T extends Entity> extends Render<T> {
   protected final Item bZK;
   private final RenderItem bZL;

   public RenderSnowball(RenderManager var1, Item var2, RenderItem var3) {
      super(var1);
      this.bZK = var2;
      this.bZL = var3;
   }

   @Override
   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      GlStateManager.KE();
      GlStateManager.i(0.5F, 0.5F, 0.5F);
      GlStateManager.d(-this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
      this.a(TextureMap.cdc);
      this.bZL.a(this.Q((T)var1), ItemCameraTransforms$TransformType.bUO);
      GlStateManager.KF();
      GlStateManager.KI();
      super.a((T)var1, var2, var4, var6, var8, var9);
   }

   public ItemStack Q(T var1) {
      return new ItemStack(this.bZK, 1, 0);
   }

   @Override
   protected ResourceLocation M(Entity var1) {
      return TextureMap.cdc;
   }
}
