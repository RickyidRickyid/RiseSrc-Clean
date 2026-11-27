package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.d;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class RenderFish extends Render<d> {
   private static final ResourceLocation bYp = new ResourceLocation("textures/particle/particles.png");

   public RenderFish(RenderManager var1) {
      super(var1);
   }

   public void a(d var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      GlStateManager.KE();
      GlStateManager.i(0.5F, 0.5F, 0.5F);
      this.O(var1);
      Tessellator var10 = Tessellator.LU();
      WorldRenderer var11 = var10.LV();
      boolean var12 = true;
      byte var13 = 2;
      float var14 = 0.0625F;
      float var15 = 0.125F;
      float var16 = 0.125F;
      float var17 = 0.1875F;
      float var18 = 1.0F;
      float var19 = 0.5F;
      float var20 = 0.5F;
      GlStateManager.d(180.0F - this.bXJ.bZc, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-this.bXJ.bZd, 1.0F, 0.0F, 0.0F);
      var11.a(7, DefaultVertexFormats.cfh);
      var11.H(-0.5, -0.5, 0.0).s(0.0625, 0.1875).n(0.0F, 1.0F, 0.0F).Mj();
      var11.H(0.5, -0.5, 0.0).s(0.125, 0.1875).n(0.0F, 1.0F, 0.0F).Mj();
      var11.H(0.5, 0.5, 0.0).s(0.125, 0.125).n(0.0F, 1.0F, 0.0F).Mj();
      var11.H(-0.5, 0.5, 0.0).s(0.0625, 0.125).n(0.0F, 1.0F, 0.0F).Mj();
      var10.qu();
      GlStateManager.KF();
      GlStateManager.KI();
      if (var1.cNC != null) {
         float var21 = var1.cNC.ba(var9);
         float var22 = bt.bx(bt.bK(var21) * (float) Math.PI);
         Vec3 var23 = new Vec3(-0.36, 0.03, 0.35);
         var23 = var23.bO(-(var1.cNC.cvj + (var1.cNC.po - var1.cNC.cvj) * var9) * (float) Math.PI / 180.0F);
         var23 = var23.bP(-(var1.cNC.cvh + (var1.cNC.pn - var1.cNC.cvh) * var9) * (float) Math.PI / 180.0F);
         var23 = var23.bP(var22 * 0.5F);
         var23 = var23.bO(-var22 * 0.7F);
         double var24 = var1.cNC.aTq + (var1.cNC.gW - var1.cNC.aTq) * (double)var9 + var23.dDW;
         double var26 = var1.cNC.aTr + (var1.cNC.gX - var1.cNC.aTr) * (double)var9 + var23.dDX;
         double var28 = var1.cNC.aTs + (var1.cNC.gY - var1.cNC.aTs) * (double)var9 + var23.dDY;
         double var30 = (double)var1.cNC.getEyeHeight();
         if (this.bXJ.bmY != null && this.bXJ.bmY.cln > 0 || var1.cNC != net.minecraft.client.d.BL().bki) {
            float var32 = (var1.cNC.cxZ + (var1.cNC.cxY - var1.cNC.cxZ) * var9) * (float) Math.PI / 180.0F;
            double var33 = (double)bt.bx(var32);
            double var35 = (double)bt.bB(var32);
            double var37 = 0.35;
            double var39 = 0.8;
            var24 = var1.cNC.aTq + (var1.cNC.gW - var1.cNC.aTq) * (double)var9 - var35 * 0.35 - var33 * 0.8;
            var26 = var1.cNC.aTr + var30 + (var1.cNC.gX - var1.cNC.aTr) * (double)var9 - 0.45;
            var28 = var1.cNC.aTs + (var1.cNC.gY - var1.cNC.aTs) * (double)var9 - var33 * 0.35 + var35 * 0.8;
            var30 = var1.cNC.isSneaking() ? -0.1875 : 0.0;
         }

         double var51 = var1.aTq + (var1.gW - var1.aTq) * (double)var9;
         double var34 = var1.aTr + (var1.gX - var1.aTr) * (double)var9 + 0.25;
         double var36 = var1.aTs + (var1.gY - var1.aTs) * (double)var9;
         double var38 = (double)((float)(var24 - var51));
         double var40 = (double)((float)(var26 - var34)) + var30;
         double var42 = (double)((float)(var28 - var36));
         GlStateManager.KA();
         GlStateManager.Km();
         var11.a(3, DefaultVertexFormats.cfd);
         byte var44 = 16;

         for (int var45 = 0; var45 <= 16; var45++) {
            float var46 = (float)var45 / 16.0F;
            var11.H(var2 + var38 * (double)var46, var4 + var40 * (double)(var46 * var46 + var46) * 0.5 + 0.25, var6 + var42 * (double)var46)
               .s(0, 0, 0, 255)
               .Mj();
         }

         var10.qu();
         GlStateManager.Kl();
         GlStateManager.Kz();
         super.a(var1, var2, var4, var6, var8, var9);
      }
   }

   protected ResourceLocation a(d var1) {
      return bYp;
   }
}
