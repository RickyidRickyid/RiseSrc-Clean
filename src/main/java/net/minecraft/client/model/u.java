package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class u extends d {
   private final ag bDr;
   private final ag bDs;
   private final ag bDt;
   private final ag bDu;
   private final ag bDv;
   private final ag bDw;
   private final ag bDx;
   private final ag bDy;
   private final ag bDz;
   private final ag bDA;
   private final ag bDB;
   private final ag bDC;
   private final ag bDD;
   private final ag bDE;
   private final ag bDF;
   private final ag bDG;
   private final ag bDH;
   private final ag bDI;
   private final ag bDJ;
   private final ag bDK;
   private final ag bDL;
   private final ag bDM;
   private final ag bDN;
   private final ag bDO;
   private final ag bDP;
   private final ag bDQ;
   private final ag bDR;
   private final ag bDS;
   private final ag bDT;
   private final ag bDU;
   private final ag bDV;
   private final ag bDW;
   private final ag bDX;
   private final ag bDY;
   private final ag bDZ;
   private final ag bEa;
   private final ag bEb;
   private final ag bEc;
   private final ag bEd;

   public u() {
      this.bBQ = 128;
      this.bBR = 128;
      this.bDB = new ag(this, 0, 34);
      this.bDB.a(-5.0F, -8.0F, -19.0F, 10, 10, 24);
      this.bDB.g(0.0F, 11.0F, 9.0F);
      this.bDC = new ag(this, 44, 0);
      this.bDC.a(-1.0F, -1.0F, 0.0F, 2, 2, 3);
      this.bDC.g(0.0F, 3.0F, 14.0F);
      this.a(this.bDC, -1.134464F, 0.0F, 0.0F);
      this.bDD = new ag(this, 38, 7);
      this.bDD.a(-1.5F, -2.0F, 3.0F, 3, 4, 7);
      this.bDD.g(0.0F, 3.0F, 14.0F);
      this.a(this.bDD, -1.134464F, 0.0F, 0.0F);
      this.bDE = new ag(this, 24, 3);
      this.bDE.a(-1.5F, -4.5F, 9.0F, 3, 4, 7);
      this.bDE.g(0.0F, 3.0F, 14.0F);
      this.a(this.bDE, -1.40215F, 0.0F, 0.0F);
      this.bDF = new ag(this, 78, 29);
      this.bDF.a(-2.5F, -2.0F, -2.5F, 4, 9, 5);
      this.bDF.g(4.0F, 9.0F, 11.0F);
      this.bDG = new ag(this, 78, 43);
      this.bDG.a(-2.0F, 0.0F, -1.5F, 3, 5, 3);
      this.bDG.g(4.0F, 16.0F, 11.0F);
      this.bDH = new ag(this, 78, 51);
      this.bDH.a(-2.5F, 5.1F, -2.0F, 4, 3, 4);
      this.bDH.g(4.0F, 16.0F, 11.0F);
      this.bDI = new ag(this, 96, 29);
      this.bDI.a(-1.5F, -2.0F, -2.5F, 4, 9, 5);
      this.bDI.g(-4.0F, 9.0F, 11.0F);
      this.bDJ = new ag(this, 96, 43);
      this.bDJ.a(-1.0F, 0.0F, -1.5F, 3, 5, 3);
      this.bDJ.g(-4.0F, 16.0F, 11.0F);
      this.bDK = new ag(this, 96, 51);
      this.bDK.a(-1.5F, 5.1F, -2.0F, 4, 3, 4);
      this.bDK.g(-4.0F, 16.0F, 11.0F);
      this.bDL = new ag(this, 44, 29);
      this.bDL.a(-1.9F, -1.0F, -2.1F, 3, 8, 4);
      this.bDL.g(4.0F, 9.0F, -8.0F);
      this.bDM = new ag(this, 44, 41);
      this.bDM.a(-1.9F, 0.0F, -1.6F, 3, 5, 3);
      this.bDM.g(4.0F, 16.0F, -8.0F);
      this.bDN = new ag(this, 44, 51);
      this.bDN.a(-2.4F, 5.1F, -2.1F, 4, 3, 4);
      this.bDN.g(4.0F, 16.0F, -8.0F);
      this.bDO = new ag(this, 60, 29);
      this.bDO.a(-1.1F, -1.0F, -2.1F, 3, 8, 4);
      this.bDO.g(-4.0F, 9.0F, -8.0F);
      this.bDP = new ag(this, 60, 41);
      this.bDP.a(-1.1F, 0.0F, -1.6F, 3, 5, 3);
      this.bDP.g(-4.0F, 16.0F, -8.0F);
      this.bDQ = new ag(this, 60, 51);
      this.bDQ.a(-1.6F, 5.1F, -2.1F, 4, 3, 4);
      this.bDQ.g(-4.0F, 16.0F, -8.0F);
      this.bDr = new ag(this, 0, 0);
      this.bDr.a(-2.5F, -10.0F, -1.5F, 5, 5, 7);
      this.bDr.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDr, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDs = new ag(this, 24, 18);
      this.bDs.a(-2.0F, -10.0F, -7.0F, 4, 3, 6);
      this.bDs.g(0.0F, 3.95F, -10.0F);
      this.a(this.bDs, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDt = new ag(this, 24, 27);
      this.bDt.a(-2.0F, -7.0F, -6.5F, 4, 2, 5);
      this.bDt.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDt, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDr.a(this.bDs);
      this.bDr.a(this.bDt);
      this.bDu = new ag(this, 0, 0);
      this.bDu.a(0.45F, -12.0F, 4.0F, 2, 3, 1);
      this.bDu.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDu, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDv = new ag(this, 0, 0);
      this.bDv.a(-2.45F, -12.0F, 4.0F, 2, 3, 1);
      this.bDv.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDv, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDw = new ag(this, 0, 12);
      this.bDw.a(-2.0F, -16.0F, 4.0F, 2, 7, 1);
      this.bDw.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDw, (float) (Math.PI / 6), 0.0F, (float) (Math.PI / 12));
      this.bDx = new ag(this, 0, 12);
      this.bDx.a(0.0F, -16.0F, 4.0F, 2, 7, 1);
      this.bDx.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDx, (float) (Math.PI / 6), 0.0F, (float) (-Math.PI / 12));
      this.bDy = new ag(this, 0, 12);
      this.bDy.a(-2.05F, -9.8F, -2.0F, 4, 14, 8);
      this.bDy.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDy, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDR = new ag(this, 0, 34);
      this.bDR.a(-3.0F, 0.0F, 0.0F, 8, 8, 3);
      this.bDR.g(-7.5F, 3.0F, 10.0F);
      this.a(this.bDR, 0.0F, (float) (Math.PI / 2), 0.0F);
      this.bDS = new ag(this, 0, 47);
      this.bDS.a(-3.0F, 0.0F, 0.0F, 8, 8, 3);
      this.bDS.g(4.5F, 3.0F, 10.0F);
      this.a(this.bDS, 0.0F, (float) (Math.PI / 2), 0.0F);
      this.bDT = new ag(this, 80, 0);
      this.bDT.a(-5.0F, 0.0F, -3.0F, 10, 1, 8);
      this.bDT.g(0.0F, 2.0F, 2.0F);
      this.bDU = new ag(this, 106, 9);
      this.bDU.a(-1.5F, -1.0F, -3.0F, 3, 1, 2);
      this.bDU.g(0.0F, 2.0F, 2.0F);
      this.bDV = new ag(this, 80, 9);
      this.bDV.a(-4.0F, -1.0F, 3.0F, 8, 1, 2);
      this.bDV.g(0.0F, 2.0F, 2.0F);
      this.bDX = new ag(this, 74, 0);
      this.bDX.a(-0.5F, 6.0F, -1.0F, 1, 2, 2);
      this.bDX.g(5.0F, 3.0F, 2.0F);
      this.bDW = new ag(this, 70, 0);
      this.bDW.a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
      this.bDW.g(5.0F, 3.0F, 2.0F);
      this.bDZ = new ag(this, 74, 4);
      this.bDZ.a(-0.5F, 6.0F, -1.0F, 1, 2, 2);
      this.bDZ.g(-5.0F, 3.0F, 2.0F);
      this.bDY = new ag(this, 80, 0);
      this.bDY.a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
      this.bDY.g(-5.0F, 3.0F, 2.0F);
      this.bEa = new ag(this, 74, 13);
      this.bEa.a(1.5F, -8.0F, -4.0F, 1, 2, 2);
      this.bEa.g(0.0F, 4.0F, -10.0F);
      this.a(this.bEa, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bEb = new ag(this, 74, 13);
      this.bEb.a(-2.5F, -8.0F, -4.0F, 1, 2, 2);
      this.bEb.g(0.0F, 4.0F, -10.0F);
      this.a(this.bEb, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bEc = new ag(this, 44, 10);
      this.bEc.a(2.6F, -6.0F, -6.0F, 0, 3, 16);
      this.bEc.g(0.0F, 4.0F, -10.0F);
      this.bEd = new ag(this, 44, 5);
      this.bEd.a(-2.6F, -6.0F, -6.0F, 0, 3, 16);
      this.bEd.g(0.0F, 4.0F, -10.0F);
      this.bDA = new ag(this, 58, 0);
      this.bDA.a(-1.0F, -11.5F, 5.0F, 2, 16, 4);
      this.bDA.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDA, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.bDz = new ag(this, 80, 12);
      this.bDz.a(-2.5F, -10.1F, -7.0F, 5, 5, 12, 0.2F);
      this.bDz.g(0.0F, 4.0F, -10.0F);
      this.a(this.bDz, (float) (Math.PI / 6), 0.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      net.minecraft.entity.passive.f var8 = (net.minecraft.entity.passive.f)var1;
      int var9 = var8.aaJ();
      float var10 = var8.bk(0.0F);
      boolean var11 = var8.aaL();
      boolean var12 = var11 && var8.abe();
      boolean var13 = var11 && var8.aaQ();
      boolean var14 = var9 == 1 || var9 == 2;
      float var15 = var8.aaO();
      boolean var16 = var8.cuY != null;
      if (var12) {
         this.bDz.aa(var7);
         this.bDT.aa(var7);
         this.bDU.aa(var7);
         this.bDV.aa(var7);
         this.bDW.aa(var7);
         this.bDX.aa(var7);
         this.bDY.aa(var7);
         this.bDZ.aa(var7);
         this.bEa.aa(var7);
         this.bEb.aa(var7);
         if (var16) {
            this.bEc.aa(var7);
            this.bEd.aa(var7);
         }
      }

      if (!var11) {
         GlStateManager.KH();
         GlStateManager.i(var15, 0.5F + var15 * 0.5F, var15);
         GlStateManager.j(0.0F, 0.95F * (1.0F - var15), 0.0F);
      }

      this.bDF.aa(var7);
      this.bDG.aa(var7);
      this.bDH.aa(var7);
      this.bDI.aa(var7);
      this.bDJ.aa(var7);
      this.bDK.aa(var7);
      this.bDL.aa(var7);
      this.bDM.aa(var7);
      this.bDN.aa(var7);
      this.bDO.aa(var7);
      this.bDP.aa(var7);
      this.bDQ.aa(var7);
      if (!var11) {
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(var15, var15, var15);
         GlStateManager.j(0.0F, 1.35F * (1.0F - var15), 0.0F);
      }

      this.bDB.aa(var7);
      this.bDC.aa(var7);
      this.bDD.aa(var7);
      this.bDE.aa(var7);
      this.bDy.aa(var7);
      this.bDA.aa(var7);
      if (!var11) {
         GlStateManager.KI();
         GlStateManager.KH();
         float var17 = 0.5F + var15 * var15 * 0.5F;
         GlStateManager.i(var17, var17, var17);
         if (var10 <= 0.0F) {
            GlStateManager.j(0.0F, 1.35F * (1.0F - var15), 0.0F);
         } else {
            GlStateManager.j(0.0F, 0.9F * (1.0F - var15) * var10 + 1.35F * (1.0F - var15) * (1.0F - var10), 0.15F * (1.0F - var15) * var10);
         }
      }

      if (var14) {
         this.bDw.aa(var7);
         this.bDx.aa(var7);
      } else {
         this.bDu.aa(var7);
         this.bDv.aa(var7);
      }

      this.bDr.aa(var7);
      if (!var11) {
         GlStateManager.KI();
      }

      if (var13) {
         this.bDR.aa(var7);
         this.bDS.aa(var7);
      }
   }

   private void a(ag var1, float var2, float var3, float var4) {
      var1.bFd = var2;
      var1.bFe = var3;
      var1.bFf = var4;
   }

   private float f(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      super.a(var1, var2, var3, var4);
      float var5 = this.f(var1.cxZ, var1.cxY, var4);
      float var6 = this.f(var1.cya, var1.pp, var4);
      float var7 = var1.cvj + (var1.po - var1.cvj) * var4;
      float var8 = var6 - var5;
      float var9 = var7 / (180.0F / (float)Math.PI);
      if (var8 > 20.0F) {
         var8 = 20.0F;
      }

      if (var8 < -20.0F) {
         var8 = -20.0F;
      }

      if (var3 > 0.2F) {
         var9 += bt.bB(var2 * 0.4F) * 0.15F * var3;
      }

      net.minecraft.entity.passive.f var10 = (net.minecraft.entity.passive.f)var1;
      float var11 = var10.bk(var4);
      float var12 = var10.bl(var4);
      float var13 = 1.0F - var12;
      float var14 = var10.bm(var4);
      boolean var15 = var10.cJo != 0;
      boolean var16 = var10.abe();
      boolean var17 = var10.cuY != null;
      float var18 = (float)var1.aUE + var4;
      float var19 = bt.bB(var2 * 0.6662F + (float) Math.PI);
      float var20 = var19 * 0.8F * var3;
      this.bDr.bFb = 4.0F;
      this.bDr.bFc = -10.0F;
      this.bDC.bFb = 3.0F;
      this.bDD.bFc = 14.0F;
      this.bDS.bFb = 3.0F;
      this.bDS.bFc = 10.0F;
      this.bDB.bFd = 0.0F;
      this.bDr.bFd = (float) (Math.PI / 6) + var9;
      this.bDr.bFe = var8 / (180.0F / (float)Math.PI);
      this.bDr.bFd = var12 * ((float) (Math.PI / 12) + var9) + var11 * 2.18166F + (1.0F - Math.max(var12, var11)) * this.bDr.bFd;
      this.bDr.bFe = var12 * var8 / (180.0F / (float)Math.PI) + (1.0F - Math.max(var12, var11)) * this.bDr.bFe;
      this.bDr.bFb = var12 * -6.0F + var11 * 11.0F + (1.0F - Math.max(var12, var11)) * this.bDr.bFb;
      this.bDr.bFc = var12 * -1.0F + var11 * -10.0F + (1.0F - Math.max(var12, var11)) * this.bDr.bFc;
      this.bDC.bFb = var12 * 9.0F + var13 * this.bDC.bFb;
      this.bDD.bFc = var12 * 18.0F + var13 * this.bDD.bFc;
      this.bDS.bFb = var12 * 5.5F + var13 * this.bDS.bFb;
      this.bDS.bFc = var12 * 15.0F + var13 * this.bDS.bFc;
      this.bDB.bFd = var12 * -45.0F / (180.0F / (float)Math.PI) + var13 * this.bDB.bFd;
      this.bDu.bFb = this.bDr.bFb;
      this.bDv.bFb = this.bDr.bFb;
      this.bDw.bFb = this.bDr.bFb;
      this.bDx.bFb = this.bDr.bFb;
      this.bDy.bFb = this.bDr.bFb;
      this.bDs.bFb = 0.02F;
      this.bDt.bFb = 0.0F;
      this.bDA.bFb = this.bDr.bFb;
      this.bDu.bFc = this.bDr.bFc;
      this.bDv.bFc = this.bDr.bFc;
      this.bDw.bFc = this.bDr.bFc;
      this.bDx.bFc = this.bDr.bFc;
      this.bDy.bFc = this.bDr.bFc;
      this.bDs.bFc = 0.02F - var14 * 1.0F;
      this.bDt.bFc = 0.0F + var14 * 1.0F;
      this.bDA.bFc = this.bDr.bFc;
      this.bDu.bFd = this.bDr.bFd;
      this.bDv.bFd = this.bDr.bFd;
      this.bDw.bFd = this.bDr.bFd;
      this.bDx.bFd = this.bDr.bFd;
      this.bDy.bFd = this.bDr.bFd;
      this.bDs.bFd = 0.0F - 0.09424778F * var14;
      this.bDt.bFd = 0.0F + (float) (Math.PI / 20) * var14;
      this.bDA.bFd = this.bDr.bFd;
      this.bDu.bFe = this.bDr.bFe;
      this.bDv.bFe = this.bDr.bFe;
      this.bDw.bFe = this.bDr.bFe;
      this.bDx.bFe = this.bDr.bFe;
      this.bDy.bFe = this.bDr.bFe;
      this.bDs.bFe = 0.0F;
      this.bDt.bFe = 0.0F;
      this.bDA.bFe = this.bDr.bFe;
      this.bDR.bFd = var20 / 5.0F;
      this.bDS.bFd = -var20 / 5.0F;
      float var21 = (float) (Math.PI / 2);
      float var22 = (float) (Math.PI * 3.0 / 2.0);
      float var23 = (float) (-Math.PI / 3);
      float var24 = (float) (Math.PI / 12) * var12;
      float var25 = bt.bB(var18 * 0.6F + (float) Math.PI);
      this.bDL.bFb = -2.0F * var12 + 9.0F * var13;
      this.bDL.bFc = -2.0F * var12 + -8.0F * var13;
      this.bDO.bFb = this.bDL.bFb;
      this.bDO.bFc = this.bDL.bFc;
      this.bDG.bFb = this.bDF.bFb + bt.bx((float) (Math.PI / 2) + var24 + var13 * -var19 * 0.5F * var3) * 7.0F;
      this.bDG.bFc = this.bDF.bFc + bt.bB((float) (Math.PI * 3.0 / 2.0) + var24 + var13 * -var19 * 0.5F * var3) * 7.0F;
      this.bDJ.bFb = this.bDI.bFb + bt.bx((float) (Math.PI / 2) + var24 + var13 * var19 * 0.5F * var3) * 7.0F;
      this.bDJ.bFc = this.bDI.bFc + bt.bB((float) (Math.PI * 3.0 / 2.0) + var24 + var13 * var19 * 0.5F * var3) * 7.0F;
      float var26 = ((float) (-Math.PI / 3) + var25) * var12 + var20 * var13;
      float var27 = ((float) (-Math.PI / 3) + -var25) * var12 + -var20 * var13;
      this.bDM.bFb = this.bDL.bFb + bt.bx((float) (Math.PI / 2) + var26) * 7.0F;
      this.bDM.bFc = this.bDL.bFc + bt.bB((float) (Math.PI * 3.0 / 2.0) + var26) * 7.0F;
      this.bDP.bFb = this.bDO.bFb + bt.bx((float) (Math.PI / 2) + var27) * 7.0F;
      this.bDP.bFc = this.bDO.bFc + bt.bB((float) (Math.PI * 3.0 / 2.0) + var27) * 7.0F;
      this.bDF.bFd = var24 + -var19 * 0.5F * var3 * var13;
      this.bDG.bFd = -0.08726646F * var12 + (-var19 * 0.5F * var3 - Math.max(0.0F, var19 * 0.5F * var3)) * var13;
      this.bDH.bFd = this.bDG.bFd;
      this.bDI.bFd = var24 + var19 * 0.5F * var3 * var13;
      this.bDJ.bFd = -0.08726646F * var12 + (var19 * 0.5F * var3 - Math.max(0.0F, -var19 * 0.5F * var3)) * var13;
      this.bDK.bFd = this.bDJ.bFd;
      this.bDL.bFd = var26;
      this.bDM.bFd = (this.bDL.bFd + (float) Math.PI * Math.max(0.0F, 0.2F + var25 * 0.2F)) * var12 + (var20 + Math.max(0.0F, var19 * 0.5F * var3)) * var13;
      this.bDN.bFd = this.bDM.bFd;
      this.bDO.bFd = var27;
      this.bDP.bFd = (this.bDO.bFd + (float) Math.PI * Math.max(0.0F, 0.2F - var25 * 0.2F)) * var12 + (-var20 + Math.max(0.0F, -var19 * 0.5F * var3)) * var13;
      this.bDQ.bFd = this.bDP.bFd;
      this.bDH.bFb = this.bDG.bFb;
      this.bDH.bFc = this.bDG.bFc;
      this.bDK.bFb = this.bDJ.bFb;
      this.bDK.bFc = this.bDJ.bFc;
      this.bDN.bFb = this.bDM.bFb;
      this.bDN.bFc = this.bDM.bFc;
      this.bDQ.bFb = this.bDP.bFb;
      this.bDQ.bFc = this.bDP.bFc;
      if (var16) {
         this.bDT.bFb = var12 * 0.5F + var13 * 2.0F;
         this.bDT.bFc = var12 * 11.0F + var13 * 2.0F;
         this.bDU.bFb = this.bDT.bFb;
         this.bDV.bFb = this.bDT.bFb;
         this.bDW.bFb = this.bDT.bFb;
         this.bDY.bFb = this.bDT.bFb;
         this.bDX.bFb = this.bDT.bFb;
         this.bDZ.bFb = this.bDT.bFb;
         this.bDR.bFb = this.bDS.bFb;
         this.bDU.bFc = this.bDT.bFc;
         this.bDV.bFc = this.bDT.bFc;
         this.bDW.bFc = this.bDT.bFc;
         this.bDY.bFc = this.bDT.bFc;
         this.bDX.bFc = this.bDT.bFc;
         this.bDZ.bFc = this.bDT.bFc;
         this.bDR.bFc = this.bDS.bFc;
         this.bDT.bFd = this.bDB.bFd;
         this.bDU.bFd = this.bDB.bFd;
         this.bDV.bFd = this.bDB.bFd;
         this.bEc.bFb = this.bDr.bFb;
         this.bEd.bFb = this.bDr.bFb;
         this.bDz.bFb = this.bDr.bFb;
         this.bEa.bFb = this.bDr.bFb;
         this.bEb.bFb = this.bDr.bFb;
         this.bEc.bFc = this.bDr.bFc;
         this.bEd.bFc = this.bDr.bFc;
         this.bDz.bFc = this.bDr.bFc;
         this.bEa.bFc = this.bDr.bFc;
         this.bEb.bFc = this.bDr.bFc;
         this.bEc.bFd = var9;
         this.bEd.bFd = var9;
         this.bDz.bFd = this.bDr.bFd;
         this.bEa.bFd = this.bDr.bFd;
         this.bEb.bFd = this.bDr.bFd;
         this.bDz.bFe = this.bDr.bFe;
         this.bEa.bFe = this.bDr.bFe;
         this.bEc.bFe = this.bDr.bFe;
         this.bEb.bFe = this.bDr.bFe;
         this.bEd.bFe = this.bDr.bFe;
         if (var17) {
            this.bDW.bFd = (float) (-Math.PI / 3);
            this.bDX.bFd = (float) (-Math.PI / 3);
            this.bDY.bFd = (float) (-Math.PI / 3);
            this.bDZ.bFd = (float) (-Math.PI / 3);
            this.bDW.bFf = 0.0F;
            this.bDX.bFf = 0.0F;
            this.bDY.bFf = 0.0F;
            this.bDZ.bFf = 0.0F;
         } else {
            this.bDW.bFd = var20 / 3.0F;
            this.bDX.bFd = var20 / 3.0F;
            this.bDY.bFd = var20 / 3.0F;
            this.bDZ.bFd = var20 / 3.0F;
            this.bDW.bFf = var20 / 5.0F;
            this.bDX.bFf = var20 / 5.0F;
            this.bDY.bFf = -var20 / 5.0F;
            this.bDZ.bFf = -var20 / 5.0F;
         }
      }

      var21 = -1.3089F + var3 * 1.5F;
      if (var21 > 0.0F) {
         var21 = 0.0F;
      }

      if (var15) {
         this.bDC.bFe = bt.bB(var18 * 0.7F);
         var21 = 0.0F;
      } else {
         this.bDC.bFe = 0.0F;
      }

      this.bDD.bFe = this.bDC.bFe;
      this.bDE.bFe = this.bDC.bFe;
      this.bDD.bFb = this.bDC.bFb;
      this.bDE.bFb = this.bDC.bFb;
      this.bDD.bFc = this.bDC.bFc;
      this.bDE.bFc = this.bDC.bFc;
      this.bDC.bFd = var21;
      this.bDD.bFd = var21;
      this.bDE.bFd = -0.2618F + var21;
   }
}
