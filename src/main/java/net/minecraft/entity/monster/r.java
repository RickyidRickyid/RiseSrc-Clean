package net.minecraft.entity.monster;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.util.de;
import net.minecraft.world.World;

public class r extends aa {
   private float cHJ;
   private float cHK;
   private float cHL;
   private float cHM;
   private float cHN;
   private EntityLivingBase cHO;
   private int cHP;
   private boolean cHQ;
   final bd cHR;

   public r(World var1) {
      super(var1);
      this.cxh = 10;
      this.p(0.85F, 0.85F);
      this.cxn.a(4, new t(this));
      net.minecraft.entity.ai.ae var2;
      this.cxn.a(5, var2 = new net.minecraft.entity.ai.ae(this, 1.0));
      this.cxn.a(7, this.cHR = new bd(this, 1.0, 80));
      this.cxn.a(8, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(8, new be(this, r.class, 12.0F, 0.01F));
      this.cxn.a(9, new net.minecraft.entity.ai.z(this));
      this.cHR.eO(3);
      var2.eO(3);
      this.cxo.a(1, new net.minecraft.entity.ai.ag<>(this, EntityLivingBase.class, 10, true, false, new v(this)));
      this.cxj = new u(this);
      this.cHK = this.cHJ = this.tc.nextFloat();
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czJ).as(6.0);
      this.a(net.minecraft.entity.aj.czI).as(0.5);
      this.a(net.minecraft.entity.aj.czG).as(16.0);
      this.a(net.minecraft.entity.aj.czF).as(30.0);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bf(var1.eR("Elder"));
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("Elder", this.aaa());
   }

