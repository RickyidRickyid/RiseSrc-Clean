package net.minecraft.inventory;

import net.minecraft.block.BlockAnvil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

class x extends ak {
   x(v var1, ab var2, int var3, int var4, int var5, World var6, net.minecraft.util.b var7) {
      super(var2, var3, var4, var5);
      this.cXb = var1;
      this.cWZ = var6;
      this.cXa = var7;
   }

   @Override
   public boolean H(ItemStack var1) {
      return false;
   }

   @Override
   public boolean G(EntityPlayer var1) {
      return (var1.cLJ.cNc || var1.cLK >= this.cXb.cWU) && this.cXb.cWU > 0 && this.Hv();
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      if (!var1.cLJ.cNc) {
         var1.fG(-this.cXb.cWU);
      }

      this.cXb.cWR.g(0, null);
      if (this.cXb.cWV > 0) {
         ItemStack var3 = this.cXb.cWR.fi(1);
         if (var3 != null && var3.dap > this.cXb.cWV) {
            var3.dap = var3.dap - this.cXb.cWV;
            this.cXb.cWR.g(1, var3);
         } else {
            this.cXb.cWR.g(1, null);
         }
      } else {
         this.cXb.cWR.g(1, null);
      }

      this.cXb.cWU = 0;
      IBlockState var5 = this.cWZ.L(this.cXa);
      if (!var1.cLJ.cNc && !this.cWZ.dGM && var5.dg() == Blocks.cRx && var1.Wn().nextFloat() < 0.12F) {
         int var4 = var5.b(BlockAnvil.aWq);
         if (++var4 > 2) {
            this.cWZ.aL(this.cXa);
            this.cWZ.e(1020, this.cXa, 0);
         } else {
            this.cWZ.a(this.cXa, var5.a(BlockAnvil.aWq, var4), 2);
            this.cWZ.e(1021, this.cXa, 0);
         }
      } else if (!this.cWZ.dGM) {
         this.cWZ.e(1021, this.cXa, 0);
      }
   }
}
