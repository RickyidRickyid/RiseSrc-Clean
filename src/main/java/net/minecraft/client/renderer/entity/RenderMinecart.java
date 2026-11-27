package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.model.aa;
import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.k;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class RenderMinecart<T extends k> extends Render<T> {
   private static final ResourceLocation bZl = new ResourceLocation("textures/entity/minecart.png");
   protected d bZm = new aa();

   public RenderMinecart(RenderManager var1) {
      super(var1);
      this.bXK = 0.5F;
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      this.O((T)var1);
      long var10 = (long)var1.getEntityId() * 493286711L;
      var10 = var10 * var10 * 4392167121L + var10 * 98761L;
      float var12 = (((float)(var10 >> 16 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float var13 = (((float)(var10 >> 20 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float var14 = (((float)(var10 >> 24 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      GlStateManager.j(var12, var13, var14);
      double var15 = var1.cvC + (var1.gW - var1.cvC) * (double)var9;
      double var17 = var1.cvD + (var1.gX - var1.cvD) * (double)var9;
      double var19 = var1.cvE + (var1.gY - var1.cvE) * (double)var9;
      double var21 = 0.3F;
      Vec3 var23 = var1.T(var15, var17, var19);
      float var24 = var1.cvj + (var1.po - var1.cvj) * var9;
      if (var23 != null) {
         Vec3 var25 = var1.l(var15, var17, var19, 0.3F);
         Vec3 var26 = var1.l(var15, var17, var19, -0.3F);
         if (var25 == null) {
            var25 = var23;
         }

         if (var26 == null) {
            var26 = var23;
         }

         var2 += var23.dDW - var15;
         var4 += (var25.dDX + var26.dDX) / 2.0 - var17;
         var6 += var23.dDY - var19;
         Vec3 var27 = var26.an(-var25.dDW, -var25.dDX, -var25.dDY);
         if (var27.auE() != 0.0) {
            var27 = var27.auD();
            var8 = (float)(Math.atan2(var27.dDY, var27.dDW) * 180.0 / Math.PI);
            var24 = (float)(Math.atan(var27.dDX) * 73.0);
         }
      }

      GlStateManager.j((float)var2, (float)var4 + 0.375F, (float)var6);
      GlStateManager.d(180.0F - var8, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(-var24, 0.0F, 0.0F, 1.0F);
      float var31 = (float)var1.Zm() - var9;
      float var32 = var1.Zl() - var9;
      if (var32 < 0.0F) {
         var32 = 0.0F;
      }

      if (var31 > 0.0F) {
         GlStateManager.d(bt.bx(var31) * var31 * var32 / 10.0F * (float)var1.Zn(), 1.0F, 0.0F, 0.0F);
      }

      int var34 = var1.Zp();
      IBlockState var28 = var1.Zo();
      if (var28.dg().xT() != -1) {
         GlStateManager.KH();
         this.a(TextureMap.cdc);
         float var29 = 0.75F;
         GlStateManager.i(0.75F, 0.75F, 0.75F);
         GlStateManager.j(-0.5F, (float)(var34 - 8) / 16.0F, 0.5F);
         this.a((T)var1, var9, var28);
         GlStateManager.KI();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.O((T)var1);
      }

      GlStateManager.i(-1.0F, -1.0F, 1.0F);
      this.bZm.a(var1, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      GlStateManager.KI();
      super.a((T)var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(T var1) {
      return bZl;
   }

   protected void a(T var1, float var2, IBlockState var3) {
      GlStateManager.KH();
      net.minecraft.client.d.BL().Cq().a(var3, var1.ag(var2));
      GlStateManager.KI();
   }
}
