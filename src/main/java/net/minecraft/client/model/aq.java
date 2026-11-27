package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class aq extends d {
   ag bGc;
   ag[] bGd = new ag[8];

   public aq() {
      byte var1 = -16;
      this.bGc = new ag(this, 0, 0);
      this.bGc.a(-6.0F, -8.0F, -6.0F, 12, 16, 12);
      this.bGc.bFb += 8.0F;

      for (int var2 = 0; var2 < this.bGd.length; var2++) {
         this.bGd[var2] = new ag(this, 48, 0);
         double var3 = (double)var2 * Math.PI * 2.0 / (double)this.bGd.length;
         float var5 = (float)Math.cos(var3) * 5.0F;
         float var6 = (float)Math.sin(var3) * 5.0F;
         this.bGd[var2].a(-1.0F, 0.0F, -1.0F, 2, 18, 2);
         this.bGd[var2].bFa = var5;
         this.bGd[var2].bFc = var6;
         this.bGd[var2].bFb = 15.0F;
         var3 = (double)var2 * Math.PI * -2.0 / (double)this.bGd.length + (Math.PI / 2);
         this.bGd[var2].bFe = (float)var3;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      for (ag var11 : this.bGd) {
         var11.bFd = var3;
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bGc.aa(var7);

      for (int var8 = 0; var8 < this.bGd.length; var8++) {
         this.bGd[var8].aa(var7);
      }
   }
}
