package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class y extends b {
   public af cWK = new af(this, 3, 3);
   public ab cWL = new ae();
   private final World cXc;
   private final net.minecraft.util.b cXd;

   public y(net.minecraft.entity.player.g var1, World var2, net.minecraft.util.b var3) {
      this.cXc = var2;
      this.cXd = var3;
      this.c(new al(var1.blH, this.cWK, this.cWL, 0, 124, 35));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 3; var5++) {
            this.c(new ak(this.cWK, var5 + var4 * 3, 30 + var5 * 18, 17 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 3; var6++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.c(new ak(var1, var8 + var6 * 9 + 9, 8 + var8 * 18, 84 + var6 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.c(new ak(var1, var7, 8 + var7 * 18, 142));
      }

      this.b(this.cWK);
   }

   @Override
   public void b(ab var1) {
      this.cWL.g(0, net.minecraft.item.crafting.a.afk().a(this.cWK, this.cXc));
   }

   @Override
   public void E(EntityPlayer var1) {
      super.E(var1);
      if (!this.cXc.dGM) {
         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = this.cWK.fj(var2);
            if (var3 != null) {
               var1.d(var3, false);
            }
         }
      }
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cXc.L(this.cXd).dg() == Blocks.cPA && var1.O((double)this.cXd.xf() + 0.5, (double)this.cXd.xg() + 0.5, (double)this.cXd.xj() + 0.5) <= 64.0;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 0) {
            if (!this.a(var5, 10, 46, true)) {
               return null;
            }

            var4.a(var5, var3);
         } else if (var2 >= 10 && var2 < 37) {
            if (!this.a(var5, 37, 46, false)) {
               return null;
            }
         } else if (var2 >= 37 && var2 < 46) {
            if (!this.a(var5, 10, 37, false)) {
               return null;
            }
         } else if (!this.a(var5, 10, 46, false)) {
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
