package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

class g extends ak {
   private final EntityPlayer cWn;

   public g(EntityPlayer var1, ab var2, int var3, int var4, int var5) {
      super(var2, var3, var4, var5);
      this.cWn = var1;
   }

   @Override
   public boolean H(ItemStack var1) {
      return aj(var1);
   }

   @Override
   public int Hx() {
      return 1;
   }

   @Override
   public void a(EntityPlayer var1, ItemStack var2) {
      if (var2.bP() == Items.cUT && var2.yP() > 0) {
         this.cWn.a(net.minecraft.stats.b.dsq);
      }

      super.a(var1, var2);
   }

   public static boolean aj(ItemStack var0) {
      return var0 != null && (var0.bP() == Items.cUT || var0.bP() == Items.cUU);
   }
}
