package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class n extends b {
   private final ab cWy;
   private int cWz;
   private int cWA;
   private int cWB;
   private int cWC;

   public n(net.minecraft.entity.player.g var1, ab var2) {
      this.cWy = var2;
      this.c(new ak(var2, 0, 56, 17));
      this.c(new am(var2, 1, 56, 53));
      this.c(new an(var1.blH, var2, 2, 116, 35));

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
      var1.a(this, this.cWy);
   }

   @Override
   public void adO() {
      super.adO();

      for (int var1 = 0; var1 < this.cWg.size(); var1++) {
         z var2 = this.cWg.get(var1);
         if (this.cWz != this.cWy.cx(2)) {
            var2.a(this, 2, this.cWy.cx(2));
         }

         if (this.cWB != this.cWy.cx(0)) {
            var2.a(this, 0, this.cWy.cx(0));
         }

         if (this.cWC != this.cWy.cx(1)) {
            var2.a(this, 1, this.cWy.cx(1));
         }

         if (this.cWA != this.cWy.cx(3)) {
            var2.a(this, 3, this.cWy.cx(3));
         }
      }

      this.cWz = this.cWy.cx(2);
      this.cWB = this.cWy.cx(0);
      this.cWC = this.cWy.cx(1);
      this.cWA = this.cWy.cx(3);
   }

   @Override
   public void as(int var1, int var2) {
      this.cWy.M(var1, var2);
   }

   @Override
   public boolean i(EntityPlayer var1) {
      return this.cWy.v(var1);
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
         } else if (var2 != 1 && var2 != 0) {
            if (net.minecraft.item.crafting.c.afm().aM(var5) != null) {
               if (!this.a(var5, 0, 1, false)) {
                  return null;
               }
            } else if (net.minecraft.tileentity.y.aX(var5)) {
               if (!this.a(var5, 1, 2, false)) {
                  return null;
               }
            } else if (var2 >= 3 && var2 < 30) {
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
}
