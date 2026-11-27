package net.minecraft.entity;

import net.minecraft.block.BlockFence;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.world.World;

public class m extends l {
   public m(World var1) {
      super(var1);
   }

   public m(World var1, net.minecraft.util.b var2) {
      super(var1, var2);
      this.setPosition((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5);
      float var3 = 0.125F;
      float var4 = 0.1875F;
      float var5 = 0.25F;
      this.n(new AxisAlignedBB(this.gW - 0.1875, this.gX - 0.25 + 0.125, this.gY - 0.1875, this.gW + 0.1875, this.gX + 0.25 + 0.125, this.gY + 0.1875));
   }

   @Override
   protected void Jm() {
      super.Jm();
   }

   @Override
   public void t(ao var1) {
   }

   @Override
   public int Vx() {
      return 9;
   }

   @Override
   public int Vy() {
      return 9;
   }

   @Override
   public float getEyeHeight() {
      return -0.0625F;
   }

   @Override
   public boolean aq(double var1) {
      return var1 < 1024.0;
   }

   @Override
   public void ac(Entity var1) {
   }

   @Override
   public boolean k(net.minecraft.nbt.n var1) {
      return false;
   }

   @Override
   public void d(net.minecraft.nbt.n var1) {
   }

   @Override
   public void e(net.minecraft.nbt.n var1) {
   }

   @Override
   public boolean o(EntityPlayer var1) {
      ItemStack var2 = var1.VW();
      boolean var3 = false;
      if (var2 != null && var2.bP() == Items.cVH && !this.bes.dGM) {
         double var4 = 7.0;

         for (p var7 : this.bes.a(p.class, new AxisAlignedBB(this.gW - 7.0, this.gX - 7.0, this.gY - 7.0, this.gW + 7.0, this.gX + 7.0, this.gY + 7.0))) {
            if (var7.Wc() && var7.Wd() == var1) {
               var7.a(this, true);
               var3 = true;
            }
         }
      }

      if (!this.bes.dGM && !var3) {
         this.Uf();
         if (var1.cLJ.cNc) {
            double var8 = 7.0;

            for (p var10 : this.bes.a(p.class, new AxisAlignedBB(this.gW - 7.0, this.gX - 7.0, this.gY - 7.0, this.gW + 7.0, this.gX + 7.0, this.gY + 7.0))) {
               if (var10.Wc() && var10.Wd() == this) {
                  var10.h(true, false);
               }
            }
         }
      }

      return true;
   }

   @Override
   public boolean Vw() {
      return this.bes.L(this.cwS).dg() instanceof BlockFence;
   }

   public static m Z(World var0, net.minecraft.util.b var1) {
      m var2 = new m(var0, var1);
      var2.cvb = true;
      var0.H(var2);
      return var2;
   }

   public static m aa(World var0, net.minecraft.util.b var1) {
      int var2 = var1.xf();
      int var3 = var1.xg();
      int var4 = var1.xj();

      for (m var6 : var0.a(
         m.class, new AxisAlignedBB((double)var2 - 1.0, (double)var3 - 1.0, (double)var4 - 1.0, (double)var2 + 1.0, (double)var3 + 1.0, (double)var4 + 1.0)
      )) {
         if (var6.Vz().equals(var1)) {
            return var6;
         }
      }

      return null;
   }
}
