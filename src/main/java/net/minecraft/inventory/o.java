package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class o extends b {
   private final ab cWD;

   public o(net.minecraft.entity.player.g var1, ab var2, EntityPlayer var3) {
      this.cWD = var2;
      var2.w(var3);
      byte var4 = 51;

      for (int var5 = 0; var5 < var2.Zu(); var5++) {
         this.c(new ak(var2, var5, 44 + var5 * 18, 20));
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.c(new ak(var1, var6 + var7 * 9 + 9, 8 + var6 * 18, var7 * 18 + 51));
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         this.c(new ak(var1, var8, 8 + var8 * 18, 109));
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWD.v(var1);
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 < this.cWD.Zu()) {
            if (!this.a(var5, this.cWD.Zu(), this.cWa.size(), true)) {
               return null;
            }
         } else if (!this.a(var5, 0, this.cWD.Zu(), false)) {
            return null;
         }

         if (var5.dap == 0) {
            var4.I(null);
         } else {
            var4.Hw();
         }
      }

      return var3;
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);
      this.cWD.x(var1);
   }
}
