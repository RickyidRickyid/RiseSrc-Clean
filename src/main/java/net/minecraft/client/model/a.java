package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class a extends b {
   public ag bBF;
   public ag bBG;
   public ag bBH;
   public ag bBI;

   public a() {
      this(0.0F);
   }

   public a(float var1) {
      super(var1, 64, 64);
      this.bBY = new ag(this, 0, 0);
      this.bBY.a(-1.0F, -7.0F, -1.0F, 2, 7, 2, var1);
      this.bBY.g(0.0F, 0.0F, 0.0F);
      this.bCa = new ag(this, 0, 26);
      this.bCa.a(-6.0F, 0.0F, -1.5F, 12, 3, 3, var1);
      this.bCa.g(0.0F, 0.0F, 0.0F);
      this.bCb = new ag(this, 24, 0);
      this.bCb.a(-2.0F, -2.0F, -1.0F, 2, 12, 2, var1);
      this.bCb.g(-5.0F, 2.0F, 0.0F);
      this.bCc = new ag(this, 32, 16);
      this.bCc.bFi = true;
      this.bCc.a(0.0F, -2.0F, -1.0F, 2, 12, 2, var1);
      this.bCc.g(5.0F, 2.0F, 0.0F);
      this.bCd = new ag(this, 8, 0);
      this.bCd.a(-1.0F, 0.0F, -1.0F, 2, 11, 2, var1);
      this.bCd.g(-1.9F, 12.0F, 0.0F);
      this.bCe = new ag(this, 40, 16);
      this.bCe.bFi = true;
      this.bCe.a(-1.0F, 0.0F, -1.0F, 2, 11, 2, var1);
      this.bCe.g(1.9F, 12.0F, 0.0F);
      this.bBF = new ag(this, 16, 0);
      this.bBF.a(-3.0F, 3.0F, -1.0F, 2, 7, 2, var1);
      this.bBF.g(0.0F, 0.0F, 0.0F);
      this.bBF.bFj = true;
      this.bBG = new ag(this, 48, 16);
      this.bBG.a(1.0F, 3.0F, -1.0F, 2, 7, 2, var1);
      this.bBG.g(0.0F, 0.0F, 0.0F);
      this.bBH = new ag(this, 0, 48);
      this.bBH.a(-4.0F, 10.0F, -1.0F, 8, 2, 2, var1);
      this.bBH.g(0.0F, 0.0F, 0.0F);
      this.bBI = new ag(this, 0, 32);
      this.bBI.a(-6.0F, 11.0F, -6.0F, 12, 1, 12, var1);
      this.bBI.g(0.0F, 12.0F, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      if (var7 instanceof net.minecraft.entity.item.a var8) {
         this.bCc.bFj = var8.YD();
         this.bCb.bFj = var8.YD();
         this.bBI.bFj = !var8.YE();
         this.bCe.g(1.9F, 12.0F, 0.0F);
         this.bCd.g(-1.9F, 12.0F, 0.0F);
         this.bBF.bFd = (float) (Math.PI / 180.0) * var8.YH().getX();
         this.bBF.bFe = (float) (Math.PI / 180.0) * var8.YH().getY();
         this.bBF.bFf = (float) (Math.PI / 180.0) * var8.YH().getZ();
         this.bBG.bFd = (float) (Math.PI / 180.0) * var8.YH().getX();
         this.bBG.bFe = (float) (Math.PI / 180.0) * var8.YH().getY();
         this.bBG.bFf = (float) (Math.PI / 180.0) * var8.YH().getZ();
         this.bBH.bFd = (float) (Math.PI / 180.0) * var8.YH().getX();
         this.bBH.bFe = (float) (Math.PI / 180.0) * var8.YH().getY();
         this.bBH.bFf = (float) (Math.PI / 180.0) * var8.YH().getZ();
         float var9 = (var8.YK().getX() + var8.YL().getX()) / 2.0F;
         float var10 = (var8.YK().getY() + var8.YL().getY()) / 2.0F;
         float var11 = (var8.YK().getZ() + var8.YL().getZ()) / 2.0F;
         this.bBI.bFd = 0.0F;
         this.bBI.bFe = (float) (Math.PI / 180.0) * -var7.pn;
         this.bBI.bFf = 0.0F;
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      GlStateManager.KH();
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bBF.aa(var7);
         this.bBG.aa(var7);
         this.bBH.aa(var7);
         this.bBI.aa(var7);
      } else {
         if (var1.isSneaking()) {
            GlStateManager.j(0.0F, 0.2F, 0.0F);
         }

         this.bBF.aa(var7);
         this.bBG.aa(var7);
         this.bBH.aa(var7);
         this.bBI.aa(var7);
      }

      GlStateManager.KI();
   }

   @Override
   public void X(float var1) {
      boolean var2 = this.bCb.bFj;
      this.bCb.bFj = true;
      super.X(var1);
      this.bCb.bFj = var2;
   }
}
