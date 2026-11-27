package hackclient.rise;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

public class ct extends cm {
   public ct(cn var1) {
      super(var1);
   }

   public ct(Entity var1, cn var2) {
      super(var2);
      this.by = var1;
   }

   @Override
   public void cp() {
      float var1 = aHu.bka.caw;
      EntityLivingBase var2 = (EntityLivingBase)this.by;
      if (aHu.Cr() != null && var2 != null) {
         double var10000 = var2.aTq + (var2.gW - var2.aTq) * (double)var1;
         aHu.Cr();
         double var3 = var10000 - RenderManager.bYY;
         var10000 = var2.aTs + (var2.gY - var2.aTs) * (double)var1;
         aHu.Cr();
         double var5 = var10000 - RenderManager.bZa;
         float var7 = var2.width;
         float var8 = var2.height;
         double var9 = (double)var7 * 1.1;
         double var11 = (double)var8 * 0.5445 + Math.sin((double)System.currentTimeMillis() / 200.0);
         double var13 = Math.cos((double)System.currentTimeMillis() / 200.0) * 0.5;
         var10000 = var2.aTr + (var2.gX - var2.aTr) * (double)var1 + var11;
         aHu.Cr();
         double var15 = var10000 - RenderManager.bYZ;
         double var17 = var15 - var13;
         Color var19 = this.hP.cr();
         Color var20 = this.hP.cs();
         long var21 = System.currentTimeMillis();
         double var23 = 0.002;
         byte var25 = 64;
         String var26 = GL11.glGetString(7936);
         boolean var27 = var26 != null && var26.toLowerCase().contains("nvidia");
         GL11.glPushMatrix();
         GL11.glDisable(3553);
         GL11.glEnable(2848);
         if (!var27) {
            GL11.glEnable(2881);
         }

         GL11.glEnable(3042);
         GL11.glBlendFunc(770, 771);
         GL11.glDepthMask(false);
         GL11.glDisable(2929);
         GlStateManager.Ku();
         GL11.glShadeModel(7425);
         GL11.glBegin(5);

         for (int var28 = 0; var28 <= var25; var28++) {
            double var29 = (double)var28 * ((Math.PI * 2) / (double)var25);
            double var31 = (double)var28 / (double)var25 * Math.PI * 2.0;
            float var33 = (float)((Math.sin((double)var21 * var23 + var31) + 1.0) * 0.5);
            int var34 = (int)((float)var19.getRed() + (float)(var20.getRed() - var19.getRed()) * var33);
            int var35 = (int)((float)var19.getGreen() + (float)(var20.getGreen() - var19.getGreen()) * var33);
            int var36 = (int)((float)var19.getBlue() + (float)(var20.getBlue() - var19.getBlue()) * var33);
            byte var37 = 63;
            byte var38 = 0;
            RenderUtil.e(new Color(var34, var35, var36, var37));
            GL11.glVertex3d(var3 + var9 * Math.cos(var29), var15, var5 + var9 * Math.sin(var29));
            RenderUtil.e(new Color(var34, var35, var36, var38));
            GL11.glVertex3d(var3 + var9 * Math.cos(var29), var17, var5 + var9 * Math.sin(var29));
         }

         GL11.glEnd();
         GL11.glLineWidth(0.5F);
         GL11.glBegin(2);

         for (int var39 = 0; var39 < var25; var39++) {
            double var40 = (double)var39 * ((Math.PI * 2) / (double)var25);
            double var41 = (double)var39 / (double)var25 * Math.PI * 2.0;
            float var42 = (float)((Math.sin((double)var21 * var23 + var41) + 1.0) * 0.5);
            int var43 = (int)((float)var19.getRed() + (float)(var20.getRed() - var19.getRed()) * var42);
            int var44 = (int)((float)var19.getGreen() + (float)(var20.getGreen() - var19.getGreen()) * var42);
            int var45 = (int)((float)var19.getBlue() + (float)(var20.getBlue() - var19.getBlue()) * var42);
            RenderUtil.e(new Color(var43, var44, var45, 255));
            GL11.glVertex3d(var3 + var9 * Math.cos(var40), var15, var5 + var9 * Math.sin(var40));
         }

         GL11.glEnd();
         GL11.glLineWidth(1.0F);
         GL11.glShadeModel(7424);
         GL11.glDisable(3042);
         GL11.glDepthMask(true);
         GL11.glEnable(2929);
         GlStateManager.Kt();
         GL11.glDisable(2848);
         if (!var27) {
            GL11.glDisable(2881);
         }

         GL11.glEnable(3553);
         GL11.glPopMatrix();
      }
   }
}
