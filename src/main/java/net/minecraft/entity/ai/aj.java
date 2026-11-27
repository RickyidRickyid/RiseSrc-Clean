package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class aj extends e {
   World cBe;
   net.minecraft.entity.p cAC;
   EntityLivingBase cCs;
   int cCt;

   public aj(net.minecraft.entity.p var1) {
      this.cAC = var1;
      this.cBe = var1.bes;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cAC.VI();
      if (var1 == null) {
         return false;
      } else {
         this.cCs = var1;
         return true;
      }
   }

   @Override
   public boolean Xp() {
      return this.cCs.UE() && !(this.cAC.U((Entity)this.cCs) > 225.0) && (!this.cAC.VG().ajw() || this.Xo());
   }

   @Override
   public void Xq() {
      this.cCs = null;
      this.cAC.VG().ajx();
   }

   @Override
   public void Xr() {
      this.cAC.VD().b(this.cCs, 30.0F, 30.0F);
      double var1 = (double)(this.cAC.width * 2.0F * this.cAC.width * 2.0F);
      double var3 = this.cAC.O(this.cCs.gW, this.cCs.Ve().dwY, this.cCs.gY);
      double var5 = 0.8;
      if (var3 > var1 && var3 < 16.0) {
         var5 = 1.33;
      } else if (var3 < 225.0) {
         var5 = 0.6;
      }

      this.cAC.VG().e(this.cCs, var5);
      this.cCt = Math.max(this.cCt - 1, 0);
      if (var3 <= var1 && this.cCt <= 0) {
         this.cCt = 20;
         this.cAC.ah(this.cCs);
      }
   }
}
