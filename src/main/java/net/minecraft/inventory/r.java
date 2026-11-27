package net.minecraft.inventory;

import net.minecraft.item.ItemStack;

class r extends ak {
   r(p var1, ab var2, int var3, int var4, int var5, net.minecraft.entity.passive.f var6) {
      super(var2, var3, var4, var5);
      this.cWG = var6;
   }

   @Override
   public boolean H(ItemStack var1) {
      return super.H(var1) && this.cWG.abn() && net.minecraft.entity.passive.f.j(var1.bP());
   }

   @Override
   public boolean adT() {
      return this.cWG.abn();
   }
}
