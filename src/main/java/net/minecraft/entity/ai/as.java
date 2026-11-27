package net.minecraft.entity.ai;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;

public class as extends e {
   private final net.minecraft.entity.passive.f cCN;
   private final double cCO;
   private double anC;
   private double aTn;
   private double anB;

   public as(net.minecraft.entity.passive.f var1, double var2) {
      this.cCN = var1;
      this.cCO = var2;
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      if (!this.cCN.aaM() && this.cCN.cuY != null) {
         Vec3 var1 = bm.a(this.cCN, 5, 4);
         if (var1 == null) {
            return false;
         } else {
            this.anC = var1.dDW;
            this.aTn = var1.dDX;
            this.anB = var1.dDY;
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void Xs() {
      this.cCN.VG().n(this.anC, this.aTn, this.anB, this.cCO);
   }

   @Override
   public boolean Xp() {
      return !this.cCN.VG().ajw() && this.cCN.cuY != null;
   }

   @Override
   public void Xr() {
      if (this.cCN.Wn().nextInt(50) == 0) {
         if (this.cCN.cuY instanceof EntityPlayer) {
            int var1 = this.cCN.aaW();
            int var2 = this.cCN.abg();
            if (var2 > 0 && this.cCN.Wn().nextInt(var2) < var1) {
               this.cCN.C((EntityPlayer)this.cCN.cuY);
               this.cCN.bes.a(this.cCN, (byte)7);
               return;
            }

            this.cCN.fw(5);
         }

         this.cCN.cuY.E(null);
         this.cCN.cuY = null;
         this.cCN.abv();
         this.cCN.bes.a(this.cCN, (byte)6);
      }
   }
}
