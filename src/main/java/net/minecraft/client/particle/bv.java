package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.world.World;

public class bv extends ae {
   protected bv(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4 - 0.125, var6, var8, var10, var12);
      this.bJE = 0.4F;
      this.bJF = 0.4F;
      this.bJG = 0.7F;
      this.ct(0);
      this.p(0.01F, 0.01F);
      this.bJC = this.bJC * (this.tc.nextFloat() * 0.6F + 0.2F);
      this.uf = var8 * 0.0;
      this.ug = var10 * 0.0;
      this.uh = var12 * 0.0;
      this.bJB = (int)(16.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.A(this.uf, this.ug, this.uh);
      if (this.bes.L(new net.minecraft.util.b(this)).dg().xO() != Material.bhT) {
         this.Uf();
      }

      if (this.bJB-- <= 0) {
         this.Uf();
      }
   }
}
