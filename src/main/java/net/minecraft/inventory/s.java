package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class s extends b {
   private final net.minecraft.entity.ae cWH;
   private final aj cWI;
   private final World cWJ;

   public s(net.minecraft.entity.player.g var1, net.minecraft.entity.ae var2, World var3) {
      this.cWH = var2;
      this.cWJ = var3;
      this.cWI = new aj(var1.blH, var2);
      this.c(new ak(this.cWI, 0, 36, 53));
      this.c(new ak(this.cWI, 1, 62, 53));
      this.c(new ao(var1.blH, var2, this.cWI, 2, 120, 53));

      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 0; var5 < 9; var5++) {
            this.c(new ak(var1, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
         }
      }

      for (int var6 = 0; var6 < 9; var6++) {
         this.c(new ak(var1, var6, 8 + var6 * 18, 142));
      }
   }

   public aj adU() {
      return this.cWI;
   }

   @Override
   public void a(z var1) {
      super.a(var1);
   }

   @Override
   public void adO() {
      super.adO();
   }

   @Override
   public void b(ab var1) {
      this.cWI.adX();
      super.b(var1);
   }

   public void fP(int var1) {
      this.cWI.fP(var1);
   }

   @Override
   public void as(int var1, int var2) {
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWH.Xn() == var1;
   }

   @Override
   public ItemStack a(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      ak var4 = this.cWa.get(var2);
      if (var4 != null && var4.Hv()) {
         ItemStack var5 = var4.lN();
         var3 = var5.aeS();
         if (var2 == 2) {
            if (!this.a(var5, 3, 39, true)) {
               return null;
            }

            var4.a(var5, var3);
         } else if (var2 != 0 && var2 != 1) {
            if (var2 >= 3 && var2 < 30) {
               if (!this.a(var5, 30, 39, false)) {
                  return null;
               }
            } else if (var2 >= 30 && var2 < 39 && !this.a(var5, 3, 30, false)) {
               return null;
            }
         } else if (!this.a(var5, 3, 39, false)) {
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
   public void E(EntityPlayer var1) {
      super.E(var1);
      this.cWH.s(null);
      super.E(var1);
      if (!this.cWJ.dGM) {
         ItemStack var2 = this.cWI.fj(0);
         if (var2 != null) {
            var1.d(var2, false);
         }

         var2 = this.cWI.fj(1);
         if (var2 != null) {
            var1.d(var2, false);
         }
      }
   }
}
