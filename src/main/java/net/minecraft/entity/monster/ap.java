package net.minecraft.entity.monster;

import net.minecraft.block.Block;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class ap extends aa {
   public ap(World var1) {
      super(var1);
      this.p(1.4F, 0.9F);
      this.cxn.a(1, new net.minecraft.entity.ai.au(this));
      this.cxn.a(3, new net.minecraft.entity.ai.w(this, 0.4F));
      this.cxn.a(4, new aq(this, EntityPlayer.class));
      this.cxn.a(4, new aq(this, w.class));
      this.cxn.a(5, new bd(this, 0.8));
      this.cxn.a(6, new be(this, EntityPlayer.class, 8.0F));
      this.cxn.a(6, new net.minecraft.entity.ai.z(this));
      this.cxo.a(1, new net.minecraft.entity.ai.v(this, false));
      this.cxo.a(2, new ar<>(this, EntityPlayer.class));
      this.cxo.a(3, new ar<>(this, w.class));
   }

   @Override
   public double UI() {
      return (double)(this.height * 0.5F);
   }

   @Override
   protected net.minecraft.pathfinding.d i(World var1) {
      return new net.minecraft.pathfinding.e(this, var1);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Byte((byte)0));
   }

   @Override
   public void DY() {
      super.DY();
      if (!this.bes.dGM) {
         this.bi(this.cvm);
      }
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(16.0);
      this.a(net.minecraft.entity.aj.czI).as(0.3F);
   }

   @Override
   protected String VN() {
      return "mob.spider.say";
   }

   @Override
   protected String Wz() {
      return "mob.spider.say";
   }

   @Override
   protected String WA() {
      return "mob.spider.death";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.spider.step", 0.15F, 1.0F);
   }

   @Override
   protected Item VO() {
      return Items.cSZ;
   }

   @Override
   protected void a(boolean var1, int var2) {
      super.a(var1, var2);
      if (var1 && (this.tc.nextInt(3) == 0 || this.tc.nextInt(1 + var2) > 0)) {
         this.d(Items.cUV, 1);
      }
   }

   @Override
   public boolean isOnLadder() {
      return this.aax();
   }

   @Override
   public void UP() {
   }

   @Override
   public net.minecraft.entity.z WK() {
      return net.minecraft.entity.z.czo;
   }

   @Override
   public boolean c(net.minecraft.potion.d var1) {
      return var1.ajQ() != net.minecraft.potion.a.dke.dkr && super.c(var1);
   }

   public boolean aax() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void bi(boolean var1) {
      byte var2 = this.cvY.el(16);
      if (var1) {
         var2 = (byte)(var2 | 1);
      } else {
         var2 = (byte)(var2 & -2);
      }

      this.cvY.b(16, var2);
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      if (this.bes.dGA.nextInt(100) == 0) {
         ah var3 = new ah(this.bes);
         var3.b(this.gW, this.gX, this.gY, this.pn, 0.0F);
         var3.a(var1, null);
         this.bes.H(var3);
         var3.E(this);
      }

      if (var2 == null) {
         var2 = new as();
         if (this.bes.agY() == net.minecraft.world.f.dFk && this.bes.dGA.nextFloat() < 0.1F * var1.avK()) {
            ((as)var2).c(this.bes.dGA);
         }
      }

      if (var2 instanceof as) {
         int var5 = ((as)var2).cIC;
         if (var5 > 0 && net.minecraft.potion.a.djJ[var5] != null) {
            this.b(new net.minecraft.potion.d(var5, Integer.MAX_VALUE));
         }
      }

      return var2;
   }

   @Override
   public float getEyeHeight() {
      return 0.65F;
   }
}
