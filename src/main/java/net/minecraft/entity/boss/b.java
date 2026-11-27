package net.minecraft.entity.boss;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ac;
import net.minecraft.entity.aj;
import net.minecraft.entity.p;
import net.minecraft.entity.item.w;
import net.minecraft.entity.monster.aw;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.af;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class b extends p implements ac, f, aw {
   public double anC;
   public double aTn;
   public double anB;
   public double[][] cEs = new double[64][3];
   public int cEt = -1;
   public c[] cEu;
   public c cEv;
   public c cEw;
   public c cEx;
   public c cEy;
   public c cEz;
   public c cEA;
   public c cEB;
   public float cEC;
   public float cED;
   public boolean cEE;
   public boolean cEF;
   private Entity by;
   public int cEG;
   public net.minecraft.entity.item.c cEH;

   public b(World var1) {
      super(var1);
      this.cEu = new c[]{
         this.cEv = new c(this, "head", 6.0F, 6.0F),
         this.cEw = new c(this, "body", 8.0F, 8.0F),
         this.cEx = new c(this, "tail", 4.0F, 4.0F),
         this.cEy = new c(this, "tail", 4.0F, 4.0F),
         this.cEz = new c(this, "tail", 4.0F, 4.0F),
         this.cEA = new c(this, "wing", 4.0F, 4.0F),
         this.cEB = new c(this, "wing", 4.0F, 4.0F)
      };
      this.aY(this.getMaxHealth());
      this.p(16.0F, 8.0F);
      this.cvK = true;
      this.cvX = true;
      this.aTn = 100.0;
      this.cwf = true;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(aj.czF).as(200.0);
   }

   @Override
   protected void Jm() {
      super.Jm();
   }

   public double[] g(int var1, float var2) {
      if (this.getHealth() <= 0.0F) {
         var2 = 0.0F;
      }

      var2 = 1.0F - var2;
      int var3 = this.cEt - var1 * 1 & 63;
      int var4 = this.cEt - var1 * 1 - 1 & 63;
      double[] var5 = new double[3];
      double var6 = this.cEs[var3][0];
      double var8 = bt.aM(this.cEs[var4][0] - var6);
      var5[0] = var6 + var8 * (double)var2;
      var6 = this.cEs[var3][1];
      var8 = this.cEs[var4][1] - var6;
      var5[1] = var6 + var8 * (double)var2;
      var5[2] = this.cEs[var3][2] + (this.cEs[var4][2] - this.cEs[var3][2]) * (double)var2;
      return var5;
   }

   @Override
   public void DZ() {
      if (this.bes.dGM) {
         float var1 = bt.bB(this.cED * (float) Math.PI * 2.0F);
         float var2 = bt.bB(this.cEC * (float) Math.PI * 2.0F);
         if (var2 <= -0.3F && var1 >= -0.3F && !this.Uq()) {
            this.bes.a(this.gW, this.gX, this.gY, "mob.enderdragon.wings", 5.0F, 0.8F + this.tc.nextFloat() * 0.3F, false);
         }
      }

      this.cEC = this.cED;
      if (this.getHealth() <= 0.0F) {
         float var27 = (this.tc.nextFloat() - 0.5F) * 8.0F;
         float var30 = (this.tc.nextFloat() - 0.5F) * 4.0F;
         float var3 = (this.tc.nextFloat() - 0.5F) * 8.0F;
         this.bes.a(as.dAn, this.gW + (double)var27, this.gX + 2.0 + (double)var30, this.gY + (double)var3, 0.0, 0.0, 0.0);
      } else {
         this.Ys();
         float var28 = 0.2F / (bt.aG(this.uf * this.uf + this.uh * this.uh) * 10.0F + 1.0F);
         var28 *= (float)Math.pow(2.0, this.ug);
         if (this.cEF) {
            this.cED += var28 * 0.5F;
         } else {
            this.cED += var28;
         }

         this.pn = bt.bN(this.pn);
         if (this.Wf()) {
            this.cED = 0.5F;
         } else {
            if (this.cEt < 0) {
               for (int var31 = 0; var31 < this.cEs.length; var31++) {
                  this.cEs[var31][0] = (double)this.pn;
                  this.cEs[var31][1] = this.gX;
               }
            }

            if (++this.cEt == this.cEs.length) {
               this.cEt = 0;
            }

            this.cEs[this.cEt][0] = (double)this.pn;
            this.cEs[this.cEt][1] = this.gX;
            if (this.bes.dGM) {
               if (this.cyr > 0) {
                  double var33 = this.gW + (this.cys - this.gW) / (double)this.cyr;
                  double var38 = this.gX + (this.cyt - this.gX) / (double)this.cyr;
                  double var40 = this.gY + (this.cyu - this.gY) / (double)this.cyr;
                  double var42 = bt.aM(this.cyv - (double)this.pn);
                  this.pn = (float)((double)this.pn + var42 / (double)this.cyr);
                  this.po = (float)((double)this.po + (this.cyw - (double)this.po) / (double)this.cyr);
                  this.cyr--;
                  this.setPosition(var33, var38, var40);
                  this.setRotation(this.pn, this.po);
               }
            } else {
               double var32 = this.anC - this.gW;
               double var4 = this.aTn - this.gX;
               double var6 = this.anB - this.gY;
               double var8 = var32 * var32 + var4 * var4 + var6 * var6;
               if (this.by != null) {
                  this.anC = this.by.gW;
                  this.anB = this.by.gY;
                  double var10 = this.anC - this.gW;
                  double var12 = this.anB - this.gY;
                  double var14 = Math.sqrt(var10 * var10 + var12 * var12);
                  double var16 = 0.4F + var14 / 80.0 - 1.0;
                  if (var16 > 10.0) {
                     var16 = 10.0;
                  }

                  this.aTn = this.by.Ve().dwY + var16;
               } else {
                  this.anC = this.anC + this.tc.nextGaussian() * 2.0;
                  this.anB = this.anB + this.tc.nextGaussian() * 2.0;
               }

               if (this.cEE || var8 < 100.0 || var8 > 22500.0 || this.cvm || this.cvr) {
                  this.Yt();
               }

               var4 /= (double)bt.aG(var32 * var32 + var6 * var6);
               float var44 = 0.6F;
               var4 = bt.aj(var4, -0.6F, 0.6F);
               this.ug += var4 * 0.1F;
               this.pn = bt.bN(this.pn);
               double var11 = 180.0 - bt.z(var32, var6) * 180.0 / Math.PI;
               double var13 = bt.aM(var11 - (double)this.pn);
               if (var13 > 50.0) {
                  var13 = 50.0;
               }

               if (var13 < -50.0) {
                  var13 = -50.0;
               }

               Vec3 var15 = new Vec3(this.anC - this.gW, this.aTn - this.gX, this.anB - this.gY).auD();
               double var51 = (double)(-bt.bB(this.pn * (float) Math.PI / 180.0F));
               Vec3 var18 = new Vec3((double)bt.bx(this.pn * (float) Math.PI / 180.0F), this.ug, var51).auD();
               float var19 = ((float)var18.t(var15) + 0.5F) / 1.5F;
               if (var19 < 0.0F) {
                  var19 = 0.0F;
               }

               this.cyq *= 0.8F;
               float var20 = bt.aG(this.uf * this.uf + this.uh * this.uh) * 1.0F + 1.0F;
               double var21 = Math.sqrt(this.uf * this.uf + this.uh * this.uh) * 1.0 + 1.0;
               if (var21 > 40.0) {
                  var21 = 40.0;
               }

               this.cyq = (float)((double)this.cyq + var13 * (0.7F / var21 / (double)var20));
               this.pn = this.pn + this.cyq * 0.1F;
               float var23 = (float)(2.0 / (var21 + 1.0));
               float var24 = 0.06F;
               this.s(0.0F, -1.0F, 0.06F * (var19 * var23 + (1.0F - var23)));
               if (this.cEF) {
                  this.A(this.uf * 0.8F, this.ug * 0.8F, this.uh * 0.8F);
               } else {
                  this.A(this.uf, this.ug, this.uh);
               }

               Vec3 var25 = new Vec3(this.uf, this.ug, this.uh).auD();
               float var26 = ((float)var25.t(var18) + 1.0F) / 2.0F;
               var26 = 0.8F + 0.15F * var26;
               this.uf *= (double)var26;
               this.uh *= (double)var26;
               this.ug *= 0.91F;
            }

            this.cxY = this.pn;
            this.cEv.width = this.cEv.height = 3.0F;
            this.cEx.width = this.cEx.height = 2.0F;
            this.cEy.width = this.cEy.height = 2.0F;
            this.cEz.width = this.cEz.height = 2.0F;
            this.cEw.height = 3.0F;
            this.cEw.width = 5.0F;
            this.cEA.height = 2.0F;
            this.cEA.width = 4.0F;
            this.cEB.height = 3.0F;
            this.cEB.width = 4.0F;
            float var34 = (float)(this.g(5, 1.0F)[1] - this.g(10, 1.0F)[1]) * 10.0F / 180.0F * (float) Math.PI;
            float var35 = bt.bB(var34);
            float var39 = -bt.bx(var34);
            float var5 = this.pn * (float) Math.PI / 180.0F;
            float var41 = bt.bx(var5);
            float var7 = bt.bB(var5);
            this.cEw.DY();
            this.cEw.b(this.gW + (double)(var41 * 0.5F), this.gX, this.gY - (double)(var7 * 0.5F), 0.0F, 0.0F);
            this.cEA.DY();
            this.cEA.b(this.gW + (double)(var7 * 4.5F), this.gX + 2.0, this.gY + (double)(var41 * 4.5F), 0.0F, 0.0F);
            this.cEB.DY();
            this.cEB.b(this.gW - (double)(var7 * 4.5F), this.gX + 2.0, this.gY - (double)(var41 * 4.5F), 0.0F, 0.0F);
            if (!this.bes.dGM && this.cxN == 0) {
               this.E(this.bes.b(this, this.cEA.Ve().af(4.0, 2.0, 4.0).ag(0.0, -2.0, 0.0)));
               this.E(this.bes.b(this, this.cEB.Ve().af(4.0, 2.0, 4.0).ag(0.0, -2.0, 0.0)));
               this.F(this.bes.b(this, this.cEv.Ve().af(1.0, 1.0, 1.0)));
            }

            double[] var43 = this.g(5, 1.0F);
            double[] var9 = this.g(0, 1.0F);
            float var45 = bt.bx(this.pn * (float) Math.PI / 180.0F - this.cyq * 0.01F);
            float var46 = bt.bB(this.pn * (float) Math.PI / 180.0F - this.cyq * 0.01F);
            this.cEv.DY();
            this.cEv
               .b(
                  this.gW + (double)(var45 * 5.5F * var35),
                  this.gX + (var9[1] - var43[1]) * 1.0 + (double)(var39 * 5.5F),
                  this.gY - (double)(var46 * 5.5F * var35),
                  0.0F,
                  0.0F
               );

            for (int var47 = 0; var47 < 3; var47++) {
               c var48 = null;
               if (var47 == 0) {
                  var48 = this.cEx;
               }

               if (var47 == 1) {
                  var48 = this.cEy;
               }

               if (var47 == 2) {
                  var48 = this.cEz;
               }

               double[] var49 = this.g(12 + var47 * 2, 1.0F);
               float var50 = this.pn * (float) Math.PI / 180.0F + this.at(var49[0] - var43[0]) * (float) Math.PI / 180.0F * 1.0F;
               float var52 = bt.bx(var50);
               float var17 = bt.bB(var50);
               float var53 = 1.5F;
               float var54 = (float)(var47 + 1) * 2.0F;
               var48.DY();
               var48.b(
                  this.gW - (double)((var41 * 1.5F + var52 * var54) * var35),
                  this.gX + (var49[1] - var43[1]) * 1.0 - (double)((var54 + 1.5F) * var39) + 1.5,
                  this.gY + (double)((var7 * 1.5F + var17 * var54) * var35),
                  0.0F,
                  0.0F
               );
            }

            if (!this.bes.dGM) {
               this.cEF = this.o(this.cEv.Ve()) | this.o(this.cEw.Ve());
            }
         }
      }
   }

   private void Ys() {
      if (this.cEH != null) {
         if (this.cEH.cvw) {
            if (!this.bes.dGM) {
               this.a(this.cEv, ad.b(null), 10.0F);
            }

            this.cEH = null;
         } else if (this.aUE % 10 == 0 && this.getHealth() < this.getMaxHealth()) {
            this.aY(this.getHealth() + 1.0F);
         }
      }

      if (this.tc.nextInt(10) == 0) {
         float var1 = 32.0F;
         List var2 = this.bes.a(net.minecraft.entity.item.c.class, this.Ve().af(32.0, 32.0, 32.0));
         net.minecraft.entity.item.c var3 = null;
         double var4 = Double.MAX_VALUE;

         for (net.minecraft.entity.item.c var7 : var2) {
            double var8 = var7.U(this);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }

         this.cEH = var3;
      }
   }

   private void E(List<Entity> var1) {
      double var2 = (this.cEw.Ve().dwX + this.cEw.Ve().dxa) / 2.0;
      double var4 = (this.cEw.Ve().dwZ + this.cEw.Ve().dxc) / 2.0;

      for (Entity var7 : var1) {
         if (var7 instanceof EntityLivingBase) {
            double var8 = var7.gW - var2;
            double var10 = var7.gY - var4;
            double var12 = var8 * var8 + var10 * var10;
            var7.P(var8 / var12 * 4.0, 0.2F, var10 / var12 * 4.0);
         }
      }
   }

   private void F(List<Entity> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         Entity var3 = (Entity)var1.get(var2);
         if (var3 instanceof EntityLivingBase) {
            var3.a(ad.ac(this), 10.0F);
            this.c(this, var3);
         }
      }
   }

   private void Yt() {
      this.cEE = false;
      ArrayList var1 = Lists.newArrayList(this.bes.dGo);
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (((EntityPlayer)var2.next()).DL()) {
            var2.remove();
         }
      }

      if (this.tc.nextInt(2) == 0 && !var1.isEmpty()) {
         this.by = (Entity)var1.get(this.tc.nextInt(var1.size()));
      } else {
         boolean var9;
         do {
            this.anC = 0.0;
            this.aTn = (double)(70.0F + this.tc.nextFloat() * 50.0F);
            this.anB = 0.0;
            this.anC = this.anC + (double)(this.tc.nextFloat() * 120.0F - 60.0F);
            this.anB = this.anB + (double)(this.tc.nextFloat() * 120.0F - 60.0F);
            double var3 = this.gW - this.anC;
            double var5 = this.gX - this.aTn;
            double var7 = this.gY - this.anB;
            var9 = var3 * var3 + var5 * var5 + var7 * var7 > 100.0;
         } while (!var9);

         this.by = null;
      }
   }

   private float at(double var1) {
      return (float)bt.aM(var1);
   }

   private boolean o(AxisAlignedBB var1) {
      int var2 = bt.aI(var1.dwX);
      int var3 = bt.aI(var1.dwY);
      int var4 = bt.aI(var1.dwZ);
      int var5 = bt.aI(var1.dxa);
      int var6 = bt.aI(var1.dxb);
      int var7 = bt.aI(var1.dxc);
      boolean var8 = false;
      boolean var9 = false;

      for (int var10 = var2; var10 <= var5; var10++) {
         for (int var11 = var3; var11 <= var6; var11++) {
            for (int var12 = var4; var12 <= var7; var12++) {
               net.minecraft.util.b var13 = new net.minecraft.util.b(var10, var11, var12);
               Block var14 = this.bes.L(var13).dg();
               if (var14.xO() != Material.bhM) {
                  if (var14 != Blocks.cRN
                     && var14 != Blocks.cPr
                     && var14 != Blocks.cQZ
                     && var14 != Blocks.cOz
                     && var14 != Blocks.cRp
                     && this.bes.SU().gy("mobGriefing")) {
                     var9 = this.bes.aL(var13) || var9;
                  } else {
                     var8 = true;
                  }
               }
            }
         }
      }

      if (var9) {
         double var16 = var1.dwX + (var1.dxa - var1.dwX) * (double)this.tc.nextFloat();
         double var17 = var1.dwY + (var1.dxb - var1.dwY) * (double)this.tc.nextFloat();
         double var18 = var1.dwZ + (var1.dxc - var1.dwZ) * (double)this.tc.nextFloat();
         this.bes.a(as.dAn, var16, var17, var18, 0.0, 0.0, 0.0);
      }

      return var8;
   }

   @Override
   public boolean a(c var1, ad var2, float var3) {
      if (var1 != this.cEv) {
         var3 = var3 / 4.0F + 1.0F;
      }

      float var4 = this.pn * (float) Math.PI / 180.0F;
      float var5 = bt.bx(var4);
      float var6 = bt.bB(var4);
      this.anC = this.gW + (double)(var5 * 5.0F) + (double)((this.tc.nextFloat() - 0.5F) * 2.0F);
      this.aTn = this.gX + (double)(this.tc.nextFloat() * 3.0F) + 1.0;
      this.anB = this.gY - (double)(var6 * 5.0F) + (double)((this.tc.nextFloat() - 0.5F) * 2.0F);
      this.by = null;
      if (var2.dl() instanceof EntityPlayer || var2.asL()) {
         this.e(var2, var3);
      }

      return true;
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (var1 instanceof af && ((af)var1).atg()) {
         this.e(var1, var2);
      }

      return false;
   }

   protected boolean e(ad var1, float var2) {
      return super.a(var1, var2);
   }

   @Override
   public void Ua() {
      this.Uf();
   }

   @Override
   protected void Wl() {
      this.cEG++;
      if (this.cEG >= 180 && this.cEG <= 200) {
         float var1 = (this.tc.nextFloat() - 0.5F) * 8.0F;
         float var2 = (this.tc.nextFloat() - 0.5F) * 4.0F;
         float var3 = (this.tc.nextFloat() - 0.5F) * 8.0F;
         this.bes.a(as.dAo, this.gW + (double)var1, this.gX + 2.0 + (double)var2, this.gY + (double)var3, 0.0, 0.0, 0.0);
      }

      boolean var4 = this.bes.SU().gy("doMobLoot");
      if (!this.bes.dGM) {
         if (this.cEG > 150 && this.cEG % 5 == 0 && var4) {
            int var5 = 1000;

            while (var5 > 0) {
               int var7 = w.fl(var5);
               var5 -= var7;
               this.bes.H(new w(this.bes, this.gW, this.gX, this.gY, var7));
            }
         }

         if (this.cEG == 1) {
            this.bes.d(1018, new net.minecraft.util.b(this), 0);
         }
      }

      this.A(0.0, 0.1F, 0.0);
      this.cxY = this.pn += 20.0F;
      if (this.cEG == 200 && !this.bes.dGM) {
         if (var4) {
            int var6 = 2000;

            while (var6 > 0) {
               int var8 = w.fl(var6);
               var6 -= var8;
               this.bes.H(new w(this.bes, this.gW, this.gX, this.gY, var8));
            }
         }

         this.ah(new net.minecraft.util.b(this.gW, 64.0, this.gY));
         this.Uf();
      }
   }

   private void ah(net.minecraft.util.b var1) {
      byte var2 = 4;
      double var3 = 12.25;
      double var5 = 6.25;

      for (int var7 = -1; var7 <= 32; var7++) {
         for (int var8 = -4; var8 <= 4; var8++) {
            for (int var9 = -4; var9 <= 4; var9++) {
               double var10 = (double)(var8 * var8 + var9 * var9);
               if (var10 <= 12.25) {
                  net.minecraft.util.b var12 = var1.C(var8, var7, var9);
                  if (var7 < 0) {
                     if (var10 <= 6.25) {
                        this.bes.d(var12, Blocks.cOz.yz());
                     }
                  } else if (var7 > 0) {
                     this.bes.d(var12, Blocks.cOs.yz());
                  } else if (var10 > 6.25) {
                     this.bes.d(var12, Blocks.cOz.yz());
                  } else {
                     this.bes.d(var12, Blocks.cQX.yz());
                  }
               }
            }
         }
      }

      this.bes.d(var1, Blocks.cOz.yz());
      this.bes.d(var1.arJ(), Blocks.cOz.yz());
      net.minecraft.util.b var13 = var1.hq(2);
      this.bes.d(var13, Blocks.cOz.yz());
      this.bes.d(var13.arN(), Blocks.cPs.yz().a(BlockTorch.bgd, net.minecraft.util.ao.dzL));
      this.bes.d(var13.arO(), Blocks.cPs.yz().a(BlockTorch.bgd, net.minecraft.util.ao.dzK));
      this.bes.d(var13.arL(), Blocks.cPs.yz().a(BlockTorch.bgd, net.minecraft.util.ao.dzJ));
      this.bes.d(var13.arM(), Blocks.cPs.yz().a(BlockTorch.bgd, net.minecraft.util.ao.dzI));
      this.bes.d(var1.hq(3), Blocks.cOz.yz());
      this.bes.d(var1.hq(4), Blocks.cRa.yz());
   }

   @Override
   protected void VQ() {
   }

   @Override
   public Entity[] UQ() {
      return this.cEu;
   }

   @Override
   public boolean UA() {
      return false;
   }

   @Override
   public World df() {
      return this.bes;
   }

   @Override
   protected String VN() {
      return "mob.enderdragon.growl";
   }

   @Override
   protected String Wz() {
      return "mob.enderdragon.hit";
   }

   @Override
   protected float WL() {
      return 5.0F;
   }
}
