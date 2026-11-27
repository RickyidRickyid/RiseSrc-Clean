package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class bc extends e {
   private final net.minecraft.entity.passive.z cDr;
   private net.minecraft.entity.passive.z cDs;
   private final World cDt;
   private int cDu;
   net.minecraft.village.c cDv;

   public bc(net.minecraft.entity.passive.z var1) {
      this.cDr = var1;
      this.cDt = var1.bes;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      if (this.cDr.Vj() != 0) {
         return false;
      } else if (this.cDr.Wn().nextInt(500) != 0) {
         return false;
      } else {
         this.cDv = this.cDt.awE().e(new net.minecraft.util.b(this.cDr), 0);
         if (this.cDv == null) {
            return false;
         } else if (this.XK() && this.cDr.bG(true)) {
            Entity var1 = this.cDt.a(net.minecraft.entity.passive.z.class, this.cDr.Ve().af(8.0, 3.0, 8.0), this.cDr);
            if (var1 == null) {
               return false;
            } else {
               this.cDs = (net.minecraft.entity.passive.z)var1;
               return this.cDs.Vj() == 0 && this.cDs.bG(true);
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public void Xs() {
      this.cDu = 300;
      this.cDr.bE(true);
   }

   @Override
   public void Xq() {
      this.cDv = null;
      this.cDs = null;
      this.cDr.bE(false);
   }

   @Override
   public boolean Xp() {
      return this.cDu >= 0 && this.XK() && this.cDr.Vj() == 0 && this.cDr.bG(false);
   }

   @Override
   public void Xr() {
      this.cDu--;
      this.cDr.VD().b(this.cDs, 10.0F, 30.0F);
      if (this.cDr.U(this.cDs) > 2.25) {
         this.cDr.VG().e(this.cDs, 0.25);
      } else if (this.cDu == 0 && this.cDs.acd()) {
         this.XL();
      }

      if (this.cDr.Wn().nextInt(35) == 0) {
         this.cDt.a(this.cDr, (byte)12);
      }
   }

   private boolean XK() {
      if (!this.cDv.avj()) {
         return false;
      } else {
         int var1 = (int)((double)((float)this.cDv.ava()) * 0.35);
         return this.cDv.avc() < var1;
      }
   }

   private void XL() {
      net.minecraft.entity.passive.z var1 = this.cDr.i(this.cDs);
      this.cDs.eC(6000);
      this.cDr.eC(6000);
      this.cDs.bH(false);
      this.cDr.bH(false);
      var1.eC(-24000);
      var1.b(this.cDr.gW, this.cDr.gX, this.cDr.gY, 0.0F, 0.0F);
      this.cDt.H(var1);
      this.cDt.a(var1, (byte)12);
   }
}
