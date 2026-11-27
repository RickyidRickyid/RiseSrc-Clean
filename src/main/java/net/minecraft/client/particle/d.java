package net.minecraft.client.particle;

import net.minecraft.world.World;

public class d extends ae {
   protected d(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      float var14 = this.tc.nextFloat() * 0.1F + 0.2F;
      this.bJE = var14;
      this.bJF = var14;
      this.bJG = var14;
      this.ct(0);
      this.p(0.02F, 0.02F);
      this.bJC = this.bJC * (this.tc.nextFloat() * 0.6F + 0.5F);
      this.uf *= 0.02F;
      this.ug *= 0.02F;
      this.uh *= 0.02F;
      this.bJB = (int)(20.0 / (Math.random() * 0.8 + 0.2));
      this.cvK = true;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.99;
      this.ug *= 0.99;
      this.uh *= 0.99;
      if (this.bJB-- <= 0) {
         this.Uf();
      }
   }
}
