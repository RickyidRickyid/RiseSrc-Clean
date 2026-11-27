package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.bt;

public class e extends d {
   private final ag bBS;
   private final ag bBT;
   private final ag bBU;
   private final ag bBV;
   private final ag bBW;
   private final ag bBX;

   public e() {
      this.bBQ = 64;
      this.bBR = 64;
      this.bBS = new ag(this, 0, 0);
      this.bBS.a(-3.0F, -3.0F, -3.0F, 6, 6, 6);
      ag var1 = new ag(this, 24, 0);
      var1.a(-4.0F, -6.0F, -2.0F, 3, 4, 1);
      this.bBS.a(var1);
      ag var2 = new ag(this, 24, 0);
      var2.bFi = true;
      var2.a(1.0F, -6.0F, -2.0F, 3, 4, 1);
      this.bBS.a(var2);
      this.bBT = new ag(this, 0, 16);
      this.bBT.a(-3.0F, 4.0F, -3.0F, 6, 12, 6);
      this.bBT.E(0, 34).a(-5.0F, 16.0F, 0.0F, 10, 6, 1);
      this.bBU = new ag(this, 42, 0);
      this.bBU.a(-12.0F, 1.0F, 1.5F, 10, 16, 1);
      this.bBW = new ag(this, 24, 16);
      this.bBW.g(-12.0F, 1.0F, 1.5F);
      this.bBW.a(-8.0F, 1.0F, 0.0F, 8, 12, 1);
      this.bBV = new ag(this, 42, 0);
      this.bBV.bFi = true;
      this.bBV.a(2.0F, 1.0F, 1.5F, 10, 16, 1);
      this.bBX = new ag(this, 24, 16);
      this.bBX.bFi = true;
      this.bBX.g(12.0F, 1.0F, 1.5F);
      this.bBX.a(0.0F, 1.0F, 0.0F, 8, 12, 1);
      this.bBT.a(this.bBU);
      this.bBT.a(this.bBV);
      this.bBU.a(this.bBW);
      this.bBV.a(this.bBX);
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      this.bBS.aa(var7);
      this.bBT.aa(var7);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Entity var7) {
      if (((net.minecraft.entity.passive.c)var7).aaH()) {
         float var8 = 180.0F / (float)Math.PI;
         this.bBS.bFd = var5 / (180.0F / (float)Math.PI);
         this.bBS.bFe = (float) Math.PI - var4 / (180.0F / (float)Math.PI);
         this.bBS.bFf = (float) Math.PI;
         this.bBS.g(0.0F, -2.0F, 0.0F);
         this.bBU.g(-3.0F, 0.0F, 3.0F);
         this.bBV.g(3.0F, 0.0F, 3.0F);
         this.bBT.bFd = (float) Math.PI;
         this.bBU.bFd = (float) (-Math.PI / 20);
         this.bBU.bFe = (float) (-Math.PI * 2.0 / 5.0);
         this.bBW.bFe = -1.7278761F;
         this.bBV.bFd = this.bBU.bFd;
         this.bBV.bFe = -this.bBU.bFe;
         this.bBX.bFe = -this.bBW.bFe;
      } else {
         float var9 = 180.0F / (float)Math.PI;
         this.bBS.bFd = var5 / (180.0F / (float)Math.PI);
         this.bBS.bFe = var4 / (180.0F / (float)Math.PI);
         this.bBS.bFf = 0.0F;
         this.bBS.g(0.0F, 0.0F, 0.0F);
         this.bBU.g(0.0F, 0.0F, 0.0F);
         this.bBV.g(0.0F, 0.0F, 0.0F);
         this.bBT.bFd = (float) (Math.PI / 4) + bt.bB(var3 * 0.1F) * 0.15F;
         this.bBT.bFe = 0.0F;
         this.bBU.bFe = bt.bB(var3 * 1.3F) * (float) Math.PI * 0.25F;
         this.bBV.bFe = -this.bBU.bFe;
         this.bBW.bFe = this.bBU.bFe * 0.5F;
         this.bBX.bFe = -this.bBU.bFe * 0.5F;
      }
   }
}
