package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class b extends e {
   World bes;
   protected net.minecraft.entity.j czT;
   int czU;
   double czV;
   boolean czW;
   net.minecraft.pathfinding.b czX;
   Class<? extends Entity> czY;
   private int czZ;
   private double anC;
   private double aTn;
   private double anB;

   public b(net.minecraft.entity.j var1, Class<? extends Entity> var2, double var3, boolean var5) {
      this(var1, var3, var5);
      this.czY = var2;
   }

   public b(net.minecraft.entity.j var1, double var2, boolean var4) {
      this.czT = var1;
      this.bes = var1.bes;
      this.czV = var2;
      this.czW = var4;
      this.eO(3);
   }

   @Override
   public boolean Xo() {
      EntityLivingBase var1 = this.czT.VI();
      if (var1 == null) {
         return false;
      } else if (!var1.UE()) {
         return false;
      } else if (this.czY != null && !this.czY.isAssignableFrom(var1.getClass())) {
         return false;
      } else {
         this.czX = this.czT.VG().av(var1);
         return this.czX != null;
      }
   }

   @Override
   public boolean Xp() {
      EntityLivingBase var1 = this.czT.VI();
      return var1 != null && var1.UE() && (!this.czW ? !this.czT.VG().ajw() : this.czT.ae(new net.minecraft.util.b(var1)));
   }

   @Override
   public void Xs() {
      this.czT.VG().a(this.czX, this.czV);
      this.czZ = 0;
   }

   @Override
   public void Xq() {
      this.czT.VG().ajx();
   }

   @Override
   public void Xr() {
      EntityLivingBase var1 = this.czT.VI();
      this.czT.VD().b(var1, 30.0F, 30.0F);
      double var2 = this.czT.O(var1.gW, var1.Ve().dwY, var1.gY);
      double var4 = this.V(var1);
      this.czZ--;
      if ((this.czW || this.czT.VH().am(var1))
         && this.czZ <= 0
         && (this.anC == 0.0 && this.aTn == 0.0 && this.anB == 0.0 || var1.O(this.anC, this.aTn, this.anB) >= 1.0 || this.czT.Wn().nextFloat() < 0.05F)) {
         this.anC = var1.gW;
         this.aTn = var1.Ve().dwY;
         this.anB = var1.gY;
         this.czZ = 4 + this.czT.Wn().nextInt(7);
         if (var2 > 1024.0) {
            this.czZ += 10;
         } else if (var2 > 256.0) {
            this.czZ += 5;
         }

         if (!this.czT.VG().e(var1, this.czV)) {
            this.czZ += 15;
         }
      }

      this.czU = Math.max(this.czU - 1, 0);
      if (var2 <= var4 && this.czU <= 0) {
         this.czU = 20;
         if (this.czT.VW() != null) {
            this.czT.swingItem();
         }

         this.czT.ah(var1);
      }
   }

   protected double V(EntityLivingBase var1) {
      return (double)(this.czT.width * 2.0F * this.czT.width * 2.0F + var1.width);
   }
}
