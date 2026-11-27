package net.minecraft.entity.ai;

public class al extends k {
   boolean cCv;
   int cCw;

   public al(net.minecraft.entity.p var1, boolean var2) {
      super(var1);
      this.cAC = var1;
      this.cCv = var2;
   }

   @Override
   public boolean Xp() {
      return this.cCv && this.cCw > 0 && super.Xp();
   }

   @Override
   public void Xs() {
      this.cCw = 20;
      this.cAE.a(this.cAC.bes, this.cAD, true);
   }

   @Override
   public void Xq() {
      if (this.cCv) {
         this.cAE.a(this.cAC.bes, this.cAD, false);
      }
   }

   @Override
   public void Xr() {
      this.cCw--;
      super.Xr();
   }
}
