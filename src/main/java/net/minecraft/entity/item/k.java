package net.minecraft.entity.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.BlockRailPowered;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.ba;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.ai;

public abstract class k extends Entity implements net.minecraft.world.p {
   private boolean cFO;
   private String cFP;
   private static final int[][][] cFQ = new int[][][]{
      {{0, 0, -1}, {0, 0, 1}},
      {{-1, 0, 0}, {1, 0, 0}},
      {{-1, -1, 0}, {1, 0, 0}},
      {{-1, 0, 0}, {1, -1, 0}},
      {{0, 0, -1}, {0, -1, 1}},
      {{0, -1, -1}, {0, 0, 1}},
      {{0, 0, 1}, {1, 0, 0}},
      {{0, 0, 1}, {-1, 0, 0}},
      {{0, 0, -1}, {-1, 0, 0}},
      {{0, 0, -1}, {1, 0, 0}}
   };
   private int cFR;
   private double cFS;
   private double cFT;
   private double cFU;
   private double cFV;
   private double cFW;
   private double cFt;
   private double cFu;
   private double cFv;

   public k(World var1) {
      super(var1);
      this.cuX = true;
      this.p(0.98F, 0.7F);
   }

   public static k a(World var0, double var1, double var3, double var5, m var7) {
      switch (var7) {
         case cFZ:
            return new n(var0, var1, var3, var5);
         case cGa:
            return new q(var0, var1, var3, var5);
         case cGb:
            return new s(var0, var1, var3, var5);
         case cGc:
            return new bi(var0, var1, var3, var5);
         case cGd:
            return new r(var0, var1, var3, var5);
         case cGe:
            return new net.minecraft.entity.t(var0, var1, var3, var5);
         default:
            return new p(var0, var1, var3, var5);
      }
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
      this.cvY.a(20, new Integer(0));
      this.cvY.a(21, new Integer(6));
      this.cvY.a(22, (byte)0);
   }

   @Override
   public AxisAlignedBB W(Entity var1) {
      return var1.Jq() ? var1.Ve() : null;
   }

   @Override
   public AxisAlignedBB Jp() {
      return null;
   }

   @Override
   public boolean Jq() {
      return true;
   }

