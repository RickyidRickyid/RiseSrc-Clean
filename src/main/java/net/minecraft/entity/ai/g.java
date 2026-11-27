package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;

public class g extends k {
   private int cAq;
   private int cAr = -1;

   public g(net.minecraft.entity.p var1) {
      super(var1);
   }

   @Override
   public boolean Xo() {
      if (!super.Xo()) {
         return false;
      } else if (!this.cAC.bes.SU().gy("mobGriefing")) {
         return false;
      } else {
         BlockDoor var1 = this.cAE;
         return !BlockDoor.f(this.cAC.bes, this.cAD);
      }
   }

   @Override
   public void Xs() {
      super.Xs();
      this.cAq = 0;
   }

   @Override
   public boolean Xp() {
      double var1 = this.cAC.aa(this.cAD);
      if (this.cAq <= 240) {
         BlockDoor var4 = this.cAE;
         if (!BlockDoor.f(this.cAC.bes, this.cAD) && var1 < 4.0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void Xq() {
      super.Xq();
      this.cAC.bes.b(this.cAC.getEntityId(), this.cAD, -1);
   }

   @Override
   public void Xr() {
      super.Xr();
      if (this.cAC.Wn().nextInt(20) == 0) {
         this.cAC.bes.e(1010, this.cAD, 0);
      }

      this.cAq++;
      int var1 = (int)((float)this.cAq / 240.0F * 10.0F);
      if (var1 != this.cAr) {
         this.cAC.bes.b(this.cAC.getEntityId(), this.cAD, var1);
         this.cAr = var1;
      }

      if (this.cAq == 240 && this.cAC.bes.agY() == net.minecraft.world.f.dFk) {
         this.cAC.bes.aL(this.cAD);
         this.cAC.bes.e(1012, this.cAD, 0);
         this.cAC.bes.e(2001, this.cAD, Block.i(this.cAE));
      }
   }
}
