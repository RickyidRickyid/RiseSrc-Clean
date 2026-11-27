package net.minecraft.entity.ai;

public class au extends e {
   private final net.minecraft.entity.p cCR;

   public au(net.minecraft.entity.p var1) {
      this.cCR = var1;
      this.eO(4);
      ((net.minecraft.pathfinding.f)var1.VG()).bU(true);
   }

   @Override
   public boolean Xo() {
      return this.cCR.isInWater() || this.cCR.isInLava();
   }

   @Override
   public void Xr() {
      if (this.cCR.Wn().nextFloat() < 0.8F) {
         this.cCR.VF().XN();
      }
   }
}
