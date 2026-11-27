package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class t extends b {
   public af cWK = new af(this, 2, 2);
   public ab cWL = new ae();
   public boolean cWM;
   private final EntityPlayer cWN;

   public t(net.minecraft.entity.player.g var1, boolean var2, EntityPlayer var3) {
      this.cWM = var2;
      this.cWN = var3;
      this.c(new al(var1.blH, this.cWK, this.cWL, 0, 144, 36));

      for (int var4 = 0; var4 < 2; var4++) {
         for (int var5 = 0; var5 < 2; var5++) {
            this.c(new ak(this.cWK, var5 + var4 * 2, 88 + var5 * 18, 26 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 4; var6++) {
         this.c(new u(this, var1, var1.Zu() - 1 - var6, 8, 8 + var6 * 18, var6));
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var9 = 0; var9 < 9; var9++) {
            this.c(new ak(var1, var9 + (var7 + 1) * 9, 8 + var9 * 18, 84 + var7 * 18));
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         this.c(new ak(var1, var8, 8 + var8 * 18, 142));
      }

      this.b(this.cWK);
   }

   @Override
   public void b(ab var1) {
      this.cWL.g(0, net.minecraft.item.crafting.a.afk().a(this.cWK, this.cWN.bes));
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);

      for (int var2 = 0; var2 < 4; var2++) {
         ItemStack var3 = this.cWK.fj(var2);
         if (var3 != null) {
            var1.d(var3, false);
         }
      }

      this.cWL.g(0, null);
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return true;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 0) {
            if (!this.a(var5, 9, 45, true)) {
               return null;
            }

            var4.a(var5, var3);
         } else if (var2 >= 1 && var2 < 5) {
            if (!this.a(var5, 9, 45, false)) {
               return null;
            }
         } else if (var2 >= 5 && var2 < 9) {
            if (!this.a(var5, 9, 45, false)) {
               return null;
            }
         } else if (var3.bP() instanceof net.minecraft.item.y && !this.cWa.get(5 + ((net.minecraft.item.y)var3.bP()).cYX).Hv()) {
            int var6 = 5 + ((net.minecraft.item.y)var3.bP()).cYX;
            if (!this.a(var5, var6, var6 + 1, false)) {
               return null;
            }
         } else if (var2 >= 9 && var2 < 36) {
            if (!this.a(var5, 36, 45, false)) {
               return null;
            }
         } else if (var2 >= 36 && var2 < 45) {
            if (!this.a(var5, 9, 36, false)) {
               return null;
            }
         } else if (!this.a(var5, 9, 45, false)) {
            return null;
         }

         if (var5.dap == 0) {
            var4.I(null);
         } else {
            var4.Hw();
         }

         if (var5.dap == var3.dap) {
            return null;
         }

         var4.a(var1, var5);
      }

      return var3;
   }

   @Override
   public boolean a(ItemStack var1, ak var2) {
      return var2.cXz != this.cWL && super.a(var1, var2);
   }
}
