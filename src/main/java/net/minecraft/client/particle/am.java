package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class am extends ae {
   private final float bJX;

   protected am(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.uf = this.uf * 0.01F + var8;
      this.ug = this.ug * 0.01F + var10;
      this.uh = this.uh * 0.01F + var12;
      this.gW = this.gW + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.05F);
      this.gX = this.gX + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.05F);
      this.gY = this.gY + (double)((this.tc.nextFloat() - this.tc.nextFloat()) * 0.05F);
      this.bJX = this.bJC;
      this.bJE = this.bJF = this.bJG = 1.0F;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
      this.cvK = true;
      this.ct(48);
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB;
      this.bJC = this.bJX * (1.0F - var9 * var9 * 0.5F);
      super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public int af(float var1) {
      float var2 = ((float)this.bJA + var1) / (float)this.bJB;
      var2 = net.minecraft.util.bt.I(var2, 0.0F, 1.0F);
      int var3 = super.af(var1);
      int var4 = var3 & 0xFF;
      int var5 = var3 >> 16 & 0xFF;
      var4 += (int)(var2 * 15.0F * 16.0F);
      if (var4 > 240) {
         var4 = 240;
      }

      return var4 | var5 << 16;
   }

   @Override
   public float ag(float var1) {
      float var2 = ((float)this.bJA + var1) / (float)this.bJB;
      var2 = net.minecraft.util.bt.I(var2, 0.0F, 1.0F);
      float var3 = super.ag(var1);
      return var3 * var2 + (1.0F - var2);
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.96F;
      this.ug *= 0.96F;
      this.uh *= 0.96F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
