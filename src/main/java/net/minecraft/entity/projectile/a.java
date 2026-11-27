package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.n;
import net.minecraft.network.play.server.av;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.util.ce;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class a extends Entity implements ag {
   private int cNg = -1;
   private int cNh = -1;
   private int cNi = -1;
   private Block cNj;
   private int cNk;
   private boolean cNl;
   public int cNm;
   public int cNn;
   public Entity cNo;
   private int cNp;
   private int cNq;
   private double cNr = 2.0;
   private int cNs;

   public a(World var1) {
      super(var1);
      this.cuW = 10.0;
      this.p(0.5F, 0.5F);
   }

   public a(World var1, double var2, double var4, double var6) {
      super(var1);
      this.cuW = 10.0;
      this.p(0.5F, 0.5F);
      this.setPosition(var2, var4, var6);
   }

   public a(World var1, EntityLivingBase var2, EntityLivingBase var3, float var4, float var5) {
      super(var1);
      this.cuW = 10.0;
      this.cNo = var2;
      if (var2 instanceof EntityPlayer) {
         this.cNm = 1;
      }

      this.gX = var2.gX + (double)var2.getEyeHeight() - 0.1F;
      double var6 = var3.gW - var2.gW;
      double var8 = var3.Ve().dwY + (double)(var3.height / 3.0F) - this.gX;
      double var10 = var3.gY - var2.gY;
      double var12 = (double)bt.aG(var6 * var6 + var10 * var10);
      if (var12 >= 1.0E-7) {
         float var14 = (float)(bt.z(var10, var6) * 180.0 / Math.PI) - 90.0F;
         float var15 = (float)(-(bt.z(var8, var12) * 180.0 / Math.PI));
         double var16 = var6 / var12;
         double var18 = var10 / var12;
         this.b(var2.gW + var16, this.gX, var2.gY + var18, var14, var15);
         float var20 = (float)(var12 * 0.2F);
         this.c(var6, var8 + (double)var20, var10, var4, var5);
      }
   }

   public a(World var1, EntityLivingBase var2, float var3) {
      super(var1);
      this.cuW = 10.0;
      this.cNo = var2;
      if (var2 instanceof EntityPlayer) {
         this.cNm = 1;
      }

      this.p(0.5F, 0.5F);
      this.b(var2.gW, var2.gX + (double)var2.getEyeHeight(), var2.gY, var2.pn, var2.po);
      this.gW = this.gW - (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.gX -= 0.1F;
      this.gY = this.gY - (double)(bt.bx(this.pn / 180.0F * (float) Math.PI) * 0.16F);
      this.setPosition(this.gW, this.gX, this.gY);
      this.uf = (double)(-bt.bx(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI));
      this.uh = (double)(bt.bB(this.pn / 180.0F * (float) Math.PI) * bt.bB(this.po / 180.0F * (float) Math.PI));
      this.ug = (double)(-bt.bx(this.po / 180.0F * (float) Math.PI));
      this.c(this.uf, this.ug, this.uh, var3 * 1.5F, 1.0F);
   }

   @Override
   protected void Jm() {
      this.cvY.a(16, (byte)0);
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float var9 = bt.aG(var1 * var1 + var3 * var3 + var5 * var5);
      var1 /= (double)var9;
      var3 /= (double)var9;
      var5 /= (double)var9;
      var1 += this.tc.nextGaussian() * (double)(this.tc.nextBoolean() ? -1 : 1) * 0.0075F * (double)var8;
      var3 += this.tc.nextGaussian() * (double)(this.tc.nextBoolean() ? -1 : 1) * 0.0075F * (double)var8;
      var5 += this.tc.nextGaussian() * (double)(this.tc.nextBoolean() ? -1 : 1) * 0.0075F * (double)var8;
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
      this.setPosition(var1, var3, var5);
      this.setRotation(var7, var8);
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
         this.cvj = this.po;
         this.cvh = this.pn;
         this.b(this.gW, this.gX, this.gY, this.pn, this.po);
         this.cNp = 0;
      }
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cvj == 0.0F && this.cvh == 0.0F) {
         float var1 = bt.aG(this.uf * this.uf + this.uh * this.uh);
         this.cvh = this.pn = (float)(bt.z(this.uf, this.uh) * 180.0 / Math.PI);
         this.cvj = this.po = (float)(bt.z(this.ug, (double)var1) * 180.0 / Math.PI);
      }

      net.minecraft.util.b var18 = new net.minecraft.util.b(this.cNg, this.cNh, this.cNi);
      IBlockState var2 = this.bes.L(var18);
      Block var3 = var2.dg();
      if (var3.xO() != Material.bhM) {
         var3.c((l)this.bes, var18);
         AxisAlignedBB var4 = var3.a(this.bes, var18, var2);
         if (var4 != null && var4.o(new Vec3(this.gW, this.gX, this.gY))) {
            this.cNl = true;
         }
      }

      if (this.cNn > 0) {
         this.cNn--;
      }

      if (this.cNl) {
         int var19 = var3.c(var2);
         if (var3 == this.cNj && var19 == this.cNk) {
            this.cNp++;
            if (this.cNp >= 1200) {
               this.Uf();
            }
         } else {
            this.cNl = false;
            this.uf = this.uf * (double)(this.tc.nextFloat() * 0.2F);
            this.ug = this.ug * (double)(this.tc.nextFloat() * 0.2F);
            this.uh = this.uh * (double)(this.tc.nextFloat() * 0.2F);
            this.cNp = 0;
            this.cNq = 0;
         }
      } else {
         this.cNq++;
         Vec3 var20 = new Vec3(this.gW, this.gX, this.gY);
         Vec3 var5 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         ce var6 = this.bes.a(var20, var5, false, true, false);
         var20 = new Vec3(this.gW, this.gX, this.gY);
         var5 = new Vec3(this.gW + this.uf, this.gX + this.ug, this.gY + this.uh);
         if (var6 != null) {
            var5 = new Vec3(var6.dei.dDW, var6.dei.dDX, var6.dei.dDY);
         }

         Entity var7 = null;
         List var8 = this.bes.b(this, this.Ve().ae(this.uf, this.ug, this.uh).af(1.0, 1.0, 1.0));
         double var9 = 0.0;

         for (int var11 = 0; var11 < var8.size(); var11++) {
            Entity var12 = (Entity)var8.get(var11);
            if (var12.UA() && (var12 != this.cNo || this.cNq >= 5)) {
               float var13 = 0.3F;
               AxisAlignedBB var14 = var12.Ve().af(0.3F, 0.3F, 0.3F);
               ce var15 = var14.c(var20, var5);
               if (var15 != null) {
                  double var16 = var20.y(var15.dei);
                  if (var16 < var9 || var9 == 0.0) {
                     var7 = var12;
                     var9 = var16;
                  }
               }
            }
         }

         if (var7 != null) {
            var6 = new ce(var7);
         }

         if (var6 != null
            && var6.dCM != null
            && var6.dCM instanceof EntityPlayer var23
            && (var23.cLJ.cMZ || this.cNo instanceof EntityPlayer && !((EntityPlayer)this.cNo).D(var23))) {
            var6 = null;
         }

         if (var6 != null) {
            if (var6.dCM != null) {
               float var24 = bt.aG(this.uf * this.uf + this.ug * this.ug + this.uh * this.uh);
               int var28 = bt.aL((double)var24 * this.cNr);
               if (this.adx()) {
                  var28 += this.tc.nextInt(var28 / 2 + 2);
               }

               ad var31;
               if (this.cNo == null) {
                  var31 = ad.a(this, this);
               } else {
                  var31 = ad.a(this, this.cNo);
               }

               if (this.isBurning() && !(var6.dCM instanceof net.minecraft.entity.monster.e)) {
                  var6.dCM.ev(5);
               }

               if (var6.dCM.a(var31, (float)var28)) {
                  if (var6.dCM instanceof EntityLivingBase var34) {
                     if (!this.bes.dGM) {
                        var34.eN(var34.WF() + 1);
                     }

                     if (this.cNs > 0) {
                        float var36 = bt.aG(this.uf * this.uf + this.uh * this.uh);
                        if (var36 > 0.0F) {
                           var6.dCM.P(this.uf * (double)this.cNs * 0.6F / (double)var36, 0.1, this.uh * (double)this.cNs * 0.6F / (double)var36);
                        }
                     }

                     if (this.cNo instanceof EntityLivingBase) {
                        net.minecraft.enchantment.l.a(var34, this.cNo);
                        net.minecraft.enchantment.l.b((EntityLivingBase)this.cNo, var34);
                     }

                     if (this.cNo != null && var6.dCM != this.cNo && var6.dCM instanceof EntityPlayer && this.cNo instanceof net.minecraft.entity.player.e) {
                        ((net.minecraft.entity.player.e)this.cNo).cMn.B(new av(6, 0.0F));
                     }
                  }

                  this.a("random.bowhit", 1.0F, 1.2F / (this.tc.nextFloat() * 0.2F + 0.9F));
                  if (!(var6.dCM instanceof net.minecraft.entity.monster.e)) {
                     this.Uf();
                  }
               } else {
                  this.uf *= -0.1F;
                  this.ug *= -0.1F;
                  this.uh *= -0.1F;
                  this.pn += 180.0F;
                  this.cvh += 180.0F;
                  this.cNq = 0;
               }
            } else {
               net.minecraft.util.b var25 = var6.dh();
               this.cNg = var25.xf();
               this.cNh = var25.xg();
               this.cNi = var25.xj();
               IBlockState var29 = this.bes.L(var25);
               this.cNj = var29.dg();
               this.cNk = this.cNj.c(var29);
               this.uf = (double)((float)(var6.dei.dDW - this.gW));
               this.ug = (double)((float)(var6.dei.dDX - this.gX));
               this.uh = (double)((float)(var6.dei.dDY - this.gY));
               float var32 = bt.aG(this.uf * this.uf + this.ug * this.ug + this.uh * this.uh);
               this.gW = this.gW - this.uf / (double)var32 * 0.05F;
               this.gX = this.gX - this.ug / (double)var32 * 0.05F;
               this.gY = this.gY - this.uh / (double)var32 * 0.05F;
               this.a("random.bowhit", 1.0F, 1.2F / (this.tc.nextFloat() * 0.2F + 0.9F));
               this.cNl = true;
               this.cNn = 7;
               this.bM(false);
               if (this.cNj.xO() != Material.bhM) {
                  this.cNj.a(this.bes, var25, var29, this);
               }
            }
         }

         if (this.adx()) {
            for (int var26 = 0; var26 < 4; var26++) {
               this.bes
                  .a(
                     as.dAv,
                     this.gW + this.uf * (double)var26 / 4.0,
                     this.gX + this.ug * (double)var26 / 4.0,
                     this.gY + this.uh * (double)var26 / 4.0,
                     -this.uf,
                     -this.ug + 0.2,
                     -this.uh
                  );
            }
         }

         this.gW = this.gW + this.uf;
         this.gX = this.gX + this.ug;
         this.gY = this.gY + this.uh;
         float var27 = bt.aG(this.uf * this.uf + this.uh * this.uh);
         this.pn = (float)(bt.z(this.uf, this.uh) * 180.0 / Math.PI);
         this.po = (float)(bt.z(this.ug, (double)var27) * 180.0 / Math.PI);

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
         float var30 = 0.99F;
         float var33 = 0.05F;
         if (this.isInWater()) {
            for (int var35 = 0; var35 < 4; var35++) {
               float var37 = 0.25F;
               this.bes.a(as.dAq, this.gW - this.uf * 0.25, this.gX - this.ug * 0.25, this.gY - this.uh * 0.25, this.uf, this.ug, this.uh);
            }

            var30 = 0.6F;
         }

         if (this.Us()) {
            this.Uj();
         }

         this.uf *= (double)var30;
         this.ug *= (double)var30;
         this.uh *= (double)var30;
         this.ug -= 0.05F;
         this.setPosition(this.gW, this.gX, this.gY);
         this.Up();
      }
   }

   @Override
   public void d(n var1) {
      var1.a("xTile", (short)this.cNg);
      var1.a("yTile", (short)this.cNh);
      var1.a("zTile", (short)this.cNi);
      var1.a("life", (short)this.cNp);
      ResourceLocation var2 = Block.aVt.y(this.cNj);
      var1.R("inTile", var2 == null ? "" : var2.toString());
      var1.a("inData", (byte)this.cNk);
      var1.a("shake", (byte)this.cNn);
      var1.a("inGround", (byte)(this.cNl ? 1 : 0));
      var1.a("pickup", (byte)this.cNm);
      var1.b("damage", this.cNr);
   }

   @Override
   public void e(n var1) {
      this.cNg = var1.eI("xTile");
      this.cNh = var1.eI("yTile");
      this.cNi = var1.eI("zTile");
      this.cNp = var1.eI("life");
      if (var1.C("inTile", 8)) {
         this.cNj = Block.ct(var1.eN("inTile"));
      } else {
         this.cNj = Block.aK(var1.eH("inTile") & 255);
      }

      this.cNk = var1.eH("inData") & 255;
      this.cNn = var1.eH("shake") & 255;
      this.cNl = var1.eH("inGround") == 1;
      if (var1.C("damage", 99)) {
         this.cNr = var1.eM("damage");
      }

      if (var1.C("pickup", 99)) {
         this.cNm = var1.eH("pickup");
      } else if (var1.C("player", 99)) {
         this.cNm = var1.eR("player") ? 1 : 0;
      }
   }

   @Override
   public void n(EntityPlayer var1) {
      if (!this.bes.dGM && this.cNl && this.cNn <= 0) {
         boolean var2 = this.cNm == 1 || this.cNm == 2 && var1.cLJ.cNc;
         if (this.cNm == 1 && !var1.cLn.ah(new ItemStack(Items.cSA, 1))) {
            var2 = false;
         }

         if (var2) {
            this.a("random.pop", 0.2F, ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            var1.c(this, 1);
            this.Uf();
         }
      }
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   public void aw(double var1) {
      this.cNr = var1;
   }

   public double adw() {
      return this.cNr;
   }

   public void fK(int var1) {
      this.cNs = var1;
   }

   @Override
   public boolean Jo() {
      return false;
   }

   @Override
   public float getEyeHeight() {
      return 0.0F;
   }

   public void bM(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 1));
      } else {
         this.cvY.b(16, (byte)(var2 & -2));
      }
   }

   public boolean adx() {
      byte var1 = this.cvY.el(16);
      return (var1 & 1) != 0;
   }
}
