package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class af extends e {
   private final net.minecraft.entity.j cCi;
   private EntityLivingBase qZ;
   private double cCe;
   private double cCf;
   private double cCg;
   private final double cCj;
   private final float cCk;

   public af(net.minecraft.entity.j var1, double var2, float var4) {
      this.cCi = var1;
      this.cCj = var2;
      this.cCk = var4;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      this.qZ = this.cCi.VI();
      if (this.qZ == null) {
         return false;
      } else if (this.qZ.U(this.cCi) > (double)(this.cCk * this.cCk)) {
         return false;
      } else {
         Vec3 var1 = bm.a(this.cCi, 16, 7, new Vec3(this.qZ.gW, this.qZ.gX, this.qZ.gY));
         if (var1 == null) {
            return false;
         } else {
            this.cCe = var1.dDW;
            this.cCf = var1.dDX;
            this.cCg = var1.dDY;
            return true;
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cCi.VG().ajw() && this.qZ.UE() && this.qZ.U(this.cCi) < (double)(this.cCk * this.cCk);
   }

   @Override
   public void Xq() {
      this.qZ = null;
   }

   @Override
   public void Xs() {
      this.cCi.VG().n(this.cCe, this.cCf, this.cCg, this.cCj);
   }
}
