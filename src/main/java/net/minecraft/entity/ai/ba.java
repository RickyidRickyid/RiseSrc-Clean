package net.minecraft.entity.ai;

import net.minecraft.entity.player.EntityPlayer;

public class ba extends e {
   private final net.minecraft.entity.passive.z cDo;

   public ba(net.minecraft.entity.passive.z var1) {
      this.cDo = var1;
      this.eO(5);
   }

   @Override
   public boolean Xo() {
      if (!this.cDo.UE()) {
         return false;
      } else if (this.cDo.isInWater()) {
         return false;
      } else if (!this.cDo.aO) {
         return false;
      } else if (this.cDo.cvt) {
         return false;
      } else {
         EntityPlayer var1 = this.cDo.Xn();
         return var1 != null && !(this.cDo.U(var1) > 16.0) && var1.cLq instanceof net.minecraft.inventory.b;
      }
   }

   @Override
   public void Xs() {
      this.cDo.VG().ajx();
   }

   @Override
   public void Xq() {
      this.cDo.s(null);
   }
}
