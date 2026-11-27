package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

class br extends net.minecraft.dispenser.a {
   private final net.minecraft.dispenser.a cZW = new net.minecraft.dispenser.a();

   @Override
   public ItemStack b(net.minecraft.dispenser.e var1, ItemStack var2) {
      net.minecraft.util.ao var3 = BlockDispenser.aQ(var1.zS());
      World var4 = var1.df();
      double var5 = var1.getX() + (double)var3.att() * 1.125;
      double var7 = Math.floor(var1.getY()) + (double)var3.atu();
      double var9 = var1.getZ() + (double)var3.atv() * 1.125;
      net.minecraft.util.b var11 = var1.dh().x(var3);
      IBlockState var12 = var4.L(var11);
      BlockRailBase$EnumRailDirection var13 = var12.dg() instanceof BlockRailBase
         ? var12.b(((BlockRailBase)var12.dg()).zB())
         : BlockRailBase$EnumRailDirection.bco;
      double var14;
      if (BlockRailBase.p(var12)) {
         if (var13.zC()) {
            var14 = 0.6;
         } else {
            var14 = 0.1;
         }
      } else {
         if (var12.dg().xO() != Material.bhM || !BlockRailBase.p(var4.L(var11.arK()))) {
            return this.cZW.a(var1, var2);
         }

         IBlockState var16 = var4.L(var11.arK());
         BlockRailBase$EnumRailDirection var17 = var16.dg() instanceof BlockRailBase
            ? var16.b(((BlockRailBase)var16.dg()).zB())
            : BlockRailBase$EnumRailDirection.bco;
         if (var3 != net.minecraft.util.ao.dzG && var17.zC()) {
            var14 = -0.4;
         } else {
            var14 = -0.9;
         }
      }

      net.minecraft.entity.item.k var18 = net.minecraft.entity.item.k.a(var4, var5, var7 + var14, var9, ((bq)var2.bP()).cZV);
      if (var2.aeZ()) {
         var18.ef(var2.getDisplayName());
      }

      var4.H(var18);
      var2.ge(1);
      return var2;
   }

   @Override
   protected void b(net.minecraft.dispenser.e var1) {
      var1.df().e(1000, var1.dh(), 0);
   }
}
