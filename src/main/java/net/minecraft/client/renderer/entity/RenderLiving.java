package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.l;
import net.minecraft.entity.p;
import net.minecraft.src.a;
import net.optifine.shaders.ah;

public abstract class RenderLiving<T extends p> extends RendererLivingEntity<T> {
   public RenderLiving(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
   }

   protected boolean b(T var1) {
      return super.F((T)var1) && (var1.Vb() || var1.yI() && var1 == this.bXJ.bkk);
   }

   public boolean a(T var1, ICamera var2, double var3, double var5, double var7) {
      if (super.a((T)var1, var2, var3, var5, var7)) {
         return true;
      } else if (var1.Wc() && var1.Wd() != null) {
         Entity var9 = var1.Wd();
         return var2.k(var9.Ve());
      } else {
         return false;
      }
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      super.a((T)var1, var2, var4, var6, var8, var9);
      this.b((T)var1, var2, var4, var6, var8, var9);
   }

   public void a(T var1, float var2) {
      int var3 = var1.af(var2);
      int var4 = var3 % 65536;
      int var5 = var3 / 65536;
      OpenGlHelper.a(OpenGlHelper.bQh, (float)var4 / 1.0F, (float)var5 / 1.0F);
   }

   private double J(double var1, double var3, double var5) {
      return var1 + (var3 - var1) * var5;
   }

   protected void b(T var1, double var2, double var4, double var6, float var8, float var9) {
      if (!a.aps() || !ah.eBu) {
         Entity var10 = var1.Wd();
         if (var10 != null) {
            var4 -= (1.6 - (double)var1.height) * 0.5;
            Tessellator var11 = Tessellator.LU();
            WorldRenderer var12 = var11.LV();
            double var13 = this.J((double)var10.cvh, (double)var10.pn, (double)(var9 * 0.5F)) * (float) (Math.PI / 180.0);
            double var15 = this.J((double)var10.cvj, (double)var10.po, (double)(var9 * 0.5F)) * (float) (Math.PI / 180.0);
            double var17 = Math.cos(var13);
            double var19 = Math.sin(var13);
            double var21 = Math.sin(var15);
            if (var10 instanceof l) {
               var17 = 0.0;
               var19 = 0.0;
               var21 = -1.0;
            }

            double var23 = Math.cos(var15);
            double var25 = this.J(var10.aTq, var10.gW, (double)var9) - var17 * 0.7 - var19 * 0.5 * var23;
            double var27 = this.J(var10.aTr + (double)var10.getEyeHeight() * 0.7, var10.gX + (double)var10.getEyeHeight() * 0.7, (double)var9)
               - var21 * 0.5
               - 0.25;
            double var29 = this.J(var10.aTs, var10.gY, (double)var9) - var19 * 0.7 + var17 * 0.5 * var23;
            double var31 = this.J((double)var1.cxZ, (double)var1.cxY, (double)var9) * (float) (Math.PI / 180.0) + (Math.PI / 2);
            var17 = Math.cos(var31) * (double)var1.width * 0.4;
            var19 = Math.sin(var31) * (double)var1.width * 0.4;
            double var33 = this.J(var1.aTq, var1.gW, (double)var9) + var17;
            double var35 = this.J(var1.aTr, var1.gX, (double)var9);
            double var37 = this.J(var1.aTs, var1.gY, (double)var9) + var19;
            var2 += var17;
            var6 += var19;
            double var39 = (double)((float)(var25 - var33));
            double var41 = (double)((float)(var27 - var35));
            double var43 = (double)((float)(var29 - var37));
            GlStateManager.KA();
            GlStateManager.Km();
            GlStateManager.Ku();
            if (a.aps()) {
               ah.aHi();
            }

            byte var45 = 24;
            double var46 = 0.025;
            var12.a(5, DefaultVertexFormats.cfd);

            for (int var48 = 0; var48 <= 24; var48++) {
               float var49 = 0.5F;
               float var50 = 0.4F;
               float var51 = 0.3F;
               if (var48 % 2 == 0) {
                  var49 *= 0.7F;
                  var50 *= 0.7F;
                  var51 *= 0.7F;
               }

               float var52 = (float)var48 / 24.0F;
               var12.H(
                     var2 + var39 * (double)var52 + 0.0,
                     var4 + var41 * (double)(var52 * var52 + var52) * 0.5 + (double)((24.0F - (float)var48) / 18.0F + 0.125F),
                     var6 + var43 * (double)var52
                  )
                  .g(var49, var50, var51, 1.0F)
                  .Mj();
               var12.H(
                     var2 + var39 * (double)var52 + 0.025,
                     var4 + var41 * (double)(var52 * var52 + var52) * 0.5 + (double)((24.0F - (float)var48) / 18.0F + 0.125F) + 0.025,
                     var6 + var43 * (double)var52
                  )
                  .g(var49, var50, var51, 1.0F)
                  .Mj();
            }

            var11.qu();
            var12.a(5, DefaultVertexFormats.cfd);

            for (int var58 = 0; var58 <= 24; var58++) {
               float var59 = 0.5F;
               float var60 = 0.4F;
               float var61 = 0.3F;
               if (var58 % 2 == 0) {
                  var59 *= 0.7F;
                  var60 *= 0.7F;
                  var61 *= 0.7F;
               }

               float var62 = (float)var58 / 24.0F;
               var12.H(
                     var2 + var39 * (double)var62 + 0.0,
                     var4 + var41 * (double)(var62 * var62 + var62) * 0.5 + (double)((24.0F - (float)var58) / 18.0F + 0.125F) + 0.025,
                     var6 + var43 * (double)var62
                  )
                  .g(var59, var60, var61, 1.0F)
                  .Mj();
               var12.H(
                     var2 + var39 * (double)var62 + 0.025,
                     var4 + var41 * (double)(var62 * var62 + var62) * 0.5 + (double)((24.0F - (float)var58) / 18.0F + 0.125F),
                     var6 + var43 * (double)var62 + 0.025
                  )
                  .g(var59, var60, var61, 1.0F)
                  .Mj();
            }

            var11.qu();
            if (a.aps()) {
               ah.aHj();
            }

            GlStateManager.Kl();
            GlStateManager.Kz();
            GlStateManager.Kt();
         }
      }
   }
}
