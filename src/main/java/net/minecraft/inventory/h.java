package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class h extends b {
   private final ab cWo;
   private final int cWp;

   public h(ab var1, ab var2, EntityPlayer var3) {
      this.cWo = var2;
      this.cWp = var2.Zu() / 9;
      var2.w(var3);
      int var4 = (this.cWp - 4) * 18;

      for (int var5 = 0; var5 < this.cWp; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.c(new ak(var2, var6 + var5 * 9, 8 + var6 * 18, 18 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var9 = 0; var9 < 9; var9++) {
            this.c(new ak(var1, var9 + var7 * 9 + 9, 8 + var9 * 18, 103 + var7 * 18 + var4));
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         this.c(new ak(var1, var8, 8 + var8 * 18, 161 + var4));
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWo.v(var1);
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 < this.cWp * 9) {
            if (!this.a(var5, this.cWp * 9, this.cWa.size(), true)) {
               return null;
            }
         } else if (!this.a(var5, 0, this.cWp * 9, false)) {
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
      this.cWo.x(var1);
   }

   public ab adR() {
      return this.cWo;
   }
}
