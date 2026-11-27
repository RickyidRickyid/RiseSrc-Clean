package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class ai extends net.minecraft.entity.p implements aw {
   public float cIn;
   public float cIo;
   public float cIp;
   private boolean cIq;

   public ai(World var1) {
      super(var1);
      this.cxj = new an(this);
      this.cxn.a(1, new al(this));
      this.cxn.a(2, new aj(this));
      this.cxn.a(3, new ak(this));
      this.cxn.a(5, new am(this));
      this.cxo.a(1, new net.minecraft.entity.ai.o(this));
      this.cxo.a(3, new net.minecraft.entity.ai.m(this, w.class));
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)1);
   }

   protected void fq(int var1) {
      this.cvY.b(16, (byte)var1);
      this.p(0.51000005F * (float)var1, 0.51000005F * (float)var1);
      this.setPosition(this.gW, this.gX, this.gY);
      this.a(net.minecraft.entity.aj.czF).as((double)(var1 * var1));
      this.a(net.minecraft.entity.aj.czI).as((double)(0.2F + 0.1F * (float)var1));
      this.aY(this.getMaxHealth());
      this.cxh = var1;
   }

   public int aav() {
      return this.cvY.el(16);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("Size", this.aav() - 1);
      var1.o("wasOnGround", this.cIq);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      int var2 = var1.eJ("Size");
      if (var2 < 0) {
         var2 = 0;
      }

      this.fq(var2 + 1);
      this.cIq = var1.eR("wasOnGround");
   }

   protected net.minecraft.util.as aai() {
      return net.minecraft.util.as.dAT;
   }

   protected String aao() {
      return "mob.slime." + (this.aav() > 1 ? "big" : "small");
   }

   @Override
   public void DY() {
      if (!this.bes.dGM && this.bes.agY() == net.minecraft.world.f.dFh && this.aav() > 0) {
         this.cvw = true;
      }

      this.cIo = this.cIo + (this.cIn - this.cIo) * 0.5F;
      this.cIp = this.cIo;
      super.DY();
      if (this.aO && !this.cIq) {
         int var1 = this.aav();

         for (int var2 = 0; var2 < var1 * 8; var2++) {
            float var3 = this.tc.nextFloat() * (float) Math.PI * 2.0F;
            float var4 = this.tc.nextFloat() * 0.5F + 0.5F;
            float var5 = bt.bx(var3) * (float)var1 * 0.5F * var4;
            float var6 = bt.bB(var3) * (float)var1 * 0.5F * var4;
            World var7 = this.bes;
            net.minecraft.util.as var8 = this.aai();
            double var9 = this.gW + (double)var5;
            double var11 = this.gY + (double)var6;
            var7.a(var8, var9, this.Ve().dwY, var11, 0.0, 0.0, 0.0);
         }

         if (this.aap()) {
            this.a(this.aao(), this.WL(), ((this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F) / 0.8F);
         }

         this.cIn = -0.5F;
      } else if (!this.aO && this.cIq) {
         this.cIn = 1.0F;
      }

      this.cIq = this.aO;
      this.aal();
   }

   protected void aal() {
      this.cIn *= 0.6F;
   }

   protected int aak() {
      return this.tc.nextInt(20) + 10;
   }

   protected ai aaj() {
      return new ai(this.bes);
   }

   @Override
   public void eA(int var1) {
      if (var1 == 16) {
         int var2 = this.aav();
         this.p(0.51000005F * (float)var2, 0.51000005F * (float)var2);
         this.pn = this.pp;
         this.cxY = this.pp;
         if (this.isInWater() && this.tc.nextInt(20) == 0) {
            this.Uu();
         }
      }

      super.eA(var1);
   }

   @Override
   public void Uf() {
      int var1 = this.aav();
      if (!this.bes.dGM && var1 > 1 && this.getHealth() <= 0.0F) {
         int var2 = 2 + this.tc.nextInt(3);

         for (int var3 = 0; var3 < var2; var3++) {
            float var4 = ((float)(var3 % 2) - 0.5F) * (float)var1 / 4.0F;
            float var5 = ((float)(var3 / 2) - 0.5F) * (float)var1 / 4.0F;
            ai var6 = this.aaj();
            if (this.yI()) {
               var6.ef(this.UZ());
            }

            if (this.Wa()) {
               var6.VY();
            }

            var6.fq(var1 / 2);
            var6.b(this.gW + (double)var4, this.gX + 0.5, this.gY + (double)var5, this.tc.nextFloat() * 360.0F, 0.0F);
            this.bes.H(var6);
         }
      }

      super.Uf();
   }

   @Override
   public void V(Entity var1) {
      super.V(var1);
      if (var1 instanceof w && this.aam()) {
         this.Y((EntityLivingBase)var1);
      }
   }

   @Override
   public void n(EntityPlayer var1) {
      if (this.aam()) {
         this.Y(var1);
      }
   }

   protected void Y(EntityLivingBase var1) {
      int var2 = this.aav();
      if (this.aj(var1) && this.U((Entity)var1) < 0.6 * (double)var2 * 0.6 * (double)var2 && var1.a(net.minecraft.util.ad.ac(this), (float)this.aan())) {
         this.a("mob.attack", 1.0F, (this.tc.nextFloat() - this.tc.nextFloat()) * 0.2F + 1.0F);
         this.c(this, var1);
      }
   }

   @Override
   public float getEyeHeight() {
      return 0.625F * this.height;
   }

   protected boolean aam() {
      return this.aav() > 1;
   }

   protected int aan() {
      return this.aav();
   }

   @Override
   protected String Wz() {
      return "mob.slime." + (this.aav() > 1 ? "big" : "small");
   }

   @Override
   protected String WA() {
      return "mob.slime." + (this.aav() > 1 ? "big" : "small");
   }

   @Override
   protected Item VO() {
      return this.aav() == 1 ? Items.cUg : null;
   }

   @Override
   public boolean Vn() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(bt.aI(this.gW), 0, bt.aI(this.gY));
      net.minecraft.world.chunk.a var2 = this.bes.aK(var1);
      if (this.bes.awt().axo() == net.minecraft.world.ap.dHU && this.tc.nextInt(4) != 1) {
         return false;
      } else {
         if (this.bes.agY() != net.minecraft.world.f.dFh) {
            net.minecraft.world.biome.j var3 = this.bes.aF(var1);
            if (var3 == net.minecraft.world.biome.j.dJB
               && this.gX > 50.0
               && this.gX < 70.0
               && this.tc.nextFloat() < 0.5F
               && this.tc.nextFloat() < this.bes.awf()
               && this.bes.aP(new net.minecraft.util.b(this)) <= this.tc.nextInt(8)) {
               return super.Vn();
            }

            if (this.tc.nextInt(10) == 0 && var2.L(987234911L).nextInt(10) == 0 && this.gX < 40.0) {
               return super.Vn();
            }
         }

         return false;
      }
   }

   @Override
   protected float WL() {
      return 0.4F * (float)this.aav();
   }

   @Override
   public int VS() {
      return 0;
   }

   protected boolean aaw() {
      return this.aav() > 0;
   }

   protected boolean aap() {
      return this.aav() > 2;
   }

   @Override
   protected void jump() {
      this.ug = 0.42F;
      this.cwg = true;
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      int var3 = this.tc.nextInt(3);
      if (var3 < 2 && this.tc.nextFloat() < 0.5F * var1.avK()) {
         var3++;
      }

      int var4 = 1 << var3;
      this.fq(var4);
      return super.a(var1, var2);
   }
}
