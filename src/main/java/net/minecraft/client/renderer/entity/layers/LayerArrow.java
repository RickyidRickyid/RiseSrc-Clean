package net.minecraft.client.renderer.entity.layers;

import java.util.Random;
import net.minecraft.client.model.ag;
import net.minecraft.client.model.j;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.a;
import net.minecraft.util.bt;

public class LayerArrow implements LayerRenderer<EntityLivingBase> {
   private final RendererLivingEntity caN;

   public LayerArrow(RendererLivingEntity var1) {
      this.caN = var1;
   }

   @Override
   public void d(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int var9 = var1.WF();
      if (var9 > 0) {
         a var10 = new a(var1.bes, var1.gW, var1.gX, var1.gY);
         Random var11 = new Random((long)var1.getEntityId());
         RenderHelper.LR();

         for (int var12 = 0; var12 < var9; var12++) {
            GlStateManager.KH();
            ag var13 = this.caN.NW().b(var11);
            j var14 = var13.bFl.get(var11.nextInt(var13.bFl.size()));
            var13.ac(0.0625F);
            float var15 = var11.nextFloat();
            float var16 = var11.nextFloat();
            float var17 = var11.nextFloat();
            float var18 = (var14.bCu + (var14.bCx - var14.bCu) * var15) / 16.0F;
            float var19 = (var14.bCv + (var14.bCy - var14.bCv) * var16) / 16.0F;
            float var20 = (var14.bCw + (var14.bCz - var14.bCw) * var17) / 16.0F;
            GlStateManager.j(var18, var19, var20);
            var15 = var15 * 2.0F - 1.0F;
            var16 = var16 * 2.0F - 1.0F;
            var17 = var17 * 2.0F - 1.0F;
            var15 *= -1.0F;
            var16 *= -1.0F;
            var17 *= -1.0F;
            float var21 = bt.bK(var15 * var15 + var17 * var17);
            var10.cvh = var10.pn = (float)(Math.atan2((double)var15, (double)var17) * 180.0 / Math.PI);
            var10.cvj = var10.po = (float)(Math.atan2((double)var16, (double)var21) * 180.0 / Math.PI);
            double var22 = 0.0;
            double var24 = 0.0;
            double var26 = 0.0;
            this.caN.Cr().e(var10, 0.0, 0.0, 0.0, 0.0F, var4);
            GlStateManager.KI();
         }

         RenderHelper.LS();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
