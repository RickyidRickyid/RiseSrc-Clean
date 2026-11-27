package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class k extends p {
   public k(World var1) {
      super(var1);
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
   }

   @Override
   public void u(float var1, float var2) {
      if (this.isInWater()) {
         this.s(var1, var2, 0.02F);
         this.A(this.uf, this.ug, this.uh);
         this.uf *= 0.8F;
         this.ug *= 0.8F;
         this.uh *= 0.8F;
      } else if (this.isInLava()) {
         this.s(var1, var2, 0.02F);
         this.A(this.uf, this.ug, this.uh);
         this.uf *= 0.5;
         this.ug *= 0.5;
         this.uh *= 0.5;
      } else {
         float var3 = 0.91F;
         if (this.aO) {
            var3 = this.bes.L(new net.minecraft.util.b(bt.aI(this.gW), bt.aI(this.Ve().dwY) - 1, bt.aI(this.gY))).dg().aWd * 0.91F;
         }

         float var4 = 0.16277136F / (var3 * var3 * var3);
         this.s(var1, var2, this.aO ? 0.1F * var4 : 0.02F);
         var3 = 0.91F;
         if (this.aO) {
            var3 = this.bes.L(new net.minecraft.util.b(bt.aI(this.gW), bt.aI(this.Ve().dwY) - 1, bt.aI(this.gY))).dg().aWd * 0.91F;
         }

         this.A(this.uf, this.ug, this.uh);
         this.uf *= (double)var3;
         this.ug *= (double)var3;
         this.uh *= (double)var3;
      }

      this.cxS = this.cxT;
      double var9 = this.gW - this.aTq;
      double var5 = this.gY - this.aTs;
      float var7 = bt.aG(var9 * var9 + var5 * var5) * 4.0F;
      if (var7 > 1.0F) {
         var7 = 1.0F;
      }

      this.cxT = this.cxT + (var7 - this.cxT) * 0.4F;
      this.cxU = this.cxU + this.cxT;
   }

   @Override
   public boolean isOnLadder() {
      return false;
   }
}
