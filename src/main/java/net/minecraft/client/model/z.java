package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class z extends d {
   ag[] bEm = new ag[8];
   ag bEn;

   public z() {
      for (int var1 = 0; var1 < this.bEm.length; var1++) {
         byte var2 = 0;
         int var3 = var1;
         if (var1 == 2) {
            var2 = 24;
            var3 = 10;
         } else if (var1 == 3) {
            var2 = 24;
            var3 = 19;
         }

         this.bEm[var1] = new ag(this, var2, var3);
         this.bEm[var1].a(-4.0F, (float)(16 + var1), -4.0F, 8, 1, 8);
      }

      this.bEn = new ag(this, 0, 16);
      this.bEn.a(-2.0F, 18.0F, -2.0F, 4, 4, 4);
   }

   @Override
   public void a(EntityLivingBase var1, float var2, float var3, float var4) {
      net.minecraft.entity.monster.z var5 = (net.minecraft.entity.monster.z)var1;
      float var6 = var5.cIp + (var5.cIo - var5.cIp) * var4;
      if (var6 < 0.0F) {
         var6 = 0.0F;
      }

      for (int var7 = 0; var7 < this.bEm.length; var7++) {
         this.bEm[var7].bFb = (float)(-(4 - var7)) * var6 * 1.7F;
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bEn.aa(var7);

      for (int var8 = 0; var8 < this.bEm.length; var8++) {
         this.bEm[var8].aa(var7);
      }
   }
}
