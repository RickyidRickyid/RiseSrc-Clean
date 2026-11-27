package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class ai extends ae {
   private final int bJM = 160;
   private boolean bJN;
   private boolean bJO;
   private final c bJP;
   private float bJQ;
   private float bJR;
   private float bJS;
   private boolean bJT;

   public ai(World var1, double var2, double var4, double var6, double var8, double var10, double var12, c var14) {
      super(var1, var2, var4, var6);
      this.uf = var8;
      this.ug = var10;
      this.uh = var12;
      this.bJP = var14;
      this.bJC *= 0.75F;
      this.bJB = 48 + this.tc.nextInt(12);
      this.cvK = false;
   }

   public void am(boolean var1) {
      this.bJN = var1;
   }

   public void an(boolean var1) {
      this.bJO = var1;
   }

   public void cu(int var1) {
      float var2 = (float)((var1 & 0xFF0000) >> 16) / 255.0F;
      float var3 = (float)((var1 & 0xFF00) >> 8) / 255.0F;
      float var4 = (float)((var1 & 0xFF) >> 0) / 255.0F;
      float var5 = 1.0F;
      this.h(var2 * 1.0F, var3 * 1.0F, var4 * 1.0F);
   }

   public void cv(int var1) {
      this.bJQ = (float)((var1 & 0xFF0000) >> 16) / 255.0F;
      this.bJR = (float)((var1 & 0xFF00) >> 8) / 255.0F;
      this.bJS = (float)((var1 & 0xFF) >> 0) / 255.0F;
      this.bJT = true;
   }

   @Override
   public AxisAlignedBB Jp() {
      return null;
   }

   @Override
   public boolean Jq() {
      return false;
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!this.bJO || this.bJA < this.bJB / 3 || (this.bJA + this.bJB) / 3 % 2 == 0) {
         super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      if (this.bJA > this.bJB / 2) {
         this.aj(1.0F - ((float)this.bJA - (float)(this.bJB / 2)) / (float)this.bJB);
         if (this.bJT) {
            this.bJE = this.bJE + (this.bJQ - this.bJE) * 0.2F;
            this.bJF = this.bJF + (this.bJR - this.bJF) * 0.2F;
            this.bJG = this.bJG + (this.bJS - this.bJG) * 0.2F;
         }
      }

      this.ct(160 + (7 - this.bJA * 8 / this.bJB));
      this.ug -= 0.004;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.91F;
      this.ug *= 0.91F;
      this.uh *= 0.91F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }

      if (this.bJN && this.bJA < this.bJB / 2 && (this.bJA + this.bJB) % 2 == 0) {
         ai var1 = new ai(this.bes, this.gW, this.gX, this.gY, 0.0, 0.0, 0.0, this.bJP);
         var1.aj(0.99F);
         var1.h(this.bJE, this.bJF, this.bJG);
         var1.bJA = var1.bJB / 2;
         if (this.bJT) {
            var1.bJT = true;
            var1.bJQ = this.bJQ;
            var1.bJR = this.bJR;
            var1.bJS = this.bJS;
         }

         var1.bJO = this.bJO;
         this.bJP.a(var1);
      }
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }
}
