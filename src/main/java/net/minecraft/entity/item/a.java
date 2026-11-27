package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.item.y;
import net.minecraft.util.Vec3;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.cn;
import net.minecraft.world.World;
import net.minecraft.world.ai;

public class a extends EntityLivingBase {
   private static final cn cEV = new cn(0.0F, 0.0F, 0.0F);
   private static final cn cEW = new cn(0.0F, 0.0F, 0.0F);
   private static final cn cEX = new cn(-10.0F, 0.0F, -10.0F);
   private static final cn cEY = new cn(-15.0F, 0.0F, 10.0F);
   private static final cn cEZ = new cn(-1.0F, 0.0F, -1.0F);
   private static final cn cFa = new cn(1.0F, 0.0F, 1.0F);
   private final ItemStack[] cFb = new ItemStack[5];
   private boolean cFc;
   private long cFd;
   private int cFe;
   private boolean cFf;
   private cn cFg = cEV;
   private cn cFh = cEW;
   private cn cFi = cEX;
   private cn cFj = cEY;
   private cn cFk = cEZ;
   private cn cFl = cFa;

   public a(World var1) {
      super(var1);
      this.aE(true);
      this.cvK = this.YC();
      this.p(0.5F, 1.975F);
   }

   public a(World var1, double var2, double var4, double var6) {
      this(var1);
      this.setPosition(var2, var4, var6);
   }

   @Override
   public boolean Ek() {
      return super.Ek() && !this.YC();
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(10, (byte)0);
      this.cvY.a(11, cEV);
      this.cvY.a(12, cEW);
      this.cvY.a(13, cEX);
      this.cvY.a(14, cEY);
      this.cvY.a(15, cEZ);
      this.cvY.a(16, cFa);
   }

   @Override
   public ItemStack VW() {
      return this.cFb[0];
   }

   @Override
   public ItemStack eG(int var1) {
      return this.cFb[var1];
   }

   @Override
   public ItemStack eH(int var1) {
      return this.cFb[var1 + 1];
   }

   @Override
   public void c(int var1, ItemStack var2) {
      this.cFb[var1] = var2;
   }

   @Override
   public ItemStack[] UN() {
      return this.cFb;
   }

   @Override
   public boolean f(int var1, ItemStack var2) {
      int var3;
      if (var1 == 99) {
         var3 = 0;
      } else {
         var3 = var1 - 100 + 1;
         if (var3 < 0 || var3 >= this.cFb.length) {
            return false;
         }
      }

      if (var2 == null || net.minecraft.entity.p.W(var2) == var3 || var3 == 4 && var2.bP() instanceof af) {
         this.c(var3, var2);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (int var3 = 0; var3 < this.cFb.length; var3++) {
         net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
         if (this.cFb[var3] != null) {
            this.cFb[var3].t(var4);
         }

         var2.a(var4);
      }

      var1.b("Equipment", var2);
      if (this.Va() && (this.UZ() == null || this.UZ().length() == 0)) {
         var1.o("CustomNameVisible", this.Va());
      }

      var1.o("Invisible", this.isInvisible());
      var1.o("Small", this.YB());
      var1.o("ShowArms", this.YD());
      var1.B("DisabledSlots", this.cFe);
      var1.o("NoGravity", this.YC());
      var1.o("NoBasePlate", this.YE());
      if (this.YF()) {
         var1.o("Marker", this.YF());
      }

      var1.b("Pose", this.Yx());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.C("Equipment", 9)) {
         net.minecraft.nbt.v var2 = var1.D("Equipment", 10);

         for (int var3 = 0; var3 < this.cFb.length; var3++) {
            this.cFb[var3] = ItemStack.s(var2.gi(var3));
         }
      }

      this.al(var1.eR("Invisible"));
      this.aQ(var1.eR("Small"));
      this.aS(var1.eR("ShowArms"));
      this.cFe = var1.eJ("DisabledSlots");
      this.aR(var1.eR("NoGravity"));
      this.aT(var1.eR("NoBasePlate"));
      this.aU(var1.eR("Marker"));
      this.cFf = !this.YF();
      this.cvK = this.YC();
      net.minecraft.nbt.n var4 = var1.eQ("Pose");
      this.n(var4);
   }

