package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class e extends b {
   private final ab cWk;
   private final ak cWl;
   private int cWm;

   public e(net.minecraft.entity.player.g var1, ab var2) {
      this.cWk = var2;
      this.c(new g(var1.blH, var2, 0, 56, 46));
      this.c(new g(var1.blH, var2, 1, 79, 53));
      this.c(new g(var1.blH, var2, 2, 102, 46));
      this.cWl = this.c(new f(this, var2, 3, 79, 17));

      for (int var3 = 0; var3 < 3; var3++) {
         for (int var4 = 0; var4 < 9; var4++) {
            this.c(new ak(var1, var4 + var3 * 9 + 9, 8 + var4 * 18, 84 + var3 * 18));
         }
      }

      for (int var5 = 0; var5 < 9; var5++) {
         this.c(new ak(var1, var5, 8 + var5 * 18, 142));
      }
   }

   @Override
   public void a(z var1) {
      super.a(var1);
      var1.a(this, this.cWk);
   }

   @Override
   public void adO() {
      super.adO();

      for (int var1 = 0; var1 < this.cWg.size(); var1++) {
         z var2 = this.cWg.get(var1);
         if (this.cWm != this.cWk.cx(0)) {
            var2.a(this, 0, this.cWk.cx(0));
         }
      }

      this.cWm = this.cWk.cx(0);
   }

   @Override
   public void as(int var1, int var2) {
      this.cWk.M(var1, var2);
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWk.v(var1);
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if ((var2 < 0 || var2 > 2) && var2 != 3) {
            if (!this.cWl.Hv() && this.cWl.H(var5)) {
               if (!this.a(var5, 3, 4, false)) {
                  return null;
               }
            } else if (g.aj(var3)) {
               if (!this.a(var5, 0, 3, false)) {
                  return null;
               }
            } else if (var2 >= 4 && var2 < 31) {
               if (!this.a(var5, 31, 40, false)) {
                  return null;
               }
            } else if (var2 >= 31 && var2 < 40) {
               if (!this.a(var5, 4, 31, false)) {
                  return null;
               }
            } else if (!this.a(var5, 4, 40, false)) {
               return null;
            }
         } else {
            if (!this.a(var5, 4, 40, true)) {
               return null;
            }

            var4.a(var5, var3);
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
