package net.minecraft.entity.ai;

import net.minecraft.util.Vec3;

public class ae extends e {
   private final net.minecraft.entity.j cCd;
   private double cCe;
   private double cCf;
   private double cCg;
   private final double cCh;

   public ae(net.minecraft.entity.j var1, double var2) {
      this.cCd = var1;
      this.cCh = var2;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (this.cCd.Vp()) {
         return false;
      } else {
         net.minecraft.util.b var1 = this.cCd.Vq();
         Vec3 var2 = bm.a(this.cCd, 16, 7, new Vec3((double)var1.xf(), (double)var1.xg(), (double)var1.xj()));
         if (var2 == null) {
            return false;
         } else {
            this.cCe = var2.dDW;
            this.cCf = var2.dDX;
            this.cCg = var2.dDY;
            return true;
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cCd.VG().ajw();
   }

   @Override
   public void Xs() {
      this.cCd.VG().n(this.cCe, this.cCf, this.cCg, this.cCh);
   }
}