   public k(World var1, double var2, double var4, double var6) {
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
      return 0.0;
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.bes.dGM || this.cvw) {
         return true;
      } else if (this.a(var1)) {
         return false;
      } else {
         this.ff(-this.Zn());
         this.fe(10);
         this.Uy();
         this.be(this.Zl() + var2 * 10.0F);
         boolean var3 = var1.dl() instanceof EntityPlayer && ((EntityPlayer)var1.dl()).cLJ.cNc;
         if (var3 || this.Zl() > 40.0F) {
            if (this.cuY != null) {
               this.cuY.E(null);
            }

            if (var3 && !this.yI()) {
               this.Uf();
            } else {
               this.c(var1);
            }
         }

         return true;
      }
   }

   public void c(ad var1) {
      this.Uf();
      if (this.bes.SU().gy("doEntityDrops")) {
         ItemStack var2 = new ItemStack(Items.cTT, 1);
         if (this.cFP != null) {
            var2.eB(this.cFP);
         }

         this.a(var2, 0.0F);
      }
   }

   @Override
   public void UM() {
      this.ff(-this.Zn());
      this.fe(10);
      this.be(this.Zl() + this.Zl() * 10.0F);
   }

   @Override
   public boolean UA() {
      return !this.cvw;
   }

   @Override
   public void Uf() {
      super.Uf();
   }

   @Override
   public void DY() {
      if (this.Zm() > 0) {
         this.fe(this.Zm() - 1);
      }

      if (this.Zl() > 0.0F) {
         this.be(this.Zl() - 1.0F);
      }

      if (this.gX < -64.0) {
         this.Uk();
      }

      if (!this.bes.dGM && this.bes instanceof ai) {
         this.bes.dGJ.fb("portal");
         MinecraftServer var1 = ((ai)this.bes).axf();
         int var2 = this.Uh();
         if (this.cwi) {
            if (var1.alN()) {
               if (this.cva == null && this.cwj++ >= var2) {
                  this.cwj = var2;
                  this.cwh = this.UL();
                  byte var3;
                  if (this.bes.dGB.getDimensionId() == -1) {
                     var3 = 0;
                  } else {
                     var3 = -1;
                  }

                  this.ez(var3);
               }

               this.cwi = false;
            }
         } else {
            if (this.cwj > 0) {
               this.cwj -= 4;
            }

            if (this.cwj < 0) {
               this.cwj = 0;
            }
         }

         if (this.cwh > 0) {
            this.cwh--;
         }

         this.bes.dGJ.akh();
      }

      if (this.bes.dGM) {
         if (this.cFR > 0) {
            double var14 = this.gW + (this.cFS - this.gW) / (double)this.cFR;
            double var17 = this.gX + (this.cFT - this.gX) / (double)this.cFR;
            double var5 = this.gY + (this.cFU - this.gY) / (double)this.cFR;
            double var7 = bt.aM(this.cFV - (double)this.pn);
            this.pn = (float)((double)this.pn + var7 / (double)this.cFR);
            this.po = (float)((double)this.po + (this.cFW - (double)this.po) / (double)this.cFR);
            this.cFR--;
            this.setPosition(var14, var17, var5);
            this.setRotation(this.pn, this.po);
         } else {
            this.setPosition(this.gW, this.gX, this.gY);
            this.setRotation(this.pn, this.po);
         }
      } else {
         this.aTq = this.gW;
         this.aTr = this.gX;
         this.aTs = this.gY;
         this.ug -= 0.04F;
         int var15 = bt.aI(this.gW);
         int var16 = bt.aI(this.gX);
         int var18 = bt.aI(this.gY);
         if (BlockRailBase.P(this.bes, new net.minecraft.util.b(var15, var16 - 1, var18))) {
            var16--;
         }

         net.minecraft.util.b var4 = new net.minecraft.util.b(var15, var16, var18);
         IBlockState var19 = this.bes.L(var4);
         if (BlockRailBase.p(var19)) {
            this.c(var4, var19);
            if (var19.dg() == Blocks.cRK) {
               this.b(var15, var16, var18, var19.b(BlockRailPowered.bcM));
            }
         } else {
            this.Zj();
         }

         this.Up();
         this.po = 0.0F;
         double var6 = this.aTq - this.gW;
         double var8 = this.aTs - this.gY;
         if (var6 * var6 + var8 * var8 > 0.001) {
            this.pn = (float)(bt.z(var8, var6) * 180.0 / Math.PI);
            if (this.cFO) {
               this.pn += 180.0F;
            }
         }

         double var10 = (double)bt.bN(this.pn - this.cvh);
         if (var10 < -170.0 || var10 >= 170.0) {
            this.pn += 180.0F;
            this.cFO = !this.cFO;
         }

         this.setRotation(this.pn, this.po);

         for (Entity var13 : this.bes.b(this, this.Ve().af(0.2F, 0.0, 0.2F))) {
            if (var13 != this.cuY && var13.Jq() && var13 instanceof k) {
               var13.V(this);
            }
         }

         if (this.cuY != null && this.cuY.cvw) {
            if (this.cuY.cva == this) {
               this.cuY.cva = null;
            }

            this.cuY = null;
         }

         this.Ut();
      }
   }

   protected double Zi() {
      return 0.4;
   }

   public void b(int var1, int var2, int var3, boolean var4) {
   }

   protected void Zj() {
      double var1 = this.Zi();
      this.uf = bt.aj(this.uf, -var1, var1);
      this.uh = bt.aj(this.uh, -var1, var1);
      if (this.aO) {
         this.uf *= 0.5;
         this.ug *= 0.5;
         this.uh *= 0.5;
      }

      this.A(this.uf, this.ug, this.uh);
      if (!this.aO) {
         this.uf *= 0.95F;
         this.ug *= 0.95F;
         this.uh *= 0.95F;
      }
   }

   protected void c(net.minecraft.util.b var1, IBlockState var2) {
      this.cvA = 0.0F;
      Vec3 var3 = this.T(this.gW, this.gX, this.gY);
      this.gX = (double)var1.xg();
      boolean var4 = false;
      boolean var5 = false;
      BlockRailBase var6 = (BlockRailBase)var2.dg();
      if (var6 == Blocks.cOV) {
         var4 = var2.b(BlockRailPowered.bcM);
         var5 = !var4;
      }

      double var7 = 0.0078125;
      BlockRailBase$EnumRailDirection var9 = var2.b(var6.zB());
      switch (var9) {
         case bcq:
            this.uf -= 0.0078125;
            this.gX++;
            break;
         case bcr:
            this.uf += 0.0078125;
            this.gX++;
            break;
         case bcs:
            this.uh += 0.0078125;
            this.gX++;
            break;
         case bct:
            this.uh -= 0.0078125;
            this.gX++;
      }

      int[][] var10 = cFQ[var9.yP()];
      double var11 = (double)(var10[1][0] - var10[0][0]);
      double var13 = (double)(var10[1][2] - var10[0][2]);
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      double var17 = this.uf * var11 + this.uh * var13;
      if (var17 < 0.0) {
         var11 = -var11;
         var13 = -var13;
      }

      double var19 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
      if (var19 > 2.0) {
         var19 = 2.0;
      }

      this.uf = var19 * var11 / var15;
      this.uh = var19 * var13 / var15;
      if (this.cuY instanceof EntityLivingBase) {
         double var21 = (double)((EntityLivingBase)this.cuY).cyp;
         if (var21 > 0.0) {
            double var23 = -Math.sin((double)(this.cuY.pn * (float) Math.PI / 180.0F));
            double var25 = Math.cos((double)(this.cuY.pn * (float) Math.PI / 180.0F));
            double var27 = this.uf * this.uf + this.uh * this.uh;
            if (var27 < 0.01) {
               this.uf += var23 * 0.1;
               this.uh += var25 * 0.1;
               var5 = false;
            }
         }
      }

      if (var5) {
         double var48 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
         if (var48 < 0.03) {
            this.uf *= 0.0;
            this.ug *= 0.0;
            this.uh *= 0.0;
         } else {
            this.uf *= 0.5;
            this.ug *= 0.0;
            this.uh *= 0.5;
         }
      }

      double var49 = 0.0;
      double var51 = (double)var1.xf() + 0.5 + (double)var10[0][0] * 0.5;
      double var52 = (double)var1.xj() + 0.5 + (double)var10[0][2] * 0.5;
      double var53 = (double)var1.xf() + 0.5 + (double)var10[1][0] * 0.5;
      double var29 = (double)var1.xj() + 0.5 + (double)var10[1][2] * 0.5;
      var11 = var53 - var51;
      var13 = var29 - var52;
      if (var11 == 0.0) {
         this.gW = (double)var1.xf() + 0.5;
         var49 = this.gY - (double)var1.xj();
      } else if (var13 == 0.0) {
         this.gY = (double)var1.xj() + 0.5;
         var49 = this.gW - (double)var1.xf();
      } else {
         double var31 = this.gW - var51;
         double var33 = this.gY - var52;
         var49 = (var31 * var11 + var33 * var13) * 2.0;
      }

      this.gW = var51 + var11 * var49;
      this.gY = var52 + var13 * var49;
      this.setPosition(this.gW, this.gX, this.gY);
      double var54 = this.uf;
      double var56 = this.uh;
      if (this.cuY != null) {
         var54 *= 0.75;
         var56 *= 0.75;
      }

      double var35 = this.Zi();
      var54 = bt.aj(var54, -var35, var35);
      var56 = bt.aj(var56, -var35, var35);
      this.A(var54, 0.0, var56);
      if (var10[0][1] != 0 && bt.aI(this.gW) - var1.xf() == var10[0][0] && bt.aI(this.gY) - var1.xj() == var10[0][2]) {
         this.setPosition(this.gW, this.gX + (double)var10[0][1], this.gY);
      } else if (var10[1][1] != 0 && bt.aI(this.gW) - var1.xf() == var10[1][0] && bt.aI(this.gY) - var1.xj() == var10[1][2]) {
         this.setPosition(this.gW, this.gX + (double)var10[1][1], this.gY);
      }

      this.Zk();
      Vec3 var37 = this.T(this.gW, this.gX, this.gY);
      if (var37 != null && var3 != null) {
         double var38 = (var3.dDX - var37.dDX) * 0.05;
         var19 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
         if (var19 > 0.0) {
            this.uf = this.uf / var19 * (var19 + var38);
            this.uh = this.uh / var19 * (var19 + var38);
         }

         this.setPosition(this.gW, var37.dDX, this.gY);
      }

      int var58 = bt.aI(this.gW);
      int var39 = bt.aI(this.gY);
      if (var58 != var1.xf() || var39 != var1.xj()) {
         var19 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
         this.uf = var19 * (double)(var58 - var1.xf());
         this.uh = var19 * (double)(var39 - var1.xj());
      }

      if (var4) {
         double var40 = Math.sqrt(this.uf * this.uf + this.uh * this.uh);
         if (var40 > 0.01) {
            double var42 = 0.06;
            this.uf = this.uf + this.uf / var40 * 0.06;
            this.uh = this.uh + this.uh / var40 * 0.06;
         } else if (var9 == BlockRailBase$EnumRailDirection.bcp) {
            if (this.bes.L(var1.arN()).dg().xQ()) {
               this.uf = 0.02;
            } else if (this.bes.L(var1.arO()).dg().xQ()) {
               this.uf = -0.02;
            }
         } else if (var9 == BlockRailBase$EnumRailDirection.bco) {
            if (this.bes.L(var1.arL()).dg().xQ()) {
               this.uh = 0.02;
            } else if (this.bes.L(var1.arM()).dg().xQ()) {
               this.uh = -0.02;
            }
         }
      }
   }

   protected void Zk() {
      if (this.cuY != null) {
         this.uf *= 0.997F;
         this.ug *= 0.0;
         this.uh *= 0.997F;
      } else {
         this.uf *= 0.96F;
         this.ug *= 0.0;
         this.uh *= 0.96F;
      }
   }

   @Override
   public void setPosition(double var1, double var3, double var5) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      this.n(new AxisAlignedBB(var1 - (double)var7, var3, var5 - (double)var7, var1 + (double)var7, var3 + (double)var8, var5 + (double)var7));
   }

   public Vec3 l(double var1, double var3, double var5, double var7) {
      int var9 = bt.aI(var1);
      int var10 = bt.aI(var3);
      int var11 = bt.aI(var5);
      if (BlockRailBase.P(this.bes, new net.minecraft.util.b(var9, var10 - 1, var11))) {
         var10--;
      }

      IBlockState var12 = this.bes.L(new net.minecraft.util.b(var9, var10, var11));
      if (BlockRailBase.p(var12)) {
         BlockRailBase$EnumRailDirection var13 = var12.b(((BlockRailBase)var12.dg()).zB());
         var3 = (double)var10;
         if (var13.zC()) {
            var3 = (double)(var10 + 1);
         }

         int[][] var14 = cFQ[var13.yP()];
         double var15 = (double)(var14[1][0] - var14[0][0]);
         double var17 = (double)(var14[1][2] - var14[0][2]);
         double var19 = Math.sqrt(var15 * var15 + var17 * var17);
         var15 /= var19;
         var17 /= var19;
         var1 += var15 * var7;
         var5 += var17 * var7;
         if (var14[0][1] != 0 && bt.aI(var1) - var9 == var14[0][0] && bt.aI(var5) - var11 == var14[0][2]) {
            var3 += (double)var14[0][1];
         } else if (var14[1][1] != 0 && bt.aI(var1) - var9 == var14[1][0] && bt.aI(var5) - var11 == var14[1][2]) {
            var3 += (double)var14[1][1];
         }

         return this.T(var1, var3, var5);
      } else {
         return null;
      }
   }

   public Vec3 T(double var1, double var3, double var5) {
      int var7 = bt.aI(var1);
      int var8 = bt.aI(var3);
      int var9 = bt.aI(var5);
      if (BlockRailBase.P(this.bes, new net.minecraft.util.b(var7, var8 - 1, var9))) {
         var8--;
      }

      IBlockState var10 = this.bes.L(new net.minecraft.util.b(var7, var8, var9));
      if (BlockRailBase.p(var10)) {
         BlockRailBase$EnumRailDirection var11 = var10.b(((BlockRailBase)var10.dg()).zB());
         int[][] var12 = cFQ[var11.yP()];
         double var13 = 0.0;
         double var15 = (double)var7 + 0.5 + (double)var12[0][0] * 0.5;
         double var17 = (double)var8 + 0.0625 + (double)var12[0][1] * 0.5;
         double var19 = (double)var9 + 0.5 + (double)var12[0][2] * 0.5;
         double var21 = (double)var7 + 0.5 + (double)var12[1][0] * 0.5;
         double var23 = (double)var8 + 0.0625 + (double)var12[1][1] * 0.5;
         double var25 = (double)var9 + 0.5 + (double)var12[1][2] * 0.5;
         double var27 = var21 - var15;
         double var29 = (var23 - var17) * 2.0;
         double var31 = var25 - var19;
         if (var27 == 0.0) {
            var1 = (double)var7 + 0.5;
            var13 = var5 - (double)var9;
         } else if (var31 == 0.0) {
            var5 = (double)var9 + 0.5;
            var13 = var1 - (double)var7;
         } else {
            double var33 = var1 - var15;
            double var35 = var5 - var19;
            var13 = (var33 * var27 + var35 * var31) * 2.0;
         }

         var1 = var15 + var27 * var13;
         var3 = var17 + var29 * var13;
         var5 = var19 + var31 * var13;
         if (var29 < 0.0) {
            var3++;
         }

         if (var29 > 0.0) {
            var3 += 0.5;
         }

         return new Vec3(var1, var3, var5);
      } else {
         return null;
      }
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      if (var1.eR("CustomDisplayTile")) {
         int var2 = var1.eJ("DisplayData");
         if (var1.C("DisplayTile", 8)) {
            Block var3 = Block.ct(var1.eN("DisplayTile"));
            if (var3 == null) {
               this.D(Blocks.cOs.yz());
            } else {
               this.D(var3.aM(var2));
            }
         } else {
            Block var4 = Block.aK(var1.eJ("DisplayTile"));
            if (var4 == null) {
               this.D(Blocks.cOs.yz());
            } else {
               this.D(var4.aM(var2));
            }
         }

         this.fg(var1.eJ("DisplayOffset"));
      }

      if (var1.C("CustomName", 8) && var1.eN("CustomName").length() > 0) {
         this.cFP = var1.eN("CustomName");
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      if (this.Zr()) {
         var1.o("CustomDisplayTile", true);
         IBlockState var2 = this.Zo();
         ResourceLocation var3 = Block.aVt.y(var2.dg());
         var1.R("DisplayTile", var3 == null ? "" : var3.toString());
         var1.B("DisplayData", var2.dg().c(var2));
         var1.B("DisplayOffset", this.Zp());
      }

      if (this.cFP != null && this.cFP.length() > 0) {
         var1.R("CustomName", this.cFP);
      }
   }

   @Override
   public void V(Entity var1) {
      if (!this.bes.dGM && !var1.cvK && !this.cvK && var1 != this.cuY) {
         if (var1 instanceof EntityLivingBase
            && !(var1 instanceof EntityPlayer)
            && !(var1 instanceof net.minecraft.entity.monster.w)
            && this.WY() == m.cFY
            && this.uf * this.uf + this.uh * this.uh > 0.01
            && this.cuY == null
            && var1.cva == null) {
            var1.E(this);
         }

         double var2 = var1.gW - this.gW;
         double var4 = var1.gY - this.gY;
         double var6 = var2 * var2 + var4 * var4;
         if (var6 >= 1.0E-4F) {
            var6 = (double)bt.aG(var6);
            var2 /= var6;
            var4 /= var6;
            double var8 = 1.0 / var6;
            if (var8 > 1.0) {
               var8 = 1.0;
            }

            var2 *= var8;
            var4 *= var8;
            var2 *= 0.1F;
            var4 *= 0.1F;
            var2 *= (double)(1.0F - this.cvL);
            var4 *= (double)(1.0F - this.cvL);
            var2 *= 0.5;
            var4 *= 0.5;
            if (var1 instanceof k) {
               double var10 = var1.gW - this.gW;
               double var12 = var1.gY - this.gY;
               Vec3 var14 = new Vec3(var10, 0.0, var12).auD();
               Vec3 var15 = new Vec3((double)bt.bB(this.pn * (float) Math.PI / 180.0F), 0.0, (double)bt.bx(this.pn * (float) Math.PI / 180.0F)).auD();
               double var16 = Math.abs(var14.t(var15));
               if (var16 < 0.8F) {
                  return;
               }

               double var18 = var1.uf + this.uf;
               double var20 = var1.uh + this.uh;
               if (((k)var1).WY() == m.cGa && this.WY() != m.cGa) {
                  this.uf *= 0.2F;
                  this.uh *= 0.2F;
                  this.P(var1.uf - var2, 0.0, var1.uh - var4);
                  var1.uf *= 0.95F;
                  var1.uh *= 0.95F;
               } else if (((k)var1).WY() != m.cGa && this.WY() == m.cGa) {
                  var1.uf *= 0.2F;
                  var1.uh *= 0.2F;
                  var1.P(this.uf + var2, 0.0, this.uh + var4);
                  this.uf *= 0.95F;
                  this.uh *= 0.95F;
               } else {
                  var18 /= 2.0;
                  var20 /= 2.0;
                  this.uf *= 0.2F;
                  this.uh *= 0.2F;
                  this.P(var18 - var2, 0.0, var20 - var4);
                  var1.uf *= 0.2F;
                  var1.uh *= 0.2F;
                  var1.P(var18 + var2, 0.0, var20 + var4);
               }
            } else {
               this.P(-var2, 0.0, -var4);
               var1.P(var2 / 4.0, 0.0, var4 / 4.0);
            }
         }
      }
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.cFS = var1;
      this.cFT = var3;
      this.cFU = var5;
      this.cFV = (double)var7;
      this.cFW = (double)var8;
      this.cFR = var9 + 2;
      this.uf = this.cFt;
      this.ug = this.cFu;
      this.uh = this.cFv;
   }

   @Override
   public void R(double var1, double var3, double var5) {
      this.cFt = this.uf = var1;
      this.cFu = this.ug = var3;
      this.cFv = this.uh = var5;
   }

   public void be(float var1) {
      this.cvY.b(19, var1);
   }

   public float Zl() {
      return this.cvY.eo(19);
   }

   public void fe(int var1) {
      this.cvY.b(17, var1);
   }

   public int Zm() {
      return this.cvY.en(17);
   }

   public void ff(int var1) {
      this.cvY.b(18, var1);
   }

   public int Zn() {
      return this.cvY.en(18);
   }

   public abstract m WY();

   public IBlockState Zo() {
      return !this.Zr() ? this.WZ() : Block.aL(this.Ub().en(20));
   }

   public IBlockState WZ() {
      return Blocks.cOs.yz();
   }

   public int Zp() {
      return !this.Zr() ? this.Zq() : this.Ub().en(21);
   }

   public int Zq() {
      return 6;
   }

   public void D(IBlockState var1) {
      this.Ub().b(20, Block.a(var1));
      this.aX(true);
   }

   public void fg(int var1) {
      this.Ub().b(21, var1);
      this.aX(true);
   }

   public boolean Zr() {
      return this.Ub().el(22) == 1;
   }

   public void aX(boolean var1) {
      this.Ub().b(22, (byte)(var1 ? 1 : 0));
   }

   @Override
   public void ef(String var1) {
      this.cFP = var1;
   }

   @Override
   public String yH() {
      return this.cFP != null ? this.cFP : super.yH();
   }

   @Override
   public boolean yI() {
      return this.cFP != null;
   }

   @Override
   public String UZ() {
      return this.cFP;
   }

   @Override
   public ba yJ() {
      if (this.yI()) {
         net.minecraft.util.s var2 = new net.minecraft.util.s(this.cFP);
         var2.asb().a(this.Vd());
         var2.asb().ge(this.UX().toString());
         return var2;
      } else {
         net.minecraft.util.t var1 = new net.minecraft.util.t(this.yH());
         var1.asb().a(this.Vd());
         var1.asb().ge(this.UX().toString());
         return var1;
      }
   }
}
