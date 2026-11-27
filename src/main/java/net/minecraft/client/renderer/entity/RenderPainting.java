package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.t;
import net.minecraft.entity.item.u;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bt;

public class RenderPainting extends Render<t> {
   private static final ResourceLocation bZs = new ResourceLocation("textures/painting/paintings_kristoffer_zetterstrand.png");

   public RenderPainting(RenderManager var1) {
      super(var1);
   }

   public void a(t var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.E(var2, var4, var6);
      GlStateManager.d(180.0F - var8, 0.0F, 1.0F, 0.0F);
      GlStateManager.KE();
      this.O(var1);
      u var10 = var1.cGs;
      float var11 = 0.0625F;
      GlStateManager.i(0.0625F, 0.0625F, 0.0625F);
      this.a(var1, var10.cGV, var10.cGW, var10.cGX, var10.cGY);
      GlStateManager.KF();
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(t var1) {
      return bZs;
   }

   private void a(t var1, int var2, int var3, int var4, int var5) {
      float var6 = (float)(-var2) / 2.0F;
      float var7 = (float)(-var3) / 2.0F;
      float var8 = 0.5F;
      float var9 = 0.75F;
      float var10 = 0.8125F;
      float var11 = 0.0F;
      float var12 = 0.0625F;
      float var13 = 0.75F;
      float var14 = 0.8125F;
      float var15 = 0.001953125F;
      float var16 = 0.001953125F;
      float var17 = 0.7519531F;
      float var18 = 0.7519531F;
      float var19 = 0.0F;
      float var20 = 0.0625F;

      for (int var21 = 0; var21 < var2 / 16; var21++) {
         for (int var22 = 0; var22 < var3 / 16; var22++) {
            float var23 = var6 + (float)((var21 + 1) * 16);
            float var24 = var6 + (float)(var21 * 16);
            float var25 = var7 + (float)((var22 + 1) * 16);
            float var26 = var7 + (float)(var22 * 16);
            this.a(var1, (var23 + var24) / 2.0F, (var25 + var26) / 2.0F);
            float var27 = (float)(var4 + var2 - var21 * 16) / 256.0F;
            float var28 = (float)(var4 + var2 - (var21 + 1) * 16) / 256.0F;
            float var29 = (float)(var5 + var3 - var22 * 16) / 256.0F;
            float var30 = (float)(var5 + var3 - (var22 + 1) * 16) / 256.0F;
            Tessellator var31 = Tessellator.LU();
            WorldRenderer var32 = var31.LV();
            var32.a(7, DefaultVertexFormats.cfh);
            var32.H((double)var23, (double)var26, -0.5).s((double)var28, (double)var29).n(0.0F, 0.0F, -1.0F).Mj();
            var32.H((double)var24, (double)var26, -0.5).s((double)var27, (double)var29).n(0.0F, 0.0F, -1.0F).Mj();
            var32.H((double)var24, (double)var25, -0.5).s((double)var27, (double)var30).n(0.0F, 0.0F, -1.0F).Mj();
            var32.H((double)var23, (double)var25, -0.5).s((double)var28, (double)var30).n(0.0F, 0.0F, -1.0F).Mj();
            var32.H((double)var23, (double)var25, 0.5).s(0.75, 0.0).n(0.0F, 0.0F, 1.0F).Mj();
            var32.H((double)var24, (double)var25, 0.5).s(0.8125, 0.0).n(0.0F, 0.0F, 1.0F).Mj();
            var32.H((double)var24, (double)var26, 0.5).s(0.8125, 0.0625).n(0.0F, 0.0F, 1.0F).Mj();
            var32.H((double)var23, (double)var26, 0.5).s(0.75, 0.0625).n(0.0F, 0.0F, 1.0F).Mj();
            var32.H((double)var23, (double)var25, -0.5).s(0.75, 0.001953125).n(0.0F, 1.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var25, -0.5).s(0.8125, 0.001953125).n(0.0F, 1.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var25, 0.5).s(0.8125, 0.001953125).n(0.0F, 1.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var25, 0.5).s(0.75, 0.001953125).n(0.0F, 1.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var26, 0.5).s(0.75, 0.001953125).n(0.0F, -1.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var26, 0.5).s(0.8125, 0.001953125).n(0.0F, -1.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var26, -0.5).s(0.8125, 0.001953125).n(0.0F, -1.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var26, -0.5).s(0.75, 0.001953125).n(0.0F, -1.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var25, 0.5).s(0.7519531F, 0.0).n(-1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var26, 0.5).s(0.7519531F, 0.0625).n(-1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var26, -0.5).s(0.7519531F, 0.0625).n(-1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var23, (double)var25, -0.5).s(0.7519531F, 0.0).n(-1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var25, -0.5).s(0.7519531F, 0.0).n(1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var26, -0.5).s(0.7519531F, 0.0625).n(1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var26, 0.5).s(0.7519531F, 0.0625).n(1.0F, 0.0F, 0.0F).Mj();
            var32.H((double)var24, (double)var25, 0.5).s(0.7519531F, 0.0).n(1.0F, 0.0F, 0.0F).Mj();
            var31.qu();
         }
      }
   }

   private void a(t var1, float var2, float var3) {
      int var4 = bt.aI(var1.gW);
      int var5 = bt.aI(var1.gX + (double)(var3 / 16.0F));
      int var6 = bt.aI(var1.gY);
      ao var7 = var1.cwT;
      if (var7 == ao.dzI) {
         var4 = bt.aI(var1.gW + (double)(var2 / 16.0F));
      }

      if (var7 == ao.dzK) {
         var6 = bt.aI(var1.gY - (double)(var2 / 16.0F));
      }

      if (var7 == ao.dzJ) {
         var4 = bt.aI(var1.gW - (double)(var2 / 16.0F));
      }

      if (var7 == ao.dzL) {
         var6 = bt.aI(var1.gY + (double)(var2 / 16.0F));
      }

      int var8 = this.bXJ.bes.b(new b(var4, var5, var6), 0);
      int var9 = var8 % 65536;
      int var10 = var8 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var9, (float)var10);
      GlStateManager.k(1.0F, 1.0F, 1.0F);
   }
}
