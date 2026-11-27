package net.minecraft.client.particle;

import net.minecraft.world.World;

public class aa extends ae {
   private final float bJs;
   private final double bJt;
   private final double bJu;
   private final double bJv;

   protected aa(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.uf = var8;
      this.ug = var10;
      this.uh = var12;
      this.bJt = var2;
      this.bJu = var4;
      this.bJv = var6;
      this.gW = this.aTq = var2 + var8;
      this.gX = this.aTr = var4 + var10;
      this.gY = this.aTs = var6 + var12;
      float var14 = this.tc.nextFloat() * 0.6F + 0.4F;
      this.bJs = this.bJC = this.tc.nextFloat() * 0.5F + 0.2F;
      this.bJE = this.bJF = this.bJG = 1.0F * var14;
      this.bJF *= 0.9F;
      this.bJE *= 0.9F;
      this.bJB = (int)(Math.random() * 10.0) + 30;
      this.cvK = true;
      this.ct((int)(Math.random() * 26.0 + 1.0 + 224.0));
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
      var3 *= var3;
      var3 *= var3;
      return var2 * (1.0F - var3) + var3;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      float var1 = (float)this.bJA / (float)this.bJB;
      var1 = 1.0F - var1;
      float var2 = 1.0F - var1;
      var2 *= var2;
      var2 *= var2;
      this.gW = this.bJt + this.uf * (double)var1;
      this.gX = this.bJu + this.ug * (double)var1 - (double)(var2 * 1.2F);
      this.gY = this.bJv + this.uh * (double)var1;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }
   }
}
