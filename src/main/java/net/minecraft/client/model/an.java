package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class an extends d {
   ag bFK;
   ag bFL;
   ag bFM;
   ag bFN;

   public an(int var1) {
      this.bFK = new ag(this, 0, var1);
      this.bFK.a(-4.0F, 16.0F, -4.0F, 8, 8, 8);
      if (var1 > 0) {
         this.bFK = new ag(this, 0, var1);
         this.bFK.a(-3.0F, 17.0F, -3.0F, 6, 6, 6);
         this.bFL = new ag(this, 32, 0);
         this.bFL.a(-3.25F, 18.0F, -3.5F, 2, 2, 2);
         this.bFM = new ag(this, 32, 4);
         this.bFM.a(1.25F, 18.0F, -3.5F, 2, 2, 2);
         this.bFN = new ag(this, 32, 8);
         this.bFN.a(0.0F, 21.0F, -3.5F, 1, 1, 1);
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bFK.aa(var7);
      if (this.bFL != null) {
         this.bFL.aa(var7);
         this.bFM.aa(var7);
         this.bFN.aa(var7);
      }
   }
}
