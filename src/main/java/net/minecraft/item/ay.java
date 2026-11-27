package net.minecraft.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ay extends Item {
   public ay() {
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public boolean au(ItemStack var1) {
      return true;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var3.cLJ.cNc) {
         var1.dap--;
      }

      var2.a((Entity)var3, "random.bow", 0.5F, 0.4F / (cYC.nextFloat() * 0.4F + 0.8F));
      if (!var2.dGM) {
         var2.H(new net.minecraft.entity.item.f(var2, var3));
      }

      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1;
   }
}
