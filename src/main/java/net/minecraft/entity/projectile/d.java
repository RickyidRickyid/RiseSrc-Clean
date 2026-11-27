package net.minecraft.entity.projectile;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.l;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.w;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bd;
import net.minecraft.nbt.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.util.de;
import net.minecraft.util.dh;
import net.minecraft.world.World;
import net.minecraft.world.ai;

public class d extends Entity {
   private static final List<dh> cNy = Arrays.asList(
      new dh(new ItemStack(Items.cTn), 10).bQ(0.9F),
      new dh(new ItemStack(Items.cTZ), 10),
      new dh(new ItemStack(Items.cUr), 10),
      new dh(new ItemStack(Items.cUT), 10),
      new dh(new ItemStack(Items.cSZ), 5),
      new dh(new ItemStack(Items.cUl), 2).bQ(0.9F),
      new dh(new ItemStack(Items.cST), 10),
      new dh(new ItemStack(Items.cSS), 5),
      new dh(new ItemStack(Items.cUq, 10, net.minecraft.item.b.cYh.aea()), 1),
      new dh(new ItemStack(Blocks.cRj), 10),
      new dh(new ItemStack(Items.cUN), 10)
   );
   private static final List<dh> cNz = Arrays.asList(
      new dh(new ItemStack(Blocks.cQP), 1),
      new dh(new ItemStack(Items.cVI), 1),
      new dh(new ItemStack(Items.cTU), 1),
      new dh(new ItemStack(Items.cSz), 1).bQ(0.25F).auJ(),
      new dh(new ItemStack(Items.cUl), 1).bQ(0.25F).auJ(),
      new dh(new ItemStack(Items.cUf), 1).auJ()
   );
   private static final List<dh> cNA = Arrays.asList(
      new dh(new ItemStack(Items.cUo, 1, bd.cZu.yP()), 60),
      new dh(new ItemStack(Items.cUo, 1, bd.cZv.yP()), 25),
      new dh(new ItemStack(Items.cUo, 1, bd.cZw.yP()), 2),
      new dh(new ItemStack(Items.cUo, 1, bd.cZx.yP()), 13)
   );
   private int cNg = -1;
   private int cNh = -1;
   private int cNi = -1;
   private Block cNj;
   private boolean cNl;
   public int cNB;
   public EntityPlayer cNC;
   private int cNp;
   private int cNq;
   private int cND;
   private int cNE;
   private int cNF;
   private float cNG;
   public Entity cNH;
   private int cNI;
   private double cNJ;
   private double cNK;
   private double cNL;
   private double cNM;
   private double cNN;
   private double cNO;
   private double cNP;
   private double cNQ;

   public static List<dh> adz() {
      return cNA;
   }

   public d(World var1) {
      super(var1);
      this.p(0.25F, 0.25F);
      this.cwf = true;
   }

   public d(World var1, double var2, double var4, double var6, EntityPlayer var8) {
      this(var1);
      this.setPosition(var2, var4, var6);
      this.cwf = true;
      this.cNC = var8;
      var8.cLU = this;
   }

