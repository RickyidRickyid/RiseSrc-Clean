package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class au extends d {
   public ag bGp;
   public ag bGq;
   public ag bGr;
   public ag bGs;
   public ag bGt;
   public ag bGu;
   ag bGv;
   ag bGw;

   public au() {
      float var1 = 0.0F;
      float var2 = 13.5F;
      this.bGp = new ag(this, 0, 0);
      this.bGp.a(-3.0F, -3.0F, -2.0F, 6, 6, 4, 0.0F);
      this.bGp.g(-1.0F, 13.5F, -7.0F);
      this.bGq = new ag(this, 18, 14);
      this.bGq.a(-4.0F, -2.0F, -3.0F, 6, 9, 6, 0.0F);
      this.bGq.g(0.0F, 14.0F, 2.0F);
      this.bGw = new ag(this, 21, 0);
      this.bGw.a(-4.0F, -3.0F, -3.0F, 8, 6, 7, 0.0F);
      this.bGw.g(-1.0F, 14.0F, 2.0F);
      this.bGr = new ag(this, 0, 18);
      this.bGr.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.bGr.g(-2.5F, 16.0F, 7.0F);
      this.bGs = new ag(this, 0, 18);
      this.bGs.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.bGs.g(0.5F, 16.0F, 7.0F);
      this.bGt = new ag(this, 0, 18);
      this.bGt.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.bGt.g(-2.5F, 16.0F, -4.0F);
      this.bGu = new ag(this, 0, 18);
      this.bGu.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.bGu.g(0.5F, 16.0F, -4.0F);
      this.bGv = new ag(this, 9, 18);
      this.bGv.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, 0.0F);
      this.bGv.g(-1.0F, 12.0F, 8.0F);
      this.bGp.E(16, 14).a(-3.0F, -5.0F, 0.0F, 2, 2, 1, 0.0F);
      this.bGp.E(16, 14).a(1.0F, -5.0F, 0.0F, 2, 2, 1, 0.0F);
      this.bGp.E(0, 10).a(-1.5F, 0.0F, -5.0F, 3, 3, 4, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.a(var2, var3, var4, var5, var6, var7, var1);
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.KH();
         GlStateManager.j(0.0F, 5.0F * var7, 2.0F * var7);
         this.bGp.ab(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bGq.aa(var7);
         this.bGr.aa(var7);
         this.bGs.aa(var7);
         this.bGt.aa(var7);
         this.bGu.aa(var7);
         this.bGv.ab(var7);
         this.bGw.aa(var7);
         GlStateManager.KI();
      } else {
         this.bGp.ab(var7);
         this.bGq.aa(var7);
         this.bGr.aa(var7);
         this.bGs.aa(var7);
         this.bGt.aa(var7);
         this.bGu.aa(var7);
         this.bGv.ab(var7);
         this.bGw.aa(var7);
      }
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      net.minecraft.entity.passive.ai var5 = (net.minecraft.entity.passive.ai)var1;
      if (var5.aar()) {
         this.bGv.bFe = 0.0F;
      } else {
         this.bGv.bFe = bt.bB(var2 * 0.6662F) * 1.4F * var3;
      }

      if (var5.abY()) {
         this.bGw.g(-1.0F, 16.0F, -3.0F);
         this.bGw.bFd = (float) (Math.PI * 2.0 / 5.0);
         this.bGw.bFe = 0.0F;
         this.bGq.g(0.0F, 18.0F, 0.0F);
         this.bGq.bFd = (float) (Math.PI / 4);
         this.bGv.g(-1.0F, 21.0F, 6.0F);
         this.bGr.g(-2.5F, 22.0F, 2.0F);
         this.bGr.bFd = (float) (Math.PI * 3.0 / 2.0);
         this.bGs.g(0.5F, 22.0F, 2.0F);
         this.bGs.bFd = (float) (Math.PI * 3.0 / 2.0);
         this.bGt.bFd = 5.811947F;
         this.bGt.g(-2.49F, 17.0F, -4.0F);
         this.bGu.bFd = 5.811947F;
         this.bGu.g(0.51F, 17.0F, -4.0F);
      } else {
         this.bGq.g(0.0F, 14.0F, 2.0F);
         this.bGq.bFd = (float) (Math.PI / 2);
         this.bGw.g(-1.0F, 14.0F, -3.0F);
         this.bGw.bFd = this.bGq.bFd;
         this.bGv.g(-1.0F, 12.0F, 8.0F);
         this.bGr.g(-2.5F, 16.0F, 7.0F);
         this.bGs.g(0.5F, 16.0F, 7.0F);
         this.bGt.g(-2.5F, 16.0F, -4.0F);
         this.bGu.g(0.5F, 16.0F, -4.0F);
         this.bGr.bFd = bt.bB(var2 * 0.6662F) * 1.4F * var3;
         this.bGs.bFd = bt.bB(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
         this.bGt.bFd = bt.bB(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
         this.bGu.bFd = bt.bB(var2 * 0.6662F) * 1.4F * var3;
      }

      this.bGp.bFf = var5.br(var4) + var5.w(var4, 0.0F);
      this.bGw.bFf = var5.w(var4, -0.08F);
      this.bGq.bFf = var5.w(var4, -0.16F);
      this.bGv.bFf = var5.w(var4, -0.2F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bGp.bFd = var5 / (180.0F / (float)Math.PI);
      this.bGp.bFe = var4 / (180.0F / (float)Math.PI);
      this.bGv.bFd = var3;
   }
}
