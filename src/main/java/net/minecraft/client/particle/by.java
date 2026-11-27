package net.minecraft.client.particle;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class by extends ae {
   private EntityLivingBase kq;

   protected by(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.uf = this.ug = this.uh = 0.0;
      this.bJD = 0.0F;
      this.bJB = 30;
   }

   @Override
   public int Jd() {
      return 3;
   }

   @Override
   public void DY() {
      super.DY();
      if (this.kq == null) {
         net.minecraft.entity.monster.r var1 = new net.minecraft.entity.monster.r(this.bes);
         var1.aab();
         this.kq = var1;
      }
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (this.kq != null) {
         RenderManager var9 = net.minecraft.client.d.BL().Cr();
         var9.K(net.minecraft.client.particle.ae.bJJ, net.minecraft.client.particle.ae.bJK, net.minecraft.client.particle.ae.bJL);
         float var10 = 0.42553192F;
         float var11 = ((float)this.bJA + var3) / (float)this.bJB;
         GlStateManager.ao(true);
         GlStateManager.uk();
         GlStateManager.Kq();
         GlStateManager.R(770, 771);
         float var12 = 240.0F;
         OpenGlHelper.a(OpenGlHelper.bQh, 240.0F, 240.0F);
         GlStateManager.KH();
         float var13 = 0.05F + 0.5F * net.minecraft.util.bt.bx(var11 * (float) Math.PI);
         GlStateManager.e(1.0F, 1.0F, 1.0F, var13);
         GlStateManager.j(0.0F, 1.8F, 0.0F);
         GlStateManager.d(180.0F - var2.pn, 0.0F, 1.0F, 0.0F);
         GlStateManager.d(60.0F - 150.0F * var11 - var2.po, 1.0F, 0.0F, 0.0F);
         GlStateManager.j(0.0F, -0.4F, -1.5F);
         GlStateManager.i(0.42553192F, 0.42553192F, 0.42553192F);
         this.kq.pn = this.kq.cvh = 0.0F;
         this.kq.pp = this.kq.cya = 0.0F;
         var9.e(this.kq, 0.0, 0.0, 0.0, 0.0F, var3);
         GlStateManager.KI();
         GlStateManager.Kq();
      }
   }
}
