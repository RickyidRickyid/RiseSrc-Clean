package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.o;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonDeath;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonEyes;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.boss.a;
import net.minecraft.entity.boss.b;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderDragon extends RenderLiving<b> {
   private static final ResourceLocation bYa = new ResourceLocation("textures/entity/endercrystal/endercrystal_beam.png");
   private static final ResourceLocation bYb = new ResourceLocation("textures/entity/enderdragon/dragon_exploding.png");
   private static final ResourceLocation bYc = new ResourceLocation("textures/entity/enderdragon/dragon.png");
   protected o bYd = (o)this.caj;

   public RenderDragon(RenderManager var1) {
      super(var1, new o(0.0F), 0.5F);
      this.a(new LayerEnderDragonEyes(this));
      this.a(new LayerEnderDragonDeath());
   }

   protected void a(b var1, float var2, float var3, float var4) {
      float var5 = (float)var1.g(7, var4)[0];
      float var6 = (float)(var1.g(5, var4)[1] - var1.g(10, var4)[1]);
      GlStateManager.d(-var5, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(var6 * 10.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.j(0.0F, 0.0F, 1.0F);
      if (var1.cxQ > 0) {
         float var7 = ((float)var1.cxQ + var4 - 1.0F) / 20.0F * 1.6F;
         var7 = bt.bK(var7);
         if (var7 > 1.0F) {
            var7 = 1.0F;
         }

         GlStateManager.d(var7 * this.G(var1), 0.0F, 0.0F, 1.0F);
      }
   }

   protected void a(b var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (var1.cEG > 0) {
         float var8 = (float)var1.cEG / 200.0F;
         GlStateManager.cJ(515);
         GlStateManager.uf();
         GlStateManager.e(516, var8);
         this.a(bYb);
         this.caj.a(var1, var2, var3, var4, var5, var6, var7);
         GlStateManager.e(516, 0.1F);
         GlStateManager.cJ(514);
      }

      this.O(var1);
      this.caj.a(var1, var2, var3, var4, var5, var6, var7);
      if (var1.cxN > 0) {
         GlStateManager.cJ(514);
         GlStateManager.KA();
         GlStateManager.uk();
         GlStateManager.R(770, 771);
         GlStateManager.e(1.0F, 0.0F, 0.0F, 0.5F);
         this.caj.a(var1, var2, var3, var4, var5, var6, var7);
         GlStateManager.Kz();
         GlStateManager.ul();
         GlStateManager.cJ(515);
      }
   }

   public void a(b var1, double var2, double var4, double var6, float var8, float var9) {
      a.a(var1, false);
      super.a(var1, var2, var4, var6, var8, var9);
      if (var1.cEH != null) {
         this.a(var1, var2, var4, var6, var9);
      }
   }

   protected void a(b var1, double var2, double var4, double var6, float var8) {
      float var9 = (float)var1.cEH.cFw + var8;
      float var10 = bt.bx(var9 * 0.2F) / 2.0F + 0.5F;
      var10 = (var10 * var10 + var10) * 0.2F;
      float var11 = (float)(var1.cEH.gW - var1.gW - (var1.aTq - var1.gW) * (double)(1.0F - var8));
      float var12 = (float)((double)var10 + var1.cEH.gX - 1.0 - var1.gX - (var1.aTr - var1.gX) * (double)(1.0F - var8));
      float var13 = (float)(var1.cEH.gY - var1.gY - (var1.aTs - var1.gY) * (double)(1.0F - var8));
      float var14 = bt.bK(var11 * var11 + var13 * var13);
      float var15 = bt.bK(var11 * var11 + var12 * var12 + var13 * var13);
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4 + 2.0F, (float)var6);
      GlStateManager.d((float)(-Math.atan2((double)var13, (double)var11)) * 180.0F / (float) Math.PI - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d((float)(-Math.atan2((double)var14, (double)var12)) * 180.0F / (float) Math.PI - 90.0F, 1.0F, 0.0F, 0.0F);
      Tessellator var16 = Tessellator.LU();
      WorldRenderer var17 = var16.LV();
      RenderHelper.LR();
      GlStateManager.Ku();
      this.a(bYa);
      GlStateManager.cP(7425);
      float var18 = 0.0F - ((float)var1.aUE + var8) * 0.01F;
      float var19 = bt.bK(var11 * var11 + var12 * var12 + var13 * var13) / 32.0F - ((float)var1.aUE + var8) * 0.01F;
      var17.a(5, DefaultVertexFormats.cfg);
      byte var20 = 8;

      for (int var21 = 0; var21 <= 8; var21++) {
         float var22 = bt.bx((float)(var21 % 8) * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float var23 = bt.bB((float)(var21 % 8) * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float var24 = (float)(var21 % 8) * 1.0F / 8.0F;
         var17.H((double)(var22 * 0.2F), (double)(var23 * 0.2F), 0.0).s((double)var24, (double)var19).s(0, 0, 0, 255).Mj();
         var17.H((double)var22, (double)var23, (double)var15).s((double)var24, (double)var18).s(255, 255, 255, 255).Mj();
      }

      var16.qu();
      GlStateManager.Kt();
      GlStateManager.cP(7424);
      RenderHelper.LS();
      GlStateManager.KI();
   }

   protected ResourceLocation a(b var1) {
      return bYc;
   }
}