   private void n(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.v var2 = var1.D("Head", 5);
      if (var2.afE() > 0) {
         this.a(new cn(var2));
      } else {
         this.a(cEV);
      }

      net.minecraft.nbt.v var3 = var1.D("Body", 5);
      if (var3.afE() > 0) {
         this.b(new cn(var3));
      } else {
         this.b(cEW);
      }

      net.minecraft.nbt.v var4 = var1.D("LeftArm", 5);
      if (var4.afE() > 0) {
         this.c(new cn(var4));
      } else {
         this.c(cEX);
      }

      net.minecraft.nbt.v var5 = var1.D("RightArm", 5);
      if (var5.afE() > 0) {
         this.d(new cn(var5));
      } else {
         this.d(cEY);
      }

      net.minecraft.nbt.v var6 = var1.D("LeftLeg", 5);
      if (var6.afE() > 0) {
         this.e(new cn(var6));
      } else {
         this.e(cEZ);
      }

      net.minecraft.nbt.v var7 = var1.D("RightLeg", 5);
      if (var7.afE() > 0) {
         this.f(new cn(var7));
      } else {
         this.f(cFa);
      }
   }

   private net.minecraft.nbt.n Yx() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      if (!cEV.equals(this.cFg)) {
         var1.b("Head", this.cFg.auo());
      }

      if (!cEW.equals(this.cFh)) {
         var1.b("Body", this.cFh.auo());
      }

      if (!cEX.equals(this.cFi)) {
         var1.b("LeftArm", this.cFi.auo());
      }

      if (!cEY.equals(this.cFj)) {
         var1.b("RightArm", this.cFj.auo());
      }

      if (!cEZ.equals(this.cFk)) {
         var1.b("LeftLeg", this.cFk.auo());
      }

      if (!cFa.equals(this.cFl)) {
         var1.b("RightLeg", this.cFl.auo());
      }

