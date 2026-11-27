package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class r extends f {
   public boolean bDk;
   public boolean bDl;

   public r(float var1) {
      super(0.0F, -14.0F, 64, 32);
      float var2 = -14.0F;
      this.bBZ = new ag(this, 0, 16);
      this.bBZ.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, var1 - 0.5F);
      this.bBZ.g(0.0F, -14.0F, 0.0F);
      this.bCa = new ag(this, 32, 16);
      this.bCa.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, var1);
      this.bCa.g(0.0F, -14.0F, 0.0F);
      this.bCb = new ag(this, 56, 0);
      this.bCb.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, var1);
      this.bCb.g(-3.0F, -12.0F, 0.0F);
      this.bCc = new ag(this, 56, 0);
      this.bCc.bFi = true;
      this.bCc.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, var1);
      this.bCc.g(5.0F, -12.0F, 0.0F);
      this.bCd = new ag(this, 56, 0);
      this.bCd.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, var1);
      this.bCd.g(-2.0F, -2.0F, 0.0F);
      this.bCe = new ag(this, 56, 0);
      this.bCe.bFi = true;
      this.bCe.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, var1);
      this.bCe.g(2.0F, -2.0F, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      super.a(var1, var2, var3, var4, var5, var6, var7);
      this.bBY.bFj = true;
      float var8 = -14.0F;
      this.bCa.bFd = 0.0F;
      this.bCa.bFb = -14.0F;
      this.bCa.bFc = -0.0F;
      this.bCd.bFd -= 0.0F;
      this.bCe.bFd -= 0.0F;
      this.bCb.bFd = (float)((double)this.bCb.bFd * 0.5);
      this.bCc.bFd = (float)((double)this.bCc.bFd * 0.5);
      this.bCd.bFd = (float)((double)this.bCd.bFd * 0.5);
      this.bCe.bFd = (float)((double)this.bCe.bFd * 0.5);
      float var9 = 0.4F;
      if (this.bCb.bFd > 0.4F) {
         this.bCb.bFd = 0.4F;
      }

      if (this.bCc.bFd > 0.4F) {
         this.bCc.bFd = 0.4F;
      }

      if (this.bCb.bFd < -0.4F) {
         this.bCb.bFd = -0.4F;
      }

      if (this.bCc.bFd < -0.4F) {
         this.bCc.bFd = -0.4F;
      }

      if (this.bCd.bFd > 0.4F) {
         this.bCd.bFd = 0.4F;
      }

      if (this.bCe.bFd > 0.4F) {
         this.bCe.bFd = 0.4F;
      }

      if (this.bCd.bFd < -0.4F) {
         this.bCd.bFd = -0.4F;
      }

      if (this.bCe.bFd < -0.4F) {
         this.bCe.bFd = -0.4F;
      }

      if (this.bDk) {
         this.bCb.bFd = -0.5F;
         this.bCc.bFd = -0.5F;
         this.bCb.bFf = 0.05F;
         this.bCc.bFf = -0.05F;
      }

      this.bCb.bFc = 0.0F;
      this.bCc.bFc = 0.0F;
      this.bCd.bFc = 0.0F;
      this.bCe.bFc = 0.0F;
      this.bCd.bFb = -5.0F;
      this.bCe.bFb = -5.0F;
      this.bBY.bFc = -0.0F;
      this.bBY.bFb = -13.0F;
      this.bBZ.bFa = this.bBY.bFa;
      this.bBZ.bFb = this.bBY.bFb;
      this.bBZ.bFc = this.bBY.bFc;
      this.bBZ.bFd = this.bBY.bFd;
      this.bBZ.bFe = this.bBY.bFe;
      this.bBZ.bFf = this.bBY.bFf;
      if (this.bDl) {
         float var10 = 1.0F;
         this.bBY.bFb -= 5.0F;
      }
   }
}
