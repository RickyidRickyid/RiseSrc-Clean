package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class ao extends d {
   public ag bCF;
   public ag bFO;
   public ag bCE;
   public ag bFP;
   public ag bFQ;

   public ao() {
      float var1 = 4.0F;
      float var2 = 0.0F;
      this.bCE = new ag(this, 0, 0).F(64, 64);
      this.bCE.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, -0.5F);
      this.bCE.g(0.0F, 4.0F, 0.0F);
      this.bFP = new ag(this, 32, 0).F(64, 64);
      this.bFP.a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.bFP.g(0.0F, 6.0F, 0.0F);
      this.bFQ = new ag(this, 32, 0).F(64, 64);
      this.bFQ.a(-1.0F, 0.0F, -1.0F, 12, 2, 2, -0.5F);
      this.bFQ.g(0.0F, 6.0F, 0.0F);
      this.bCF = new ag(this, 0, 16).F(64, 64);
      this.bCF.a(-5.0F, -10.0F, -5.0F, 10, 10, 10, -0.5F);
      this.bCF.g(0.0F, 13.0F, 0.0F);
      this.bFO = new ag(this, 0, 36).F(64, 64);
      this.bFO.a(-6.0F, -12.0F, -6.0F, 12, 12, 12, -0.5F);
      this.bFO.g(0.0F, 24.0F, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bCE.bFe = var4 / (180.0F / (float)Math.PI);
      this.bCE.bFd = var5 / (180.0F / (float)Math.PI);
      this.bCF.bFe = var4 / (180.0F / (float)Math.PI) * 0.25F;
      float var8 = bt.bx(this.bCF.bFe);
      float var9 = bt.bB(this.bCF.bFe);
      this.bFP.bFf = 1.0F;
      this.bFQ.bFf = -1.0F;
      this.bFP.bFe = 0.0F + this.bCF.bFe;
      this.bFQ.bFe = (float) Math.PI + this.bCF.bFe;
      this.bFP.bFa = var9 * 5.0F;
      this.bFP.bFc = -var8 * 5.0F;
      this.bFQ.bFa = -var9 * 5.0F;
      this.bFQ.bFc = var8 * 5.0F;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bCF.aa(var7);
      this.bFO.aa(var7);
      this.bCE.aa(var7);
      this.bFP.aa(var7);
      this.bFQ.aa(var7);
   }
}
