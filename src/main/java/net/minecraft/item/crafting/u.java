package net.minecraft.item.crafting;

import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class u implements d {
   private final int daT;
   private final int daU;
   private final ItemStack[] daV;
   private final ItemStack daW;
   private boolean daX;

   public u(int var1, int var2, ItemStack[] var3, ItemStack var4) {
      this.daT = var1;
      this.daU = var2;
      this.daV = var3;
      this.daW = var4;
   }

   @Override
   public ItemStack afp() {
      return this.daW;
   }

   @Override
   public ItemStack[] b(af var1) {
      ItemStack[] var2 = new ItemStack[var1.Zu()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null && var4.bP().aem()) {
            var2[var3] = new ItemStack(var4.bP().ael());
         }
      }

      return var2;
   }

   @Override
   public boolean c(af var1, World var2) {
      for (int var3 = 0; var3 <= 3 - this.daT; var3++) {
         for (int var4 = 0; var4 <= 3 - this.daU; var4++) {
            if (this.a(var1, var3, var4, true)) {
               return true;
            }

            if (this.a(var1, var3, var4, false)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean a(af var1, int var2, int var3, boolean var4) {
      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 3; var6++) {
            int var7 = var5 - var2;
            int var8 = var6 - var3;
            ItemStack var9 = null;
            if (var7 >= 0 && var8 >= 0 && var7 < this.daT && var8 < this.daU) {
               if (var4) {
                  var9 = this.daV[this.daT - var7 - 1 + var8 * this.daT];
               } else {
                  var9 = this.daV[var7 + var8 * this.daT];
               }
            }

            ItemStack var10 = var1.au(var5, var6);
            if (var10 != null || var9 != null) {
               if (var10 == null && var9 != null || var10 != null && var9 == null) {
                  return false;
               }

               if (var9.bP() != var10.bP()) {
                  return false;
               }

               if (var9.yP() != 32767 && var9.yP() != var10.yP()) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   @Override
   public ItemStack a(af var1) {
      ItemStack var2 = this.afp().aeS();
      if (this.daX) {
         for (int var3 = 0; var3 < var1.Zu(); var3++) {
            ItemStack var4 = var1.fi(var3);
            if (var4 != null && var4.aeV()) {
               var2.u((net.minecraft.nbt.n)var4.aeW().afs());
            }
         }
      }

      return var2;
   }

   @Override
   public int afo() {
      return this.daT * this.daU;
   }
}
