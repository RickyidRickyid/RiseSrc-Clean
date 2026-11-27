package net.minecraft.client.particle;

import net.minecraft.world.World;

public class ac extends ae {
   protected ac(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.uf = var8 + (Math.random() * 2.0 - 1.0) * 0.05F;
      this.ug = var10 + (Math.random() * 2.0 - 1.0) * 0.05F;
      this.uh = var12 + (Math.random() * 2.0 - 1.0) * 0.05F;
      this.bJE = this.bJF = this.bJG = this.tc.nextFloat() * 0.3F + 0.7F;
      this.bJC = this.tc.nextFloat() * this.tc.nextFloat() * 6.0F + 1.0F;
      this.bJB = (int)(16.0 / ((double)this.tc.nextFloat() * 0.8 + 0.2)) + 2;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      if (this.bJA++ >= this.bJB) {
         this.Uf();
      }

      this.ct(7 - this.bJA * 8 / this.bJB);
      this.ug += 0.004;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.9F;
      this.ug *= 0.9F;
      this.uh *= 0.9F;
      if (this.aO) {
         this.uf *= 0.7F;
         this.uh *= 0.7F;
      }
   }
}
