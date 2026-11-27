package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class n extends d {
   public ag bCE;
   public ag bCM;
   public ag bCF;
   public ag bCN;
   public ag bCO;
   public ag bCP;
   public ag bCQ;

   public n() {
      this(0.0F);
   }

   public n(float var1) {
      byte var2 = 6;
      this.bCE = new ag(this, 0, 0);
      this.bCE.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, var1);
      this.bCE.g(0.0F, 6.0F, 0.0F);
      this.bCM = new ag(this, 32, 0);
      this.bCM.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, var1 + 0.5F);
      this.bCM.g(0.0F, 6.0F, 0.0F);
      this.bCF = new ag(this, 16, 16);
      this.bCF.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, var1);
      this.bCF.g(0.0F, 6.0F, 0.0F);
      this.bCN = new ag(this, 0, 16);
      this.bCN.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, var1);
      this.bCN.g(-2.0F, 18.0F, 4.0F);
      this.bCO = new ag(this, 0, 16);
      this.bCO.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, var1);
      this.bCO.g(2.0F, 18.0F, 4.0F);
      this.bCP = new ag(this, 0, 16);
      this.bCP.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, var1);
      this.bCP.g(-2.0F, 18.0F, -4.0F);
      this.bCQ = new ag(this, 0, 16);
      this.bCQ.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, var1);
      this.bCQ.g(2.0F, 18.0F, -4.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bCE.aa(var7);
      this.bCF.aa(var7);
      this.bCN.aa(var7);
      this.bCO.aa(var7);
      this.bCP.aa(var7);
      this.bCQ.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bCE.bFe = var4 / (180.0F / (float)Math.PI);
      this.bCE.bFd = var5 / (180.0F / (float)Math.PI);
      this.bCN.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
      this.bCO.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCP.bFd = bt.bB(var1 * 0.6662F + (float) Math.PI) * 1.4F * var2;
      this.bCQ.bFd = bt.bB(var1 * 0.6662F) * 1.4F * var2;
   }
}
