package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public abstract class c extends Entity {
   private int cNg = -1;
   private int cNh = -1;
   private int cNi = -1;
   private Block cNj;
   private boolean cNl;
   public EntityLivingBase cNt;
   private int cNu;
   private int cNq;
   public double cNv;
   public double cNw;
   public double cNx;

   public c(World var1) {
      super(var1);
      this.p(1.0F, 1.0F);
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

   public c(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1);
      this.p(1.0F, 1.0F);
      this.b(var2, var4, var6, this.pn, this.po);
      this.setPosition(var2, var4, var6);
      double var14 = (double)bt.aG(var8 * var8 + var10 * var10 + var12 * var12);
      this.cNv = var8 / var14 * 0.1;
      this.cNw = var10 / var14 * 0.1;
      this.cNx = var12 / var14 * 0.1;
   }

   public c(World var1, EntityLivingBase var2, double var3, double var5, double var7) {
      super(var1);
      this.cNt = var2;
      this.p(1.0F, 1.0F);
      this.b(var2.gW, var2.gX, var2.gY, var2.pn, var2.po);
      this.setPosition(this.gW, this.gX, this.gY);
      this.uf = this.ug = this.uh = 0.0;
      var3 += this.tc.nextGaussian() * 0.4;
      var5 += this.tc.nextGaussian() * 0.4;
      var7 += this.tc.nextGaussian() * 0.4;
      double var9 = (double)bt.aG(var3 * var3 + var5 * var5 + var7 * var7);
      this.cNv = var3 / var9 * 0.1;
      this.cNw = var5 / var9 * 0.1;
      this.cNx = var7 / var9 * 0.1;
   }

   @Override
   public void DY() {
      if (this.bes.dGM || (this.cNt == null || !this.cNt.cvw) && this.bes.aJ(new net.minecraft.util.b(this))) {
         super.DY();
         this.ev(1);
         if (this.cNl) {
            if (this.bes.L(new net.minecraft.util.b(this.cNg, this.cNh, this.cNi)).dg() == this.cNj) {
               this.cNu++;
               if (this.cNu == 600) {
                  this.Uf();
               }

               return;
            }

            this.cNl = false;
            this.uf = this.uf * (double)(this.tc.nextFloat() * 0.2F);
            this.ug = this.ug * (double)(this.tc.nextFloat() * 0.2F);
            this.uh = this.uh * (double)(this.tc.nextFloat() * 0.2F);
            this.cNu = 0;
            this.cNq = 0;
         } else {
            this.cNq++;
         }

         Vec3 var1 = new Vec3(this.gW, this.gX, this.gY);
         Vec3 var2 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         ce var3 = this.bes.d(var1, var2);
         var1 = new Vec3(this.gW, this.gX, this.gY);
         var2 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         if (var3 != null) {
            var2 = new Vec3(var3.dei.dDW, var3.dei.dDX, var3.dei.dDY);
         }

         Entity var4 = null;
         List var5 = this.bes.b(this, this.Ve().ae(this.uf, this.ug, this.uh).af(1.0, 1.0, 1.0));
         double var6 = 0.0;

         for (int var8 = 0; var8 < var5.size(); var8++) {
            Entity var9 = (Entity)var5.get(var8);
            if (var9.UA() && (!var9.X(this.cNt) || this.cNq >= 25)) {
               float var10 = 0.3F;
               AxisAlignedBB var11 = var9.Ve().af(0.3F, 0.3F, 0.3F);
               ce var12 = var11.c(var1, var2);
               if (var12 != null) {
                  double var13 = var1.y(var12.dei);
                  if (var13 < var6 || var6 == 0.0) {
                     var4 = var9;
                     var6 = var13;
                  }
               }
            }
         }

         if (var4 != null) {
            var3 = new ce(var4);
         }

         if (var3 != null) {
            this.f(var3);
         }

         this.gW = this.gW + this.uf;
         this.gX = this.gX + this.ug;
         this.gY = this.gY + this.uh;
         float var17 = bt.aG(this.uf * this.uf + this.uh * this.uh);
         this.pn = (float)(bt.z(this.uh, this.uf) * 180.0 / Math.PI) + 90.0F;
         this.po = (float)(bt.z((double)var17, this.ug) * 180.0 / Math.PI) - 90.0F;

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
         float var18 = this.ady();
         if (this.isInWater()) {
            for (int var19 = 0; var19 < 4; var19++) {
               float var20 = 0.25F;
               this.bes.a(as.dAq, this.gW - this.uf * 0.25, this.gX - this.ug * 0.25, this.gY - this.uh * 0.25, this.uf, this.ug, this.uh);
            }

            var18 = 0.8F;
         }

         this.uf = this.uf + this.cNv;
         this.ug = this.ug + this.cNw;
         this.uh = this.uh + this.cNx;
         this.uf *= (double)var18;
         this.ug *= (double)var18;
         this.uh *= (double)var18;
         this.bes.a(as.dAx, this.gW, this.gX + 0.5, this.gY, 0.0, 0.0, 0.0);
         this.setPosition(this.gW, this.gX, this.gY);
      } else {
         this.Uf();
      }
   }

   protected float ady() {
      return 0.95F;
   }

   protected abstract void f(ce var1);

   @Override
   public void d(n var1) {
      var1.a("xTile", (short)this.cNg);
      var1.a("yTile", (short)this.cNh);
      var1.a("zTile", (short)this.cNi);
      ResourceLocation var2 = Block.aVt.y(this.cNj);
      var1.R("inTile", var2 == null ? "" : var2.toString());
      var1.a("inGround", (byte)(this.cNl ? 1 : 0));
      var1.b("direction", this.b(new double[]{this.uf, this.ug, this.uh}));
   }

   @Override
   public void e(n var1) {
      this.cNg = var1.eI("xTile");
      this.cNh = var1.eI("yTile");
      this.cNi = var1.eI("zTile");
      if (var1.C("inTile", 8)) {
         this.cNj = Block.ct(var1.eN("inTile"));
      } else {
         this.cNj = Block.aK(var1.eH("inTile") & 255);
      }

      this.cNl = var1.eH("inGround") == 1;
      if (var1.C("direction", 9)) {
         v var2 = var1.D("direction", 6);
         this.uf = var2.gk(0);
         this.ug = var2.gk(1);
         this.uh = var2.gk(2);
      } else {
         this.Uf();
      }
   }

   @Override
   public boolean UA() {
      return true;
   }

   @Override
   public float UJ() {
      return 1.0F;
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         this.Uy();
         if (var1.dl() != null) {
            Vec3 var3 = var1.dl().UK();
            if (var3 != null) {
               this.uf = var3.dDW;
               this.ug = var3.dDX;
               this.uh = var3.dDY;
               this.cNv = this.uf * 0.1;
               this.cNw = this.ug * 0.1;
               this.cNx = this.uh * 0.1;
            }

            if (var1.dl() instanceof EntityLivingBase) {
               this.cNt = (EntityLivingBase)var1.dl();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public float ag(float var1) {
      return 1.0F;
   }

   @Override
   public int af(float var1) {
      return 15728880;
   }
}