   @Override
   protected net.minecraft.pathfinding.d i(World var1) {
      return new net.minecraft.pathfinding.g(this, var1);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, 0);
      this.cvY.a(17, 0);
   }

   private boolean fn(int var1) {
      return (this.cvY.en(16) & var1) != 0;
   }

   private void o(int var1, boolean var2) {
      int var3 = this.cvY.en(16);
      if (var2) {
         this.cvY.b(16, var3 | var1);
      } else {
         this.cvY.b(16, var3 & ~var1);
      }
   }

   public boolean ZY() {
      return this.fn(2);
   }

   void be(boolean var1) {
      this.o(2, var1);
   }

   public int ZZ() {
      return this.aaa() ? 60 : 80;
   }

   public boolean aaa() {
      return this.fn(4);
   }

   public void bf(boolean var1) {
      this.o(4, var1);
      if (var1) {
         this.p(1.9975F, 1.9975F);
         this.a(net.minecraft.entity.aj.czI).as(0.3F);
         this.a(net.minecraft.entity.aj.czJ).as(8.0);
         this.a(net.minecraft.entity.aj.czF).as(80.0);
         this.VY();
         this.cHR.eP(400);
      }
   }

   public void aab() {
      this.bf(true);
      this.cHN = this.cHM = 1.0F;
   }

   void fo(int var1) {
      this.cvY.b(17, var1);
   }

   public boolean aac() {
      return this.cvY.en(17) != 0;
   }

   public EntityLivingBase aad() {
      if (!this.aac()) {
         return null;
      } else if (this.bes.dGM) {
         if (this.cHO != null) {
            return this.cHO;
         } else {
            Entity var1 = this.bes.cn(this.cvY.en(17));
            if (var1 instanceof EntityLivingBase) {
               this.cHO = (EntityLivingBase)var1;
               return this.cHO;
            } else {
               return null;
            }
         }
      } else {
         return this.VI();
      }
   }

   @Override
   public void eA(int var1) {
      super.eA(var1);
      if (var1 == 16) {
         if (this.aaa() && this.width < 1.0F) {
            this.p(1.9975F, 1.9975F);
         }
      } else if (var1 == 17) {
         this.cHP = 0;
         this.cHO = null;
      }
   }

   @Override
   public int VK() {
      return 160;
   }

   @Override
   protected String VN() {
      return !this.isInWater() ? "mob.guardian.land.idle" : (this.aaa() ? "mob.guardian.elder.idle" : "mob.guardian.idle");
   }

   @Override
   protected String Wz() {
      return !this.isInWater() ? "mob.guardian.land.hit" : (this.aaa() ? "mob.guardian.elder.hit" : "mob.guardian.hit");
   }

   @Override
   protected String WA() {
      return !this.isInWater() ? "mob.guardian.land.death" : (this.aaa() ? "mob.guardian.elder.death" : "mob.guardian.death");
   }

   @Override
   protected boolean Jl() {
      return false;
   }

   @Override
   public float getEyeHeight() {
      return this.height * 0.5F;
   }

   @Override
   public float ad(net.minecraft.util.b var1) {
      return this.bes.L(var1).dg().xO() == Material.bhT ? 10.0F + this.bes.aR(var1) - 0.5F : super.ad(var1);
   }

   @Override
   public void DZ() {
      if (this.bes.dGM) {
         this.cHK = this.cHJ;
         if (!this.isInWater()) {
            this.cHL = 2.0F;
            if (this.ug > 0.0 && this.cHQ && !this.Uq()) {
               this.bes.a(this.gW, this.gX, this.gY, "mob.guardian.flop", 1.0F, 1.0F, false);
            }

            this.cHQ = this.ug < 0.0 && this.bes.e(new net.minecraft.util.b(this).arK(), false);
         } else if (this.ZY()) {
            if (this.cHL < 0.5F) {
               this.cHL = 4.0F;
            } else {
               this.cHL = this.cHL + (0.5F - this.cHL) * 0.1F;
            }
         } else {
            this.cHL = this.cHL + (0.125F - this.cHL) * 0.2F;
         }

         this.cHJ = this.cHJ + this.cHL;
         this.cHN = this.cHM;
         if (!this.isInWater()) {
            this.cHM = this.tc.nextFloat();
         } else if (this.ZY()) {
            this.cHM = this.cHM + (0.0F - this.cHM) * 0.25F;
         } else {
            this.cHM = this.cHM + (1.0F - this.cHM) * 0.06F;
         }

         if (this.ZY() && this.isInWater()) {
            Vec3 var1 = this.O(0.0F);

            for (int var2 = 0; var2 < 2; var2++) {
               this.bes
                  .a(
                     net.minecraft.util.as.dAq,
                     this.gW + (this.tc.nextDouble() - 0.5) * (double)this.width - var1.dDW * 1.5,
                     this.gX + this.tc.nextDouble() * (double)this.height - var1.dDX * 1.5,
                     this.gY + (this.tc.nextDouble() - 0.5) * (double)this.width - var1.dDY * 1.5,
                     0.0,
                     0.0,
                     0.0
                  );
            }
         }

         if (this.aac()) {
            if (this.cHP < this.ZZ()) {
               this.cHP++;
            }

            EntityLivingBase var14 = this.aad();
            if (var14 != null) {
               this.VD().b(var14, 90.0F, 90.0F);
               this.VD().XP();
               double var15 = (double)this.bi(0.0F);
               double var4 = var14.gW - this.gW;
               double var6 = var14.gX + (double)(var14.height * 0.5F) - (this.gX + (double)this.getEyeHeight());
               double var8 = var14.gY - this.gY;
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               var4 /= var10;
               var6 /= var10;
               var8 /= var10;
               double var12 = this.tc.nextDouble();

               while (var12 < var10) {
                  var12 += 1.8 - var15 + this.tc.nextDouble() * (1.7 - var15);
                  this.bes
                     .a(
                        net.minecraft.util.as.dAq,
                        this.gW + var4 * var12,
                        this.gX + var6 * var12 + (double)this.getEyeHeight(),
                        this.gY + var8 * var12,
                        0.0,
                        0.0,
                        0.0
                     );
               }
            }
         }
      }

      if (this.cvU) {
         this.ey(300);
      } else if (this.aO) {
         this.ug += 0.5;
         this.uf = this.uf + (double)((this.tc.nextFloat() * 2.0F - 1.0F) * 0.4F);
         this.uh = this.uh + (double)((this.tc.nextFloat() * 2.0F - 1.0F) * 0.4F);
         this.pn = this.tc.nextFloat() * 360.0F;
         this.aO = false;
         this.cwg = true;
      }

      if (this.aac()) {
         this.pn = this.pp;
      }

      super.DZ();
   }

   public float bg(float var1) {
      return this.cHK + (this.cHJ - this.cHK) * var1;
   }

   public float bh(float var1) {
      return this.cHN + (this.cHM - this.cHN) * var1;
   }

   public float bi(float var1) {
      return ((float)this.cHP + var1) / (float)this.ZZ();
   }

   @Override
   protected void VR() {
      super.VR();
      if (this.aaa()) {
         short var1 = 1200;
         short var2 = 1200;
         short var3 = 6000;
         byte var4 = 2;
         if ((this.aUE + this.getEntityId()) % 1200 == 0) {
            net.minecraft.potion.a var5 = net.minecraft.potion.a.djP;

            for (net.minecraft.entity.player.e var7 : this.bes.b(net.minecraft.entity.player.e.class, new s(this))) {
               if (!var7.a(var5) || var7.b(var5).ajR() < 2 || var7.b(var5).getDuration() < 1200) {
                  var7.cMn.B(new net.minecraft.network.play.server.av(10, 0.0F));
                  var7.b(new net.minecraft.potion.d(var5.dkr, 6000, 2));
               }
            }
         }

         if (!this.Vt()) {
            this.c(new net.minecraft.util.b(this), 16);
         }
      }
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3) + this.tc.nextInt(var2 + 1);
      if (var3 > 0) {
         this.a(new ItemStack(Items.cVW, var3, 0), 1.0F);
      }

      if (this.tc.nextInt(3 + var2) > 1) {
         this.a(new ItemStack(Items.cUo, 1, net.minecraft.item.bd.cZu.yP()), 1.0F);
      } else if (this.tc.nextInt(3 + var2) > 1) {
         this.a(new ItemStack(Items.cVX, 1, 0), 1.0F);
      }

      if (var1 && this.aaa()) {
         this.a(new ItemStack(Blocks.cONN, 1, 1), 1.0F);
      }
   }

   @Override
   protected void WB() {
      ItemStack var1 = de.a(this.tc, net.minecraft.entity.projectile.d.adz()).i(this.tc);
      this.a(var1, 1.0F);
   }

   @Override
   protected boolean ZM() {
      return true;
   }

   @Override
   public boolean VT() {
      return this.bes.a(this.Ve(), this) && this.bes.a(this, this.Ve()).isEmpty();
   }

   @Override
   public boolean Vn() {
      return (this.tc.nextInt(20) == 0 || !this.bes.aN(new net.minecraft.util.b(this))) && super.Vn();
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (!this.ZY() && !var1.ata() && var1.asR() instanceof EntityLivingBase) {
         EntityLivingBase var3 = (EntityLivingBase)var1.asR();
         if (!var1.asL()) {
            var3.a(net.minecraft.util.ad.ax(this), 2.0F);
            var3.a("damage.thorns", 0.5F, 1.0F);
         }
      }

      this.cHR.XM();
      return super.a(var1, var2);
   }

   @Override
   public int VS() {
      return 180;
   }

   @Override
   public void u(float var1, float var2) {
      if (this.Ek()) {
         if (this.isInWater()) {
            this.s(var1, var2, 0.1F);
            this.A(this.uf, this.ug, this.uh);
            this.uf *= 0.9F;
            this.ug *= 0.9F;
            this.uh *= 0.9F;
            if (!this.ZY() && this.VI() == null) {
               this.ug -= 0.005;
            }
         } else {
            super.u(var1, var2);
         }
      } else {
         super.u(var1, var2);
      }
   }
}
