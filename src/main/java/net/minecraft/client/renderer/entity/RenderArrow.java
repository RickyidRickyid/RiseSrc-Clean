package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import org.lwjgl.opengl.GL11;

public class RenderArrow extends Render<a> {
   private static final ResourceLocation bXO = new ResourceLocation("textures/entity/arrow.png");

   public RenderArrow(RenderManager var1) {
      super(var1);
   }

   public void a(a var1, double var2, double var4, double var6, float var8, float var9) {
      this.O(var1);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      GlStateManager.d(var1.cvh + (var1.pn - var1.cvh) * var9 - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var1.cvj + (var1.po - var1.cvj) * var9, 0.0F, 0.0F, 1.0F);
      Tessellator var10 = Tessellator.LU();
      WorldRenderer var11 = var10.LV();
      boolean var12 = false;
      float var13 = 0.0F;
      float var14 = 0.5F;
      float var15 = 0.0F;
      float var16 = 0.15625F;
      float var17 = 0.0F;
      float var18 = 0.15625F;
      float var19 = 0.15625F;
      float var20 = 0.3125F;
      float var21 = 0.05625F;
      GlStateManager.KE();
      float var22 = (float)var1.cNn - var9;
      if (var22 > 0.0F) {
         float var23 = -bt.bx(var22 * 3.0F) * var22;
         GlStateManager.d(var23, 0.0F, 0.0F, 1.0F);
      }

      GlStateManager.d(45.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.i(0.05625F, 0.05625F, 0.05625F);
      GlStateManager.j(-4.0F, 0.0F, 0.0F);
      GL11.glNormal3f(0.05625F, 0.0F, 0.0F);
      var11.a(7, DefaultVertexFormats.cfe);
      var11.H(-7.0, -2.0, -2.0).s(0.0, 0.15625).Mj();
      var11.H(-7.0, -2.0, 2.0).s(0.15625, 0.15625).Mj();
      var11.H(-7.0, 2.0, 2.0).s(0.15625, 0.3125).Mj();
      var11.H(-7.0, 2.0, -2.0).s(0.0, 0.3125).Mj();
      var10.qu();
      GL11.glNormal3f(-0.05625F, 0.0F, 0.0F);
      var11.a(7, DefaultVertexFormats.cfe);
      var11.H(-7.0, 2.0, -2.0).s(0.0, 0.15625).Mj();
      var11.H(-7.0, 2.0, 2.0).s(0.15625, 0.15625).Mj();
      var11.H(-7.0, -2.0, 2.0).s(0.15625, 0.3125).Mj();
      var11.H(-7.0, -2.0, -2.0).s(0.0, 0.3125).Mj();
      var10.qu();

      for (int var24 = 0; var24 < 4; var24++) {
         GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glNormal3f(0.0F, 0.0F, 0.05625F);
         var11.a(7, DefaultVertexFormats.cfe);
         var11.H(-8.0, -2.0, 0.0).s(0.0, 0.0).Mj();
         var11.H(8.0, -2.0, 0.0).s(0.5, 0.0).Mj();
         var11.H(8.0, 2.0, 0.0).s(0.5, 0.15625).Mj();
         var11.H(-8.0, 2.0, 0.0).s(0.0, 0.15625).Mj();
         var10.qu();
      }

      GlStateManager.KF();
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(a var1) {
      return bXO;
   }
}
