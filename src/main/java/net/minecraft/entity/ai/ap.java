package net.minecraft.entity.ai;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class ap extends e {
   private final net.minecraft.entity.passive.z cCH;
   private EntityLivingBase cCI;
   private final double cCJ;
   private int bna;

   public ap(net.minecraft.entity.passive.z var1, double var2) {
      this.cCH = var1;
      this.cCJ = var2;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (this.cCH.Vj() >= 0) {
         return false;
      } else if (this.cCH.Wn().nextInt(400) != 0) {
         return false;
      } else {
         List var1 = this.cCH.bes.a(net.minecraft.entity.passive.z.class, this.cCH.Ve().af(6.0, 3.0, 6.0));
         double var2 = Double.MAX_VALUE;

         for (net.minecraft.entity.passive.z var5 : var1) {
            if (var5 != this.cCH && !var5.ace() && var5.Vj() < 0) {
               double var6 = var5.U(this.cCH);
               if (var6 <= var2) {
                  var2 = var6;
                  this.cCI = var5;
               }
            }
         }

         if (this.cCI == null) {
            Vec3 var8 = bm.a(this.cCH, 16, 3);
            return var8 != null;
         } else {
            return true;
         }
      }
   }

   @Override
   public boolean Xp() {
      return this.bna > 0;
   }

   @Override
   public void Xs() {
      if (this.cCI != null) {
         this.cCH.bF(true);
      }

      this.bna = 1000;
   }

   @Override
   public void Xq() {
      this.cCH.bF(false);
      this.cCI = null;
   }

   @Override
   public void Xr() {
      this.bna--;
      if (this.cCI != null) {
         if (this.cCH.U((Entity)this.cCI) > 4.0) {
            this.cCH.VG().e(this.cCI, this.cCJ);
         }
      } else if (this.cCH.VG().ajw()) {
         Vec3 var1 = bm.a(this.cCH, 16, 3);
         if (var1 == null) {
            return;
         }

         this.cCH.VG().n(var1.dDW, var1.dDX, var1.dDY, this.cCJ);
      }
   }
}
