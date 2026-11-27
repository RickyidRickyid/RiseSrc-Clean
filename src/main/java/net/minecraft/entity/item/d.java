package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class d extends Entity {
   private double anC;
   private double aTn;
   private double anB;
   private int cFy;
   private boolean cFz;

   public d(World var1) {
      super(var1);
      this.p(0.25F, 0.25F);
   }

   @Override
   protected void Jm() {
   }

   @Override
   public boolean aq(double var1) {
      double var3 = this.Ve().arH() * 4.0;
      if (Double.isNaN(var3)) {
         var3 = 4.0;
      }

      var3 *= 64.0;
      return var1 < var3 * var3;
   }

   public d(World var1, double var2, double var4, double var6) {
      super(var1);
      this.cFy = 0;
      this.p(0.25F, 0.25F);
      this.setPosition(var2, var4, var6);
   }

   public void ai(net.minecraft.util.b var1) {
      double var2 = (double)var1.xf();
      int var4 = var1.xg();
      double var5 = (double)var1.xj();
      double var7 = var2 - this.gW;
      double var9 = var5 - this.gY;
      float var11 = bt.aG(var7 * var7 + var9 * var9);
      if (var11 > 12.0F) {
         this.anC = this.gW + var7 / (double)var11 * 12.0;
         this.anB = this.gY + var9 / (double)var11 * 12.0;
         this.aTn = this.gX + 8.0;
      } else {
         this.anC = var2;
         this.aTn = (double)var4;
         this.anB = var5;
      }

      this.cFy = 0;
      this.cFz = this.tc.nextInt(5) > 0;
   }

   @Override
   public void R(double var1, double var3, double var5) {
      this.uf = var1;
      this.ug = var3;
      this.uh = var5;
      if (this.cvj == 0.0F && this.cvh == 0.0F) {
         float var7 = bt.aG(var1 * var1 + var5 * var5);
         this.cvh = this.pn = (float)(bt.z(var1, var5) * 180.0 / Math.PI);
         this.cvj = this.po = (float)(bt.z(var3, (double)var7) * 180.0 / Math.PI);
      }
   }

   @Override
   public void DY() {
      this.cvC = this.gW;
      this.cvD = this.gX;
      this.cvE = this.gY;
      super.DY();
      this.gW = this.gW + this.uf;
      this.gX = this.gX + this.ug;
      this.gY = this.gY + this.uh;
      float var1 = bt.aG(this.uf * this.uf + this.uh * this.uh);
      this.pn = (float)(bt.z(this.uf, this.uh) * 180.0 / Math.PI);
      this.po = (float)(bt.z(this.ug, (double)var1) * 180.0 / Math.PI);

      while (this.po - this.cvj < -180.0F) {
         this.cvj -= 360.0F;
      }

      while (this.po - this.cvj >= 180.0F) {
         this.cvj += 360.0F;
      }

      while (this.pn - this.cvh < -180.0F) {
         this.cvh -= 360.0F;
      }

      while (this.pn - this.cvh >= 180.0F) {
         this.cvh += 360.0F;
      }

      this.po = this.cvj + (this.po - this.cvj) * 0.2F;
      this.pn = this.cvh + (this.pn - this.cvh) * 0.2F;
      if (!this.bes.dGM) {
         double var2 = this.anC - this.gW;
         double var4 = this.anB - this.gY;
         float var6 = (float)Math.sqrt(var2 * var2 + var4 * var4);
         float var7 = (float)bt.z(var4, var2);
         double var8 = (double)var1 + (double)(var6 - var1) * 0.0025;
         if (var6 < 1.0F) {
            var8 *= 0.8;
            this.ug *= 0.8;
         }

         this.uf = Math.cos((double)var7) * var8;
         this.uh = Math.sin((double)var7) * var8;
         if (this.gX < this.aTn) {
            this.ug = this.ug + (1.0 - this.ug) * 0.015F;
         } else {
            this.ug = this.ug + (-1.0 - this.ug) * 0.015F;
         }
      }

      float var10 = 0.25F;
      if (this.isInWater()) {
         for (int var3 = 0; var3 < 4; var3++) {
            this.bes.a(as.dAq, this.gW - this.uf * 0.25, this.gX - this.ug * 0.25, this.gY - this.uh * 0.25, this.uf, this.ug, this.uh);
         }
      } else {
         this.bes
            .a(
               as.dAK,
               this.gW - this.uf * 0.25 + this.tc.nextDouble() * 0.6 - 0.3,
               this.gX - this.ug * 0.25 - 0.5,
               this.gY - this.uh * 0.25 + this.tc.nextDouble() * 0.6 - 0.3,
               this.uf,
               this.ug,
               this.uh
            );
      }

      if (!this.bes.dGM) {
         this.setPosition(this.gW, this.gX, this.gY);
         this.cFy++;
         if (this.cFy > 80 && !this.bes.dGM) {
            this.Uf();
            if (this.cFz) {
               this.bes.H(new i(this.bes, this.gW, this.gX, this.gY, new ItemStack(Items.cVb)));
            } else {
               this.bes.e(2003, new net.minecraft.util.b(this), 0);
            }
         }
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }

   @Override
   public boolean Jo() {
      return false;
   }
}
