package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class c extends b {
   private final ab cWi;
   private final d cWj;

   public c(ab var1, ab var2) {
      this.cWi = var2;
      this.c(this.cWj = new d(this, var2, 0, 136, 110));
      byte var3 = 36;
      short var4 = 137;

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.c(new ak(var1, var6 + var5 * 9 + 9, 36 + var6 * 18, 137 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.c(new ak(var1, var7, 36 + var7 * 18, 195));
      }
   }

   @Override
   public void a(z var1) {
      super.a(var1);
      var1.a(this, this.cWi);
   }

   @Override
   public void as(int var1, int var2) {
      this.cWi.M(var1, var2);
   }

   public ab adQ() {
      return this.cWi;
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);
      if (var1 != null && !var1.bes.dGM) {
         ItemStack var2 = this.cWj.cf(this.cWj.Hx());
         if (var2 != null) {
            var1.d(var2, false);
         }
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWi.v(var1);
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 0) {
            if (!this.a(var5, 1, 37, true)) {
               return null;
            }

            var4.a(var5, var3);
         } else if (!this.cWj.Hv() && this.cWj.H(var5) && var5.dap == 1) {
            if (!this.a(var5, 0, 1, false)) {
               return null;
            }
         } else if (var2 >= 1 && var2 < 28) {
            if (!this.a(var5, 28, 37, false)) {
               return null;
            }
         } else if (var2 >= 28 && var2 < 37) {
            if (!this.a(var5, 1, 28, false)) {
               return null;
            }
         } else if (!this.a(var5, 1, 37, false)) {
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
}
