package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.player.EntityPlayer;

public class cq extends cm implements aeh {
   public cq(cn var1) {
      super(var1);
   }

   @Override
   public void cp() {
      boolean var1 = a.a.g().c(ESPModule.class).aqw.xq();
      float var2 = aHu.bka.caw;

      for (EntityPlayer var4 : aHu.bkd.dGo) {
         Render var5 = aHu.Cr().P(var4);
         if (aHu.Cr() != null && var5 != null && (var4 != aHu.bki || aHu.aLB.cln != 0) && RenderUtil.y(var4) && !var4.cvw) {
            Color var6 = var4.cxN > 0 ? Color.RED : ajd.a(this.a(var4), Color.WHITE, 0.4);
            if (var6.getAlpha() > 0) {
               double var7 = var4.aTq + (var4.gW - var4.aTq) * (double)var2;
               double var9 = var4.aTr + (var4.gX - var4.aTr) * (double)var2;
               double var11 = var4.aTs + (var4.gY - var4.aTs) * (double)var2;
               float var13 = var4.cvh + (var4.pn - var4.cvh) * var2;
               if (var1) {
                  RendererLivingEntity.f(var6);
               }

               aHu.Cr();
               double var10002 = var7 - RenderManager.bYY;
               aHu.Cr();
               double var10003 = var9 - RenderManager.bYZ;
               aHu.Cr();
               var5.a(var4, var10002, var10003, var11 - RenderManager.bZa, var13, var2);
               if (var1) {
                  RendererLivingEntity.Op();
               }

               var4.Uc();
            }
         }
      }

      RenderHelper.LR();
      aHu.bkr.JV();
   }
}
