package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class h extends Entity {
   private int bJU;
   private int bKp;

   public h(World var1) {
      super(var1);
      this.p(0.25F, 0.25F);
   }

   @Override
   protected void Jm() {
      this.cvY.ao(8, 5);
   }

   @Override
   public boolean aq(double var1) {
      return var1 < 4096.0;
   }

   public h(World var1, double var2, double var4, double var6, ItemStack var8) {
      super(var1);
      this.bJU = 0;
      this.p(0.25F, 0.25F);
      this.setPosition(var2, var4, var6);
      byte var9 = 1;
      if (var8 != null && var8.aeV()) {
         this.cvY.b(8, var8);
         net.minecraft.nbt.n var10 = var8.aeW();
         net.minecraft.nbt.n var11 = var10.eQ("Fireworks");
         if (var11 != null) {
            var9 += var11.eH("Flight");
         }
      }

      this.uf = this.tc.nextGaussian() * 0.001;
      this.uh = this.tc.nextGaussian() * 0.001;
      this.ug = 0.05;
      this.bKp = 10 * var9 + this.tc.nextInt(6) + this.tc.nextInt(7);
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
      this.uf *= 1.15;
      this.uh *= 1.15;
      this.ug += 0.04;
      this.A(this.uf, this.ug, this.uh);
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
      if (this.bJU == 0 && !this.Uq()) {
         this.bes.a(this, "fireworks.launch", 3.0F, 1.0F);
      }

      this.bJU++;
      if (this.bes.dGM && this.bJU % 2 < 2) {
         this.bes.a(as.dAp, this.gW, this.gX - 0.3, this.gY, this.tc.nextGaussian() * 0.05, -this.ug * 0.5, this.tc.nextGaussian() * 0.05);
      }

      if (!this.bes.dGM && this.bJU > this.bKp) {
         this.bes.a(this, (byte)17);
         this.Uf();
      }
   }

   @Override
   public void a(byte var1) {
      if (var1 == 17 && this.bes.dGM) {
         ItemStack var2 = this.cvY.eq(8);
         net.minecraft.nbt.n var3 = null;
         if (var2 != null && var2.aeV()) {
            var3 = var2.aeW().eQ("Fireworks");
         }

         this.bes.a(this.gW, this.gX, this.gY, this.uf, this.ug, this.uh, var3);
      }

      super.a(var1);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      var1.B("Life", this.bJU);
      var1.B("LifeTime", this.bKp);
      ItemStack var2 = this.cvY.eq(8);
      if (var2 != null) {
         net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
         var2.t(var3);
         var1.b("FireworksItem", var3);
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      this.bJU = var1.eJ("Life");
      this.bKp = var1.eJ("LifeTime");
      net.minecraft.nbt.n var2 = var1.eQ("FireworksItem");
      if (var2 != null) {
         ItemStack var3 = ItemStack.s(var2);
         if (var3 != null) {
            this.cvY.b(8, var3);
         }
      }
   }

   @Override
   public float ag(float var1) {
      return super.ag(var1);
   }

   @Override
   public int af(float var1) {
      return super.af(var1);
   }

   @Override
   public boolean Jo() {
      return false;
   }
}
