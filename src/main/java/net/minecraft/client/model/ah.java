package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class ah extends ae {
   private float bFB;

   public ah() {
      super(12, 0.0F);
      this.bCE = new ag(this, 0, 0);
      this.bCE.a(-3.0F, -4.0F, -4.0F, 6, 6, 6, 0.6F);
      this.bCE.g(0.0F, 6.0F, -8.0F);
      this.bCF = new ag(this, 28, 8);
      this.bCF.a(-4.0F, -10.0F, -7.0F, 8, 16, 6, 1.75F);
      this.bCF.g(0.0F, 5.0F, 2.0F);
      float var1 = 0.5F;
      this.bCN = new ag(this, 0, 16);
      this.bCN.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F);
      this.bCN.g(-3.0F, 12.0F, 7.0F);
      this.bCO = new ag(this, 0, 16);
      this.bCO.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F);
      this.bCO.g(3.0F, 12.0F, 7.0F);
      this.bCP = new ag(this, 0, 16);
      this.bCP.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F);
      this.bCP.g(-3.0F, 12.0F, -5.0F);
      this.bCQ = new ag(this, 0, 16);
      this.bCQ.a(-2.0F, 0.0F, -2.0F, 4, 6, 4, 0.5F);
      this.bCQ.g(3.0F, 12.0F, -5.0F);
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      super.a(var1, var2, var3, var4);
      this.bCE.bFb = 6.0F + ((net.minecraft.entity.passive.u)var1).bo(var4) * 9.0F;
      this.bFB = ((net.minecraft.entity.passive.u)var1).bp(var4);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bCE.bFd = this.bFB;
   }
}
