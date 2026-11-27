package net.minecraft.entity.ai;

public class z extends e {
   private final net.minecraft.entity.p cBG;
   private double cBH;
   private double cBI;
   private int cBJ;

   public z(net.minecraft.entity.p var1) {
      this.cBG = var1;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      return this.cBG.Wn().nextFloat() < 0.02F;
   }

   @Override
   public boolean Xp() {
      return this.cBJ >= 0;
   }

   @Override
   public void Xs() {
      double var1 = (Math.PI * 2) * this.cBG.Wn().nextDouble();
      this.cBH = Math.cos(var1);
      this.cBI = Math.sin(var1);
      this.cBJ = 20 + this.cBG.Wn().nextInt(20);
   }

   @Override
   public void Xr() {
      this.cBJ--;
      this.cBG.VD().d(this.cBG.gW + this.cBH, this.cBG.gX + (double)this.cBG.getEyeHeight(), this.cBG.gY + this.cBI, 10.0F, (float)this.cBG.VS());
   }
}
