package net.minecraft.entity.monster;

class am extends net.minecraft.entity.ai.e {
   private final ai cIx;

   public am(ai var1) {
      this.cIx = var1;
      this.eO(5);
   }

   @Override
   public boolean Xo() {
      return true;
   }

   @Override
   public void Xr() {
      ((an)this.cIx.VE()).setSpeed(1.0);
   }
}
