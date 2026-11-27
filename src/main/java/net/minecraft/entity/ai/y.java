package net.minecraft.entity.ai;

public class y extends e {
   private final net.minecraft.entity.monster.w cBE;
   private net.minecraft.entity.passive.z cBf;
   private int cBF;

   public y(net.minecraft.entity.monster.w var1) {
      this.cBE = var1;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      if (!this.cBE.bes.awd()) {
         return false;
      } else if (this.cBE.Wn().nextInt(8000) != 0) {
         return false;
      } else {
         this.cBf = this.cBE.bes.a(net.minecraft.entity.passive.z.class, this.cBE.Ve().af(6.0, 2.0, 6.0), this.cBE);
         return this.cBf != null;
      }
   }

   @Override
   public boolean Xp() {
      return this.cBF > 0;
   }

   @Override
   public void Xs() {
      this.cBF = 400;
      this.cBE.bg(true);
   }

   @Override
   public void Xq() {
      this.cBE.bg(false);
      this.cBf = null;
   }

   @Override
   public void Xr() {
      this.cBE.VD().b(this.cBf, 30.0F, 30.0F);
      this.cBF--;
   }
}
