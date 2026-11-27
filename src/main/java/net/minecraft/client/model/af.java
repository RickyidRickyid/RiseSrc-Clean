package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class af extends d {
   ag bEI;
   ag bEJ;
   ag bEK;
   ag bEL;
   ag bEM;
   ag bEN;
   ag bEO;
   ag bEP;
   ag bEQ;
   ag bER;
   ag bES;
   ag bET;
   private float bEU = 0.0F;
   private final float bEV = 0.0F;

   public af() {
      this.f("head.main", 0, 0);
      this.f("head.nose", 0, 24);
      this.f("head.ear1", 0, 10);
      this.f("head.ear2", 6, 10);
      this.bEI = new ag(this, 26, 24);
      this.bEI.a(-1.0F, 5.5F, -3.7F, 2, 1, 7);
      this.bEI.g(3.0F, 17.5F, 3.7F);
      this.bEI.bFi = true;
      this.b(this.bEI, 0.0F, 0.0F, 0.0F);
      this.bEJ = new ag(this, 8, 24);
      this.bEJ.a(-1.0F, 5.5F, -3.7F, 2, 1, 7);
      this.bEJ.g(-3.0F, 17.5F, 3.7F);
      this.bEJ.bFi = true;
      this.b(this.bEJ, 0.0F, 0.0F, 0.0F);
      this.bEK = new ag(this, 30, 15);
      this.bEK.a(-1.0F, 0.0F, 0.0F, 2, 4, 5);
      this.bEK.g(3.0F, 17.5F, 3.7F);
      this.bEK.bFi = true;
      this.b(this.bEK, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.bEL = new ag(this, 16, 15);
      this.bEL.a(-1.0F, 0.0F, 0.0F, 2, 4, 5);
      this.bEL.g(-3.0F, 17.5F, 3.7F);
      this.bEL.bFi = true;
      this.b(this.bEL, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.bEM = new ag(this, 0, 0);
      this.bEM.a(-3.0F, -2.0F, -10.0F, 6, 5, 10);
      this.bEM.g(0.0F, 19.0F, 8.0F);
      this.bEM.bFi = true;
      this.b(this.bEM, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.bEN = new ag(this, 8, 15);
      this.bEN.a(-1.0F, 0.0F, -1.0F, 2, 7, 2);
      this.bEN.g(3.0F, 17.0F, -1.0F);
      this.bEN.bFi = true;
      this.b(this.bEN, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.bEO = new ag(this, 0, 15);
      this.bEO.a(-1.0F, 0.0F, -1.0F, 2, 7, 2);
      this.bEO.g(-3.0F, 17.0F, -1.0F);
      this.bEO.bFi = true;
      this.b(this.bEO, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.bEP = new ag(this, 32, 0);
      this.bEP.a(-2.5F, -4.0F, -5.0F, 5, 4, 5);
      this.bEP.g(0.0F, 16.0F, -1.0F);
      this.bEP.bFi = true;
      this.b(this.bEP, 0.0F, 0.0F, 0.0F);
      this.bEQ = new ag(this, 52, 0);
      this.bEQ.a(-2.5F, -9.0F, -1.0F, 2, 5, 1);
      this.bEQ.g(0.0F, 16.0F, -1.0F);
      this.bEQ.bFi = true;
      this.b(this.bEQ, 0.0F, (float) (-Math.PI / 12), 0.0F);
      this.bER = new ag(this, 58, 0);
      this.bER.a(0.5F, -9.0F, -1.0F, 2, 5, 1);
      this.bER.g(0.0F, 16.0F, -1.0F);
      this.bER.bFi = true;
      this.b(this.bER, 0.0F, (float) (Math.PI / 12), 0.0F);
      this.bES = new ag(this, 52, 6);
      this.bES.a(-1.5F, -1.5F, 0.0F, 3, 3, 2);
      this.bES.g(0.0F, 20.0F, 7.0F);
      this.bES.bFi = true;
      this.b(this.bES, -0.3490659F, 0.0F, 0.0F);
      this.bET = new ag(this, 32, 9);
      this.bET.a(-0.5F, -2.5F, -5.5F, 1, 1, 1);
      this.bET.g(0.0F, 16.0F, -1.0F);
      this.bET.bFi = true;
      this.b(this.bET, 0.0F, 0.0F, 0.0F);
   }

   private void b(ag var1, float var2, float var3, float var4) {
      var1.bFd = var2;
      var1.bFe = var3;
      var1.bFf = var4;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.KH();
         GlStateManager.j(0.0F, 5.0F * var7, 2.0F * var7);
         this.bEP.aa(var7);
         this.bER.aa(var7);
         this.bEQ.aa(var7);
         this.bET.aa(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bEI.aa(var7);
         this.bEJ.aa(var7);
         this.bEK.aa(var7);
         this.bEL.aa(var7);
         this.bEM.aa(var7);
         this.bEN.aa(var7);
         this.bEO.aa(var7);
         this.bES.aa(var7);
         GlStateManager.KI();
      } else {
         this.bEI.aa(var7);
         this.bEJ.aa(var7);
         this.bEK.aa(var7);
         this.bEL.aa(var7);
         this.bEM.aa(var7);
         this.bEN.aa(var7);
         this.bEO.aa(var7);
         this.bEP.aa(var7);
         this.bEQ.aa(var7);
         this.bER.aa(var7);
         this.bES.aa(var7);
         this.bET.aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      float var8 = var3 - (float)var7.aUE;
      net.minecraft.entity.passive.l var9 = (net.minecraft.entity.passive.l)var7;
      this.bET.bFd = this.bEP.bFd = this.bEQ.bFd = this.bER.bFd = var5 * (float) (Math.PI / 180.0);
      this.bET.bFe = this.bEP.bFe = var4 * (float) (Math.PI / 180.0);
      this.bEQ.bFe = this.bET.bFe - (float) (Math.PI / 12);
      this.bER.bFe = this.bET.bFe + (float) (Math.PI / 12);
      this.bEU = bt.bx(var9.bn(var8) * (float) Math.PI);
      this.bEK.bFd = this.bEL.bFd = (this.bEU * 50.0F - 21.0F) * (float) (Math.PI / 180.0);
      this.bEI.bFd = this.bEJ.bFd = this.bEU * 50.0F * (float) (Math.PI / 180.0);
      this.bEN.bFd = this.bEO.bFd = (this.bEU * -40.0F - 11.0F) * (float) (Math.PI / 180.0);
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
   }
}
