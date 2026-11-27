package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class au extends bp {
   protected au() {
      this.d(net.minecraft.creativetab.a.csZ);
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      ItemStack var4 = new ItemStack(Items.cUx, 1, var2.gC("map"));
      String var5 = "map_" + var4.yP();
      net.minecraft.world.storage.f var6 = new net.minecraft.world.storage.f(var5);
      var2.a(var5, var6);
      var6.dWA = 0;
      var6.a(var3.gW, var3.gY, var6.dWA);
      var6.dWz = (byte)var2.dGB.getDimensionId();
      var6.Mi();
      var1.dap--;
      if (var1.dap <= 0) {
         return var4;
      } else {
         if (!var3.cLn.ah(var4.aeS())) {
            var3.d(var4, false);
         }

         var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
         return var1;
      }
   }
}