      return var1;
   }

   @Override
   public boolean Jq() {
      return false;
   }

   @Override
   protected void ai(Entity var1) {
   }

   @Override
   protected void WT() {
      List var1 = this.bes.b(this, this.Ve());
      if (var1 != null && !var1.isEmpty()) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            Entity var3 = (Entity)var1.get(var2);
            if (var3 instanceof k && ((k)var3).WY() == m.cFY && this.U(var3) <= 0.2) {
               var3.V(this);
            }
         }
      }
   }

   @Override
   public boolean a(EntityPlayer var1, Vec3 var2) {
      if (this.YF()) {
         return false;
      } else if (!this.bes.dGM && !var1.DL()) {
         byte var3 = 0;
         ItemStack var4 = var1.acA();
         boolean var5 = var4 != null;
         if (var5 && var4.bP() instanceof y) {
            y var6 = (y)var4.bP();
            if (var6.cYX == 3) {
               var3 = 1;
            } else if (var6.cYX == 2) {
               var3 = 2;
            } else if (var6.cYX == 1) {
               var3 = 3;
            } else if (var6.cYX == 0) {
               var3 = 4;
            }
         }

         if (var5 && (var4.bP() == Items.cVr || var4.bP() == Item.I(Blocks.cQm))) {
            var3 = 4;
         }

         double var19 = 0.1;
         double var8 = 0.9;
         double var10 = 0.4;
         double var12 = 1.6;
         byte var14 = 0;
         boolean var15 = this.YB();
         double var16 = var15 ? var2.dDX * 2.0 : var2.dDX;
         if (var16 >= 0.1 && var16 < 0.1 + (var15 ? 0.8 : 0.45) && this.cFb[1] != null) {
            var14 = 1;
         } else if (var16 >= 0.9 + (var15 ? 0.3 : 0.0) && var16 < 0.9 + (var15 ? 1.0 : 0.7) && this.cFb[3] != null) {
            var14 = 3;
         } else if (var16 >= 0.4 && var16 < 0.4 + (var15 ? 1.0 : 0.8) && this.cFb[2] != null) {
            var14 = 2;
         } else if (var16 >= 1.6 && this.cFb[4] != null) {
            var14 = 4;
         }

         boolean var18 = this.cFb[var14] != null;
         if ((this.cFe & 1 << var14) != 0 || (this.cFe & 1 << var3) != 0) {
            var14 = var3;
            if ((this.cFe & 1 << var3) != 0) {
               if ((this.cFe & 1) != 0) {
                  return true;
               }

               var14 = 0;
            }
         }

         if (var5 && var3 == 0 && !this.YD()) {
            return true;
         } else {
            if (var5) {
               this.b(var1, var3);
            } else if (var18) {
               this.b(var1, var14);
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private void b(EntityPlayer var1, int var2) {
      ItemStack var3 = this.cFb[var2];
      if ((var3 == null || (this.cFe & 1 << var2 + 8) == 0) && (var3 != null || (this.cFe & 1 << var2 + 16) == 0)) {
         int var4 = var1.cLn.cMU;
         ItemStack var5 = var1.cLn.fi(var4);
         if (var1.cLJ.cNc && (var3 == null || var3.bP() == Item.I(Blocks.cOs)) && var5 != null) {
            ItemStack var7 = var5.aeS();
            var7.dap = 1;
            this.c(var2, var7);
         } else if (var5 == null || var5.dap <= 1) {
            this.c(var2, var5);
            var1.cLn.g(var4, var3);
         } else if (var3 == null) {
            ItemStack var6 = var5.aeS();
            var6.dap = 1;
            this.c(var2, var6);
            var5.dap--;
         }
      }
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.bes.dGM) {
         return false;
      } else if (ad.dyA.equals(var1)) {
         this.Uf();
         return false;
      } else if (this.a(var1) || this.cFc || this.YF()) {
         return false;
      } else if (var1.asL()) {
         this.YA();
         this.Uf();
         return false;
      } else if (ad.dyr.equals(var1)) {
         if (!this.isBurning()) {
            this.ev(5);
         } else {
            this.bc(0.15F);
         }

         return false;
      } else if (ad.dyt.equals(var1) && this.getHealth() > 0.5F) {
         this.bc(4.0F);
         return false;
      } else {
         boolean var3 = "arrow".equals(var1.asX());
         boolean var4 = "player".equals(var1.asX());
         if (!var4 && !var3) {
            return false;
         } else {
            if (var1.asR() instanceof net.minecraft.entity.projectile.a) {
               var1.asR().Uf();
            }

            if (var1.dl() instanceof EntityPlayer && !((EntityPlayer)var1.dl()).cLJ.cNd) {
               return false;
            } else if (var1.atc()) {
               this.Yy();
               this.Uf();
               return false;
            } else {
               long var5 = this.bes.getTotalWorldTime();
               if (var5 - this.cFd > 5L && !var3) {
                  this.cFd = var5;
               } else {
                  this.Yz();
                  this.Yy();
                  this.Uf();
               }

               return false;
            }
         }
      }
   }

   @Override
   public boolean aq(double var1) {
      double var3 = this.Ve().arH() * 4.0;
      if (Double.isNaN(var3) || var3 == 0.0) {
         var3 = 4.0;
      }

      var3 *= 64.0;
      return var1 < var3 * var3;
   }

   private void Yy() {
      if (this.bes instanceof ai) {
         ((ai)this.bes)
            .a(
               as.dAY,
               this.gW,
               this.gX + (double)this.height / 1.5,
               this.gY,
               10,
               (double)(this.width / 4.0F),
               (double)(this.height / 4.0F),
               (double)(this.width / 4.0F),
               0.05,
               Block.a(Blocks.cOx.yz())
            );
      }
   }

   private void bc(float var1) {
      float var2 = this.getHealth();
      var2 -= var1;
      if (var2 <= 0.5F) {
         this.YA();
         this.Uf();
      } else {
         this.aY(var2);
      }
   }

   private void Yz() {
      Block.a(this.bes, new net.minecraft.util.b(this), new ItemStack(Items.cVD));
      this.YA();
   }

   private void YA() {
      for (int var1 = 0; var1 < this.cFb.length; var1++) {
         if (this.cFb[var1] != null && this.cFb[var1].dap > 0) {
            if (this.cFb[var1] != null) {
               Block.a(this.bes, new net.minecraft.util.b(this).arJ(), this.cFb[var1]);
            }

            this.cFb[var1] = null;
         }
      }
   }

   @Override
   protected float v(float var1, float var2) {
      this.cxZ = this.cvh;
      this.cxY = this.pn;
      return 0.0F;
   }

   @Override
   public float getEyeHeight() {
      return this.Vl() ? this.height * 0.5F : this.height * 0.9F;
   }

   @Override
   public void u(float var1, float var2) {
      if (!this.YC()) {
         super.u(var1, var2);
      }
   }

   @Override
   public void DY() {
      super.DY();
      cn var1 = this.cvY.es(11);
      if (!this.cFg.equals(var1)) {
         this.a(var1);
      }

      cn var2 = this.cvY.es(12);
      if (!this.cFh.equals(var2)) {
         this.b(var2);
      }

      cn var3 = this.cvY.es(13);
      if (!this.cFi.equals(var3)) {
         this.c(var3);
      }

      cn var4 = this.cvY.es(14);
      if (!this.cFj.equals(var4)) {
         this.d(var4);
      }

      cn var5 = this.cvY.es(15);
      if (!this.cFk.equals(var5)) {
         this.e(var5);
      }

      cn var6 = this.cvY.es(16);
      if (!this.cFl.equals(var6)) {
         this.f(var6);
      }

      boolean var7 = this.YF();
      if (!this.cFf && var7) {
         this.aP(false);
      } else {
         if (!this.cFf || var7) {
            return;
         }

         this.aP(true);
      }

      this.cFf = var7;
   }

   private void aP(boolean var1) {
      double var2 = this.gW;
      double var4 = this.gX;
      double var6 = this.gY;
      if (var1) {
         this.p(0.5F, 1.975F);
      } else {
         this.p(0.0F, 0.0F);
      }

      this.setPosition(var2, var4, var6);
   }

   @Override
   protected void Wu() {
      this.al(this.cFc);
   }

   @Override
   public void al(boolean var1) {
      this.cFc = var1;
      super.al(var1);
   }

   @Override
   public boolean Vl() {
      return this.YB();
   }

   @Override
   public void Ua() {
      this.Uf();
   }

   @Override
   public boolean Vi() {
      return this.isInvisible();
   }

   private void aQ(boolean var1) {
      byte var2 = this.cvY.el(10);
      if (var1) {
         var2 = (byte)(var2 | 1);
      } else {
         var2 = (byte)(var2 & -2);
      }

      this.cvY.b(10, var2);
   }

   public boolean YB() {
      return (this.cvY.el(10) & 1) != 0;
   }

   private void aR(boolean var1) {
      byte var2 = this.cvY.el(10);
      if (var1) {
         var2 = (byte)(var2 | 2);
      } else {
         var2 = (byte)(var2 & -3);
      }

      this.cvY.b(10, var2);
   }

   public boolean YC() {
      return (this.cvY.el(10) & 2) != 0;
   }

   private void aS(boolean var1) {
      byte var2 = this.cvY.el(10);
      if (var1) {
         var2 = (byte)(var2 | 4);
      } else {
         var2 = (byte)(var2 & -5);
      }

      this.cvY.b(10, var2);
   }

   public boolean YD() {
      return (this.cvY.el(10) & 4) != 0;
   }

   private void aT(boolean var1) {
      byte var2 = this.cvY.el(10);
      if (var1) {
         var2 = (byte)(var2 | 8);
      } else {
         var2 = (byte)(var2 & -9);
      }

      this.cvY.b(10, var2);
   }

   public boolean YE() {
      return (this.cvY.el(10) & 8) != 0;
   }

   private void aU(boolean var1) {
      byte var2 = this.cvY.el(10);
      if (var1) {
         var2 = (byte)(var2 | 16);
      } else {
         var2 = (byte)(var2 & -17);
      }

      this.cvY.b(10, var2);
   }

   public boolean YF() {
      return (this.cvY.el(10) & 16) != 0;
   }

   public void a(cn var1) {
      this.cFg = var1;
      this.cvY.b(11, var1);
   }

   public void b(cn var1) {
      this.cFh = var1;
      this.cvY.b(12, var1);
   }

   public void c(cn var1) {
      this.cFi = var1;
      this.cvY.b(13, var1);
   }

   public void d(cn var1) {
      this.cFj = var1;
      this.cvY.b(14, var1);
   }

   public void e(cn var1) {
      this.cFk = var1;
      this.cvY.b(15, var1);
   }

   public void f(cn var1) {
      this.cFl = var1;
      this.cvY.b(16, var1);
   }

   public cn YG() {
      return this.cFg;
   }

   public cn YH() {
      return this.cFh;
   }

   public cn YI() {
      return this.cFi;
   }

   public cn YJ() {
      return this.cFj;
   }

   public cn YK() {
      return this.cFk;
   }

   public cn YL() {
      return this.cFl;
   }

   @Override
   public boolean UA() {
      return super.UA() && !this.YF();
   }
}
