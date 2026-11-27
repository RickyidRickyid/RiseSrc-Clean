package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class h extends d {
   public ag[] bCk = new ag[5];

   public h() {
      this.bCk[0] = new ag(this, 0, 8);
      this.bCk[1] = new ag(this, 0, 0);
      this.bCk[2] = new ag(this, 0, 0);
      this.bCk[3] = new ag(this, 0, 0);
      this.bCk[4] = new ag(this, 0, 0);
      byte var1 = 24;
      byte var2 = 6;
      byte var3 = 20;
      byte var4 = 4;
      this.bCk[0].a(-12.0F, -8.0F, -3.0F, 24, 16, 4, 0.0F);
      this.bCk[0].g(0.0F, 4.0F, 0.0F);
      this.bCk[1].a(-10.0F, -7.0F, -1.0F, 20, 6, 2, 0.0F);
      this.bCk[1].g(-11.0F, 4.0F, 0.0F);
      this.bCk[2].a(-10.0F, -7.0F, -1.0F, 20, 6, 2, 0.0F);
      this.bCk[2].g(11.0F, 4.0F, 0.0F);
      this.bCk[3].a(-10.0F, -7.0F, -1.0F, 20, 6, 2, 0.0F);
      this.bCk[3].g(0.0F, 4.0F, -9.0F);
      this.bCk[4].a(-10.0F, -7.0F, -1.0F, 20, 6, 2, 0.0F);
      this.bCk[4].g(0.0F, 4.0F, 9.0F);
      this.bCk[0].bFd = (float) (Math.PI / 2);
      this.bCk[1].bFe = (float) (Math.PI * 3.0 / 2.0);
      this.bCk[2].bFe = (float) (Math.PI / 2);
      this.bCk[3].bFe = (float) Math.PI;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      for (int var8 = 0; var8 < 5; var8++) {
         this.bCk[var8].aa(var7);
      }
   }
}
