package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public class co extends cm implements aeh {
   public co(cn var1) {
      super(var1);
   }

   public co(EntityLivingBase var1, cn var2) {
      super(var2);
      this.by = var1;
   }

   @Override
   public void cp() {
      EntityLivingBase var1 = (EntityLivingBase)this.by;
      if (aHu.Cr() != null && var1 != null) {
         Color var2 = var1.cxN > 0 ? Color.red : this.sj().sk();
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
         float var3 = aHu.bka.caw;
         double var4 = this.by.cvC + (this.by.gW - this.by.cvC) * (double)var3;
         double var6 = this.by.cvD + (this.by.gX - this.by.cvD) * (double)var3 + (double)var1.getEyeHeight() * 1.2;
         double var8 = this.by.cvE + (this.by.gY - this.by.cvE) * (double)var3;
         float var10 = this.by.width;
         float var10000 = this.by.height + (this.by.isSneaking() ? -0.2F : 0.1F);
         RenderUtil.e(ajd.d(var2, 40));
         RenderUtil.g(
            new AxisAlignedBB(
               var4 - (double)var10 / 1.75, var6, var8 - (double)var10 / 1.75, var4 + (double)var10 / 1.75, var6 + 0.1, var8 + (double)var10 / 1.75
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
