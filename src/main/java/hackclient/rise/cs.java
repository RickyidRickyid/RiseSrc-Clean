package hackclient.rise;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public class cs extends cm implements aeh {
   private final Map<EntityPlayer, float[][]> hW = new HashMap<>();
   private static final float hX = 180.0F / (float)Math.PI;

   public cs(cn var1) {
      super(var1);
   }

   @Override
   public void cp() {
      GL11.glPushMatrix();
      this.cv();

      for (Entity var2 : bv.bR()) {
         if (var2 instanceof EntityPlayer) {
            this.a((EntityPlayer)var2, net.minecraft.src.a.caw);
         }
      }

      this.cw();
      GL11.glPopMatrix();
   }

   private void cv() {
      GL11.glLineWidth(a.a.g().c(ESPModule.class).aqz.xq().floatValue());
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      ajd.d(a.a.g().c(ESPModule.class).aqy.xq() ? Color.WHITE : this.hP.cr());
      GL11.glDisable(2929);
      GL11.glDisable(3553);
      GL11.glDepthMask(false);
   }

   private void cw() {
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glEnable(2929);
   }

   @Override
   public void a(EntityPlayer var1, net.minecraft.client.model.f var2) {
      this.hW
         .put(
            var1,
            new float[][]{
               {var2.bBY.bFd, var2.bBY.bFe, var2.bBY.bFf},
               {var2.bCb.bFd, var2.bCb.bFe, var2.bCb.bFf},
               {var2.bCc.bFd, var2.bCc.bFe, var2.bCc.bFf},
               {var2.bCd.bFd, var2.bCd.bFe, var2.bCd.bFf},
               {var2.bCe.bFd, var2.bCe.bFe, var2.bCe.bFf}
            }
         );
   }

   private void a(EntityPlayer var1, float var2) {
      float[][] var3 = this.hW.get(var1);
      if (var3 != null) {
         GL11.glPushMatrix();
         float var4 = (float)(ahq.m(var1.gW, var1.aTq, (double)var2) - RenderManager.bYY);
         float var5 = (float)(ahq.m(var1.gX, var1.aTr, (double)var2) - RenderManager.bYZ);
         float var6 = (float)(ahq.m(var1.gY, var1.aTs, (double)var2) - RenderManager.bZa);
         GL11.glTranslated((double)var4, (double)var5, (double)var6);
         boolean var7 = var1.isSneaking();
         float var8 = var1.pp;
         float var9 = var1.cxY;
         float var10 = var1.cxZ;
         float var11 = ahq.d(var9, var10, var2);
         float var12 = var7 ? 0.6F : 0.75F;
         GL11.glRotatef(-var11, 0.0F, 1.0F, 0.0F);
         GL11.glTranslatef(0.0F, 0.0F, var7 ? -0.235F : 0.0F);
         this.a(var3, var12, var7, var11, var8);
         GL11.glPopMatrix();
      }
   }

   private void a(float[][] var1, float var2, boolean var3, float var4, float var5) {
      for (int var6 = 1; var6 <= 2; var6++) {
         this.a(var1[var6 + 2], var6 == 1 ? -0.125F : 0.125F, var2);
      }

      GL11.glTranslatef(0.0F, 0.0F, var3 ? 0.25F : 0.0F);
      GL11.glPushMatrix();
      GL11.glTranslatef(0.0F, var3 ? -0.05F : 0.0F, var3 ? -0.01725F : 0.0F);

      for (int var7 = 1; var7 <= 2; var7++) {
         this.b(var1[var7], var7 == 1 ? -0.375F : 0.375F, var2 + 0.55F);
      }

      GL11.glRotatef(var4 - var5, 0.0F, 1.0F, 0.0F);
      this.a(var1[0], var2);
      GL11.glPopMatrix();
      this.b(var2);
   }

   private void a(float[] var1, float var2, float var3) {
      GL11.glPushMatrix();
      GL11.glTranslatef(var2, var3, 0.0F);
      this.a(var1);
      GL11.glBegin(3);
      GL11.glVertex3i(0, 0, 0);
      GL11.glVertex3f(0.0F, -var3, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
   }

   private void b(float[] var1, float var2, float var3) {
      GL11.glPushMatrix();
      GL11.glTranslatef(var2, var3, 0.0F);
      this.a(var1);
      GL11.glBegin(3);
      GL11.glVertex3i(0, 0, 0);
      GL11.glVertex3f(0.0F, -0.5F, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
   }

   private void a(float[] var1, float var2) {
      GL11.glPushMatrix();
      GL11.glTranslatef(0.0F, var2 + 0.55F, 0.0F);
      this.a(var1);
      GL11.glBegin(3);
      GL11.glVertex3i(0, 0, 0);
      GL11.glVertex3f(0.0F, 0.3F, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
   }

   private void a(float[] var1) {
      if (var1[0] != 0.0F) {
         GL11.glRotatef(var1[0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
      }

      if (var1[1] != 0.0F) {
         GL11.glRotatef(var1[1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
      }

      if (var1[2] != 0.0F) {
         GL11.glRotatef(var1[2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
      }
   }

   private void b(float var1) {
      GL11.glPushMatrix();
      GL11.glTranslated(0.0, (double)var1, 0.0);
      GL11.glBegin(3);
      GL11.glVertex3f(-0.125F, 0.0F, 0.0F);
      GL11.glVertex3f(0.125F, 0.0F, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GL11.glTranslatef(0.0F, var1, 0.0F);
      GL11.glBegin(3);
      GL11.glVertex3i(0, 0, 0);
      GL11.glVertex3f(0.0F, 0.55F, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GL11.glTranslatef(0.0F, var1 + 0.55F, 0.0F);
      GL11.glBegin(3);
      GL11.glVertex3f(-0.375F, 0.0F, 0.0F);
      GL11.glVertex3f(0.375F, 0.0F, 0.0F);
      GL11.glEnd();
      GL11.glPopMatrix();
   }
}
