package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ad;
import net.minecraft.util.ag;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class b extends Entity {
   private boolean cFm = true;
   private double Ls = 0.07;
   private int cFn;
   private double cFo;
   private double cFp;
   private double cFq;
   private double cFr;
   private double cFs;
   private double cFt;
   private double cFu;
   private double cFv;

   public b(World var1) {
      super(var1);
      this.cuX = true;
      this.p(1.5F, 0.6F);
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   protected void Jm() {
      this.cvY.a(17, new Integer(0));
      this.cvY.a(18, new Integer(1));
      this.cvY.a(19, new Float(0.0F));
   }

   @Override
   public AxisAlignedBB W(Entity var1) {
      return var1.Ve();
   }

   @Override
   public AxisAlignedBB Jp() {
      return this.Ve();
   }

   @Override
   public boolean Jq() {
      return true;
   }

   public b(World var1, double var2, double var4, double var6) {
      this(var1);
      this.setPosition(var2, var4, var6);
      this.uf = 0.0;
      this.ug = 0.0;
      this.uh = 0.0;
      this.aTq = var2;
      this.aTr = var4;
      this.aTs = var6;
   }

   @Override
   public double UI() {
      return -0.3;
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (!this.bes.dGM && !this.cvw) {
         if (this.cuY != null && this.cuY == var1.dl() && var1 instanceof ag) {
            return false;
         } else {
            this.fb(-this.YO());
            this.fa(10);
            this.bd(this.YM() + var2 * 10.0F);
            this.Uy();
            boolean var3 = var1.dl() instanceof EntityPlayer && ((EntityPlayer)var1.dl()).cLJ.cNc;
            if (var3 || this.YM() > 40.0F) {
               if (this.cuY != null) {
                  this.cuY.E(this);
               }

               if (!var3 && this.bes.SU().gy("doEntityDrops")) {
                  this.a(Items.cTY, 1, 0.0F);
               }

               this.Uf();
            }

            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public void UM() {
      this.fb(-this.YO());
      this.fa(10);
      this.bd(this.YM() * 11.0F);
   }

   @Override
   public boolean UA() {
      return !this.cvw;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      if (var10 && this.cuY != null) {
         this.aTq = this.gW = var1;
         this.aTr = this.gX = var3;
         this.aTs = this.gY = var5;
         this.pn = var7;
         this.po = var8;
         this.cFn = 0;
         this.setPosition(var1, var3, var5);
         this.uf = this.cFt = 0.0;
         this.ug = this.cFu = 0.0;
         this.uh = this.cFv = 0.0;
      } else {
         if (this.cFm) {
            this.cFn = var9 + 5;
         } else {
            double var11 = var1 - this.gW;
            double var13 = var3 - this.gX;
            double var15 = var5 - this.gY;
            double var17 = var11 * var11 + var13 * var13 + var15 * var15;
            if (var17 <= 1.0) {
               return;
            }

            this.cFn = 3;
         }

         this.cFo = var1;
         this.cFp = var3;
         this.cFq = var5;
         this.cFr = (double)var7;
         this.cFs = (double)var8;
         this.uf = this.cFt;
         this.ug = this.cFu;
         this.uh = this.cFv;
      }
   }

   @Override
   public void R(double var1, double var3, double var5) {
      this.cFt = this.uf = var1;
      this.cFu = this.ug = var3;
      this.cFv = this.uh = var5;
   }

   @Override
   public void DY() {
      super.DY();
      if (this.YN() > 0) {
         this.fa(this.YN() - 1);
      }

      if (this.YM() > 0.0F) {
         this.bd(this.YM() - 1.0F);
      }

      this.aTq = this.gW;
      this.aTr = this.gX;
      this.aTs = this.gY;
      byte var1 = 5;
      double var2 = 0.0;

      for (int var4 = 0; var4 < 5; var4++) {
         double var5 = this.Ve().dwY + (this.Ve().dxb - this.Ve().dwY) * (double)(var4 + 0) / 5.0 - 0.125;
         double var7 = this.Ve().dwY + (this.Ve().dxb - this.Ve().dwY) * (double)(var4 + 1) / 5.0 - 0.125;
         AxisAlignedBB var9 = new AxisAlignedBB(this.Ve().dwX, var5, this.Ve().dwZ, this.Ve().dxa, var7, this.Ve().dxc);
         if (this.bes.c(var9, Material.bhT)) {
            var2 += 0.2;
         }
      }

      double var19 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
      if (var19 > 0.2975) {
         double var6 = Math.cos((double)this.pn * Math.PI / 180.0);
         double var8 = Math.sin((double)this.pn * Math.PI / 180.0);

         for (int var10 = 0; (double)var10 < 1.0 + var19 * 60.0; var10++) {
            double var11 = (double)(this.tc.nextFloat() * 2.0F - 1.0F);
            double var13 = (double)(this.tc.nextInt(2) * 2 - 1) * 0.7;
            if (this.tc.nextBoolean()) {
               double var15 = this.gW - var6 * var11 * 0.8 + var8 * var13;
               double var17 = this.gY - var8 * var11 * 0.8 - var6 * var13;
               this.bes.a(as.dAr, var15, this.gX - 0.125, var17, this.uf, this.ug, this.uh);
            } else {
               double var43 = this.gW + var6 + var8 * var11 * 0.7;
               double var44 = this.gY + var8 - var6 * var11 * 0.7;
               this.bes.a(as.dAr, var43, this.gX - 0.125, var44, this.uf, this.ug, this.uh);
            }
         }
      }

      if (this.bes.dGM && this.cFm) {
         if (this.cFn > 0) {
            double var23 = this.gW + (this.cFo - this.gW) / (double)this.cFn;
            double var31 = this.gX + (this.cFp - this.gX) / (double)this.cFn;
            double var36 = this.gY + (this.cFq - this.gY) / (double)this.cFn;
            double var40 = bt.aM(this.cFr - (double)this.pn);
            this.pn = (float)((double)this.pn + var40 / (double)this.cFn);
            this.po = (float)((double)this.po + (this.cFs - (double)this.po) / (double)this.cFn);
            this.cFn--;
            this.setPosition(var23, var31, var36);
            this.setRotation(this.pn, this.po);
         } else {
            double var24 = this.gW + this.uf;
            double var32 = this.gX + this.ug;
            double var37 = this.gY + this.uh;
            this.setPosition(var24, var32, var37);
            if (this.aO) {
               this.uf *= 0.5;
               this.ug *= 0.5;
               this.uh *= 0.5;
            }

            this.uf *= 0.99F;
            this.ug *= 0.95F;
            this.uh *= 0.99F;
         }
      } else {
         if (var2 < 1.0) {
            double var20 = var2 * 2.0 - 1.0;
            this.ug += 0.04F * var20;
         } else {
            if (this.ug < 0.0) {
               this.ug /= 2.0;
            }

            this.ug += 0.007F;
         }

         if (this.cuY instanceof EntityLivingBase var21) {
            float var25 = this.cuY.pn + -var21.cyo * 90.0F;
            this.uf = this.uf + -Math.sin((double)(var25 * (float) Math.PI / 180.0F)) * this.Ls * (double)var21.cyp * 0.05F;
            this.uh = this.uh + Math.cos((double)(var25 * (float) Math.PI / 180.0F)) * this.Ls * (double)var21.cyp * 0.05F;
         }

         double var22 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
         if (var22 > 0.35) {
            double var26 = 0.35 / var22;
            this.uf *= var26;
            this.uh *= var26;
            var22 = 0.35;
         }

         if (var22 > var19 && this.Ls < 0.35) {
            this.Ls = this.Ls + (0.35 - this.Ls) / 35.0;
            if (this.Ls > 0.35) {
               this.Ls = 0.35;
            }
         } else {
            this.Ls = this.Ls - (this.Ls - 0.07) / 35.0;
            if (this.Ls < 0.07) {
               this.Ls = 0.07;
            }
         }

         for (int var27 = 0; var27 < 4; var27++) {
            int var33 = bt.aI(this.gW + ((double)(var27 % 2) - 0.5) * 0.8);
            int var34 = bt.aI(this.gY + ((double)(var27 / 2) - 0.5) * 0.8);

            for (int var38 = 0; var38 < 2; var38++) {
               int var12 = bt.aI(this.gX) + var38;
               net.minecraft.util.b var41 = new net.minecraft.util.b(var33, var12, var34);
               Block var14 = this.bes.L(var41).dg();
               if (var14 == Blocks.cPZ) {
                  this.bes.aL(var41);
                  this.cvm = false;
               } else if (var14 == Blocks.cQP) {
                  this.bes.c(var41, true);
                  this.cvm = false;
               }
            }
         }

         if (this.aO) {
            this.uf *= 0.5;
            this.ug *= 0.5;
            this.uh *= 0.5;
         }

         this.A(this.uf, this.ug, this.uh);
         if (this.cvm && var19 > 0.2975) {
            if (!this.bes.dGM && !this.cvw) {
               this.Uf();
               if (this.bes.SU().gy("doEntityDrops")) {
                  for (int var28 = 0; var28 < 3; var28++) {
                     this.a(Item.I(Blocks.cOx), 1, 0.0F);
                  }

                  for (int var29 = 0; var29 < 2; var29++) {
                     this.a(Items.cSS, 1, 0.0F);
                  }
               }
            }
         } else {
            this.uf *= 0.99F;
            this.ug *= 0.95F;
            this.uh *= 0.99F;
         }

         this.po = 0.0F;
         double var30 = (double)this.pn;
         double var35 = this.aTq - this.gW;
         double var39 = this.aTs - this.gY;
         if (var35 * var35 + var39 * var39 > 0.001) {
            var30 = (double)((float)(bt.z(var39, var35) * 180.0 / Math.PI));
         }

         double var42 = bt.aM(var30 - (double)this.pn);
         if (var42 > 20.0) {
            var42 = 20.0;
         }

         if (var42 < -20.0) {
            var42 = -20.0;
         }

         this.pn = (float)((double)this.pn + var42);
         this.setRotation(this.pn, this.po);
         if (!this.bes.dGM) {
            List var16 = this.bes.b(this, this.Ve().af(0.2F, 0.0, 0.2F));
            if (var16 != null && !var16.isEmpty()) {
               for (int var45 = 0; var45 < var16.size(); var45++) {
                  Entity var18 = (Entity)var16.get(var45);
                  if (var18 != this.cuY && var18.Jq() && var18 instanceof b) {
                     var18.V(this);
                  }
               }
            }

            if (this.cuY != null && this.cuY.cvw) {
               this.cuY = null;
            }
         }
      }
   }

   @Override
   public void UH() {
      if (this.cuY != null) {
         double var1 = Math.cos((double)this.pn * Math.PI / 180.0) * 0.4;
         double var3 = Math.sin((double)this.pn * Math.PI / 180.0) * 0.4;
         this.cuY.setPosition(this.gW + var1, this.gX + this.UI() + this.cuY.Mv(), this.gY + var3);
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
   }

   @Override
   public boolean o(EntityPlayer var1) {
      if (this.cuY != null && this.cuY instanceof EntityPlayer && this.cuY != var1) {
         return true;
      } else {
         if (!this.bes.dGM) {
            var1.E(this);
         }

         return true;
      }
   }

   @Override
   protected void a(double var1, boolean var3, Block var4, net.minecraft.util.b var5) {
      if (var3) {
         if (this.cvA > 3.0F) {
            this.r(this.cvA, 1.0F);
            if (!this.bes.dGM && !this.cvw) {
               this.Uf();
               if (this.bes.SU().gy("doEntityDrops")) {
                  for (int var6 = 0; var6 < 3; var6++) {
                     this.a(Item.I(Blocks.cOx), 1, 0.0F);
                  }

                  for (int var7 = 0; var7 < 2; var7++) {
                     this.a(Items.cSS, 1, 0.0F);
                  }
               }
            }

            this.cvA = 0.0F;
         }
      } else if (this.bes.L(new net.minecraft.util.b(this).arK()).dg().xO() != Material.bhT && var1 < 0.0) {
         this.cvA = (float)((double)this.cvA - var1);
      }
   }

   public void bd(float var1) {
      this.cvY.b(19, var1);
   }

   public float YM() {
      return this.cvY.eo(19);
   }

   public void fa(int var1) {
      this.cvY.b(17, var1);
   }

   public int YN() {
      return this.cvY.en(17);
   }

   public void fb(int var1) {
      this.cvY.b(18, var1);
   }

   public int YO() {
      return this.cvY.en(18);
   }

   public void aV(boolean var1) {
      this.cFm = var1;
   }
}
