package net.minecraft.entity.ai;

import java.util.List;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class aa extends e {
   private final net.minecraft.entity.passive.b cBK;
   World cBe;
   private net.minecraft.entity.passive.b cBL;
   int cBM;
   double xw;

   public aa(net.minecraft.entity.passive.b var1, double var2) {
      this.cBK = var1;
      this.cBe = var1.bes;
      this.xw = var2;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      if (!this.cBK.aaF()) {
         return false;
      } else {
         this.cBL = this.XC();
         return this.cBL != null;
      }
   }

   @Override
   public boolean Xp() {
      return this.cBL.UE() && this.cBL.aaF() && this.cBM < 60;
   }

   @Override
   public void Xq() {
      this.cBL = null;
      this.cBM = 0;
   }

   @Override
   public void Xr() {
      this.cBK.VD().b(this.cBL, 10.0F, (float)this.cBK.VS());
      this.cBK.VG().e(this.cBL, this.xw);
      this.cBM++;
      if (this.cBM >= 60 && this.cBK.U(this.cBL) < 9.0) {
         this.XD();
      }
   }

   private net.minecraft.entity.passive.b XC() {
      float var1 = 8.0F;
      List var2 = this.cBe.a(this.cBK.getClass(), this.cBK.Ve().af(8.0, 8.0, 8.0));
      double var3 = Double.MAX_VALUE;
      net.minecraft.entity.passive.b var5 = null;

      for (net.minecraft.entity.passive.b var7 : var2) {
         if (this.cBK.a(var7) && this.cBK.U(var7) < var3) {
            var5 = var7;
            var3 = this.cBK.U(var7);
         }
      }

      return var5;
   }

   private void XD() {
      net.minecraft.entity.h var1 = this.cBK.a(this.cBL);
      if (var1 != null) {
         EntityPlayer var2 = this.cBK.aaE();
         if (var2 == null && this.cBL.aaE() != null) {
            var2 = this.cBL.aaE();
         }

         if (var2 != null) {
            var2.a(net.minecraft.stats.n.dtr);
            if (this.cBK instanceof net.minecraft.entity.passive.e) {
               var2.a(net.minecraft.stats.b.dsw);
            }
         }

         this.cBK.eC(6000);
         this.cBL.eC(6000);
         this.cBK.aaG();
         this.cBL.aaG();
         var1.eC(-24000);
         var1.b(this.cBK.gW, this.cBK.gX, this.cBK.gY, 0.0F, 0.0F);
         this.cBe.H(var1);
         Random var3 = this.cBK.Wn();

         for (int var4 = 0; var4 < 7; var4++) {
            double var5 = var3.nextGaussian() * 0.02;
            double var7 = var3.nextGaussian() * 0.02;
            double var9 = var3.nextGaussian() * 0.02;
            double var11 = var3.nextDouble() * (double)this.cBK.width * 2.0 - (double)this.cBK.width;
            double var13 = 0.5 + var3.nextDouble() * (double)this.cBK.height;
            double var15 = var3.nextDouble() * (double)this.cBK.width * 2.0 - (double)this.cBK.width;
            this.cBe.a(net.minecraft.util.as.dAU, this.cBK.gW + var11, this.cBK.gX + var13, this.cBK.gY + var15, var5, var7, var9);
         }

         if (this.cBe.SU().gy("doMobLoot")) {
            this.cBe.H(new net.minecraft.entity.item.w(this.cBe, this.cBK.gW, this.cBK.gX, this.cBK.gY, var3.nextInt(7) + 1));
         }
      }
   }
}
