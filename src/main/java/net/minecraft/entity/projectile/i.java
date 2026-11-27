package net.minecraft.entity.projectile;

import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.util.cf;
import net.minecraft.world.World;
import net.minecraft.world.ai;

public abstract class i extends Entity implements ag {
   private int cNg = -1;
   private int cNh = -1;
   private int cNi = -1;
   private Block cNj;
   protected boolean cNl;
   public int cNT;
   private EntityLivingBase cNU;
   private String cNV;
   private int cNp;
   private int cNq;

   public i(World var1) {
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

   public i(World var1, EntityLivingBase var2) {
      super(var1);
      this.cNU = var2;
      this.p(0.25F, 0.25F);
      this.b(var2.gW, var2.gX + (double)var2.getEyeHeight(), var2.gY, var2.pn, var2.po);
      this.gW = this.gW - (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.gX -= 0.1F;
      this.gY = this.gY - (double)(bt.bx(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.setPosition(this.gW, this.gX, this.gY);
      float var3 = 0.4F;
      this.uf = (double)(-bt.bx(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * 0.4F);
      this.uh = (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * 0.4F);
      this.ug = (double)(-bt.bx((this.po + this.YR()) / 180.0F * (float) Math.PI) * 0.4F);
      this.c(this.uf, this.ug, this.uh, this.YQ(), 1.0F);
   }

   public i(World var1, double var2, double var4, double var6) {
      super(var1);
      this.cNp = 0;
      this.p(0.25F, 0.25F);
      this.setPosition(var2, var4, var6);
   }

   protected float YQ() {
      return 1.5F;
   }

   protected float YR() {
      return 0.0F;
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float var9 = bt.aG(var1 * var1 + var3 * var3 + var5 * var5);
      var1 /= (double)var9;
      var3 /= (double)var9;
      var5 /= (double)var9;
      var1 += this.tc.nextGaussian() * 0.0075F * (double)var8;
      var3 += this.tc.nextGaussian() * 0.0075F * (double)var8;
      var5 += this.tc.nextGaussian() * 0.0075F * (double)var8;
      var1 *= (double)var7;
      var3 *= (double)var7;
      var5 *= (double)var7;
      this.uf = var1;
      this.ug = var3;
      this.uh = var5;
      float var10 = bt.aG(var1 * var1 + var5 * var5);
      this.cvh = this.pn = (float)(bt.z(var1, var5) * 180.0 / Math.PI);
      this.cvj = this.po = (float)(bt.z(var3, (double)var10) * 180.0 / Math.PI);
      this.cNp = 0;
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
      if (this.cNT > 0) {
         this.cNT--;
      }

      if (this.cNl) {
         if (this.bes.L(new net.minecraft.util.b(this.cNg, this.cNh, this.cNi)).dg() == this.cNj) {
            this.cNp++;
            if (this.cNp == 1200) {
               this.Uf();
            }

            return;
         }

         this.cNl = false;
         this.uf = this.uf * (double)(this.tc.nextFloat() * 0.2F);
         this.ug = this.ug * (double)(this.tc.nextFloat() * 0.2F);
         this.uh = this.uh * (double)(this.tc.nextFloat() * 0.2F);
         this.cNp = 0;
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

      if (!this.bes.dGM) {
         Entity var4 = null;
         List var5 = this.bes.b(this, this.Ve().ae(this.uf, this.ug, this.uh).af(1.0, 1.0, 1.0));
         double var6 = 0.0;
         EntityLivingBase var8 = this.adD();

         for (int var9 = 0; var9 < var5.size(); var9++) {
            Entity var10 = (Entity)var5.get(var9);
            if (var10.UA() && (var10 != var8 || this.cNq >= 5)) {
               float var11 = 0.3F;
               AxisAlignedBB var12 = var10.Ve().af(0.3F, 0.3F, 0.3F);
               ce var13 = var12.c(var1, var2);
               if (var13 != null) {
                  double var14 = var1.y(var13.dei);
                  if (var14 < var6 || var6 == 0.0) {
                     var4 = var10;
                     var6 = var14;
                  }
               }
            }
         }

         if (var4 != null) {
            var3 = new ce(var4);
         }
      }

      if (var3 != null) {
         if (var3.dCK == cf.dCO && this.bes.L(var3.dh()).dg() == Blocks.cQq) {
            this.ac(var3.dh());
         } else {
            this.f(var3);
         }
      }

      this.gW = this.gW + this.uf;
      this.gX = this.gX + this.ug;
      this.gY = this.gY + this.uh;
      float var18 = bt.aG(this.uf * this.uf + this.uh * this.uh);
      this.pn = (float)(bt.z(this.uf, this.uh) * 180.0 / Math.PI);
      this.po = (float)(bt.z(this.ug, (double)var18) * 180.0 / Math.PI);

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
      float var19 = 0.99F;
      float var20 = this.YP();
      if (this.isInWater()) {
         for (int var7 = 0; var7 < 4; var7++) {
            float var21 = 0.25F;
            this.bes.a(as.dAq, this.gW - this.uf * 0.25, this.gX - this.ug * 0.25, this.gY - this.uh * 0.25, this.uf, this.ug, this.uh);
         }

         var19 = 0.8F;
      }

      this.uf *= (double)var19;
      this.ug *= (double)var19;
      this.uh *= (double)var19;
      this.ug -= (double)var20;
      this.setPosition(this.gW, this.gX, this.gY);
   }

   protected float YP() {
      return 0.03F;
   }

   protected abstract void f(ce var1);

   @Override
   public void d(n var1) {
      var1.a("xTile", (short)this.cNg);
      var1.a("yTile", (short)this.cNh);
      var1.a("zTile", (short)this.cNi);
      ResourceLocation var2 = Block.aVt.y(this.cNj);
      var1.R("inTile", var2 == null ? "" : var2.toString());
      var1.a("shake", (byte)this.cNT);
      var1.a("inGround", (byte)(this.cNl ? 1 : 0));
      if ((this.cNV == null || this.cNV.length() == 0) && this.cNU instanceof EntityPlayer) {
         this.cNV = this.cNU.yH();
      }

      var1.R("ownerName", this.cNV == null ? "" : this.cNV);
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

      this.cNT = var1.eH("shake") & 255;
      this.cNl = var1.eH("inGround") == 1;
      this.cNU = null;
      this.cNV = var1.eN("ownerName");
      if (this.cNV != null && this.cNV.length() == 0) {
         this.cNV = null;
      }

      this.cNU = this.adD();
   }

   public EntityLivingBase adD() {
      if (this.cNU == null && this.cNV != null && this.cNV.length() > 0) {
         this.cNU = this.bes.gB(this.cNV);
         if (this.cNU == null && this.bes instanceof ai) {
            try {
               Entity var1 = ((ai)this.bes).j(UUID.fromString(this.cNV));
               if (var1 instanceof EntityLivingBase) {
                  this.cNU = (EntityLivingBase)var1;
               }
            } catch (Throwable var2) {
               this.cNU = null;
            }
         }
      }

      return this.cNU;
   }
}
