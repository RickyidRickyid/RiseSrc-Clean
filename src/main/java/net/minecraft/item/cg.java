package net.minecraft.item;

import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.d;
import net.minecraft.world.World;

public class cg extends Item {
   public cg() {
      this.cYD = 16;
      this.d(net.minecraft.creativetab.a.csW);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var5 == net.minecraft.util.ao.dzG) {
         return false;
      } else if (!var3.L(var4).dg().xO().Ai()) {
         return false;
      } else {
         var4 = var4.x(var5);
         if (!var2.a(var4, var5, var1)) {
            return false;
         } else if (!Blocks.cPF.d(var3, var4)) {
            return false;
         } else if (var3.dGM) {
            return true;
         } else {
            if (var5 == net.minecraft.util.ao.dzH) {
               int var9 = net.minecraft.util.bt.aI((double)((var2.pn + 180.0F) * 16.0F / 360.0F) + 0.5) & 15;
               var3.a(var4, Blocks.cPF.yz().a(BlockStandingSign.beQ, var9), 3);
            } else {
               var3.a(var4, Blocks.cPP.yz().a(BlockWallSign.bgU, var5), 3);
            }

            var1.dap--;
            d var11 = var3.K(var4);
            if (var11 instanceof net.minecraft.tileentity.ag && !af.a(var3, var2, var4, var1)) {
               var2.a((net.minecraft.tileentity.ag)var11);
            }

            return true;
         }
      }
   }
}
