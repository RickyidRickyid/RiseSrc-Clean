package net.minecraft.client.particle;

import net.minecraft.world.World;

public class ak extends ae {
   protected ak(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf *= 0.3F;
      this.ug = Math.random() * 0.2F + 0.1F;
      this.uh *= 0.3F;
      this.bJE = 1.0F;
      this.bJF = 1.0F;
      this.bJG = 1.0F;
      this.ct(19);
      this.p(0.01F, 0.01F);
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.bJD = 0.0F;
      this.uf = var8;
      this.ug = var10;
      this.uh = var12;
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.ug = this.ug - (double)this.bJD;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.98F;
      this.ug *= 0.98F;
      this.uh *= 0.98F;
      int var1 = 60 - this.bJB;
      float var2 = (float)var1 * 0.001F;
      this.p(var2, var2);
      this.ct(19 + var1 % 4);
      if (this.bJB-- <= 0) {
         this.Uf();
      }
   }
}
