package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class aa extends d {
   public ag[] bEo = new ag[7];

   public aa() {
      this.bEo[0] = new ag(this, 0, 10);
      this.bEo[1] = new ag(this, 0, 0);
      this.bEo[2] = new ag(this, 0, 0);
      this.bEo[3] = new ag(this, 0, 0);
      this.bEo[4] = new ag(this, 0, 0);
      this.bEo[5] = new ag(this, 44, 10);
      byte var1 = 20;
      byte var2 = 8;
      byte var3 = 16;
      byte var4 = 4;
      this.bEo[0].a(-10.0F, -8.0F, -1.0F, 20, 16, 2, 0.0F);
      this.bEo[0].g(0.0F, 4.0F, 0.0F);
      this.bEo[5].a(-9.0F, -7.0F, -1.0F, 18, 14, 1, 0.0F);
      this.bEo[5].g(0.0F, 4.0F, 0.0F);
      this.bEo[1].a(-8.0F, -9.0F, -1.0F, 16, 8, 2, 0.0F);
      this.bEo[1].g(-9.0F, 4.0F, 0.0F);
      this.bEo[2].a(-8.0F, -9.0F, -1.0F, 16, 8, 2, 0.0F);
      this.bEo[2].g(9.0F, 4.0F, 0.0F);
      this.bEo[3].a(-8.0F, -9.0F, -1.0F, 16, 8, 2, 0.0F);
      this.bEo[3].g(0.0F, 4.0F, -7.0F);
      this.bEo[4].a(-8.0F, -9.0F, -1.0F, 16, 8, 2, 0.0F);
      this.bEo[4].g(0.0F, 4.0F, 7.0F);
      this.bEo[0].bFd = (float) (Math.PI / 2);
      this.bEo[1].bFe = (float) (Math.PI * 3.0 / 2.0);
      this.bEo[2].bFe = (float) (Math.PI / 2);
      this.bEo[3].bFe = (float) Math.PI;
      this.bEo[5].bFd = (float) (-Math.PI / 2);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.bEo[5].bFb = 4.0F - var4;

      for (int var8 = 0; var8 < 6; var8++) {
         this.bEo[var8].aa(var7);
      }
   }
}
