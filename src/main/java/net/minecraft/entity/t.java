package net.minecraft.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.bb;
import net.minecraft.world.World;

public class t extends net.minecraft.entity.item.k {
   private final net.minecraft.command.server.e cyG = new u(this);
   private int cyH = 0;

   public t(World var1) {
      super(var1);
   }

   public t(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected void Jm() {
      super.Jm();
      this.Ub().a(23, "");
      this.Ub().a(24, "");
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cyG.i(var1);
      this.Ub().b(23, this.Xa().Tk());
      this.Ub().b(24, bb.q(this.Xa().Tj()));
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      this.cyG.h(var1);
   }

   @Override
   public net.minecraft.entity.item.m WY() {
      return net.minecraft.entity.item.m.cGe;
   }

   @Override
   public IBlockState WZ() {
      return Blocks.cRp.yz();
   }

   public net.minecraft.command.server.e Xa() {
      return this.cyG;
   }

   @Override
   public void b(int var1, int var2, int var3, boolean var4) {
      if (var4 && this.aUE - this.cyH >= 4) {
         this.Xa().h(this.bes);
         this.cyH = this.aUE;
      }
   }

   @Override
   public boolean o(EntityPlayer var1) {
      this.cyG.m(var1);
      return false;
   }

   @Override
   public void eA(int var1) {
      super.eA(var1);
      if (var1 == 24) {
         try {
            this.cyG.h(bb.gk(this.Ub().ep(24)));
         } catch (Throwable var3) {
         }
      } else if (var1 == 23) {
         this.cyG.dZ(this.Ub().ep(23));
      }
   }
}
