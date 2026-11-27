package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class p extends b {
   private final ab cWE;
   private final net.minecraft.entity.passive.f cWF;

   public p(ab var1, ab var2, net.minecraft.entity.passive.f var3, EntityPlayer var4) {
      this.cWE = var2;
      this.cWF = var3;
      byte var5 = 3;
      var2.w(var4);
      byte var6 = -18;
      this.c(new q(this, var2, 0, 8, 18));
      this.c(new r(this, var2, 1, 8, 36, var3));
      if (var3.aaQ()) {
         for (int var7 = 0; var7 < 3; var7++) {
            for (int var8 = 0; var8 < 5; var8++) {
               this.c(new ak(var2, 2 + var8 + var7 * 5, 80 + var8 * 18, 18 + var7 * 18));
            }
         }
      }

      for (int var9 = 0; var9 < 3; var9++) {
         for (int var11 = 0; var11 < 9; var11++) {
            this.c(new ak(var1, var11 + var9 * 9 + 9, 8 + var11 * 18, 102 + var9 * 18 + -18));
         }
      }

      for (int var10 = 0; var10 < 9; var10++) {
         this.c(new ak(var1, var10, 8 + var10 * 18, 142));
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWE.v(var1) && this.cWF.UE() && this.cWF.T(var1) < 8.0F;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 < this.cWE.Zu()) {
            if (!this.a(var5, this.cWE.Zu(), this.cWa.size(), true)) {
               return null;
            }
         } else if (this.fM(1).H(var5) && !this.fM(1).Hv()) {
            if (!this.a(var5, 1, 2, false)) {
               return null;
            }
         } else if (this.fM(0).H(var5)) {
            if (!this.a(var5, 0, 1, false)) {
               return null;
            }
         } else if (this.cWE.Zu() <= 2 || !this.a(var5, 2, this.cWE.Zu(), false)) {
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
      this.cWE.x(var1);
   }
}
