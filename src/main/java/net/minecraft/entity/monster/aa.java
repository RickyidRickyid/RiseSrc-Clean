package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class aa extends net.minecraft.entity.j implements aw {
   public aa(World var1) {
      super(var1);
      this.cxh = 5;
   }

   @Override
   public void DZ() {
      this.WI();
      float var1 = this.ag(1.0F);
      if (var1 > 0.5F) {
         this.cyf += 2;
      }

      super.DZ();
   }

   @Override
   public void DY() {
      super.DY();
      if (!this.bes.dGM && this.bes.agY() == net.minecraft.world.f.dFh) {
         this.Uf();
      }
   }

   @Override
   protected String Uo() {
      return "game.hostile.swim";
   }

   @Override
   protected String Ux() {
      return "game.hostile.swim.splash";
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (super.a(var1, var2)) {
         Entity var3 = var1.dl();
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected String Wz() {
      return "game.hostile.hurt";
   }

   @Override
   protected String WA() {
      return "game.hostile.die";
   }

   @Override
   protected String eM(int var1) {
      return var1 > 4 ? "game.hostile.hurt.fall.big" : "game.hostile.hurt.fall.small";
   }

   @Override
   public boolean ah(Entity var1) {
      float var2 = (float)this.a(net.minecraft.entity.aj.czJ).Yn();
      int var3 = 0;
      if (var1 instanceof EntityLivingBase) {
         var2 += net.minecraft.enchantment.l.b(this.VW(), ((EntityLivingBase)var1).WK());
         var3 += net.minecraft.enchantment.l.I(this);
      }

      boolean var4 = var1.a(net.minecraft.util.ad.ac(this), var2);
      if (var4) {
         if (var3 > 0) {
            var1.P(
               (double)(-bt.bx(this.pn * (float) Math.PI / 180.0F) * (float)var3 * 0.5F),
               0.1,
               (double)(bt.bB(this.pn * (float) Math.PI / 180.0F) * (float)var3 * 0.5F)
            );
            this.uf *= 0.6;
            this.uh *= 0.6;
         }

         int var5 = net.minecraft.enchantment.l.J(this);
         if (var5 > 0) {
            var1.ev(var5 * 4);
         }

         this.c(this, var1);
      }

      return var4;
   }

   @Override
   public float ad(net.minecraft.util.b var1) {
      return 0.5F - this.bes.aR(var1);
   }

   protected boolean ZM() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(this.gW, this.Ve().dwY, this.gY);
      if (this.bes.b(net.minecraft.world.g.dFp, var1) > this.tc.nextInt(32)) {
         return false;
      } else {
         int var2 = this.bes.aP(var1);
         if (this.bes.awv()) {
            int var3 = this.bes.awB();
            this.bes.ie(10);
            var2 = this.bes.aP(var1);
            this.bes.ie(var3);
         }

         return var2 <= this.tc.nextInt(8);
      }
   }

   @Override
   public boolean Vn() {
      return this.bes.agY() != net.minecraft.world.f.dFh && this.ZM() && super.Vn();
   }

   @Override
   protected void VC() {
      super.VC();
      this.WJ().c(net.minecraft.entity.aj.czJ);
   }

   @Override
   protected boolean Wm() {
      return true;
   }
}
