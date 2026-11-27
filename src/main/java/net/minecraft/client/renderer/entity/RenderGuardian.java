package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.t;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.r;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderGuardian extends RenderLiving<r> {
   private static final ResourceLocation bYu = new ResourceLocation("textures/entity/guardian.png");
   private static final ResourceLocation bYv = new ResourceLocation("textures/entity/guardian_elder.png");
   private static final ResourceLocation bYw = new ResourceLocation("textures/entity/guardian_beam.png");
   int bYx = ((t)this.caj).HM();

   public RenderGuardian(RenderManager var1) {
      super(var1, new t(), 0.5F);
   }

   public boolean a(r var1, ICamera var2, double var3, double var5, double var7) {
      if (super.a(var1, var2, var3, var5, var7)) {
         return true;
      } else {
         if (var1.aac()) {
            EntityLivingBase var9 = var1.aad();
            if (var9 != null) {
               Vec3 var10 = this.a(var9, (double)var9.height * 0.5, 1.0F);
               Vec3 var11 = this.a(var1, (double)var1.getEyeHeight(), 1.0F);
               return var2.k(AxisAlignedBB.h(var11.dDW, var11.dDX, var11.dDY, var10.dDW, var10.dDX, var10.dDY));
            }
         }

         return false;
      }
   }

   private Vec3 a(EntityLivingBase var1, double var2, float var4) {
      double var5 = var1.cvC + (var1.gW - var1.cvC) * (double)var4;
      double var7 = var2 + var1.cvD + (var1.gX - var1.cvD) * (double)var4;
      double var9 = var1.cvE + (var1.gY - var1.cvE) * (double)var4;
      return new Vec3(var5, var7, var9);
   }

   public void a(r var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.bYx != ((t)this.caj).HM()) {
         this.caj = new t();
         this.bYx = ((t)this.caj).HM();
      }

      super.a(var1, var2, var4, var6, var8, var9);
      EntityLivingBase var10 = var1.aad();
      if (var10 != null) {
         float var11 = var1.bi(var9);
         Tessellator var12 = Tessellator.LU();
         WorldRenderer var13 = var12.LV();
         this.a(bYw);
         GL11.glTexParameterf(3553, 10242, 10497.0F);
         GL11.glTexParameterf(3553, 10243, 10497.0F);
         GlStateManager.Km();
         GlStateManager.Ku();
         GlStateManager.ul();
         GlStateManager.ao(true);
         float var14 = 240.0F;
         OpenGlHelper.a(OpenGlHelper.bQh, 240.0F, 240.0F);
         GlStateManager.h(770, 1, 1, 0);
         float var15 = (float)var1.bes.getTotalWorldTime() + var9;
         float var16 = var15 * 0.5F % 1.0F;
         float var17 = var1.getEyeHeight();
         GlStateManager.KH();
         GlStateManager.j((float)var2, (float)var4 + var17, (float)var6);
         Vec3 var18 = this.a(var10, (double)var10.height * 0.5, var9);
         Vec3 var19 = this.a(var1, (double)var17, var9);
         Vec3 var20 = var18.v(var19);
         double var21 = var20.auE() + 1.0;
         var20 = var20.auD();
         float var23 = (float)Math.acos(var20.dDX);
         float var24 = (float)Math.atan2(var20.dDY, var20.dDW);
         GlStateManager.d(((float) (Math.PI / 2) + -var24) * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         GlStateManager.d(var23 * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         boolean var25 = true;
         double var26 = (double)var15 * 0.05 * -1.5;
         var13.a(7, DefaultVertexFormats.cfg);
         float var28 = var11 * var11;
         int var29 = 64 + (int)(var28 * 240.0F);
         int var30 = 32 + (int)(var28 * 192.0F);
         int var31 = 128 - (int)(var28 * 64.0F);
         double var32 = 0.2;
         double var34 = 0.282;
         double var36 = 0.0 + Math.cos(var26 + (Math.PI * 3.0 / 4.0)) * 0.282;
         double var38 = 0.0 + Math.sin(var26 + (Math.PI * 3.0 / 4.0)) * 0.282;
         double var40 = 0.0 + Math.cos(var26 + (Math.PI / 4)) * 0.282;
         double var42 = 0.0 + Math.sin(var26 + (Math.PI / 4)) * 0.282;
         double var44 = 0.0 + Math.cos(var26 + (Math.PI * 5.0 / 4.0)) * 0.282;
         double var46 = 0.0 + Math.sin(var26 + (Math.PI * 5.0 / 4.0)) * 0.282;
         double var48 = 0.0 + Math.cos(var26 + (Math.PI * 7.0 / 4.0)) * 0.282;
         double var50 = 0.0 + Math.sin(var26 + (Math.PI * 7.0 / 4.0)) * 0.282;
         double var52 = 0.0 + Math.cos(var26 + Math.PI) * 0.2;
         double var54 = 0.0 + Math.sin(var26 + Math.PI) * 0.2;
         double var56 = 0.0 + Math.cos(var26 + 0.0) * 0.2;
         double var58 = 0.0 + Math.sin(var26 + 0.0) * 0.2;
         double var60 = 0.0 + Math.cos(var26 + (Math.PI / 2)) * 0.2;
         double var62 = 0.0 + Math.sin(var26 + (Math.PI / 2)) * 0.2;
         double var64 = 0.0 + Math.cos(var26 + (Math.PI * 3.0 / 2.0)) * 0.2;
         double var66 = 0.0 + Math.sin(var26 + (Math.PI * 3.0 / 2.0)) * 0.2;
         double var68 = 0.0;
         double var70 = 0.4999;
         double var72 = (double)(-1.0F + var16);
         double var74 = var21 * 2.5 + var72;
         var13.H(var52, var21, var54).s(0.4999, var74).s(var29, var30, var31, 255).Mj();
         var13.H(var52, 0.0, var54).s(0.4999, var72).s(var29, var30, var31, 255).Mj();
         var13.H(var56, 0.0, var58).s(0.0, var72).s(var29, var30, var31, 255).Mj();
         var13.H(var56, var21, var58).s(0.0, var74).s(var29, var30, var31, 255).Mj();
         var13.H(var60, var21, var62).s(0.4999, var74).s(var29, var30, var31, 255).Mj();
         var13.H(var60, 0.0, var62).s(0.4999, var72).s(var29, var30, var31, 255).Mj();
         var13.H(var64, 0.0, var66).s(0.0, var72).s(var29, var30, var31, 255).Mj();
         var13.H(var64, var21, var66).s(0.0, var74).s(var29, var30, var31, 255).Mj();
         double var76 = 0.0;
         if (var1.aUE % 2 == 0) {
            var76 = 0.5;
         }

         var13.H(var36, var21, var38).s(0.5, var76 + 0.5).s(var29, var30, var31, 255).Mj();
         var13.H(var40, var21, var42).s(1.0, var76 + 0.5).s(var29, var30, var31, 255).Mj();
         var13.H(var48, var21, var50).s(1.0, var76).s(var29, var30, var31, 255).Mj();
         var13.H(var44, var21, var46).s(0.5, var76).s(var29, var30, var31, 255).Mj();
         var12.qu();
         GlStateManager.KI();
      }
   }

   protected void a(r var1, float var2) {
      if (var1.aaa()) {
         GlStateManager.i(2.35F, 2.35F, 2.35F);
      }
   }

   protected ResourceLocation a(r var1) {
      return var1.aaa() ? bYv : bYu;
   }
}
