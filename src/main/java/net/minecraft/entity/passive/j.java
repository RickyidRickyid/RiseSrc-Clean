package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.au;
import net.minecraft.entity.ai.aw;
import net.minecraft.entity.ai.az;
import net.minecraft.entity.ai.bd;
import net.minecraft.entity.ai.be;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.cr;
import net.minecraft.world.World;

public class j extends y {
   private net.minecraft.entity.ai.c<EntityPlayer> cJI;
   private final az cJJ;

   public j(World var1) {
      super(var1);
      this.p(0.6F, 0.7F);
      ((net.minecraft.pathfinding.f)this.VG()).bR(true);
      this.cxn.a(1, new au(this));
      this.cxn.a(2, this.cKG);
      this.cxn.a(3, this.cJJ = new az(this, 0.6, Items.cUo, true));
      this.cxn.a(5, new net.minecraft.entity.ai.s(this, 1.0, 10.0F, 5.0F));
      this.cxn.a(6, new net.minecraft.entity.ai.ak(this, 0.8));
      this.cxn.a(7, new net.minecraft.entity.ai.w(this, 0.3F));
      this.cxn.a(8, new net.minecraft.entity.ai.aj(this));
      this.cxn.a(9, new net.minecraft.entity.ai.aa(this, 0.8));
      this.cxn.a(10, new bd(this, 0.8));
      this.cxn.a(11, new be(this, EntityPlayer.class, 10.0F));
      this.cxo.a(1, new aw<>(this, d.class, false, null));
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(18, (byte)0);
   }

   @Override
   public void VR() {
      if (this.VE().XX()) {
         double var1 = this.VE().getSpeed();
         if (var1 == 0.6) {
            this.setSneaking(true);
            this.setSprinting(false);
         } else if (var1 == 1.33) {
            this.setSneaking(false);
            this.setSprinting(true);
         } else {
            this.setSneaking(false);
            this.setSprinting(false);
         }
      } else {
         this.setSneaking(false);
         this.setSprinting(false);
      }
   }

   @Override
   protected boolean VP() {
      return !this.abX() && this.aUE > 2400;
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(10.0);
      this.a(net.minecraft.entity.aj.czI).as(0.3F);
   }

   @Override
   public void r(float var1, float var2) {
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("CatType", this.abA());
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.fy(var1.eJ("CatType"));
   }

   @Override
   protected String VN() {
      return this.abX() ? (this.aaF() ? "mob.cat.purr" : (this.tc.nextInt(4) == 0 ? "mob.cat.purreow" : "mob.cat.meow")) : "";
   }

   @Override
   protected String Wz() {
      return "mob.cat.hitt";
   }

   @Override
   protected String WA() {
      return "mob.cat.hitt";
   }

   @Override
   protected float WL() {
      return 0.4F;
   }

   @Override
   protected Item VO() {
      return Items.cTZ;
   }

   @Override
   public boolean ah(Entity var1) {
      return var1.a(net.minecraft.util.ad.ac(this), 3.0F);
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         this.cKG.aM(false);
         return super.a(var1, var2);
      }
   }

   @Override
   protected void a(boolean var1, int var2) {
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (this.abX()) {
         if (this.Z(var1) && !this.bes.dGM && !this.ac(var2)) {
            this.cKG.aM(!this.abY());
         }
      } else if (this.cJJ.XJ() && var2 != null && var2.bP() == Items.cUo && var1.U(this) < 9.0) {
         if (!var1.cLJ.cNc) {
            var2.dap--;
         }

         if (var2.dap <= 0) {
            var1.cLn.g(var1.cLn.cMU, null);
         }

         if (!this.bes.dGM) {
            if (this.tc.nextInt(3) == 0) {
               this.bz(true);
               this.fy(1 + this.bes.dGA.nextInt(3));
               this.en(var1.UX().toString());
               this.bD(true);
               this.cKG.aM(true);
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

   public j e(net.minecraft.entity.h var1) {
      j var2 = new j(this.bes);
      if (this.abX()) {
         var2.en(this.Xl());
         var2.bz(true);
         var2.fy(this.abA());
      }

      return var2;
   }

   @Override
   public boolean ac(ItemStack var1) {
      return var1 != null && var1.bP() == Items.cUo;
   }

   @Override
   public boolean a(b var1) {
      if (var1 == this) {
         return false;
      } else if (!this.abX()) {
         return false;
      } else {
         return !(var1 instanceof j var2) ? false : var2.abX() && this.aaF() && var2.aaF();
      }
   }

   public int abA() {
      return this.cvY.el(18);
   }

   public void fy(int var1) {
      this.cvY.b(18, (byte)var1);
   }

   @Override
   public boolean Vn() {
      return this.bes.dGA.nextInt(3) != 0;
   }

   @Override
   public boolean VT() {
      if (this.bes.a(this.Ve(), this) && this.bes.a(this, this.Ve()).isEmpty() && !this.bes.u(this.Ve())) {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this.gW, this.Ve().dwY, this.gY);
         if (var1.xg() < this.bes.awn()) {
            return false;
         } else {
            Block var2 = this.bes.L(var1.arK()).dg();
            return var2 == Blocks.cOu || var2.xO() == Material.bhV;
         }
      } else {
         return false;
      }
   }

   @Override
   public String yH() {
      return this.yI() ? this.UZ() : (this.abX() ? cr.go("entity.Cat.name") : super.yH());
   }

   @Override
   public void bz(boolean var1) {
      super.bz(var1);
   }

   @Override
   protected void abB() {
      if (this.cJI == null) {
         this.cJI = new net.minecraft.entity.ai.c<>(this, EntityPlayer.class, 16.0F, 0.8, 1.33);
      }

      this.cxn.a(this.cJI);
      if (!this.abX()) {
         this.cxn.a(4, this.cJI);
      }
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      var2 = super.a(var1, var2);
      if (this.bes.dGA.nextInt(7) == 0) {
         for (int var3 = 0; var3 < 2; var3++) {
            j var4 = new j(this.bes);
            var4.b(this.gW, this.gX, this.gY, this.pn, 0.0F);
            var4.eC(-24000);
            this.bes.H(var4);
         }
      }

      return var2;
   }
}
