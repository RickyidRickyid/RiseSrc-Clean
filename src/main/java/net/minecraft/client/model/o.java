package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class o extends d {
   private final ag bCR;
   private final ag bCS;
   private final ag bCT;
   private final ag bCU;
   private final ag bCV;
   private final ag bCW;
   private final ag bCX;
   private final ag bCY;
   private final ag bCZ;
   private final ag bDa;
   private final ag bDb;
   private final ag bDc;
   private float kb;

   public o(float var1) {
      this.bBQ = 256;
      this.bBR = 256;
      this.f("body.body", 0, 0);
      this.f("wing.skin", -56, 88);
      this.f("wingtip.skin", -56, 144);
      this.f("rearleg.main", 0, 0);
      this.f("rearfoot.main", 112, 0);
      this.f("rearlegtip.main", 196, 0);
      this.f("head.upperhead", 112, 30);
      this.f("wing.bone", 112, 88);
      this.f("head.upperlip", 176, 44);
      this.f("jaw.jaw", 176, 65);
      this.f("frontleg.main", 112, 104);
      this.f("wingtip.bone", 112, 136);
      this.f("frontfoot.main", 144, 104);
      this.f("neck.box", 192, 104);
      this.f("frontlegtip.main", 226, 138);
      this.f("body.scale", 220, 53);
      this.f("head.scale", 0, 0);
      this.f("neck.scale", 48, 0);
      this.f("head.nostril", 112, 0);
      float var2 = -16.0F;
      this.bCR = new ag(this, "head");
      this.bCR.a("upperlip", -6.0F, -1.0F, -24.0F, 12, 5, 16);
      this.bCR.a("upperhead", -8.0F, -8.0F, -10.0F, 16, 16, 16);
      this.bCR.bFi = true;
      this.bCR.a("scale", -5.0F, -12.0F, -4.0F, 2, 4, 6);
      this.bCR.a("nostril", -5.0F, -3.0F, -22.0F, 2, 2, 4);
      this.bCR.bFi = false;
      this.bCR.a("scale", 3.0F, -12.0F, -4.0F, 2, 4, 6);
      this.bCR.a("nostril", 3.0F, -3.0F, -22.0F, 2, 2, 4);
      this.bCT = new ag(this, "jaw");
      this.bCT.g(0.0F, 4.0F, -8.0F);
      this.bCT.a("jaw", -6.0F, 0.0F, -16.0F, 12, 4, 16);
      this.bCR.a(this.bCT);
      this.bCS = new ag(this, "neck");
      this.bCS.a("box", -5.0F, -5.0F, -5.0F, 10, 10, 10);
      this.bCS.a("scale", -1.0F, -9.0F, -3.0F, 2, 4, 6);
      this.bCU = new ag(this, "body");
      this.bCU.g(0.0F, 4.0F, 8.0F);
      this.bCU.a("body", -12.0F, 0.0F, -16.0F, 24, 24, 64);
      this.bCU.a("scale", -1.0F, -6.0F, -10.0F, 2, 6, 12);
      this.bCU.a("scale", -1.0F, -6.0F, 10.0F, 2, 6, 12);
      this.bCU.a("scale", -1.0F, -6.0F, 30.0F, 2, 6, 12);
      this.bDb = new ag(this, "wing");
      this.bDb.g(-12.0F, 5.0F, 2.0F);
      this.bDb.a("bone", -56.0F, -4.0F, -4.0F, 56, 8, 8);
      this.bDb.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56);
      this.bDc = new ag(this, "wingtip");
      this.bDc.g(-56.0F, 0.0F, 0.0F);
      this.bDc.a("bone", -56.0F, -2.0F, -2.0F, 56, 4, 4);
      this.bDc.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56);
      this.bDb.a(this.bDc);
      this.bCW = new ag(this, "frontleg");
      this.bCW.g(-12.0F, 20.0F, 2.0F);
      this.bCW.a("main", -4.0F, -4.0F, -4.0F, 8, 24, 8);
      this.bCY = new ag(this, "frontlegtip");
      this.bCY.g(0.0F, 20.0F, -1.0F);
      this.bCY.a("main", -3.0F, -1.0F, -3.0F, 6, 24, 6);
      this.bCW.a(this.bCY);
      this.bDa = new ag(this, "frontfoot");
      this.bDa.g(0.0F, 23.0F, 0.0F);
      this.bDa.a("main", -4.0F, 0.0F, -12.0F, 8, 4, 16);
      this.bCY.a(this.bDa);
      this.bCV = new ag(this, "rearleg");
      this.bCV.g(-16.0F, 16.0F, 42.0F);
      this.bCV.a("main", -8.0F, -4.0F, -8.0F, 16, 32, 16);
      this.bCX = new ag(this, "rearlegtip");
      this.bCX.g(0.0F, 32.0F, -4.0F);
      this.bCX.a("main", -6.0F, -2.0F, 0.0F, 12, 32, 12);
      this.bCV.a(this.bCX);
      this.bCZ = new ag(this, "rearfoot");
      this.bCZ.g(0.0F, 31.0F, 4.0F);
      this.bCZ.a("main", -9.0F, 0.0F, -20.0F, 18, 6, 24);
      this.bCX.a(this.bCZ);
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      this.kb = var4;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      GlStateManager.KH();
      net.minecraft.entity.boss.b var8 = (net.minecraft.entity.boss.b)var1;
      float var9 = var8.cEC + (var8.cED - var8.cEC) * this.kb;
      this.bCT.bFd = (float)(Math.sin((double)(var9 * (float) Math.PI * 2.0F)) + 1.0) * 0.2F;
      float var10 = (float)(Math.sin((double)(var9 * (float) Math.PI * 2.0F - 1.0F)) + 1.0);
      var10 = (var10 * var10 * 1.0F + var10 * 2.0F) * 0.05F;
      GlStateManager.j(0.0F, var10 - 2.0F, -3.0F);
      GlStateManager.d(var10 * 2.0F, 1.0F, 0.0F, 0.0F);
      float var11 = -30.0F;
      float var12 = 0.0F;
      float var13 = 1.5F;
      double[] var14 = var8.g(6, this.kb);
      float var15 = this.am(var8.g(5, this.kb)[0] - var8.g(10, this.kb)[0]);
      float var16 = this.am(var8.g(5, this.kb)[0] + (double)(var15 / 2.0F));
      var11 += 2.0F;
      float var17 = var9 * (float) Math.PI * 2.0F;
      var11 = 20.0F;
      float var18 = -12.0F;

      for (int var19 = 0; var19 < 5; var19++) {
         double[] var20 = var8.g(5 - var19, this.kb);
         float var21 = (float)Math.cos((double)((float)var19 * 0.45F + var17)) * 0.15F;
         this.bCS.bFe = this.am(var20[0] - var14[0]) * (float) Math.PI / 180.0F * 1.5F;
         this.bCS.bFd = var21 + (float)(var20[1] - var14[1]) * (float) Math.PI / 180.0F * 1.5F * 5.0F;
         this.bCS.bFf = -this.am(var20[0] - (double)var16) * (float) Math.PI / 180.0F * 1.5F;
         this.bCS.bFb = var11;
         this.bCS.bFc = var18;
         this.bCS.bFa = var12;
         var11 = (float)((double)var11 + Math.sin((double)this.bCS.bFd) * 10.0);
         var18 = (float)((double)var18 - Math.cos((double)this.bCS.bFe) * Math.cos((double)this.bCS.bFd) * 10.0);
         var12 = (float)((double)var12 - Math.sin((double)this.bCS.bFe) * Math.cos((double)this.bCS.bFd) * 10.0);
         this.bCS.aa(var7);
      }

      this.bCR.bFb = var11;
      this.bCR.bFc = var18;
      this.bCR.bFa = var12;
      double[] var30 = var8.g(0, this.kb);
      this.bCR.bFe = this.am(var30[0] - var14[0]) * (float) Math.PI / 180.0F * 1.0F;
      this.bCR.bFf = -this.am(var30[0] - (double)var16) * (float) Math.PI / 180.0F * 1.0F;
      this.bCR.aa(var7);
      GlStateManager.KH();
      GlStateManager.j(0.0F, 1.0F, 0.0F);
      GlStateManager.d(-var15 * 1.5F * 1.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.j(0.0F, -1.0F, 0.0F);
      this.bCU.bFf = 0.0F;
      this.bCU.aa(var7);

      for (int var32 = 0; var32 < 2; var32++) {
         GlStateManager.Kt();
         float var34 = var9 * (float) Math.PI * 2.0F;
         this.bDb.bFd = 0.125F - (float)Math.cos((double)var34) * 0.2F;
         this.bDb.bFe = 0.25F;
         this.bDb.bFf = (float)(Math.sin((double)var34) + 0.125) * 0.8F;
         this.bDc.bFf = -((float)(Math.sin((double)(var34 + 2.0F)) + 0.5)) * 0.75F;
         this.bCV.bFd = 1.0F + var10 * 0.1F;
         this.bCX.bFd = 0.5F + var10 * 0.1F;
         this.bCZ.bFd = 0.75F + var10 * 0.1F;
         this.bCW.bFd = 1.3F + var10 * 0.1F;
         this.bCY.bFd = -0.5F - var10 * 0.1F;
         this.bDa.bFd = 0.75F + var10 * 0.1F;
         this.bDb.aa(var7);
         this.bCW.aa(var7);
         this.bCV.aa(var7);
         GlStateManager.i(-1.0F, 1.0F, 1.0F);
         if (var32 == 0) {
            GlStateManager.cL(1028);
         }
      }

      GlStateManager.KI();
      GlStateManager.cL(1029);
      GlStateManager.Ku();
      float var33 = -((float)Math.sin((double)(var9 * (float) Math.PI * 2.0F))) * 0.0F;
      var17 = var9 * (float) Math.PI * 2.0F;
      var11 = 10.0F;
      var18 = 60.0F;
      var12 = 0.0F;
      var14 = var8.g(11, this.kb);

      for (int var35 = 0; var35 < 12; var35++) {
         var30 = var8.g(12 + var35, this.kb);
         var33 = (float)((double)var33 + Math.sin((double)((float)var35 * 0.45F + var17)) * 0.05F);
         this.bCS.bFe = (this.am(var30[0] - var14[0]) * 1.5F + 180.0F) * (float) Math.PI / 180.0F;
         this.bCS.bFd = var33 + (float)(var30[1] - var14[1]) * (float) Math.PI / 180.0F * 1.5F * 5.0F;
         this.bCS.bFf = this.am(var30[0] - (double)var16) * (float) Math.PI / 180.0F * 1.5F;
         this.bCS.bFb = var11;
         this.bCS.bFc = var18;
         this.bCS.bFa = var12;
         var11 = (float)((double)var11 + Math.sin((double)this.bCS.bFd) * 10.0);
         var18 = (float)((double)var18 - Math.cos((double)this.bCS.bFe) * Math.cos((double)this.bCS.bFd) * 10.0);
         var12 = (float)((double)var12 - Math.sin((double)this.bCS.bFe) * Math.cos((double)this.bCS.bFd) * 10.0);
         this.bCS.aa(var7);
      }

      GlStateManager.KI();
   }

   private float am(double var1) {
      while (var1 >= 180.0) {
         var1 -= 360.0;
      }

      while (var1 < -180.0) {
         var1 += 360.0;
      }

      return (float)var1;
   }
}
