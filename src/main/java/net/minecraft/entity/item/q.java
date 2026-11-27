package net.minecraft.entity.item;

import net.minecraft.block.BlockFurnace;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class q extends k {
   private int cGl;
   public double cGm;
   public double cGn;

   public q(World var1) {
      super(var1);
   }

   public q(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public m WY() {
      return m.cGa;
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.cvY.a(16, new Byte((byte)0));
   }

   @Override
   public void DY() {
      super.DY();
      if (this.cGl > 0) {
         this.cGl--;
      }

      if (this.cGl <= 0) {
         this.cGm = this.cGn = 0.0;
      }

      this.aY(this.cGl > 0);
      if (this.Zw() && this.tc.nextInt(4) == 0) {
         this.bes.a(as.dAy, this.gW, this.gX + 0.8, this.gY, 0.0, 0.0, 0.0);
      }
   }

   @Override
   protected double Zi() {
      return 0.2;
   }

   @Override
   public void c(ad var1) {
      super.c(var1);
      if (!var1.asL() && this.bes.SU().gy("doEntityDrops")) {
         this.a(new ItemStack(Blocks.cPD, 1), 0.0F);
      }
   }

   @Override
   protected void c(net.minecraft.util.b var1, IBlockState var2) {
      super.c(var1, var2);
      double var3 = this.cGm * this.cGm + this.cGn * this.cGn;
      if (var3 > 1.0E-4 && this.uf * this.uf + this.uh * this.uh > 0.001) {
         var3 = (double)bt.aG(var3);
         this.cGm /= var3;
         this.cGn /= var3;
         if (this.cGm * this.uf + this.cGn * this.uh < 0.0) {
            this.cGm = 0.0;
            this.cGn = 0.0;
         } else {
            double var5 = var3 / this.Zi();
            this.cGm *= var5;
            this.cGn *= var5;
         }
      }
   }

   @Override
   protected void Zk() {
      double var1 = this.cGm * this.cGm + this.cGn * this.cGn;
      if (var1 > 1.0E-4) {
         var1 = (double)bt.aG(var1);
         this.cGm /= var1;
         this.cGn /= var1;
         double var3 = 1.0;
         this.uf *= 0.8F;
         this.ug *= 0.0;
         this.uh *= 0.8F;
         this.uf = this.uf + this.cGm * 1.0;
         this.uh = this.uh + this.cGn * 1.0;
      } else {
         this.uf *= 0.98F;
         this.ug *= 0.0;
         this.uh *= 0.98F;
      }

      super.Zk();
   }

   @Override
   public boolean o(EntityPlayer var1) {
      ItemStack var2 = var1.cLn.adq();
      if (var2 != null && var2.bP() == Items.cSB) {
         if (!var1.cLJ.cNc && --var2.dap == 0) {
            var1.cLn.g(var1.cLn.cMU, null);
         }

         this.cGl += 3600;
      }

      this.cGm = this.gW - var1.gW;
      this.cGn = this.gY - var1.gY;
      return true;
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.b("PushX", this.cGm);
      var1.b("PushZ", this.cGn);
      var1.a("Fuel", (short)this.cGl);
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cGm = var1.eM("PushX");
      this.cGn = var1.eM("PushZ");
      this.cGl = var1.eI("Fuel");
   }

   protected boolean Zw() {
      return (this.cvY.el(16) & 1) != 0;
   }

   protected void aY(boolean var1) {
      if (var1) {
         this.cvY.b(16, (byte)(this.cvY.el(16) | 1));
      } else {
         this.cvY.b(16, (byte)(this.cvY.el(16) & -2));
      }
   }

   @Override
   public IBlockState WZ() {
      return (this.Zw() ? Blocks.cPE : Blocks.cPD).yz().a(BlockFurnace.aZr, net.minecraft.util.ao.dzI);
   }
}
