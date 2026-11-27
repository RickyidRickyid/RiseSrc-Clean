package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class bq extends Item {
   private static final net.minecraft.dispenser.c cZU = new br();
   final net.minecraft.entity.item.m cZV;

   public bq(net.minecraft.entity.item.m var1) {
      this.cYD = 1;
      this.cZV = var1;
      this.d(net.minecraft.creativetab.a.csY);
      BlockDispenser.aXn.b(this, cZU);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.L(var4);
      if (BlockRailBase.p(var9)) {
         if (!var3.dGM) {
            BlockRailBase$EnumRailDirection var10 = var9.dg() instanceof BlockRailBase
               ? var9.b(((BlockRailBase)var9.dg()).zB())
               : BlockRailBase$EnumRailDirection.bco;
            double var11 = 0.0;
            if (var10.zC()) {
               var11 = 0.5;
            }

            net.minecraft.entity.item.k var13 = net.minecraft.entity.item.k.a(
               var3, (double)var4.xf() + 0.5, (double)var4.xg() + 0.0625 + var11, (double)var4.xj() + 0.5, this.cZV
            );
            if (var1.aeZ()) {
               var13.ef(var1.getDisplayName());
            }

            var3.H(var13);
         }

         var1.dap--;
         return true;
      } else {
         return false;
      }
   }
}
