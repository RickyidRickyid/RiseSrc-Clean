package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ak extends Item {
   public ak() {
      this.fU(1);
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public ItemStack b(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var3.cLJ.cNc) {
         var1.dap--;
      }

      if (!var2.dGM) {
         var3.Ww();
      }

      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1.dap <= 0 ? new ItemStack(Items.cTQ) : var1;
   }

   @Override
   public int aq(ItemStack var1) {
      return 32;
   }

   @Override
   public a ap(ItemStack var1) {
      return a.cXO;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      var3.c(var1, this.aq(var1));
      return var1;
   }
}
