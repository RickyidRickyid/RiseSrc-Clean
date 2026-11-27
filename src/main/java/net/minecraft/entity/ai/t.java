package net.minecraft.entity.ai;

import java.util.List;

public class t extends e {
   net.minecraft.entity.passive.b cBr;
   net.minecraft.entity.passive.b cBs;
   double xw;
   private int czZ;

   public t(net.minecraft.entity.passive.b var1, double var2) {
      this.cBr = var1;
      this.xw = var2;
   }

   @Override
   public boolean Xo() {
      if (this.cBr.Vj() >= 0) {
         return false;
      } else {
         List var1 = this.cBr.bes.a(this.cBr.getClass(), this.cBr.Ve().af(8.0, 4.0, 8.0));
         net.minecraft.entity.passive.b var2 = null;
         double var3 = Double.MAX_VALUE;

         for (net.minecraft.entity.passive.b var6 : var1) {
            if (var6.Vj() >= 0) {
               double var7 = this.cBr.U(var6);
               if (var7 <= var3) {
                  var3 = var7;
                  var2 = var6;
               }
            }
         }

         if (var2 == null) {
            return false;
         } else if (var3 < 9.0) {
            return false;
         } else {
            this.cBs = var2;
            return true;
         }
      }
   }

   @Override
   public boolean Xp() {
      if (this.cBr.Vj() >= 0) {
         return false;
      } else if (!this.cBs.UE()) {
         return false;
      } else {
         double var1 = this.cBr.U(this.cBs);
         return var1 >= 9.0 && var1 <= 256.0;
      }
   }

   @Override
   public void Xs() {
      this.czZ = 0;
   }

   @Override
   public void Xq() {
      this.cBs = null;
   }

   @Override
   public void Xr() {
      if (--this.czZ <= 0) {
         this.czZ = 10;
         this.cBr.VG().e(this.cBs, this.xw);
      }
   }
}
