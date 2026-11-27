package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bd extends ae {
   private final float bKw;
   private final double bKx;
   private final double bKy;
   private final double bKz;

   protected bd(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.uf = var8;
      this.ug = var10;
      this.uh = var12;
      this.bKx = this.gW = var2;
      this.bKy = this.gX = var4;
      this.bKz = this.gY = var6;
      float var14 = this.tc.nextFloat() * 0.6F + 0.4F;
      this.bKw = this.bJC = this.tc.nextFloat() * 0.2F + 0.5F;
      this.bJE = this.bJF = this.bJG = 1.0F * var14;
      this.bJF *= 0.3F;
      this.bJE *= 0.9F;
      this.bJB = (int)(Math.random() * 10.0) + 40;
      this.cvK = true;
      this.ct((int)(Math.random() * 8.0));
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((float)this.bJA + var3) / (float)this.bJB;
      var9 = 1.0F - var9;
      var9 *= var9;
      var9 = 1.0F - var9;
      this.bJC = this.bKw * var9;
      super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public int af(float var1) {
      int var2 = super.af(var1);
      float var3 = (float)this.bJA / (float)this.bJB;
      var3 *= var3;
      var3 *= var3;
      int var4 = var2 & 0xFF;
      int var5 = var2 >> 16 & 0xFF;
      var5 += (int)(var3 * 15.0F * 16.0F);
      if (var5 > 240) {
         var5 = 240;
      }

      return var4 | var5 << 16;
   }

   @Override
   public float ag(float var1) {
      float var2 = super.ag(var1);
      float var3 = (float)this.bJA / (float)this.bJB;
      var3 = var3 * var3 * var3 * var3;
      return var2 * (1.0F - var3) + var3;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      float var1 = (float)this.bJA / (float)this.bJB;
      var1 = -var1 + var1 * var1 * 2.0F;
      var1 = 1.0F - var1;
      this.gW = this.bKx + this.uf * (double)var1;
      this.gX = this.bKy + this.ug * (double)var1 + (double)(1.0F - var1);
      this.gY = this.bKz + this.uh * (double)var1;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }
   }
}
