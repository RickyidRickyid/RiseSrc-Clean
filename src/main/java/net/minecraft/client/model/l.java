package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class l extends d {
   public ag bCE;
   public ag bCF;
   public ag bCG;
   public ag bCH;
   public ag bCI;
   public ag bCJ;
   public ag bCK;
   public ag bCL;

   public l() {
      byte var1 = 16;
      this.bCE = new ag(this, 0, 0);
      this.bCE.a(-2.0F, -6.0F, -2.0F, 4, 6, 3, 0.0F);
      this.bCE.g(0.0F, 15.0F, -4.0F);
      this.bCK = new ag(this, 14, 0);
      this.bCK.a(-2.0F, -4.0F, -4.0F, 4, 2, 2, 0.0F);
      this.bCK.g(0.0F, 15.0F, -4.0F);
      this.bCL = new ag(this, 14, 4);
      this.bCL.a(-1.0F, -2.0F, -3.0F, 2, 2, 2, 0.0F);
      this.bCL.g(0.0F, 15.0F, -4.0F);
      this.bCF = new ag(this, 0, 9);
      this.bCF.a(-3.0F, -4.0F, -3.0F, 6, 8, 6, 0.0F);
      this.bCF.g(0.0F, 16.0F, 0.0F);
      this.bCG = new ag(this, 26, 0);
      this.bCG.a(-1.0F, 0.0F, -3.0F, 3, 5, 3);
      this.bCG.g(-2.0F, 19.0F, 1.0F);
      this.bCH = new ag(this, 26, 0);
      this.bCH.a(-1.0F, 0.0F, -3.0F, 3, 5, 3);
      this.bCH.g(1.0F, 19.0F, 1.0F);
      this.bCI = new ag(this, 24, 13);
      this.bCI.a(0.0F, 0.0F, -3.0F, 1, 4, 6);
      this.bCI.g(-4.0F, 13.0F, 0.0F);
      this.bCJ = new ag(this, 24, 13);
      this.bCJ.a(-1.0F, 0.0F, -3.0F, 1, 4, 6);
      this.bCJ.g(4.0F, 13.0F, 0.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.KH();
         GlStateManager.j(0.0F, 5.0F * var7, 2.0F * var7);
         this.bCE.aa(var7);
         this.bCK.aa(var7);
         this.bCL.aa(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bCF.aa(var7);
         this.bCG.aa(var7);
         this.bCH.aa(var7);
         this.bCI.aa(var7);
         this.bCJ.aa(var7);
         GlStateManager.KI();
      } else {
         this.bCE.aa(var7);
         this.bCK.aa(var7);
         this.bCL.aa(var7);
         this.bCF.aa(var7);
         this.bCG.aa(var7);
         this.bCH.aa(var7);
         this.bCI.aa(var7);
         this.bCJ.aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bCE.bFd = var5 / (180.0F / (float)Math.PI);
      this.bCE.bFe = var4 / (180.0F / (float)Math.PI);
      this.bCK.bFd = this.bCE.bFd;
      this.bCK.bFe = this.bCE.bFe;
      this.bCL.bFd = this.bCE.bFd;
      this.bCL.bFe = this.bCE.bFe;
      this.bCF.bFd = (float) (Math.PI / 2);
      this.bCG.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
      this.bCH.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCI.bFf = var3;
      this.bCJ.bFf = -var3;
   }
}