   public d(World var1, EntityPlayer var2) {
      super(var1);
      this.cwf = true;
      this.cNC = var2;
      this.cNC.cLU = this;
      this.p(0.25F, 0.25F);
      this.b(var2.gW, var2.gX + (double)var2.getEyeHeight(), var2.gY, var2.pn, var2.po);
      this.gW = this.gW - (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.gX -= 0.1F;
      this.gY = this.gY - (double)(bt.bx(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.setPosition(this.gW, this.gX, this.gY);
      float var3 = 0.4F;
      this.uf = (double)(-bt.bx(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * 0.4F);
      this.uh = (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI) * 0.4F);
      this.ug = (double)(-bt.bx(this.po / 180.0F * (float) Math.PI) * 0.4F);
      this.e(this.uf, this.ug, this.uh, 1.5F, 1.0F);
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

   public void e(double var1, double var3, double var5, float var7, float var8) {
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
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.cNJ = var1;
      this.cNK = var3;
      this.cNL = var5;
      this.cNM = (double)var7;
      this.cNN = (double)var8;
      this.cNI = var9;
      this.uf = this.cNO;
      this.ug = this.cNP;
      this.uh = this.cNQ;
   }

   @Override
   public void R(double var1, double var3, double var5) {
      this.cNO = this.uf = var1;
      this.cNP = this.ug = var3;
      this.cNQ = this.uh = var5;
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cNI > 0) {
         double var1 = this.gW + (this.cNJ - this.gW) / (double)this.cNI;
         double var3 = this.gX + (this.cNK - this.gX) / (double)this.cNI;
         double var5 = this.gY + (this.cNL - this.gY) / (double)this.cNI;
         double var7 = bt.aM(this.cNM - (double)this.pn);
         this.pn = (float)((double)this.pn + var7 / (double)this.cNI);
         this.po = (float)((double)this.po + (this.cNN - (double)this.po) / (double)this.cNI);
         this.cNI--;
         this.setPosition(var1, var3, var5);
         this.setRotation(this.pn, this.po);
      } else {
         if (!this.bes.dGM) {
            ItemStack var28 = this.cNC.acA();
            if (this.cNC.cvw || !this.cNC.UE() || var28 == null || var28.bP() != Items.cUl || this.U(this.cNC) > 1024.0) {
               this.Uf();
               this.cNC.cLU = null;
               return;
            }

            if (this.cNH != null) {
               if (!this.cNH.cvw) {
                  this.gW = this.cNH.gW;
                  double var32 = (double)this.cNH.height;
                  this.gX = this.cNH.Ve().dwY + var32 * 0.8;
                  this.gY = this.cNH.gY;
                  return;
               }

               this.cNH = null;
            }
         }

         if (this.cNB > 0) {
            this.cNB--;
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

         Vec3 var29 = new Vec3(this.gW, this.gX, this.gY);
         Vec3 var2 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         ce var33 = this.bes.d(var29, var2);
         var29 = new Vec3(this.gW, this.gX, this.gY);
         var2 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         if (var33 != null) {
            var2 = new Vec3(var33.dei.dDW, var33.dei.dDX, var33.dei.dDY);
         }

         Entity var4 = null;
         List var34 = this.bes.b(this, this.Ve().ae(this.uf, this.ug, this.uh).af(1.0, 1.0, 1.0));
         double var6 = 0.0;

         for (int var8 = 0; var8 < var34.size(); var8++) {
            Entity var9 = (Entity)var34.get(var8);
            if (var9.UA() && (var9 != this.cNC || this.cNq >= 5)) {
               float var10 = 0.3F;
               AxisAlignedBB var11 = var9.Ve().af(0.3F, 0.3F, 0.3F);
               ce var12 = var11.c(var29, var2);
               if (var12 != null) {
                  double var13 = var29.y(var12.dei);
                  if (var13 < var6 || var6 == 0.0) {
                     var4 = var9;
                     var6 = var13;
                  }
               }
            }
         }

         if (var4 != null) {
            var33 = new ce(var4);
         }

         if (var33 != null) {
            if (var33.dCM != null) {
               if (var33.dCM.a(ad.c(this, this.cNC), 0.0F)) {
                  this.cNH = var33.dCM;
               }
            } else {
               this.cNl = true;
            }
         }

         if (!this.cNl) {
            this.A(this.uf, this.ug, this.uh);
            float var35 = bt.aG(this.uf * this.uf + this.uh * this.uh);
            this.pn = (float)(bt.z(this.uf, this.uh) * 180.0 / Math.PI);
            this.po = (float)(bt.z(this.ug, (double)var35) * 180.0 / Math.PI);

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
            float var36 = 0.92F;
            if (this.aO || this.cvm) {
               var36 = 0.5F;
            }

            byte var37 = 5;
            double var38 = 0.0;

            for (int var39 = 0; var39 < 5; var39++) {
               AxisAlignedBB var14 = this.Ve();
               double var15 = var14.dxb - var14.dwY;
               double var17 = var14.dwY + var15 * (double)var39 / 5.0;
               double var19 = var14.dwY + var15 * (double)(var39 + 1) / 5.0;
               AxisAlignedBB var21 = new AxisAlignedBB(var14.dwX, var17, var14.dwZ, var14.dxa, var19, var14.dxc);
               if (this.bes.c(var21, Material.bhT)) {
                  var38 += 0.2;
               }
            }

            if (!this.bes.dGM && var38 > 0.0) {
               ai var40 = (ai)this.bes;
               int var42 = 1;
               net.minecraft.util.b var43 = new net.minecraft.util.b(this).arJ();
               if (this.tc.nextFloat() < 0.25F && this.bes.be(var43)) {
                  var42 = 2;
               }

               if (this.tc.nextFloat() < 0.5F && !this.bes.aM(var43)) {
                  var42--;
               }

               if (this.cND > 0) {
                  this.cND--;
                  if (this.cND <= 0) {
                     this.cNE = 0;
                     this.cNF = 0;
                  }
               } else if (this.cNF > 0) {
                  this.cNF -= var42;
                  if (this.cNF <= 0) {
                     this.ug -= 0.2F;
                     this.a("random.splash", 0.25F, 1.0F + (this.tc.nextFloat() - this.tc.nextFloat()) * 0.4F);
                     float var16 = (float)bt.aI(this.Ve().dwY);
                     var40.a(
                        as.dAq, this.gW, (double)(var16 + 1.0F), this.gY, (int)(1.0F + this.width * 20.0F), (double)this.width, 0.0, (double)this.width, 0.2F
                     );
                     var40.a(
                        as.dAs, this.gW, (double)(var16 + 1.0F), this.gY, (int)(1.0F + this.width * 20.0F), (double)this.width, 0.0, (double)this.width, 0.2F
                     );
                     this.cND = bt.b(this.tc, 10, 30);
                  } else {
                     this.cNG = (float)((double)this.cNG + this.tc.nextGaussian() * 4.0);
                     float var44 = this.cNG * (float) (Math.PI / 180.0);
                     float var46 = bt.bx(var44);
                     float var18 = bt.bB(var44);
                     double var49 = this.gW + (double)(var46 * (float)this.cNF * 0.1F);
                     double var51 = (double)((float)bt.aI(this.Ve().dwY) + 1.0F);
                     double var23 = this.gY + (double)(var18 * (float)this.cNF * 0.1F);
                     Block var25 = var40.L(new net.minecraft.util.b((int)var49, (int)var51 - 1, (int)var23)).dg();
                     if (var25 == Blocks.cOB || var25 == Blocks.cOA) {
                        if (this.tc.nextFloat() < 0.15F) {
                           var40.a(as.dAq, var49, var51 - 0.1F, var23, 1, (double)var46, 0.1, (double)var18, 0.0);
                        }

                        float var26 = var46 * 0.04F;
                        float var27 = var18 * 0.04F;
                        var40.a(as.dAs, var49, var51, var23, 0, (double)var27, 0.01, (double)(-var26), 1.0);
                        var40.a(as.dAs, var49, var51, var23, 0, (double)(-var27), 0.01, (double)var26, 1.0);
                     }
                  }
               } else if (this.cNE > 0) {
                  this.cNE -= var42;
                  float var45 = 0.15F;
                  if (this.cNE < 20) {
                     var45 = (float)((double)var45 + (double)(20 - this.cNE) * 0.05);
                  } else if (this.cNE < 40) {
                     var45 = (float)((double)var45 + (double)(40 - this.cNE) * 0.02);
                  } else if (this.cNE < 60) {
                     var45 = (float)((double)var45 + (double)(60 - this.cNE) * 0.01);
                  }

                  if (this.tc.nextFloat() < var45) {
                     float var47 = bt.b(this.tc, 0.0F, 360.0F) * (float) (Math.PI / 180.0);
                     float var48 = bt.b(this.tc, 25.0F, 60.0F);
                     double var50 = this.gW + (double)(bt.bx(var47) * var48 * 0.1F);
                     double var52 = (double)((float)bt.aI(this.Ve().dwY) + 1.0F);
                     double var53 = this.gY + (double)(bt.bB(var47) * var48 * 0.1F);
                     Block var54 = var40.L(new net.minecraft.util.b((int)var50, (int)var52 - 1, (int)var53)).dg();
                     if (var54 == Blocks.cOB || var54 == Blocks.cOA) {
                        var40.a(as.dAr, var50, var52, var53, 2 + this.tc.nextInt(2), 0.1F, 0.0, 0.1F, 0.0);
                     }
                  }

                  if (this.cNE <= 0) {
                     this.cNG = bt.b(this.tc, 0.0F, 360.0F);
                     this.cNF = bt.b(this.tc, 20, 80);
                  }
               } else {
                  this.cNE = bt.b(this.tc, 100, 900);
                  this.cNE = this.cNE - l.O(this.cNC) * 20 * 5;
               }

               if (this.cND > 0) {
                  this.ug = this.ug - (double)(this.tc.nextFloat() * this.tc.nextFloat() * this.tc.nextFloat()) * 0.2;
               }
            }

            double var41 = var38 * 2.0 - 1.0;
            this.ug += 0.04F * var41;
            if (var38 > 0.0) {
               var36 = (float)((double)var36 * 0.9);
               this.ug *= 0.8;
            }

            this.uf *= (double)var36;
            this.ug *= (double)var36;
            this.uh *= (double)var36;
            this.setPosition(this.gW, this.gX, this.gY);
         }
      }
   }

   @Override
   public void d(n var1) {
      var1.a("xTile", (short)this.cNg);
      var1.a("yTile", (short)this.cNh);
      var1.a("zTile", (short)this.cNi);
      ResourceLocation var2 = Block.aVt.y(this.cNj);
      var1.R("inTile", var2 == null ? "" : var2.toString());
      var1.a("shake", (byte)this.cNB);
      var1.a("inGround", (byte)(this.cNl ? 1 : 0));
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

      this.cNB = var1.eH("shake") & 255;
      this.cNl = var1.eH("inGround") == 1;
   }

   public int adA() {
      if (this.bes.dGM) {
         return 0;
      } else {
         byte var1 = 0;
         if (this.cNH != null) {
            double var2 = this.cNC.gW - this.gW;
            double var4 = this.cNC.gX - this.gX;
            double var6 = this.cNC.gY - this.gY;
            double var8 = (double)bt.aG(var2 * var2 + var4 * var4 + var6 * var6);
            double var10 = 0.1;
            this.cNH.uf += var2 * 0.1;
            this.cNH.ug = this.cNH.ug + var4 * 0.1 + (double)bt.aG(var8) * 0.08;
            this.cNH.uh += var6 * 0.1;
            var1 = 3;
         } else if (this.cND > 0) {
            net.minecraft.entity.item.i var13 = new net.minecraft.entity.item.i(this.bes, this.gW, this.gX, this.gY, this.adB());
            double var3 = this.cNC.gW - this.gW;
            double var5 = this.cNC.gX - this.gX;
            double var7 = this.cNC.gY - this.gY;
            double var9 = (double)bt.aG(var3 * var3 + var5 * var5 + var7 * var7);
            double var11 = 0.1;
            var13.uf = var3 * 0.1;
            var13.ug = var5 * 0.1 + (double)bt.aG(var9) * 0.08;
            var13.uh = var7 * 0.1;
            this.bes.H(var13);
            this.cNC.bes.H(new w(this.cNC.bes, this.cNC.gW, this.cNC.gX + 0.5, this.cNC.gY + 0.5, this.tc.nextInt(6) + 1));
            var1 = 1;
         }

         if (this.cNl) {
            var1 = 2;
         }

         this.Uf();
         this.cNC.cLU = null;
         return var1;
      }
   }

   private ItemStack adB() {
      float var1 = this.bes.dGA.nextFloat();
      int var2 = l.N(this.cNC);
      int var3 = l.O(this.cNC);
      float var4 = 0.1F - (float)var2 * 0.025F - (float)var3 * 0.01F;
      float var5 = 0.05F + (float)var2 * 0.01F - (float)var3 * 0.01F;
      var4 = bt.I(var4, 0.0F, 1.0F);
      var5 = bt.I(var5, 0.0F, 1.0F);
      if (var1 < var4) {
         this.cNC.a(net.minecraft.stats.n.dtu);
         return de.a(this.tc, cNy).i(this.tc);
      } else {
         var1 -= var4;
         if (var1 < var5) {
            this.cNC.a(net.minecraft.stats.n.dtv);
            return de.a(this.tc, cNz).i(this.tc);
         } else {
            float var6 = var1 - var5;
            this.cNC.a(net.minecraft.stats.n.dtt);
            return de.a(this.tc, cNA).i(this.tc);
         }
      }
   }

   @Override
   public void Uf() {
      super.Uf();
      if (this.cNC != null) {
         this.cNC.cLU = null;
      }
   }
}
