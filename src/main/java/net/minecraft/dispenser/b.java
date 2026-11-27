package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.world.World;

public abstract class b extends a {
   @Override
   public ItemStack b(e var1, ItemStack var2) {
      World var3 = var1.df();
      h var4 = BlockDispenser.a(var1);
      ao var5 = BlockDispenser.aQ(var1.zS());
      ag var6 = this.a(var3, var4);
      var6.c((double)var5.att(), (double)((float)var5.atu() + 0.1F), (double)var5.atv(), this.TN(), this.TM());
      var3.H((Entity)var6);
      var2.ge(1);
      return var2;
   }

   @Override
   protected void b(e var1) {
      var1.df().e(1002, var1.dh(), 0);
   }

   protected abstract ag a(World var1, h var2);

   protected float TM() {
      return 6.0F;
   }

   protected float TN() {
      return 1.1F;
   }
}
