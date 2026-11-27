package net.minecraft.entity.ai;

import java.util.List;

public class r extends e {
   private final net.minecraft.entity.passive.z cBf;
   private net.minecraft.entity.monster.w cBg;
   private int cBh;
   private boolean cBi;

   public r(net.minecraft.entity.passive.z var1) {
      this.cBf = var1;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      if (this.cBf.Vj() >= 0) {
         return false;
      } else if (!this.cBf.bes.awd()) {
         return false;
      } else {
         List var1 = this.cBf.bes.a(net.minecraft.entity.monster.w.class, this.cBf.Ve().af(6.0, 2.0, 6.0));
         if (var1.isEmpty()) {
            return false;
         } else {
            for (net.minecraft.entity.monster.w var3 : var1) {
               if (var3.aag() > 0) {
                  this.cBg = var3;
                  break;
               }
            }

            return this.cBg != null;
         }
      }
   }

   @Override
   public boolean Xp() {
      return this.cBg.aag() > 0;
   }

   @Override
   public void Xs() {
      this.cBh = this.cBf.Wn().nextInt(320);
      this.cBi = false;
      this.cBg.VG().ajx();
   }

   @Override
   public void Xq() {
      this.cBg = null;
      this.cBf.VG().ajx();
   }

   @Override
   public void Xr() {
      this.cBf.VD().b(this.cBg, 30.0F, 30.0F);
      if (this.cBg.aag() == this.cBh) {
         this.cBf.VG().e(this.cBg, 0.5);
         this.cBi = true;
      }

      if (this.cBi && this.cBf.U(this.cBg) < 4.0) {
         this.cBg.bg(false);
         this.cBf.VG().ajx();
      }
   }
}
