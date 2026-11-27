package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.am;
import net.minecraft.entity.ai.an;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.aw;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bg;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class ai extends y {
   private float cLh;
   private float cLi;
   private boolean cLj;
   private boolean cLk;
   private float cLl;
   private float cLm;

   public ai(World var1) {
      super(var1);
      this.p(0.6F, 0.8F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(1, new au(this));
      this.cxn.a(2, this.cKG);
      this.cxn.a(3, new net.minecraft.entity.ai.w(this, 0.4F));
      this.cxn.a(4, new net.minecraft.entity.ai.b(this, 1.0, true));
      this.cxn.a(5, new net.minecraft.entity.ai.s(this, 1.0, 10.0F, 2.0F));
      this.cxn.a(6, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(7, new bd(this, 1.0));
      this.cxn.a(8, new net.minecraft.entity.ai.f(this, 8.0F));
      this.cxn.a(9, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(9, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new am(this));
      this.cxo.a(2, new an(this));
      this.cxo.a(3, new net.minecraft.entity.ai.v(this, true));
      this.cxo.a(4, new aw<>(this, b.class, false, new aj(this)));
      this.cxo.a(5, new net.minecraft.entity.ai.ag<>(this, net.minecraft.entity.monster.ah.class, false));
      this.bz(false);
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czI).as(0.3F);
      if (this.abX()) {
         this.a(net.minecraft.entity.aj.czF).as(20.0);
      } else {
         this.a(net.minecraft.entity.aj.czF).as(8.0);
      }

      this.WJ().c(net.minecraft.entity.aj.czJ);
      this.a(net.minecraft.entity.aj.czJ).as(2.0);
   }

   @Override
   public void S(EntityLivingBase var1) {
      super.S(var1);
      if (var1 == null) {
         this.bI(false);
      } else if (!this.abX()) {
         this.bI(true);
      }
   }

   @Override
   protected void VR() {
      this.cvY.b(18, this.getHealth());
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(18, new Float(this.getHealth()));
      this.cvY.a(19, new Byte((byte)0));
      this.cvY.a(20, new Byte((byte)net.minecraft.item.b.cYg.yP()));
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.wolf.step", 0.15F, 1.0F);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("Angry", this.aar());
      var1.a("CollarColor", (byte)this.acp().aea());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bI(var1.eR("Angry"));
      if (var1.C("CollarColor", 99)) {
         this.c(net.minecraft.item.b.fR(var1.eH("CollarColor")));
      }
   }

   @Override
   protected String VN() {
      return this.aar()
         ? "mob.wolf.growl"
         : (this.tc.nextInt(3) == 0 ? (this.abX() && this.cvY.eo(18) < 10.0F ? "mob.wolf.whine" : "mob.wolf.panting") : "mob.wolf.bark");
   }

   @Override
   protected String Wz() {
      return "mob.wolf.hurt";
   }

   @Override
   protected String WA() {
      return "mob.wolf.death";
   }

   @Override
   protected float WL() {
      return 0.4F;
   }

   @Override
   protected Item VO() {
      return Item.fT(-1);
   }

   @Override
   public void DZ() {
      super.DZ();
      if (!this.bes.dGM && this.cLj && !this.cLk && !this.Vo() && this.aO) {
         this.cLk = true;
         this.cLl = 0.0F;
         this.cLm = 0.0F;
         this.bes.a(this, (byte)8);
      }

      if (!this.bes.dGM && this.VI() == null && this.aar()) {
         this.bI(false);
      }
   }

   @Override
   public void DY() {
      super.DY();
      this.cLi = this.cLh;
      if (this.acq()) {
         this.cLh = this.cLh + (1.0F - this.cLh) * 0.4F;
      } else {
         this.cLh = this.cLh + (0.0F - this.cLh) * 0.4F;
      }

      if (this.Us()) {
         this.cLj = true;
         this.cLk = false;
         this.cLl = 0.0F;
         this.cLm = 0.0F;
      } else if ((this.cLj || this.cLk) && this.cLk) {
         if (this.cLl == 0.0F) {
            this.a("mob.wolf.shake", this.WL(), (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         }

         this.cLm = this.cLl;
         this.cLl += 0.05F;
         if (this.cLm >= 2.0F) {
            this.cLj = false;
            this.cLk = false;
            this.cLm = 0.0F;
            this.cLl = 0.0F;
         }

         if (this.cLl > 0.4F) {
            float var1 = (float)this.Ve().dwY;
            int var2 = (int)(bt.bx((this.cLl - 0.4F) * (float) Math.PI) * 7.0F);

            for (int var3 = 0; var3 < var2; var3++) {
               float var4 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width * 0.5F;
               float var5 = (this.tc.nextFloat() * 2.0F - 1.0F) * this.width * 0.5F;
               this.bes.a(as.dAr, this.gW + (double)var4, (double)(var1 + 0.8F), this.gY + (double)var5, this.uf, this.ug, this.uh);
            }
         }
      }
   }

   public boolean acn() {
      return this.cLj;
   }

   public float bq(float var1) {
      return 0.75F + (this.cLm + (this.cLl - this.cLm) * var1) / 2.0F * 0.25F;
   }

   public float w(float var1, float var2) {
      float var3 = (this.cLm + (this.cLl - this.cLm) * var1 + var2) / 1.8F;
      if (var3 < 0.0F) {
         var3 = 0.0F;
      } else if (var3 > 1.0F) {
         var3 = 1.0F;
      }

      return bt.bx(var3 * (float) Math.PI) * bt.bx(var3 * (float) Math.PI * 11.0F) * 0.15F * (float) Math.PI;
   }

   public float br(float var1) {
      return (this.cLi + (this.cLh - this.cLi) * var1) * 0.15F * (float) Math.PI;
   }

   @Override
   public float getEyeHeight() {
      return this.height * 0.8F;
   }

   @Override
   public int VS() {
      return this.abY() ? 20 : super.VS();
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         Entity var3 = var1.dl();
         this.cKG.aM(false);
         if (var3 != null && !(var3 instanceof EntityPlayer) && !(var3 instanceof net.minecraft.entity.projectile.a)) {
            var2 = (var2 + 1.0F) / 2.0F;
         }

         return super.a(var1, var2);
      }
   }

   @Override
   public boolean ah(Entity var1) {
      boolean var2 = var1.a(net.minecraft.util.ad.ac(this), (float)((int)this.a(net.minecraft.entity.aj.czJ).Yn()));
      if (var2) {
         this.c(this, var1);
      }

      return var2;
   }

   @Override
   public void bz(boolean var1) {
      super.bz(var1);
      if (var1) {
         this.a(net.minecraft.entity.aj.czF).as(20.0);
      } else {
         this.a(net.minecraft.entity.aj.czF).as(8.0);
      }

      this.a(net.minecraft.entity.aj.czJ).as(4.0);
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (this.abX()) {
         if (var2 != null) {
            if (var2.bP() instanceof bg) {
               bg var3 = (bg)var2.bP();
               if (var3.aeI() && this.cvY.eo(18) < 20.0F) {
                  if (!var1.cLJ.cNc) {
                     var2.dap--;
                  }

                  this.P((float)var3.aE(var2));
                  if (var2.dap <= 0) {
                     var1.cLn.g(var1.cLn.cMU, null);
                  }

                  return true;
               }
            } else if (var2.bP() == Items.cUq) {
               net.minecraft.item.b var4 = net.minecraft.item.b.fR(var2.yP());
               if (var4 != this.acp()) {
                  this.c(var4);
                  if (!var1.cLJ.cNc && --var2.dap <= 0) {
                     var1.cLn.g(var1.cLn.cMU, null);
                  }

                  return true;
               }
            }
         }

         if (this.Z(var1) && !this.bes.dGM && !this.ac(var2)) {
            this.cKG.aM(!this.abY());
            this.cyn = false;
            this.cxm.ajx();
            this.S(null);
         }
      } else if (var2 != null && var2.bP() == Items.cUr && !this.aar()) {
         if (!var1.cLJ.cNc) {
            var2.dap--;
         }

         if (var2.dap <= 0) {
            var1.cLn.g(var1.cLn.cMU, null);
         }

         if (!this.bes.dGM) {
            if (this.tc.nextInt(3) == 0) {
               this.bz(true);
               this.cxm.ajx();
               this.S(null);
               this.cKG.aM(true);
               this.aY(20.0F);
               this.en(var1.UX().toString());
               this.bD(true);
               this.bes.a(this, (byte)7);
            } else {
               this.bD(false);
               this.bes.a(this, (byte)6);
            }
         }

         return true;
      }

      return super.q(var1);
   }

   @Override
   public void a(byte var1) {
      if (var1 == 8) {
         this.cLk = true;
         this.cLl = 0.0F;
         this.cLm = 0.0F;
      } else {
         super.a(var1);
      }
   }

   public float aco() {
      return this.aar() ? 1.5393804F : (this.abX() ? (0.55F - (20.0F - this.cvY.eo(18)) * 0.02F) * (float) Math.PI : (float) (Math.PI / 5));
   }

   @Override
   public boolean ac(ItemStack var1) {
      return var1 != null && var1.bP() instanceof bg && ((bg)var1.bP()).aeI();
   }

   @Override
   public int VV() {
      return 8;
   }

   public boolean aar() {
      return (this.cvY.el(16) & 2) != 0;
   }

   public void bI(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         this.cvY.b(16, (byte)(var2 | 2));
      } else {
         this.cvY.b(16, (byte)(var2 & -3));
      }
   }

   public net.minecraft.item.b acp() {
      return net.minecraft.item.b.fR(this.cvY.el(20) & 15);
   }

   public void c(net.minecraft.item.b var1) {
      this.cvY.b(20, (byte)(var1.aea() & 15));
   }

   public ai j(net.minecraft.entity.h var1) {
      ai var2 = new ai(this.bes);
      String var3 = this.Xl();
      if (var3 != null && var3.trim().length() > 0) {
         var2.en(var3);
         var2.bz(true);
      }

      return var2;
   }

   public void bJ(boolean var1) {
      if (var1) {
         this.cvY.b(19, (byte)1);
      } else {
         this.cvY.b(19, (byte)0);
      }
   }

   @Override
   public boolean a(b var1) {
      if (var1 == this) {
         return false;
      } else if (!this.abX()) {
         return false;
      } else {
         return !(var1 instanceof ai var2) ? false : var2.abX() && !var2.abY() && this.aaF() && var2.aaF();
      }
   }

   public boolean acq() {
      return this.cvY.el(19) == 1;
   }

   @Override
   protected boolean VP() {
      return !this.abX() && this.aUE > 2400;
   }

   @Override
   public boolean b(EntityLivingBase var1, EntityLivingBase var2) {
      if (!(var1 instanceof net.minecraft.entity.monster.d) && !(var1 instanceof net.minecraft.entity.monster.k)) {
         if (var1 instanceof ai var3 && var3.abX() && var3.abZ() == var2) {
            return false;
         }

         return (!(var1 instanceof EntityPlayer) || !(var2 instanceof EntityPlayer) || ((EntityPlayer)var2).D((EntityPlayer)var1))
            && (!(var1 instanceof f) || !((f)var1).aaM());
      } else {
         return false;
      }
   }

   @Override
   public boolean Wb() {
      return !this.aar() && super.Wb();
   }
}
