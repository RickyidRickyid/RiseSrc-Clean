package net.minecraft.entity.monster;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class k extends net.minecraft.entity.k implements aw {
   private int cHC = 1;

   public k(World var1) {
      super(var1);
      this.p(4.0F, 4.0F);
      this.cvX = true;
      this.cxh = 5;
      this.cxj = new o(this);
      this.cxn.a(5, new n(this));
      this.cxn.a(7, new m(this));
      this.cxn.a(7, new l(this));
      this.cxo.a(1, new net.minecraft.entity.ai.o(this));
   }

   public boolean ZW() {
      return this.cvY.el(16) != 0;
   }

   public void bd(boolean var1) {
      this.cvY.b(16, (byte)(var1 ? 1 : 0));
   }

   public int ZX() {
      return this.cHC;
   }

   @Override
   public void DY() {
      super.DY();
      if (!this.bes.dGM && this.bes.agY() == net.minecraft.world.f.dFh) {
         this.Uf();
      }
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if ("fireball".equals(var1.asX()) && var1.dl() instanceof EntityPlayer) {
         super.a(var1, 1000.0F);
         ((EntityPlayer)var1.dl()).a(net.minecraft.stats.b.dso);
         return true;
      } else {
         return super.a(var1, var2);
      }
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)0);
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
      this.a(net.minecraft.entity.aj.czG).as(100.0);
   }

   @Override
   protected String VN() {
      return "mob.ghast.moan";
   }

   @Override
   protected String Wz() {
      return "mob.ghast.scream";
   }

   @Override
   protected String WA() {
      return "mob.ghast.death";
   }

   @Override
   protected Item VO() {
      return Items.cTb;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(2) + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         this.d(Items.cUQ, 1);
      }

      var3 = this.tc.nextInt(3) + this.tc.nextInt(1 + var2);

      for (int var6 = 0; var6 < var3; var6++) {
         this.d(Items.cTb, 1);
      }
   }

   @Override
   protected float WL() {
      return 10.0F;
   }

   @Override
   public boolean Vn() {
      return this.tc.nextInt(20) == 0 && super.Vn() && this.bes.agY() != net.minecraft.world.f.dFh;
   }

   @Override
   public int VV() {
      return 1;
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("ExplosionPower", this.cHC);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      if (var1.C("ExplosionPower", 99)) {
         this.cHC = var1.eJ("ExplosionPower");
      }
   }

   @Override
   public float getEyeHeight() {
      return 2.6F;
   }
}
