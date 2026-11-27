package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class b extends a {
   private boolean bnu;
   private int bnv;
   private double bnw;
   private double bnx;
   private double bny;
   private double bnz;
   private double bnA;

   public b(World var1, GameProfile var2) {
      super(var1, var2);
      this.cvJ = 0.0F;
      this.cvK = true;
      this.cLE = 0.25F;
      this.cuW = 10.0;
   }

   @Override
   public boolean a(ad var1, float var2) {
      return true;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.bnw = var1;
      this.bnx = var3;
      this.bny = var5;
      this.bnz = (double)var7;
      this.bnA = (double)var8;
      this.bnv = var9;
   }

   @Override
   public void DY() {
      this.cLE = 0.0F;
      super.DY();
      this.cxS = this.cxT;
      double var1 = this.gW - this.aTq;
      double var3 = this.gY - this.aTs;
      float var5 = bt.aG(var1 * var1 + var3 * var3) * 4.0F;
      if (var5 > 1.0F) {
         var5 = 1.0F;
      }

      this.cxT = this.cxT + (var5 - this.cxT) * 0.4F;
      this.cxU = this.cxU + this.cxT;
      if (!this.bnu && this.isEating() && this.cLn.cMS[this.cLn.cMU] != null) {
         ItemStack var6 = this.cLn.cMS[this.cLn.cMU];
         this.c(this.cLn.cMS[this.cLn.cMU], var6.bP().aq(var6));
         this.bnu = true;
      } else if (this.bnu && !this.isEating()) {
         this.acv();
         this.bnu = false;
      }
   }

   @Override
   public void DZ() {
      if (this.bnv > 0) {
         double var1 = this.gW + (this.bnw - this.gW) / (double)this.bnv;
         double var3 = this.gX + (this.bnx - this.gX) / (double)this.bnv;
         double var5 = this.gY + (this.bny - this.gY) / (double)this.bnv;
         double var7 = this.bnz - (double)this.pn;

         while (var7 < -180.0) {
            var7 += 360.0;
         }

         while (var7 >= 180.0) {
            var7 -= 360.0;
         }

         this.pn = (float)((double)this.pn + var7 / (double)this.bnv);
         this.po = (float)((double)this.po + (this.bnA - (double)this.po) / (double)this.bnv);
         this.bnv--;
         this.setPosition(var1, var3, var5);
         this.setRotation(this.pn, this.po);
      }

      this.aTu = this.aTt;
      this.WI();
      float var9 = bt.aG(this.uf * this.uf + this.uh * this.uh);
      float var2 = (float)Math.atan(-this.ug * 0.2F) * 15.0F;
      if (var9 > 0.1F) {
         var9 = 0.1F;
      }

      if (!this.aO || this.getHealth() <= 0.0F) {
         var9 = 0.0F;
      }

      if (this.aO || this.getHealth() <= 0.0F) {
         var2 = 0.0F;
      }

      this.aTt = this.aTt + (var9 - this.aTt) * 0.4F;
      this.aTv = this.aTv + (var2 - this.aTv) * 0.8F;
   }

   @Override
   public void c(int var1, ItemStack var2) {
      if (var1 == 0) {
         this.cLn.cMS[this.cLn.cMU] = var2;
      } else {
         this.cLn.cMT[var1 - 1] = var2;
      }
   }

   @Override
   public void a(ba var1) {
      net.minecraft.client.d.BL().bky.Fk().c(var1);
   }

   @Override
   public boolean c(int var1, String var2) {
      return false;
   }

   @Override
   public net.minecraft.util.b yY() {
      return new net.minecraft.util.b(this.gW + 0.5, this.gX + 0.5, this.gY + 0.5);
   }
}
