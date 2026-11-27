package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

public class w extends e {
   net.minecraft.entity.p cBA;
   EntityLivingBase cBB;
   float cBC;

   public w(net.minecraft.entity.p var1, float var2) {
      this.cBA = var1;
      this.cBC = var2;
      this.eO(5);
   }

   @Override
   public boolean Xo() {
      this.cBB = this.cBA.VI();
      if (this.cBB == null) {
         return false;
      } else {
         double var1 = this.cBA.U((Entity)this.cBB);
         return var1 >= 4.0 && var1 <= 16.0 && this.cBA.aO && this.cBA.Wn().nextInt(5) == 0;
      }
   }

   @Override
   public boolean Xp() {
      return !this.cBA.aO;
   }

   @Override
   public void Xs() {
      double var1 = this.cBB.gW - this.cBA.gW;
      double var3 = this.cBB.gY - this.cBA.gY;
      float var5 = bt.aG(var1 * var1 + var3 * var3);
      this.cBA.uf = this.cBA.uf + var1 / (double)var5 * 0.5 * 0.8F + this.cBA.uf * 0.2F;
      this.cBA.uh = this.cBA.uh + var3 / (double)var5 * 0.5 * 0.8F + this.cBA.uh * 0.2F;
      this.cBA.ug = (double)this.cBC;
   }
}
