package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class ae extends d {
   public ag bCE = new ag(this, 0, 0);
   public ag bCF;
   public ag bCN;
   public ag bCO;
   public ag bCP;
   public ag bCQ;
   protected float bEG = 8.0F;
   protected float bEH = 4.0F;

   public ae(int var1, float var2) {
      this.bCE.a(-4.0F, -4.0F, -8.0F, 8, 8, 8, var2);
      this.bCE.g(0.0F, (float)(18 - var1), -6.0F);
      this.bCF = new ag(this, 28, 8);
      this.bCF.a(-5.0F, -10.0F, -7.0F, 10, 16, 8, var2);
      this.bCF.g(0.0F, (float)(17 - var1), 2.0F);
      this.bCN = new ag(this, 0, 16);
      this.bCN.a(-2.0F, 0.0F, -2.0F, 4, var1, 4, var2);
      this.bCN.g(-3.0F, (float)(24 - var1), 7.0F);
      this.bCO = new ag(this, 0, 16);
      this.bCO.a(-2.0F, 0.0F, -2.0F, 4, var1, 4, var2);
      this.bCO.g(3.0F, (float)(24 - var1), 7.0F);
      this.bCP = new ag(this, 0, 16);
      this.bCP.a(-2.0F, 0.0F, -2.0F, 4, var1, 4, var2);
      this.bCP.g(-3.0F, (float)(24 - var1), -5.0F);
      this.bCQ = new ag(this, 0, 16);
      this.bCQ.a(-2.0F, 0.0F, -2.0F, 4, var1, 4, var2);
      this.bCQ.g(3.0F, (float)(24 - var1), -5.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      if (this.bBN) {
         float var8 = 2.0F;
         GlStateManager.KH();
         GlStateManager.j(0.0F, this.bEG * var7, this.bEH * var7);
         this.bCE.aa(var7);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.i(0.5F, 0.5F, 0.5F);
         GlStateManager.j(0.0F, 24.0F * var7, 0.0F);
         this.bCF.aa(var7);
         this.bCN.aa(var7);
         this.bCO.aa(var7);
         this.bCP.aa(var7);
         this.bCQ.aa(var7);
         GlStateManager.KI();
      } else {
         this.bCE.aa(var7);
         this.bCF.aa(var7);
         this.bCN.aa(var7);
         this.bCO.aa(var7);
         this.bCP.aa(var7);
         this.bCQ.aa(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      float var8 = 180.0F / (float)Math.PI;
      this.bCE.bFd = var5 / (180.0F / (float)Math.PI);
      this.bCE.bFe = var4 / (180.0F / (float)Math.PI);
      this.bCF.bFd = (float) (Math.PI / 2);
      this.bCN.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
      this.bCO.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCP.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCQ.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
   }
}
