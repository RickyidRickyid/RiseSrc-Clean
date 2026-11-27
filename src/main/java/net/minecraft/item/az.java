package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class az extends Item {
   public az() {
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, World var3, net.minecraft.util.b var4, net.minecraft.util.ao var5, float var6, float var7, float var8) {
      if (var3.dGM) {
         return true;
      } else {
         var4 = var4.x(var5);
         if (!var2.a(var4, var5, var1)) {
            return false;
         } else {
            if (var3.L(var4).dg().xO() == Material.bhM) {
               var3.a(
                  (double)var4.xf() + 0.5,
                  (double)var4.xg() + 0.5,
                  (double)var4.xj() + 0.5,
                  "item.fireCharge.use",
                  1.0F,
                  (cYC.nextFloat() - cYC.nextFloat()) * 0.2F + 1.0F
               );
               var3.d(var4, Blocks.cPt.yz());
            }

            if (!var2.cLJ.cNc) {
               var1.dap--;
            }

            return true;
         }
      }
   }
}
