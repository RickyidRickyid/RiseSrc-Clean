package net.minecraft.entity.monster;

class ak extends net.minecraft.entity.ai.e {
   private final ai cIt;
   private float cIu;
   private int cIv;

   public ak(ai var1) {
      this.cIt = var1;
      this.eO(2);
   }

   @Override
   public boolean Xo() {
      return this.cIt.VI() == null && (this.cIt.aO || this.cIt.isInWater() || this.cIt.isInLava());
   }

   @Override
   public void Xr() {
      if (--this.cIv <= 0) {
         this.cIv = 40 + this.cIt.Wn().nextInt(60);
         this.cIu = (float)this.cIt.Wn().nextInt(360);
      }

      ((an)this.cIt.VE()).c(this.cIu, false);
   }
}
