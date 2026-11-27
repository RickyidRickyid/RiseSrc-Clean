package net.minecraft.entity.ai;

import net.minecraft.util.Vec3;

public class ao extends e {
   private final net.minecraft.entity.j cCD;
   protected double NV;
   private double cCE;
   private double cCF;
   private double cCG;

   public ao(net.minecraft.entity.j var1, double var2) {
      this.cCD = var1;
      this.NV = var2;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (this.cCD.Wo() == null && !this.cCD.isBurning()) {
         return false;
      } else {
         Vec3 var1 = bm.a(this.cCD, 5, 4);
         if (var1 == null) {
            return false;
         } else {
            this.cCE = var1.dDW;
            this.cCF = var1.dDX;
            this.cCG = var1.dDY;
            return true;
         }
      }
   }

   @Override
   public void Xs() {
      this.cCD.VG().n(this.cCE, this.cCF, this.cCG, this.NV);
   }

   @Override
   public boolean Xp() {
      return !this.cCD.VG().ajw();
   }
}
