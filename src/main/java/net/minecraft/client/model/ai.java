package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class ai extends ae {
   private float bFB;

   public ai() {
      super(12, 0.0F);
      this.bCE = new ag(this, 0, 0);
      this.bCE.a(-3.0F, -4.0F, -6.0F, 6, 6, 8, 0.0F);
      this.bCE.g(0.0F, 6.0F, -8.0F);
      this.bCF = new ag(this, 28, 8);
      this.bCF.a(-4.0F, -10.0F, -7.0F, 8, 16, 6, 0.0F);
      this.bCF.g(0.0F, 5.0F, 2.0F);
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
