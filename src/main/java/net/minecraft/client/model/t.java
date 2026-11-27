package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;

public class t extends d {
   private final ag bDn;
   private final ag bDo;
   private final ag[] bDp;
   private final ag[] bDq;

   public t() {
      this.bBQ = 64;
      this.bBR = 64;
      this.bDp = new ag[12];
      this.bDn = new ag(this);
      this.bDn.E(0, 0).a(-6.0F, 10.0F, -8.0F, 12, 12, 16);
      this.bDn.E(0, 28).a(-8.0F, 10.0F, -6.0F, 2, 12, 12);
      this.bDn.E(0, 28).a(6.0F, 10.0F, -6.0F, 2, 12, 12, true);
      this.bDn.E(16, 40).a(-6.0F, 8.0F, -6.0F, 12, 2, 12);
      this.bDn.E(16, 40).a(-6.0F, 22.0F, -6.0F, 12, 2, 12);

      for (int var1 = 0; var1 < this.bDp.length; var1++) {
         this.bDp[var1] = new ag(this, 0, 0);
         this.bDp[var1].a(-1.0F, -4.5F, -1.0F, 2, 9, 2);
         this.bDn.a(this.bDp[var1]);
      }

      this.bDo = new ag(this, 8, 0);
      this.bDo.a(-1.0F, 15.0F, 0.0F, 2, 2, 1);
      this.bDn.a(this.bDo);
      this.bDq = new ag[3];
      this.bDq[0] = new ag(this, 40, 0);
      this.bDq[0].a(-2.0F, 14.0F, 7.0F, 4, 4, 8);
      this.bDq[1] = new ag(this, 0, 54);
      this.bDq[1].a(0.0F, 14.0F, 0.0F, 3, 3, 7);
      this.bDq[2] = new ag(this);
      this.bDq[2].E(41, 32).a(0.0F, 14.0F, 0.0F, 2, 2, 6);
      this.bDq[2].E(25, 19).a(1.0F, 10.5F, 3.0F, 1, 9, 9);
      this.bDn.a(this.bDq[0]);
      this.bDq[0].a(this.bDq[1]);
      this.bDq[1].a(this.bDq[2]);
   }

   public int HM() {
      return 54;
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bDn.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      net.minecraft.entity.monster.r var8 = (net.minecraft.entity.monster.r)var7;
      float var9 = var3 - (float)var8.aUE;
      this.bDn.bFe = var4 / (180.0F / (float)Math.PI);
      this.bDn.bFd = var5 / (180.0F / (float)Math.PI);
      float[] var10 = new float[]{1.75F, 0.25F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.25F, 0.75F, 0.0F, 0.0F};
      float[] var11 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.25F, 1.75F, 1.25F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F};
      float[] var12 = new float[]{0.0F, 0.0F, 0.25F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F, 1.25F};
      float[] var13 = new float[]{0.0F, 0.0F, 8.0F, -8.0F, -8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F, 8.0F, -8.0F};
      float[] var14 = new float[]{-8.0F, -8.0F, -8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 8.0F, 8.0F, 8.0F, 8.0F};
      float[] var15 = new float[]{8.0F, -8.0F, 0.0F, 0.0F, -8.0F, -8.0F, 8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F};
      float var16 = (1.0F - var8.bh(var9)) * 0.55F;

      for (int var17 = 0; var17 < 12; var17++) {
         this.bDp[var17].bFd = (float) Math.PI * var10[var17];
         this.bDp[var17].bFe = (float) Math.PI * var11[var17];
         this.bDp[var17].bFf = (float) Math.PI * var12[var17];
         this.bDp[var17].bFa = var13[var17] * (1.0F + bt.bB(var3 * 1.5F + (float)var17) * 0.01F - var16);
         this.bDp[var17].bFb = 16.0F + var14[var17] * (1.0F + bt.bB(var3 * 1.5F + (float)var17) * 0.01F - var16);
         this.bDp[var17].bFc = var15[var17] * (1.0F + bt.bB(var3 * 1.5F + (float)var17) * 0.01F - var16);
      }

      this.bDo.bFc = -8.25F;
      Object var26 = net.minecraft.client.d.BL().Co();
      if (var8.aac()) {
         var26 = var8.aad();
      }

      if (var26 != null) {
         Vec3 var18 = ((Entity)var26).aQ(0.0F);
         Vec3 var19 = var7.aQ(0.0F);
         double var20 = var18.dDX - var19.dDX;
         if (var20 > 0.0) {
            this.bDo.bFb = 0.0F;
         } else {
            this.bDo.bFb = 1.0F;
         }

         Vec3 var22 = var7.O(0.0F);
         var22 = new Vec3(var22.dDW, 0.0, var22.dDY);
         Vec3 var23 = new Vec3(var19.dDW - var18.dDW, 0.0, var19.dDY - var18.dDY).auD().bP((float) (Math.PI / 2));
         double var24 = var22.t(var23);
         this.bDo.bFa = bt.bK((float)Math.abs(var24)) * 2.0F * (float)Math.signum(var24);
      }

      this.bDo.bFj = true;
      float var27 = var8.bg(var9);
      this.bDq[0].bFe = bt.bx(var27) * (float) Math.PI * 0.05F;
      this.bDq[1].bFe = bt.bx(var27) * (float) Math.PI * 0.1F;
      this.bDq[1].bFa = -1.5F;
      this.bDq[1].bFb = 0.5F;
      this.bDq[1].bFc = 14.0F;
      this.bDq[2].bFe = bt.bx(var27) * (float) Math.PI * 0.15F;
      this.bDq[2].bFa = 0.5F;
      this.bDq[2].bFb = 0.5F;
      this.bDq[2].bFc = 6.0F;
   }
}
