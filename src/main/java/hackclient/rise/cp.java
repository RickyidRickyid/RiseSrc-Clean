package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public class cp extends cm implements aeh {
   int hV = 255;

   public cp(cn var1) {
      super(var1);
   }

   public cp(EntityLivingBase var1, cn var2) {
      super(var2);
      this.by = var1;
   }

   @Override
   public void cp() {
      EntityLivingBase var1 = (EntityLivingBase)this.by;
      if (aHu.Cr() != null && var1 != null) {
         GL11.glPushMatrix();
         GL11.glEnable(3042);
         GL11.glLineWidth(1.8F);
         GL11.glBlendFunc(770, 771);
         GL11.glEnable(2848);
         GlStateManager.ao(true);
         GL11.glEnable(3042);
         GL11.glBlendFunc(770, 771);
         GL11.glDisable(3553);
         GL11.glEnable(2848);
         GL11.glDisable(2929);
         GL11.glDepthMask(false);
         float var2 = aHu.bka.caw;
         double var3 = this.by.cvC + (this.by.gW - this.by.cvC) * (double)var2;
         double var5 = this.by.cvD + (this.by.gX - this.by.cvD) * (double)var2;
         double var7 = this.by.cvE + (this.by.gY - this.by.cvE) * (double)var2;
         float var9 = this.by.width / 1.15F;
         float var10 = this.by.height + (this.by.isSneaking() ? -0.2F : 0.1F);
         boolean var11 = false;
         if (var1.cxN > 0) {
            var11 = true;
            this.hV = 0;
            if (var1.cxN <= 10) {
               var11 = true;
            }
         }

         if (this.hV <= 23) {
            var11 = true;
         }

         this.hV++;
         Color var12 = var11 ? Color.red : this.sj().sk();
         RenderUtil.e(ajd.d(var12, 60));
         RenderUtil.g(
            new AxisAlignedBB(
               var3 - (double)var9 + 0.1, var5 + (double)var10 + 0.1, var7 - (double)var9 + 0.1, var3 + (double)var9 - 0.1, var5, var7 + (double)var9 - 0.1
            )
         );
         GL11.glDisable(2848);
         GL11.glEnable(3553);
         GL11.glEnable(2929);
         GL11.glDepthMask(true);
         GL11.glDisable(3042);
         GL11.glDisable(3042);
         GL11.glDisable(2848);
         GL11.glPopMatrix();
         RenderUtil.e(Color.WHITE);
      }
   }
}
