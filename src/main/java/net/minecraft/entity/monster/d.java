package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class d extends aa {
   private int cHn;
   private int cHo;
   private int cHp = 30;
   private int cHq = 3;
   private int cHr = 0;

   public d(World var1) {
      super(var1);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(2, new net.minecraft.entity.ai.i(this));
      this.cxn.a(3, new net.minecraft.entity.ai.c<>(this, net.minecraft.entity.passive.j.class, 6.0F, 1.0, 1.2));
      this.cxn.a(4, new net.minecraft.entity.ai.b(this, 1.0, false));
      this.cxn.a(5, new bd(this, 0.8));
      this.cxn.a(6, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(6, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.ag<>(this, EntityPlayer.class, true));
      this.cxo.a(2, new net.minecraft.entity.ai.v(this, false));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   public int US() {
      return this.VI() == null ? 3 : 3 + (int)(this.getHealth() - 1.0F);
   }

   @Override
   public void r(float var1, float var2) {
      super.r(var1, var2);
      this.cHo = (int)((float)this.cHo + var1 * 1.5F);
      if (this.cHo > this.cHp - 5) {
         this.cHo = this.cHp - 5;
      }
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)-1);
      this.cvY.a(17, (byte)0);
      this.cvY.a(18, (byte)0);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      if (this.cvY.el(17) == 1) {
         var1.o("powered", true);
      }

      var1.a("Fuse", (short)this.cHp);
      var1.a("ExplosionRadius", (byte)this.cHq);
      var1.o("ignited", this.ZP());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cvY.b(17, (byte)(var1.eR("powered") ? 1 : 0));
      if (var1.C("Fuse", 99)) {
         this.cHp = var1.eI("Fuse");
      }

      if (var1.C("ExplosionRadius", 99)) {
         this.cHq = var1.eH("ExplosionRadius");
      }

      if (var1.eR("ignited")) {
         this.ZD();
      }
   }

   @Override
   public void DY() {
      if (this.UE()) {
         this.cHn = this.cHo;
         if (this.ZP()) {
            this.fm(1);
         }

         int var1 = this.ZO();
         if (var1 > 0 && this.cHo == 0) {
            this.a("creeper.primed", 1.0F, 0.5F);
         }

         this.cHo += var1;
         if (this.cHo < 0) {
            this.cHo = 0;
         }

         if (this.cHo >= this.cHp) {
            this.cHo = this.cHp;
            this.ZH();
         }
      }

      super.DY();
   }

   @Override
   protected String Wz() {
      return "mob.creeper.say";
   }

   @Override
   protected String WA() {
      return "mob.creeper.death";
   }

   @Override
   public void b(net.minecraft.util.ad var1) {
      super.b(var1);
      if (var1.dl() instanceof ah) {
         int var2 = Item.p(Items.cVK);
         int var3 = Item.p(Items.cVV);
         int var4 = var2 + this.tc.nextInt(var3 - var2 + 1);
         this.d(Item.fT(var4), 1);
      } else if (var1.dl() instanceof d && var1.dl() != this && ((d)var1.dl()).ZN() && ((d)var1.dl()).ZQ()) {
         ((d)var1.dl()).ZR();
         this.a(new ItemStack(Items.cVr, 1, 4), 0.0F);
      }
   }

   @Override
   public boolean ah(Entity var1) {
      return true;
   }

   public boolean ZN() {
      return this.cvY.el(17) == 1;
   }

   public float bf(float var1) {
      return ((float)this.cHn + (float)(this.cHo - this.cHn) * var1) / (float)(this.cHp - 2);
   }

   @Override
   protected Item VO() {
      return Items.cTb;
   }

   public int ZO() {
      return this.cvY.el(16);
   }

   public void fm(int var1) {
      this.cvY.b(16, (byte)var1);
   }

   @Override
   public void b(net.minecraft.entity.effect.a var1) {
      super.b(var1);
      this.cvY.b(17, (byte)1);
   }

   @Override
   protected boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cSx) {
         this.bes.a(this.gW + 0.5, this.gX + 0.5, this.gY + 0.5, "fire.ignite", 1.0F, this.tc.nextFloat() * 0.4F + 0.8F);
         var1.swingItem();
         if (!this.bes.dGM) {
            this.ZD();
            var2.b(1, var1);
            return true;
         }
      }

      return super.q(var1);
   }

   private void ZH() {
      if (!this.bes.dGM) {
         boolean var1 = this.bes.SU().gy("mobGriefing");
         float var2 = this.ZN() ? 2.0F : 1.0F;
         this.bes.a(this, this.gW, this.gX, this.gY, (float)this.cHq * var2, var1);
         this.Uf();
      }
   }

   public boolean ZP() {
      return this.cvY.el(18) != 0;
   }

   public void ZD() {
      this.cvY.b(18, (byte)1);
   }

   public boolean ZQ() {
      return this.cHr < 1 && this.bes.SU().gy("doMobLoot");
   }

   public void ZR() {
      this.cHr++;
   }
}
