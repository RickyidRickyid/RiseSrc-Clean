package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class ap extends d {
   public ag bFR;
   public ag bFS;
   public ag bFT;
   public ag bFU;
   public ag bFV;
   public ag bFW;
   public ag bFX;
   public ag bFY;
   public ag bFZ;
   public ag bGa;
   public ag bGb;

   public ap() {
      float var1 = 0.0F;
      byte var2 = 15;
      this.bFR = new ag(this, 32, 4);
      this.bFR.a(-4.0F, -4.0F, -8.0F, 8, 8, 8, 0.0F);
      this.bFR.g(0.0F, 15.0F, -3.0F);
      this.bFS = new ag(this, 0, 0);
      this.bFS.a(-3.0F, -3.0F, -3.0F, 6, 6, 6, 0.0F);
      this.bFS.g(0.0F, 15.0F, 0.0F);
      this.bFT = new ag(this, 0, 12);
      this.bFT.a(-5.0F, -4.0F, -6.0F, 10, 8, 12, 0.0F);
      this.bFT.g(0.0F, 15.0F, 9.0F);
      this.bFU = new ag(this, 18, 0);
      this.bFU.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFU.g(-4.0F, 15.0F, 2.0F);
      this.bFV = new ag(this, 18, 0);
      this.bFV.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFV.g(4.0F, 15.0F, 2.0F);
      this.bFW = new ag(this, 18, 0);
      this.bFW.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFW.g(-4.0F, 15.0F, 1.0F);
      this.bFX = new ag(this, 18, 0);
      this.bFX.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFX.g(4.0F, 15.0F, 1.0F);
      this.bFY = new ag(this, 18, 0);
      this.bFY.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFY.g(-4.0F, 15.0F, 0.0F);
      this.bFZ = new ag(this, 18, 0);
      this.bFZ.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bFZ.g(4.0F, 15.0F, 0.0F);
      this.bGa = new ag(this, 18, 0);
      this.bGa.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bGa.g(-4.0F, 15.0F, -1.0F);
      this.bGb = new ag(this, 18, 0);
      this.bGb.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, 0.0F);
      this.bGb.g(4.0F, 15.0F, -1.0F);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bFR.aa(var7);
      this.bFS.aa(var7);
      this.bFT.aa(var7);
      this.bFU.aa(var7);
      this.bFV.aa(var7);
      this.bFW.aa(var7);
      this.bFX.aa(var7);
      this.bFY.aa(var7);
      this.bFZ.aa(var7);
      this.bGa.aa(var7);
      this.bGb.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      this.bFR.bFe = var4 / (180.0F / (float)Math.PI);
      this.bFR.bFd = var5 / (180.0F / (float)Math.PI);
      float var8 = (float) (Math.PI / 4);
      this.bFU.bFf = (float) (-Math.PI / 4);
      this.bFV.bFf = (float) (Math.PI / 4);
      this.bFW.bFf = -0.58119464F;
      this.bFX.bFf = 0.58119464F;
      this.bFY.bFf = -0.58119464F;
      this.bFZ.bFf = 0.58119464F;
      this.bGa.bFf = (float) (-Math.PI / 4);
      this.bGb.bFf = (float) (Math.PI / 4);
      float var9 = -0.0F;
      float var10 = (float) (Math.PI / 8);
      this.bFU.bFe = (float) (Math.PI / 4);
      this.bFV.bFe = (float) (-Math.PI / 4);
      this.bFW.bFe = (float) (Math.PI / 8);
      this.bFX.bFe = (float) (-Math.PI / 8);
      this.bFY.bFe = (float) (-Math.PI / 8);
      this.bFZ.bFe = (float) (Math.PI / 8);
      this.bGa.bFe = (float) (-Math.PI / 4);
      this.bGb.bFe = (float) (Math.PI / 4);
      float var11 = -(bt.bB(var1 * 0.6662F * 2.0F + 0.0F) * 0.4F) * var2;
      float var12 = -(bt.bB(var1 * 0.6662F * 2.0F + (float) Math.PI) * 0.4F) * var2;
      float var13 = -(bt.bB(var1 * 0.6662F * 2.0F + (float) (Math.PI / 2)) * 0.4F) * var2;
      float var14 = -(bt.bB(var1 * 0.6662F * 2.0F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * var2;
      float var15 = Math.abs(bt.bx(var1 * 0.6662F + 0.0F) * 0.4F) * var2;
      float var16 = Math.abs(bt.bx(var1 * 0.6662F + (float) Math.PI) * 0.4F) * var2;
      float var17 = Math.abs(bt.bx(var1 * 0.6662F + (float) (Math.PI / 2)) * 0.4F) * var2;
      float var18 = Math.abs(bt.bx(var1 * 0.6662F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * var2;
      this.bFU.bFe += var11;
      this.bFV.bFe += -var11;
      this.bFW.bFe += var12;
      this.bFX.bFe += -var12;
      this.bFY.bFe += var13;
      this.bFZ.bFe += -var13;
      this.bGa.bFe += var14;
      this.bGb.bFe += -var14;
      this.bFU.bFf += var15;
      this.bFV.bFf += -var15;
      this.bFW.bFf += var16;
      this.bFX.bFf += -var16;
      this.bFY.bFf += var17;
      this.bFZ.bFf += -var17;
      this.bGa.bFf += var18;
      this.bGb.bFf += -var18;
   }
}
