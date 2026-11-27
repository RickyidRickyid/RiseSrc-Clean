package net.minecraft.client.renderer.entity;

import net.minecraft.client.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.c;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;

public class RenderFireball extends Render<c> {
   private final float bYo;

   public RenderFireball(RenderManager var1, float var2) {
      super(var1);
      this.bYo = var2;
   }

   public void a(c var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      this.O(var1);
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      GlStateManager.KE();
      GlStateManager.i(this.bYo, this.bYo, this.bYo);
      TextureAtlasSprite var10 = d.BL().Cs().Oe().g(Items.cVf);
      Tessellator var11 = Tessellator.LU();
      WorldRenderer var12 = var11.LV();
      float var13 = var10.OK();
      float var14 = var10.OL();
      float var15 = var10.OM();
      float var16 = var10.ON();
      float var17 = 1.0F;
      float var18 = 0.5F;
      float var19 = 0.25F;
      GlStateManager.d(180.0F - this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
      var12.a(7, DefaultVertexFormats.cfh);
      var12.H(-0.5, -0.25, 0.0).s((double)var13, (double)var16).n(0.0F, 1.0F, 0.0F).Mj();
      var12.H(0.5, -0.25, 0.0).s((double)var14, (double)var16).n(0.0F, 1.0F, 0.0F).Mj();
      var12.H(0.5, 0.75, 0.0).s((double)var14, (double)var15).n(0.0F, 1.0F, 0.0F).Mj();
      var12.H(-0.5, 0.75, 0.0).s((double)var13, (double)var15).n(0.0F, 1.0F, 0.0F).Mj();
      var11.qu();
      GlStateManager.KF();
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(c var1) {
      return TextureMap.cdc;
   }
}
