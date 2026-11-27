package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;

class b extends net.minecraft.entity.ai.e {
   private final a cHk;
   private int cHl;
   private int cHm;

   public b(a var1) {
      this.cHk = var1;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.cHk.VI();
      return var1 != null && var1.UE();
   }

   @Override
   public void Xs() {
      this.cHl = 0;
   }

   @Override
   public void Xq() {
      this.cHk.ba(false);
   }

   @Override
   public void Xr() {
      this.cHm--;
      EntityLivingBase var1 = this.cHk.VI();
      double var2 = this.cHk.U((Entity)var1);
      if (var2 < 4.0) {
         if (this.cHm <= 0) {
            this.cHm = 20;
            this.cHk.ah(var1);
         }

         this.cHk.VE().k(var1.gW, var1.gX, var1.gY, 1.0);
      } else if (var2 < 256.0) {
         double var4 = var1.gW - this.cHk.gW;
         double var6 = var1.Ve().dwY + (double)(var1.height / 2.0F) - (this.cHk.gX + (double)(this.cHk.height / 2.0F));
         double var8 = var1.gY - this.cHk.gY;
         if (this.cHm <= 0) {
            this.cHl++;
            if (this.cHl == 1) {
               this.cHm = 60;
               this.cHk.ba(true);
            } else if (this.cHl <= 4) {
               this.cHm = 6;
            } else {
               this.cHm = 100;
               this.cHl = 0;
               this.cHk.ba(false);
            }

            if (this.cHl > 1) {
               float var10 = bt.bK(bt.aG(var2)) * 0.5F;
               this.cHk.bes.b(null, 1009, new net.minecraft.util.b((int)this.cHk.gW, (int)this.cHk.gX, (int)this.cHk.gY), 0);

               for (int var11 = 0; var11 < 1; var11++) {
                  net.minecraft.entity.projectile.g var12 = new net.minecraft.entity.projectile.g(
                     this.cHk.bes, this.cHk, var4 + this.cHk.Wn().nextGaussian() * (double)var10, var6, var8 + this.cHk.Wn().nextGaussian() * (double)var10
                  );
                  var12.gX = this.cHk.gX + (double)(this.cHk.height / 2.0F) + 0.5;
                  this.cHk.bes.H(var12);
               }
            }
         }

         this.cHk.VD().b(var1, 10.0F, 10.0F);
      } else {
         this.cHk.VG().ajx();
         this.cHk.VE().k(var1.gW, var1.gX, var1.gY, 1.0);
      }

      super.Xr();
   }
}
