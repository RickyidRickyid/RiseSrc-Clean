package net.minecraft.item;

import java.util.List;

public class an extends Item {
   public an() {
      this.bN(true);
      this.fW(0);
      this.d(net.minecraft.creativetab.a.ctf);
   }

   @Override
   public String ao(ItemStack var1) {
      return var1.yP() == 1 ? "item.charcoal" : "item.coal";
   }

   @Override
   public void b(Item var1, net.minecraft.creativetab.a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
      var3.add(new ItemStack(var1, 1, 1));
   }
}
