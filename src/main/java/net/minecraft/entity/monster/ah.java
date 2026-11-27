package net.minecraft.entity.monster;

import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ah extends aa implements net.minecraft.entity.ah {
   private final net.minecraft.entity.ai.a cIl = new net.minecraft.entity.ai.a(this, 1.0, 20, 60, 15.0F);
   private final net.minecraft.entity.ai.b cIm = new net.minecraft.entity.ai.b(this, EntityPlayer.class, 1.2, false);

   public ah(World var1) {
      super(var1);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.ar(this));
      this.cxn.a(3, new net.minecraft.entity.ai.q(this, 1.0));
      this.cxn.a(3, new net.minecraft.entity.ai.c<>(this, net.minecraft.entity.passive.ai.class, 6.0F, 1.0, 1.2));
      this.cxn.a(4, new bd(this, 1.0));
      this.cxn.a(6, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(6, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, false));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
      this.cxo.a(3, new net.minecraft.entity.ai.ag<>(this, w.class, true));
      if (var1 != null && !var1.dGM) {
         this.aat();
      }
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(13, new Byte((byte)0));
   }

   @Override
   protected String VN() {
      return "mob.skeleton.say";
   }

   @Override
   protected String Wz() {
      return "mob.skeleton.hurt";
   }

   @Override
   protected String WA() {
      return "mob.skeleton.death";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.skeleton.step", 0.15F, 1.0F);
   }

   @Override
   public boolean ah(Entity var1) {
      if (super.ah(var1)) {
         if (this.aau() == 1 && var1 instanceof EntityLivingBase) {
            ((EntityLivingBase)var1).b(new net.minecraft.potion.d(net.minecraft.potion.a.dkf.dkr, 200));
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public net.minecraft.entity.z WK() {
      return net.minecraft.entity.z.czn;
   }

   @Override
   public void DZ() {
      if (this.bes.awd() && !this.bes.dGM) {
         float var1 = this.ag(1.0F);
         net.minecraft.util.b var2 = new net.minecraft.util.b(this.gW, (double)Math.round(this.gX), this.gY);
         if (var1 > 0.5F && this.tc.nextFloat() * 30.0F < (var1 - 0.4F) * 2.0F && this.bes.aM(var2)) {
            boolean var3 = true;
            ItemStack var4 = this.eG(4);
            if (var4 != null) {
               if (var4.aeP()) {
                  var4.gf(var4.aeR() + this.tc.nextInt(2));
                  if (var4.aeR() >= var4.aef()) {
                     this.X(var4);
                     this.c(4, null);
                  }
               }

               var3 = false;
            }

            if (var3) {
               this.ev(8);
            }
         }
      }

      if (this.bes.dGM && this.aau() == 1) {
         this.p(0.72F, 2.535F);
      }

      super.DZ();
   }

   @Override
   public void UG() {
      super.UG();
      if (this.cva instanceof net.minecraft.entity.j var1) {
         this.cxY = var1.cxY;
      }
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      super.b(var1);
      if (var1.asR() instanceof net.minecraft.entity.projectile.a && var1.dl() instanceof EntityPlayer) {
         EntityPlayer var2 = (EntityPlayer)var1.dl();
         double var3 = var2.gW - this.gW;
         double var5 = var2.gY - this.gY;
         if (var3 * var3 + var5 * var5 >= 2500.0) {
            var2.a(net.minecraft.stats.b.dsk);
         }
      } else if (var1.dl() instanceof d && ((d)var1.dl()).ZN() && ((d)var1.dl()).ZQ()) {
         ((d)var1.dl()).ZR();
         this.a(new ItemStack(Items.cVr, 1, this.aau() == 1 ? 1 : 0), 0.0F);
      }
   }

   @Override
   protected Item VO() {
      return Items.cSA;
   }

   @Override
   protected void a(boolean var1, int var2) {
      if (this.aau() == 1) {
         int var3 = this.tc.nextInt(3 + var2) - 1;

         for (int var4 = 0; var4 < var3; var4++) {
            this.d(Items.cSB, 1);
         }
      } else {
         int var5 = this.tc.nextInt(3 + var2);

         for (int var7 = 0; var7 < var5; var7++) {
            this.d(Items.cSA, 1);
         }
      }

      int var6 = this.tc.nextInt(3 + var2);

      for (int var8 = 0; var8 < var6; var8++) {
         this.d(Items.cUr, 1);
      }
   }

   @Override
   protected void WB() {
      if (this.aau() == 1) {
         this.a(new ItemStack(Items.cVr, 1, 1), 0.0F);
      }
   }

   @Override
   protected void a(net.minecraft.world.e var1) {
      super.a(var1);
      this.c(0, new ItemStack(Items.cSz));
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      if (this.bes.dGB instanceof net.minecraft.world.ae && this.Wn().nextInt(5) > 0) {
         this.cxn.a(4, this.cIm);
         this.fp(1);
         this.c(0, new ItemStack(Items.cSK));
         this.a(net.minecraft.entity.aj.czJ).as(4.0);
      } else {
         this.cxn.a(4, this.cIl);
         this.a(var1);
         this.b(var1);
      }

      this.aJ(this.tc.nextFloat() < 0.55F * var1.avK());
      if (this.eG(4) == null) {
         Calendar var3 = this.bes.awA();
         if (var3.get(2) + 1 == 10 && var3.get(5) == 31 && this.tc.nextFloat() < 0.25F) {
            this.c(4, new ItemStack(this.tc.nextFloat() < 0.1F ? Blocks.cQr : Blocks.cQm));
            this.cxs[4] = 0.0F;
         }
      }

      return var2;
   }

   public void aat() {
      this.cxn.a(this.cIm);
      this.cxn.a(this.cIl);
      ItemStack var1 = this.VW();
      if (var1 != null && var1.bP() == Items.cSz) {
         this.cxn.a(4, this.cIl);
      } else {
         this.cxn.a(4, this.cIm);
      }
   }

   @Override
   public void g(EntityLivingBase var1, float var2) {
      net.minecraft.entity.projectile.a var3 = new net.minecraft.entity.projectile.a(this.bes, this, var1, 1.6F, (float)(14 - this.bes.agY().avL() * 4));
      int var4 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctO.ctU, this.VW());
      int var5 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctP.ctU, this.VW());
      var3.aw((double)(var2 * 2.0F) + this.tc.nextGaussian() * 0.25 + (double)((float)this.bes.agY().avL() * 0.11F));
      if (var4 > 0) {
         var3.aw(var3.adw() + (double)var4 * 0.5 + 0.5);
      }

      if (var5 > 0) {
         var3.fK(var5);
      }

      if (net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctQ.ctU, this.VW()) > 0 || this.aau() == 1) {
         var3.ev(100);
      }

      this.a("random.bow", 1.0F, 1.0F / (this.Wn().nextFloat() * 0.4F + 0.8F));
      this.bes.H(var3);
   }

   public int aau() {
      return this.cvY.el(13);
   }

   public void fp(int var1) {
      this.cvY.b(13, (byte)var1);
      this.cvX = var1 == 1;
      if (var1 == 1) {
         this.p(0.72F, 2.535F);
      } else {
         this.p(0.6F, 1.95F);
      }
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.C("SkeletonType", 99)) {
         byte var2 = var1.eH("SkeletonType");
         this.fp(var2);
      }

      this.aat();
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.a("SkeletonType", (byte)this.aau());
   }

   @Override
   public void c(int var1, ItemStack var2) {
      super.c(var1, var2);
      if (!this.bes.dGM && var1 == 0) {
         this.aat();
      }
   }

   @Override
   public float getEyeHeight() {
      return this.aau() == 1 ? super.getEyeHeight() : 1.74F;
   }

   @Override
   public double Mv() {
      return this.Vl() ? 0.0 : -0.35;
   }
}
