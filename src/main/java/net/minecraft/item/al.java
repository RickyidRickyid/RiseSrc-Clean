package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class al extends Item {
   public al() {
      this.d(net.minecraft.creativetab.a.csY);
      this.fU(1);
      this.fW(25);
   }

   @Override
   public boolean aei() {
      return true;
   }

   @Override
   public boolean aej() {
      return true;
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (var3.isRiding() && var3.cva instanceof net.minecraft.entity.passive.k var4 && var4.abD().Xx() && var1.aef() - var1.yP() >= 7) {
         var4.abD().Xw();
         var1.b(7, var3);
         if (var1.dap == 0) {
            ItemStack var5 = new ItemStack(Items.cUl);
            var5.u(var1.aeW());
            return var5;
         }
      }

      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1;
   }
}
