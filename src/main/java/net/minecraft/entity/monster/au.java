package net.minecraft.entity.monster;

import java.util.Calendar;
import java.util.List;
import java.util.UUID;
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
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class au extends aa {
   protected static final net.minecraft.entity.ai.attributes.d cIH = new net.minecraft.entity.ai.attributes.g(null, "zombie.spawnReinforcements", 0.0, 0.0, 1.0)
      .ej("Spawn Reinforcements Chance");
   private static final UUID cII = UUID.fromString("B9766B59-9566-4402-BC1F-2EE2A276D836");
   private static final net.minecraft.entity.ai.attributes.a cIJ = new net.minecraft.entity.ai.attributes.a(cII, "Baby speed boost", 0.5, 1);
   private final net.minecraft.entity.ai.g cIK = new net.minecraft.entity.ai.g(this);
   private int cIL;
   private boolean cIM = false;
   private float cIN = -1.0F;
   private float cIO;

   public au(World var1) {
      super(var1);
      ((net.minecraft.pathfinding.f)this.VG()).bS(true);
      this.cxn.a(0, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.b(this, EntityPlayer.class, 1.0, false));
      this.cxn.a(5, new net.minecraft.entity.ai.ae(this, 1.0));
      this.cxn.a(7, new bd(this, 1.0));
      this.cxn.a(8, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
      this.aaq();
      this.p(0.6F, 1.95F);
   }

   protected void aaq() {
      this.cxn.a(4, new net.minecraft.entity.ai.b(this, net.minecraft.entity.passive.z.class, 1.0, true));
      this.cxn.a(4, new net.minecraft.entity.ai.b(this, w.class, 1.0, true));
      this.cxn.a(6, new net.minecraft.entity.ai.ac(this, 1.0, false));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, true, ab.class));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, net.minecraft.entity.passive.z.class, false));
      this.cxo.a(2, new net.minecraft.entity.ai.ag<>(this, w.class, true));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czG).as(35.0);
      this.a(net.minecraft.entity.aj.czI).as(0.23F);
      this.a(net.minecraft.entity.aj.czJ).as(3.0);
      this.WJ().c(cIH).as(this.tc.nextDouble() * 0.1F);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.Ub().a(12, (byte)0);
      this.Ub().a(13, (byte)0);
      this.Ub().a(14, (byte)0);
   }

   @Override
   public int WC() {
      int var1 = super.WC() + 2;
      if (var1 > 20) {
         var1 = 20;
      }

      return var1;
   }

   public boolean aaz() {
      return this.cIM;
   }

   public void bk(boolean var1) {
      if (this.cIM != var1) {
         this.cIM = var1;
         if (var1) {
            this.cxn.a(1, this.cIK);
         } else {
            this.cxn.a(this.cIK);
         }
      }
   }

   @Override
   public boolean Vl() {
      return this.Ub().el(12) == 1;
   }

   @Override
   protected int r(EntityPlayer var1) {
      if (this.Vl()) {
         this.cxh = (int)((float)this.cxh * 2.5F);
      }

      return super.r(var1);
   }

   public void bl(boolean var1) {
      this.Ub().b(12, (byte)(var1 ? 1 : 0));
      if (this.bes != null && !this.bes.dGM) {
         net.minecraft.entity.ai.attributes.e var2 = this.a(net.minecraft.entity.aj.czI);
         var2.d(cIJ);
         if (var1) {
            var2.c(cIJ);
         }
      }

      this.bn(var1);
   }

   public boolean aaA() {
      return this.Ub().el(13) == 1;
   }

   public void bm(boolean var1) {
      this.Ub().b(13, (byte)(var1 ? 1 : 0));
   }

   @Override
   public void DZ() {
      if (this.bes.awd() && !this.bes.dGM && !this.Vl()) {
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

      if (this.isRiding() && this.VI() != null && this.cva instanceof net.minecraft.entity.passive.d) {
         ((net.minecraft.entity.p)this.cva).VG().a(this.VG().ajt(), 1.5);
      }

      super.DZ();
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (super.a(var1, var2)) {
         EntityLivingBase var3 = this.VI();
         if (var3 == null && var1.dl() instanceof EntityLivingBase) {
            var3 = (EntityLivingBase)var1.dl();
         }

         if (var3 != null && this.bes.agY() == net.minecraft.world.f.dFk && (double)this.tc.nextFloat() < this.a(cIH).Yn()) {
            int var4 = bt.aI(this.gW);
            int var5 = bt.aI(this.gX);
            int var6 = bt.aI(this.gY);
            au var7 = new au(this.bes);

            for (int var8 = 0; var8 < 50; var8++) {
               int var9 = var4 + bt.b(this.tc, 7, 40) * bt.b(this.tc, -1, 1);
               int var10 = var5 + bt.b(this.tc, 7, 40) * bt.b(this.tc, -1, 1);
               int var11 = var6 + bt.b(this.tc, 7, 40) * bt.b(this.tc, -1, 1);
               if (World.v(this.bes, new net.minecraft.util.b(var9, var10 - 1, var11)) && this.bes.aP(new net.minecraft.util.b(var9, var10, var11)) < 10) {
                  var7.setPosition((double)var9, (double)var10, (double)var11);
                  if (!this.bes.p((double)var9, (double)var10, (double)var11, 7.0)
                     && this.bes.a(var7.Ve(), var7)
                     && this.bes.a(var7, var7.Ve()).isEmpty()
                     && !this.bes.u(var7.Ve())) {
                     this.bes.H(var7);
                     var7.S(var3);
                     var7.a(this.bes.bg(new net.minecraft.util.b(var7)), null);
                     this.a(cIH).c(new net.minecraft.entity.ai.attributes.a("Zombie reinforcement caller charge", -0.05F, 0));
                     var7.a(cIH).c(new net.minecraft.entity.ai.attributes.a("Zombie reinforcement callee charge", -0.05F, 0));
                     break;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void DY() {
      if (!this.bes.dGM && this.aaB()) {
         int var1 = this.aaD();
         this.cIL -= var1;
         if (this.cIL <= 0) {
            this.aaC();
         }
      }

      super.DY();
   }

   @Override
   public boolean ah(Entity var1) {
      boolean var2 = super.ah(var1);
      if (var2) {
         int var3 = this.bes.agY().avL();
         if (this.VW() == null && this.isBurning() && this.tc.nextFloat() < (float)var3 * 0.3F) {
            var1.ev(2 * var3);
         }
      }

      return var2;
   }

   @Override
   protected String VN() {
      return "mob.zombie.say";
   }

   @Override
   protected String Wz() {
      return "mob.zombie.hurt";
   }

   @Override
   protected String WA() {
      return "mob.zombie.death";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.zombie.step", 0.15F, 1.0F);
   }

   @Override
   protected Item VO() {
      return Items.cUN;
   }

   @Override
   public net.minecraft.entity.z WK() {
      return net.minecraft.entity.z.czn;
   }

   @Override
   protected void WB() {
      switch (this.tc.nextInt(3)) {
         case 0:
            this.d(Items.cSD, 1);
            break;
         case 1:
            this.d(Items.cVl, 1);
            break;
         case 2:
            this.d(Items.cVm, 1);
      }
   }

   @Override
   protected void a(net.minecraft.world.e var1) {
      super.a(var1);
      if (this.tc.nextFloat() < (this.bes.agY() == net.minecraft.world.f.dFk ? 0.05F : 0.01F)) {
         int var2 = this.tc.nextInt(3);
         if (var2 == 0) {
            this.c(0, new ItemStack(Items.cSF));
         } else {
            this.c(0, new ItemStack(Items.cSu));
         }
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      if (this.Vl()) {
         var1.o("IsBaby", true);
      }

      if (this.aaA()) {
         var1.o("IsVillager", true);
      }

      var1.B("ConversionTime", this.aaB() ? this.cIL : -1);
      var1.o("CanBreakDoors", this.aaz());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.eR("IsBaby")) {
         this.bl(true);
      }

      if (var1.eR("IsVillager")) {
         this.bm(true);
      }

      if (var1.C("ConversionTime", 99) && var1.eJ("ConversionTime") > -1) {
         this.fr(var1.eJ("ConversionTime"));
      }

      this.bk(var1.eR("CanBreakDoors"));
   }

   @Override
   public void R(EntityLivingBase var1) {
      super.R(var1);
      if ((this.bes.agY() == net.minecraft.world.f.dFj || this.bes.agY() == net.minecraft.world.f.dFk) && var1 instanceof net.minecraft.entity.passive.z) {
         if (this.bes.agY() != net.minecraft.world.f.dFk && this.tc.nextBoolean()) {
            return;
         }

         net.minecraft.entity.p var2 = (net.minecraft.entity.p)var1;
         au var3 = new au(this.bes);
         var3.Z(var1);
         this.bes.I(var1);
         var3.a(this.bes.bg(new net.minecraft.util.b(var3)), null);
         var3.bm(true);
         if (var1.Vl()) {
            var3.bl(true);
         }

         var3.aK(var2.Wf());
         if (var2.yI()) {
            var3.ef(var2.UZ());
            var3.aG(var2.Va());
         }

         this.bes.H(var3);
         this.bes.b(null, 1016, new net.minecraft.util.b((int)this.gW, (int)this.gX, (int)this.gY), 0);
      }
   }

   @Override
   public float getEyeHeight() {
      float var1 = 1.74F;
      if (this.Vl()) {
         var1 = (float)((double)var1 - 0.81);
      }

      return var1;
   }

   @Override
   protected boolean V(ItemStack var1) {
      return (var1.bP() != Items.cUj || !this.Vl() || !this.isRiding()) && super.V(var1);
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      float var3 = var1.avK();
      this.aJ(this.tc.nextFloat() < 0.55F * var3);
      if (var2 == null) {
         var2 = new av(this, this.bes.dGA.nextFloat() < 0.05F, this.bes.dGA.nextFloat() < 0.05F);
      }

      if (var2 instanceof av var4) {
         if (var4.cIP) {
            this.bm(true);
         }

         if (var4.bBN) {
            this.bl(true);
            if ((double)this.bes.dGA.nextFloat() < 0.05) {
               List var5 = this.bes.a(net.minecraft.entity.passive.d.class, this.Ve().af(5.0, 3.0, 5.0), net.minecraft.util.ah.dyX);
               if (!var5.isEmpty()) {
                  net.minecraft.entity.passive.d var6 = (net.minecraft.entity.passive.d)var5.get(0);
                  var6.bp(true);
                  this.E(var6);
               }
            } else if ((double)this.bes.dGA.nextFloat() < 0.05) {
               net.minecraft.entity.passive.d var10 = new net.minecraft.entity.passive.d(this.bes);
               var10.b(this.gW, this.gX, this.gY, this.pn, 0.0F);
               var10.a(var1, null);
               var10.bp(true);
               this.bes.H(var10);
               this.E(var10);
            }
         }
      }

      this.bk(this.tc.nextFloat() < var3 * 0.1F);
      this.a(var1);
      this.b(var1);
      if (this.eG(4) == null) {
         Calendar var8 = this.bes.awA();
         if (var8.get(2) + 1 == 10 && var8.get(5) == 31 && this.tc.nextFloat() < 0.25F) {
            this.c(4, new ItemStack(this.tc.nextFloat() < 0.1F ? Blocks.cQr : Blocks.cQm));
            this.cxs[4] = 0.0F;
         }
      }

      this.a(net.minecraft.entity.aj.czH).c(new net.minecraft.entity.ai.attributes.a("Random spawn bonus", this.tc.nextDouble() * 0.05F, 0));
      double var9 = this.tc.nextDouble() * 1.5 * (double)var3;
      if (var9 > 1.0) {
         this.a(net.minecraft.entity.aj.czG).c(new net.minecraft.entity.ai.attributes.a("Random zombie-spawn bonus", var9, 2));
      }

      if (this.tc.nextFloat() < var3 * 0.05F) {
         this.a(cIH).c(new net.minecraft.entity.ai.attributes.a("Leader zombie bonus", this.tc.nextDouble() * 0.25 + 0.5, 0));
         this.a(net.minecraft.entity.aj.czF).c(new net.minecraft.entity.ai.attributes.a("Leader zombie bonus", this.tc.nextDouble() * 3.0 + 1.0, 2));
         this.bk(true);
      }

      return var2;
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.acA();
      if (var2 != null && var2.bP() == Items.cTI && var2.yP() == 0 && this.aaA() && this.a(net.minecraft.potion.a.dkd)) {
         if (!var1.cLJ.cNc) {
            var2.dap--;
         }

         if (var2.dap <= 0) {
            var1.cLn.g(var1.cLn.cMU, null);
         }

         if (!this.bes.dGM) {
            this.fr(this.tc.nextInt(2401) + 3600);
         }

         return true;
      } else {
         return false;
      }
   }

   protected void fr(int var1) {
      this.cIL = var1;
      this.Ub().b(14, (byte)1);
      this.eL(net.minecraft.potion.a.dkd.dkr);
      this.b(new net.minecraft.potion.d(net.minecraft.potion.a.djQ.dkr, var1, Math.min(this.bes.agY().avL() - 1, 0)));
      this.bes.a(this, (byte)16);
   }

   @Override
   public void a(byte var1) {
      if (var1 == 16) {
         if (!this.Uq()) {
            this.bes.a(this.gW + 0.5, this.gX + 0.5, this.gY + 0.5, "mob.zombie.remedy", 1.0F + this.tc.nextFloat(), this.tc.nextFloat() * 0.7F + 0.3F, false);
         }
      } else {
         super.a(var1);
      }
   }

   @Override
   protected boolean VP() {
      return !this.aaB();
   }

   public boolean aaB() {
      return this.Ub().el(14) == 1;
   }

   protected void aaC() {
      net.minecraft.entity.passive.z var1 = new net.minecraft.entity.passive.z(this.bes);
      var1.Z(this);
      var1.a(this.bes.bg(new net.minecraft.util.b(var1)), null);
      var1.ach();
      if (this.Vl()) {
         var1.eC(-24000);
      }

      this.bes.I(this);
      var1.aK(this.Wf());
      if (this.yI()) {
         var1.ef(this.UZ());
         var1.aG(this.Va());
      }

      this.bes.H(var1);
      var1.b(new net.minecraft.potion.d(net.minecraft.potion.a.djU.dkr, 200, 0));
      this.bes.b(null, 1017, new net.minecraft.util.b((int)this.gW, (int)this.gX, (int)this.gY), 0);
   }

   protected int aaD() {
      int var1 = 1;
      if (this.tc.nextFloat() < 0.01F) {
         int var2 = 0;
         net.minecraft.util.g var3 = new net.minecraft.util.g();

         for (int var4 = (int)this.gW - 4; var4 < (int)this.gW + 4 && var2 < 14; var4++) {
            for (int var5 = (int)this.gX - 4; var5 < (int)this.gX + 4 && var2 < 14; var5++) {
               for (int var6 = (int)this.gY - 4; var6 < (int)this.gY + 4 && var2 < 14; var6++) {
                  Block var7 = this.bes.L(var3.E(var4, var5, var6)).dg();
                  if (var7 == Blocks.cQA || var7 == Blocks.cOU) {
                     if (this.tc.nextFloat() < 0.3F) {
                        var1++;
                     }

                     var2++;
                  }
               }
            }
         }
      }

      return var1;
   }

   public void bn(boolean var1) {
      this.bj(var1 ? 0.5F : 1.0F);
   }

   @Override
   public final void p(float var1, float var2) {
      boolean var3 = this.cIN > 0.0F && this.cIO > 0.0F;
      this.cIN = var1;
      this.cIO = var2;
      if (!var3) {
         this.bj(1.0F);
      }
   }

   protected final void bj(float var1) {
      super.p(this.cIN * var1, this.cIO * var1);
   }

   @Override
   public double Mv() {
      return this.Vl() ? 0.0 : -0.35;
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      super.b(var1);
      if (var1.dl() instanceof d && !(this instanceof ab) && ((d)var1.dl()).ZN() && ((d)var1.dl()).ZQ()) {
         ((d)var1.dl()).ZR();
         this.a(new ItemStack(Items.cVr, 1, 2), 0.0F);
      }
   }
}
