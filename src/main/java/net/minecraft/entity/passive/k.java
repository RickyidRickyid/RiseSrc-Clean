package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.ai.ao;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class k extends b {
   private final net.minecraft.entity.ai.h cJK;

   public k(World var1) {
      super(var1);
      this.p(0.9F, 0.9F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(0, new au(this));
      this.cxn.a(1, new ao(this, 1.25));
      this.cxn.a(2, this.cJK = new net.minecraft.entity.ai.h(this, 0.3F));
      this.cxn.a(3, new net.minecraft.entity.ai.aa(this, 1.0));
      this.cxn.a(4, new az(this, 1.2, Items.cVs, false));
      this.cxn.a(4, new az(this, 1.2, Items.cVl, false));
      this.cxn.a(5, new net.minecraft.entity.ai.t(this, 1.1));
      this.cxn.a(6, new bd(this, 1.0));
      this.cxn.a(7, new be(this, EntityPlayer.class, 6.0F));
      this.cxn.a(8, new net.minecraft.entity.ai.z(this));
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
      this.a(net.minecraft.entity.aj.czI).as(0.25);
   }

   @Override
   public boolean VX() {
      ItemStack var1 = ((EntityPlayer)this.cuY).VW();
      return var1 != null && var1.bP() == Items.cVs;
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, (byte)0);
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.o("Saddle", this.abC());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.bA(var1.eR("Saddle"));
   }

   @Override
   protected String VN() {
      return "mob.pig.say";
   }

   @Override
   protected String Wz() {
      return "mob.pig.say";
   }

   @Override
   protected String WA() {
      return "mob.pig.death";
   }

   @Override
   protected void a(net.minecraft.util.b var1, Block var2) {
      this.a("mob.pig.step", 0.15F, 1.0F);
   }

   @Override
   public boolean q(EntityPlayer var1) {
      if (super.q(var1)) {
         return true;
      } else if (this.abC() && !this.bes.dGM && (this.cuY == null || this.cuY == var1)) {
         var1.E(this);
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected Item VO() {
      return this.isBurning() ? Items.cUD : Items.cUC;
   }

   @Override
   protected void a(boolean var1, int var2) {
      int var3 = this.tc.nextInt(3) + 1 + this.tc.nextInt(1 + var2);

      for (int var4 = 0; var4 < var3; var4++) {
         if (this.isBurning()) {
            this.d(Items.cUD, 1);
         } else {
            this.d(Items.cUC, 1);
         }
      }

      if (this.abC()) {
         this.d(Items.cTU, 1);
      }
   }

   public boolean abC() {
      return (this.cvY.el(16) & 1) != 0;
   }

   public void bA(boolean var1) {
      if (var1) {
         this.cvY.b(16, (byte)1);
      } else {
         this.cvY.b(16, (byte)0);
      }
   }

   @Override
   public void b(net.minecraft.entity.effect.a var1) {
      if (!this.bes.dGM && !this.cvw) {
         net.minecraft.entity.monster.ab var2 = new net.minecraft.entity.monster.ab(this.bes);
         var2.c(0, new ItemStack(Items.cSV));
         var2.b(this.gW, this.gX, this.gY, this.pn, this.po);
         var2.aK(this.Wf());
         if (this.yI()) {
            var2.ef(this.UZ());
            var2.aG(this.Va());
         }

         this.bes.H(var2);
         this.Uf();
      }
   }

   @Override
   public void r(float var1, float var2) {
      super.r(var1, var2);
      if (var1 > 5.0F && this.cuY instanceof EntityPlayer) {
         ((EntityPlayer)this.cuY).a(net.minecraft.stats.b.dsj);
      }
   }

   public k f(net.minecraft.entity.h var1) {
      return new k(this.bes);
   }

   @Override
   public boolean ac(ItemStack var1) {
      return var1 != null && var1.bP() == Items.cVl;
   }

   public net.minecraft.entity.ai.h abD() {
      return this.cJK;
   }
}
