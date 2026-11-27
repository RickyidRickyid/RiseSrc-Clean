package net.minecraft.init;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.e;
import net.minecraft.entity.item.v;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

class Bootstrap$14 extends a {
   @Override
   protected ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      b var4 = var1.dh().x(BlockDispenser.aQ(var1.zS()));
      v var5 = new v(var3, (double)var4.xf() + 0.5, (double)var4.xg(), (double)var4.xj() + 0.5, null);
      var3.H(var5);
      var3.a(var5, "game.tnt.primed", 1.0F, 1.0F);
      var2.dap--;
      return var2;
   }
}
