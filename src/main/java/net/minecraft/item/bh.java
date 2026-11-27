package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class bh extends Item {
   public bh() {
      this.d(net.minecraft.creativetab.a.cte);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      net.minecraft.util.ce var4 = this.a(var2, var3, true);
      if (var4 == null) {
         return var1;
      } else {
         if (var4.dCK == net.minecraft.util.cf.dCO) {
            net.minecraft.util.b var5 = var4.dh();
            if (!var2.a(var3, var5)) {
               return var1;
            }

            if (!var3.a(var5.x(var4.dCL), var4.dCL, var1)) {
               return var1;
            }

            if (var2.L(var5).dg().xO() == Material.bhT) {
               var1.dap--;
               var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
               if (var1.dap <= 0) {
                  return new ItemStack(Items.cUT);
               }

               if (!var3.cLn.ah(new ItemStack(Items.cUT))) {
                  var3.d(new ItemStack(Items.cUT, 1, 0), false);
               }
            }
         }

         return var1;
      }
   }
}
