package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class b extends net.minecraft.entity.h implements ak {
   protected Block cIS = Blocks.cOu;
   private int cIT;
   private EntityPlayer cIU;

   public b(World var1) {
      super(var1);
   }

   @Override
   protected void VR() {
      if (this.Vj() != 0) {
         this.cIT = 0;
      }

      super.VR();
   }

   @Override
   public void DZ() {
      super.DZ();
      if (this.Vj() != 0) {
         this.cIT = 0;
      }

      if (this.cIT > 0) {
         this.cIT--;
         if (this.cIT % 10 == 0) {
            double var1 = this.tc.nextGaussian() * 0.02;
            double var3 = this.tc.nextGaussian() * 0.02;
            double var5 = this.tc.nextGaussian() * 0.02;
            this.bes
               .a(
                  as.dAU,
                  this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
                  this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  var1,
                  var3,
                  var5
               );
         }
      }
   }

   @Override
   public boolean a(net.minecraft.util.ad var1, float var2) {
      if (this.a(var1)) {
         return false;
      } else {
         this.cIT = 0;
         return super.a(var1, var2);
      }
   }

   @Override
   public float ad(net.minecraft.util.b var1) {
      return this.bes.L(var1.arK()).dg() == Blocks.cOu ? 10.0F : this.bes.aR(var1) - 0.5F;
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("InLove", this.cIT);
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cIT = var1.eJ("InLove");
   }

   @Override
   public boolean Vn() {
      int var1 = bt.aI(this.gW);
      int var2 = bt.aI(this.Ve().dwY);
      int var3 = bt.aI(this.gY);
      net.minecraft.util.b var4 = new net.minecraft.util.b(var1, var2, var3);
      return this.bes.L(var4.arK()).dg() == this.cIS && this.bes.aO(var4) > 8 && super.Vn();
   }

   @Override
   public int VK() {
      return 120;
   }

   @Override
   protected boolean VP() {
      return false;
   }

   @Override
   protected int r(EntityPlayer var1) {
      return 1 + this.bes.dGA.nextInt(3);
   }

   public boolean ac(ItemStack var1) {
      return var1 != null && var1.bP() == Items.cTi;
   }

   @Override
   public boolean q(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null) {
         if (this.ac(var2) && this.Vj() == 0 && this.cIT <= 0) {
            this.b(var1, var2);
            this.z(var1);
            return true;
         }

         if (this.Vl() && this.ac(var2)) {
            this.b(var1, var2);
            this.m((int)((float)(-this.Vj() / 20) * 0.1F), true);
            return true;
         }
      }

      return super.q(var1);
   }

   protected void b(EntityPlayer var1, ItemStack var2) {
      if (!var1.cLJ.cNc) {
         var2.dap--;
         if (var2.dap <= 0) {
            var1.cLn.g(var1.cLn.cMU, null);
         }
      }
   }

   public void z(EntityPlayer var1) {
      this.cIT = 600;
      this.cIU = var1;
      this.bes.a(this, (byte)18);
   }

   public EntityPlayer aaE() {
      return this.cIU;
   }

   public boolean aaF() {
      return this.cIT > 0;
   }

   public void aaG() {
      this.cIT = 0;
   }

   public boolean a(b var1) {
      return var1 != this && var1.getClass() == this.getClass() && this.aaF() && var1.aaF();
   }

   @Override
   public void a(byte var1) {
      if (var1 == 18) {
         for (int var2 = 0; var2 < 7; var2++) {
            double var3 = this.tc.nextGaussian() * 0.02;
            double var5 = this.tc.nextGaussian() * 0.02;
            double var7 = this.tc.nextGaussian() * 0.02;
            this.bes
               .a(
                  as.dAU,
                  this.gW + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  this.gX + 0.5 + (double)(this.tc.nextFloat() * this.height),
                  this.gY + (double)(this.tc.nextFloat() * this.width * 2.0F) - (double)this.width,
                  var3,
                  var5,
                  var7
               );
         }
      } else {
         super.a(var1);
      }
   }
}
