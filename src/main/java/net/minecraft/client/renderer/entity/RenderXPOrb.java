package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.w;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.optifine.s;

public class RenderXPOrb extends Render<w> {
   private static final ResourceLocation caa = new ResourceLocation("textures/entity/experience_orb.png");

   public RenderXPOrb(RenderManager var1) {
      super(var1);
      this.bXK = 0.15F;
      this.bXL = 0.75F;
   }

   public void a(w var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      this.O(var1);
      int var10 = var1.ZK();
      float var11 = (float)(var10 % 4 * 16 + 0) / 64.0F;
      float var12 = (float)(var10 % 4 * 16 + 16) / 64.0F;
      float var13 = (float)(var10 / 4 * 16 + 0) / 64.0F;
      float var14 = (float)(var10 / 4 * 16 + 16) / 64.0F;
      float var15 = 1.0F;
      float var16 = 0.5F;
      float var17 = 0.25F;
      int var18 = var1.af(var9);
      int var19 = var18 % 65536;
      int var20 = var18 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var19 / 1.0F, (float)var20 / 1.0F);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      float var21 = 255.0F;
      float var22 = ((float)var1.cHc + var9) / 2.0F;
      if (a.api()) {
         var22 = s.cd(var22);
      }

      var20 = (int)((bt.bx(var22 + 0.0F) + 1.0F) * 0.5F * 255.0F);
      short var23 = 255;
      int var24 = (int)((bt.bx(var22 + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
      GlStateManager.d(180.0F - this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
      float var25 = 0.3F;
      GlStateManager.i(0.3F, 0.3F, 0.3F);
      Tessellator var26 = Tessellator.LU();
      WorldRenderer var27 = var26.LV();
      var27.a(7, DefaultVertexFormats.cfj);
      int var28 = var20;
      int var29 = 255;
      int var30 = var24;
      if (a.api()) {
         int var31 = s.ce(var22);
         if (var31 >= 0) {
            var28 = var31 >> 16 & 0xFF;
            var29 = var31 >> 8 & 0xFF;
            var30 = var31 >> 0 & 0xFF;
         }
      }

      var27.H(-0.5, -0.25, 0.0).s((double)var11, (double)var14).s(var28, var29, var30, 128).n(0.0F, 1.0F, 0.0F).Mj();
      var27.H(0.5, -0.25, 0.0).s((double)var12, (double)var14).s(var28, var29, var30, 128).n(0.0F, 1.0F, 0.0F).Mj();
      var27.H(0.5, 0.75, 0.0).s((double)var12, (double)var13).s(var28, var29, var30, 128).n(0.0F, 1.0F, 0.0F).Mj();
      var27.H(-0.5, 0.75, 0.0).s((double)var11, (double)var13).s(var28, var29, var30, 128).n(0.0F, 1.0F, 0.0F).Mj();
      var26.qu();
      GlStateManager.ul();
      GlStateManager.KF();
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(w var1) {
      return caa;
   }
}
