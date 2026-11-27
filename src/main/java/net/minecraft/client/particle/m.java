package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.world.World;

public class m extends ae {
   protected m(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.bJE = 1.0F;
      this.bJF = 1.0F;
      this.bJG = 1.0F;
      this.ct(32);
      this.p(0.02F, 0.02F);
      this.bJC = this.bJC * (this.tc.nextFloat() * 0.6F + 0.2F);
      this.uf = var8 * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.ug = var10 * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.uh = var12 * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.bJB = (int)(8.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void DY() {
      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      this.ug += 0.002;
      this.A(this.uf, this.ug, this.uh);
      this.uf *= 0.85F;
      this.ug *= 0.85F;
      this.uh *= 0.85F;
      if (this.bes.L(new net.minecraft.util.b(this)).dg().xO() != Material.bhT) {
         this.Uf();
      }

      if (this.bJB-- <= 0) {
         this.Uf();
      }
   }
}
