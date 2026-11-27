package net.minecraft.entity.monster;

class al extends net.minecraft.entity.ai.e {
   private final ai cIw;

   public al(ai var1) {
      this.cIw = var1;
      this.eO(5);
      ((net.minecraft.pathfinding.f)var1.VG()).bU(true);
   }

   @Override
   public boolean Xo() {
      return this.cIw.isInWater() || this.cIw.isInLava();
   }

   @Override
   public void Xr() {
      if (this.cIw.Wn().nextFloat() < 0.8F) {
         this.cIw.VF().XN();
      }

      ((an)this.cIw.VE()).setSpeed(1.2);
   }
}
