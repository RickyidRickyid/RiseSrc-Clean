package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.ao;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class d extends b {
   public float cIV;
   public float cIW;
   public float cIX;
   public float cIY;
   public float cIZ = 1.0F;
   public int cJa;
   public boolean cJb;

   public d(World var1) {
      super(var1);
      this.p(0.4F, 0.7F);
      this.cJa = this.tc.nextInt(6000) + 6000;
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new ao(this, 1.4));
      this.cxn.a(2, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(3, new az(this, 1.0, Items.cTh, false));
      this.cxn.a(4, new net.minecraft.entity.ai.t(this, 1.1));
      this.cxn.a(5, new bd(this, 1.0));
      this.cxn.a(6, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(7, new net.minecraft.entity.ai.z(this));
   }

   @Override
   public float getEyeHeight() {
      return this.height;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(4.0);
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   public void DZ() {
      super.DZ();
      this.cIY = this.cIV;
      this.cIX = this.cIW;
      this.cIW = (float)((double)this.cIW + (double)(this.aO ? -1 : 4) * 0.3);
      this.cIW = bt.I(this.cIW, 0.0F, 1.0F);
      if (!this.aO && this.cIZ < 1.0F) {
         this.cIZ = 1.0F;
      }

      this.cIZ = (float)((double)this.cIZ * 0.9);
      if (!this.aO && this.ug < 0.0) {
         this.ug *= 0.6;
      }

      this.cIV = this.cIV + this.cIZ * 2.0F;
      if (!this.bes.dGM && !this.Vl() && !this.aaI() && --this.cJa <= 0) {
         this.a("mob.chicken.plop", 1.0F, (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         this.d(Items.cUj, 1);
         this.cJa = this.tc.nextInt(6000) + 6000;
      }
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   protected String VN() {
      return "mob.chicken.say";
   }

   @Override
   protected String Wz() {
      return "mob.chicken.hurt";
   }

   @Override
   protected String WA() {
      return "mob.chicken.hurt";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.chicken.step", 0.15F, 1.0F);
   }

   @Override
   protected Item VO() {
      return Items.cTa;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3) + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cTa, 1);
      }

      if (this.isBurning()) {
         this.d(Items.cUF, 1);
      } else {
         this.d(Items.cUE, 1);
      }
   }

   public d b(net.minecraft.entity.h var1) {
      return new d(this.bes);
   }

   @Override
   public boolean ac(ItemStack var1) {
      return var1 != null && var1.bP() == Items.cTh;
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cJb = var1.eR("IsChickenJockey");
      if (var1.eG("EggLayTime")) {
         this.cJa = var1.eJ("EggLayTime");
      }
   }

   @Override
   protected int r(EntityPlayer var1) {
      return this.aaI() ? 10 : super.r(var1);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("IsChickenJockey", this.cJb);
      var1.B("EggLayTime", this.cJa);
   }

   @Override
   protected boolean VP() {
      return this.aaI() && this.cuY == null;
   }

   @Override
   public void UH() {
      super.UH();
      float var1 = bt.bx(this.cxY * (float) Math.PI / 180.0F);
      float var2 = bt.bB(this.cxY * (float) Math.PI / 180.0F);
      float var3 = 0.1F;
      float var4 = 0.0F;
      this.cuY.setPosition(this.gW + (double)(0.1F * var1), this.gX + (double)(this.height * 0.5F) + this.cuY.Mv() + 0.0, this.gY - (double)(0.1F * var2));
      if (this.cuY instanceof EntityLivingBase) {
         ((EntityLivingBase)this.cuY).cxY = this.cxY;
      }
   }

   public boolean aaI() {
      return this.cJb;
   }

   public void bp(boolean var1) {
      this.cJb = var1;
   }
}
