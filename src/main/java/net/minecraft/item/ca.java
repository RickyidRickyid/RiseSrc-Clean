package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ca extends Item {
   public ca() {
      this.d(net.minecraft.creativetab.a.csX);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      boolean var9 = var3.L(var4).dg().a(var3, var4);
      net.minecraft.util.b var10 = var9 ? var4 : var4.x(var5);
      if (!var2.a(var10, var5, var1)) {
         return false;
      } else {
         Block var11 = var3.L(var10).dg();
         if (!var3.a(var11, var10, false, var5, null, var1)) {
            return false;
         } else if (Blocks.cPx.d(var3, var10)) {
            var1.dap--;
            var3.d(var10, Blocks.cPx.yz());
            return true;
         } else {
            return false;
         }
      }
   }
}
