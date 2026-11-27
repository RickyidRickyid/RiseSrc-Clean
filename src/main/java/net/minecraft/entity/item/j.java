package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bo;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.world.World;

public class j extends net.minecraft.entity.l {
   private float cFN = 1.0F;

   public j(World var1) {
      super(var1);
   }

   public j(World var1, net.minecraft.util.b var2, ao var3) {
      super(var1, var2);
      this.t(var3);
   }

   @Override
   protected void Jm() {
      this.Ub().ao(8, 5);
      this.Ub().a(9, (byte)0);
   }

   @Override
   public float UJ() {
      return 0.0F;
   }

   @Override
   public boolean a(ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else if (!var1.asL() && this.Zf() != null) {
         if (!this.bes.dGM) {
            this.b(var1.dl(), false);
            this.ab(null);
         }

         return true;
      } else {
         return super.a(var1, var2);
      }
   }

   @Override
   public int Vx() {
      return 12;
   }

   @Override
   public int Vy() {
      return 12;
   }

   @Override
   public boolean aq(double var1) {
      double var3 = 16.0;
      var3 = var3 * 64.0 * this.cuW;
      return var1 < var3 * var3;
   }

   @Override
   public void ac(Entity var1) {
      this.b(var1, true);
   }

   public void b(Entity var1, boolean var2) {
      if (this.bes.SU().gy("doEntityDrops")) {
         ItemStack var3 = this.Zf();
         if (var1 instanceof EntityPlayer var4 && var4.cLJ.cNc) {
            this.aa(var3);
            return;
         }

         if (var2) {
            this.a(new ItemStack(Items.cVj), 0.0F);
         }

         if (var3 != null && this.tc.nextFloat() < this.cFN) {
            var3 = var3.aeS();
            this.aa(var3);
            this.a(var3, 0.0F);
         }
      }
   }

   private void aa(ItemStack var1) {
      if (var1 != null) {
         if (var1.bP() == Items.cUx) {
            net.minecraft.world.storage.f var2 = ((bo)var1.bP()).a(var1, this.bes);
            var2.dWE.remove("frame-" + this.getEntityId());
         }

         var1.d(null);
      }
   }

   public ItemStack Zf() {
      return this.Ub().eq(8);
   }

   public void ab(ItemStack var1) {
      this.c(var1, true);
   }

   private void c(ItemStack var1, boolean var2) {
      if (var1 != null) {
         var1 = var1.aeS();
         var1.dap = 1;
         var1.d(this);
      }

      this.Ub().b(8, var1);
      this.Ub().et(8);
      if (var2 && this.cwS != null) {
         this.bes.f(this.cwS, Blocks.cOs);
      }
   }

   public int Zg() {
      return this.Ub().el(9);
   }

   public void fd(int var1) {
      this.n(var1, true);
   }

   private void n(int var1, boolean var2) {
      this.Ub().b(9, (byte)(var1 % 8));
      if (var2 && this.cwS != null) {
         this.bes.f(this.cwS, Blocks.cOs);
      }
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      if (this.Zf() != null) {
         var1.b("Item", this.Zf().t(new net.minecraft.nbt.n()));
         var1.a("ItemRotation", (byte)this.Zg());
         var1.a("ItemDropChance", this.cFN);
      }

      super.d(var1);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.n var2 = var1.eQ("Item");
      if (var2 != null && !var2.aft()) {
         this.c(ItemStack.s(var2), false);
         this.n(var1.eH("ItemRotation"), false);
         if (var1.C("ItemDropChance", 99)) {
            this.cFN = var1.eL("ItemDropChance");
         }

         if (var1.eG("Direction")) {
            this.n(this.Zg() * 2, false);
         }
      }

      super.e(var1);
   }

   @Override
   public boolean o(EntityPlayer var1) {
      if (this.Zf() == null) {
         ItemStack var2 = var1.VW();
         if (var2 != null && !this.bes.dGM) {
            this.ab(var2);
            if (!var1.cLJ.cNc && --var2.dap <= 0) {
               var1.cLn.g(var1.cLn.cMU, null);
            }
         }
      } else if (!this.bes.dGM) {
         this.fd(this.Zg() + 1);
      }

      return true;
   }

   public int Zh() {
      return this.Zf() == null ? 0 : this.Zg() % 8 + 1;
   }
}
