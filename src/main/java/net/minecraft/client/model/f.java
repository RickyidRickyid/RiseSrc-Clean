package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class f extends d {
   public ag bBY;
   public ag bBZ;
   public ag bCa;
   public ag bCb;
   public ag bCc;
   public ag bCd;
   public ag bCe;
   public int bCf;
   public int ke;
   public boolean bCg;
   public boolean bCh;

   public f() {
      this(0.0F);
   }

   public f(float var1) {
      this(var1, 0.0F, 64, 32);
   }

   public f(float var1, float var2, int var3, int var4) {
      this.bBQ = var3;
      this.bBR = var4;
      this.bBY = new ag(this, 0, 0);
      this.bBY.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, var1);
      this.bBY.g(0.0F, 0.0F + var2, 0.0F);
      this.bBZ = new ag(this, 32, 0);
      this.bBZ.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, var1 + 0.5F);
      this.bBZ.g(0.0F, 0.0F + var2, 0.0F);
      this.bCa = new ag(this, 16, 16);
      this.bCa.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, var1);
      this.bCa.g(0.0F, 0.0F + var2, 0.0F);
      this.bCb = new ag(this, 40, 16);
      this.bCb.a(-3.0F, -2.0F, -2.0F, 4, 12, 4, var1);
      this.bCb.g(-5.0F, 2.0F + var2, 0.0F);
      this.bCc = new ag(this, 40, 16);
      this.bCc.bFi = true;
      this.bCc.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, var1);
      this.bCc.g(5.0F, 2.0F + var2, 0.0F);
      this.bCd = new ag(this, 0, 16);
      this.bCd.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1);
      this.bCd.g(-1.9F, 12.0F + var2, 0.0F);
      this.bCe = new ag(this, 0, 16);
      this.bCe.bFi = true;
      this.bCe.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, var1);
      this.bCe.g(1.9F, 12.0F + var2, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      GlStateManager.KH();
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.i(0.75F, 0.75F, 0.75F);
         GlStateManager.j(0.0F, 16.0F * var7, 0.0F);
         this.bBY.aa(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
      } else {
         if (var1.isSneaking()) {
            GlStateManager.j(0.0F, 0.2F, 0.0F);
         }

         this.bBY.aa(var7);
      }

      this.bCa.aa(var7);
      this.bCb.aa(var7);
      this.bCc.aa(var7);
      this.bCd.aa(var7);
      this.bCe.aa(var7);
      this.bBZ.aa(var7);
      GlStateManager.KI();
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bBY.bFe = var4 / (180.0F / (float)Math.PI);
      this.bBY.bFd = var5 / (180.0F / (float)Math.PI);
      net.minecraft.client.entity.c var8 = net.minecraft.client.d.BL().bki;
      if (var7 == var8) {
         this.bBY.bFd = (var8.bnU + (var8.pq - var8.bnU) * net.minecraft.client.d.BL().bka.caw) / (180.0F / (float)Math.PI);
      }

      this.bCb.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 2.0F * var2 * 0.5F;
      this.bCc.bFd = bt.bB(var1 * 0.6662F) * 2.0F * var2 * 0.5F;
      this.bCc.bFf = 0.0F;
      this.bCd.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
      this.bCe.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCd.bFe = 0.0F;
      this.bCe.bFe = 0.0F;
      if (this.bBM) {
         this.bCb.bFd += (float) (-Math.PI / 5);
         this.bCc.bFd += (float) (-Math.PI / 5);
         this.bCd.bFd = (float) (-Math.PI * 2.0 / 5.0);
         this.bCe.bFd = (float) (-Math.PI * 2.0 / 5.0);
         this.bCd.bFe = (float) (Math.PI / 10);
         this.bCe.bFe = (float) (-Math.PI / 10);
      }

      if (this.bCf != 0) {
         this.bCc.bFd = this.bCc.bFd * 0.5F - (float) (Math.PI / 10) * (float)this.bCf;
      }

      this.bCb.bFe = 0.0F;
      this.bCb.bFf = 0.0F;
      switch (this.ke) {
         case 0:
         case 2:
         default:
            break;
         case 1:
            this.bCb.bFd = this.bCb.bFd * 0.5F - (float) (Math.PI / 10) * (float)this.ke;
            break;
         case 3:
            this.bCb.bFd = this.bCb.bFd * 0.5F - (float) (Math.PI / 10) * (float)this.ke;
      }

      this.bCc.bFe = 0.0F;
      if (this.ko > -9990.0F) {
         float var9 = this.ko;
         this.bCa.bFe = bt.bx(bt.bK(var9) * (float) Math.PI * 2.0F) * 0.2F;
         this.bCb.bFc = bt.bx(this.bCa.bFe) * 5.0F;
         this.bCb.bFa = -bt.bB(this.bCa.bFe) * 5.0F;
         this.bCc.bFc = -bt.bx(this.bCa.bFe) * 5.0F;
         this.bCc.bFa = bt.bB(this.bCa.bFe) * 5.0F;
         this.bCb.bFe = this.bCb.bFe + this.bCa.bFe;
         this.bCc.bFe = this.bCc.bFe + this.bCa.bFe;
         this.bCc.bFd = this.bCc.bFd + this.bCa.bFe;
         var9 = 1.0F - this.ko;
         var9 *= var9;
         var9 *= var9;
         var9 = 1.0F - var9;
         float var10 = bt.bx(var9 * (float) Math.PI);
         float var11 = bt.bx(this.ko * (float) Math.PI) * -(this.bBY.bFd - 0.7F) * 0.75F;
         this.bCb.bFd = (float)((double)this.bCb.bFd - ((double)var10 * 1.2 + (double)var11));
         this.bCb.bFe = this.bCb.bFe + this.bCa.bFe * 2.0F;
         this.bCb.bFf = this.bCb.bFf + bt.bx(this.ko * (float) Math.PI) * -0.4F;
      }

      if (this.bCg) {
         this.bCa.bFd = 0.5F;
         this.bCb.bFd += 0.4F;
         this.bCc.bFd += 0.4F;
         this.bCd.bFc = 4.0F;
         this.bCe.bFc = 4.0F;
         this.bCd.bFb = 9.0F;
         this.bCe.bFb = 9.0F;
         this.bBY.bFb = 1.0F;
      } else {
         this.bCa.bFd = 0.0F;
         this.bCd.bFc = 0.1F;
         this.bCe.bFc = 0.1F;
         this.bCd.bFb = 12.0F;
         this.bCe.bFb = 12.0F;
         this.bBY.bFb = 0.0F;
      }

      this.bCb.bFf = this.bCb.bFf + bt.bB(var3 * 0.09F) * 0.05F + 0.05F;
      this.bCc.bFf = this.bCc.bFf - (bt.bB(var3 * 0.09F) * 0.05F + 0.05F);
      this.bCb.bFd = this.bCb.bFd + bt.bx(var3 * 0.067F) * 0.05F;
      this.bCc.bFd = this.bCc.bFd - bt.bx(var3 * 0.067F) * 0.05F;
      if (this.bCh) {
         float var16 = 0.0F;
         float var17 = 0.0F;
         this.bCb.bFf = 0.0F;
         this.bCc.bFf = 0.0F;
         this.bCb.bFe = -0.1F + this.bBY.bFe;
         this.bCc.bFe = 0.1F + this.bBY.bFe + 0.4F;
         this.bCb.bFd = (float) (-Math.PI / 2) + this.bBY.bFd;
         this.bCc.bFd = (float) (-Math.PI / 2) + this.bBY.bFd;
         this.bCb.bFd -= 0.0F;
         this.bCc.bFd -= 0.0F;
         this.bCb.bFf = this.bCb.bFf + bt.bB(var3 * 0.09F) * 0.05F + 0.05F;
         this.bCc.bFf = this.bCc.bFf - (bt.bB(var3 * 0.09F) * 0.05F + 0.05F);
         this.bCb.bFd = this.bCb.bFd + bt.bx(var3 * 0.067F) * 0.05F;
         this.bCc.bFd = this.bCc.bFd - bt.bx(var3 * 0.067F) * 0.05F;
      }

      a(this.bBY, this.bBZ);
   }

   @Override
   public void a(d var1) {
      super.a(var1);
      if (var1 instanceof f var2) {
         this.bCf = var2.bCf;
         this.ke = var2.ke;
         this.bCg = var2.bCg;
         this.bCh = var2.bCh;
      }
   }

   public void al(boolean var1) {
      this.bBY.bFj = var1;
      this.bBZ.bFj = var1;
      this.bCa.bFj = var1;
      this.bCb.bFj = var1;
      this.bCc.bFj = var1;
      this.bCd.bFj = var1;
      this.bCe.bFj = var1;
   }

   public void X(float var1) {
      this.bCb.ac(var1);
   }
}
